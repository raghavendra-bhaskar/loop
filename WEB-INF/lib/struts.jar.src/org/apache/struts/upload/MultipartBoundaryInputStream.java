/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultipartBoundaryInputStream
/*     */   extends InputStream
/*     */ {
/*     */   private static final byte NEWLINE_BYTE = 10;
/*     */   private static final byte CARRIAGE_RETURN = 13;
/*  80 */   private static final byte[] CRLF = new byte[] { 13, 10 };
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String DOUBLE_DASH_STRING = "--";
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int DEFAULT_LINE_SIZE = 4096;
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String TOKEN_EQUALS = "=";
/*     */ 
/*     */ 
/*     */   
/*     */   private static final char TOKEN_QUOTE = '"';
/*     */ 
/*     */   
/*     */   private static final char TOKEN_COLON = ':';
/*     */ 
/*     */   
/*     */   private static final char TOKEN_SEMI_COLON = ';';
/*     */ 
/*     */   
/*     */   private static final char TOKEN_SPACE = ' ';
/*     */ 
/*     */   
/*     */   private static final String DEFAULT_CONTENT_DISPOSITION = "form-data";
/*     */ 
/*     */   
/*     */   private static final String PARAMETER_NAME = "name";
/*     */ 
/*     */   
/*     */   private static final String PARAMETER_FILENAME = "filename";
/*     */ 
/*     */   
/*     */   private static final String PARAMETER_CHARSET = "charset";
/*     */ 
/*     */   
/*     */   private static final String CONTENT_TYPE_TEXT_PLAIN = "text/plain";
/*     */ 
/*     */   
/*     */   private static final String CONTENT_TYPE_APPLICATION_OCTET_STREAM = "application/octet-stream";
/*     */ 
/*     */   
/*     */   private static final String MESSAGE_INVALID_START = "Multipart data doesn't start with boundary";
/*     */ 
/*     */   
/*     */   protected InputStream inputStream;
/*     */ 
/*     */   
/*     */   protected String boundary;
/*     */ 
/*     */   
/*     */   protected boolean boundaryEncountered;
/*     */ 
/*     */   
/*     */   protected boolean finalBoundaryEncountered;
/*     */ 
/*     */   
/*     */   protected boolean endOfStream;
/*     */ 
/*     */   
/*     */   protected String elementContentDisposition;
/*     */ 
/*     */   
/*     */   protected String elementName;
/*     */ 
/*     */   
/*     */   protected String elementContentType;
/*     */ 
/*     */   
/*     */   protected String elementFileName;
/*     */ 
/*     */   
/*     */   protected String elementCharset;
/*     */ 
/*     */   
/*     */   protected long maxLength;
/*     */ 
/*     */   
/*     */   protected boolean maxLengthMet;
/*     */ 
/*     */   
/*     */   protected long bytesRead;
/*     */ 
/*     */   
/*     */   private byte[] boundaryBytes;
/*     */ 
/*     */   
/*     */   private byte[] finalBoundaryBytes;
/*     */ 
/*     */   
/*     */   private byte[] line;
/*     */ 
/*     */   
/*     */   private int lineSize;
/*     */ 
/*     */   
/*     */   private int lineLength;
/*     */ 
/*     */   
/*     */   private boolean lineHasNewline;
/*     */ 
/*     */   
/*     */   private boolean lineHasCarriage;
/*     */ 
/*     */   
/*     */   private int lineIndex;
/*     */ 
/*     */ 
/*     */   
/*     */   public MultipartBoundaryInputStream() {
/* 194 */     this.lineSize = 4096;
/* 195 */     this.maxLength = -1L;
/* 196 */     resetStream();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBoundary(String boundary) {
/* 204 */     this.boundary = "--" + boundary;
/* 205 */     this.boundaryBytes = this.boundary.getBytes();
/* 206 */     this.finalBoundaryBytes = (this.boundary + "--").getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetForNextBoundary() throws IOException {
/* 214 */     if (!this.finalBoundaryEncountered) {
/*     */       
/* 216 */       this.boundaryEncountered = false;
/* 217 */       resetCrlf();
/* 218 */       fillLine();
/* 219 */       readElementHeaders();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInputStream(InputStream stream) throws IOException {
/* 231 */     this.inputStream = stream;
/* 232 */     resetStream();
/* 233 */     readFirstElement();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/* 241 */     if (!this.maxLengthMet)
/*     */     {
/* 243 */       if (!this.boundaryEncountered)
/*     */       {
/* 245 */         return readFromLine();
/*     */       }
/*     */     }
/* 248 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int read(byte[] buffer) throws IOException {
/* 253 */     return read(buffer, 0, buffer.length);
/*     */   }
/*     */ 
/*     */   
/*     */   public int read(byte[] buffer, int offset, int length) throws IOException {
/* 258 */     if (length > 0) {
/*     */       
/* 260 */       int read = read();
/* 261 */       if (read == -1 && (this.endOfStream || this.boundaryEncountered))
/*     */       {
/* 263 */         return -1;
/*     */       }
/* 265 */       int bytesRead = 1;
/* 266 */       buffer[offset++] = (byte)read;
/*     */ 
/*     */       
/* 269 */       while (bytesRead < length && ((read = read()) != -1 || (read == -1 && !this.boundaryEncountered)) && !this.maxLengthMet) {
/*     */         
/* 271 */         buffer[offset++] = (byte)read;
/* 272 */         bytesRead++;
/*     */       } 
/* 274 */       return bytesRead;
/*     */     } 
/* 276 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void mark(int i) {
/* 284 */     this.inputStream.mark(i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void reset() throws IOException {
/* 292 */     this.inputStream.reset();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxLength(long maxLength) {
/* 300 */     this.maxLength = maxLength;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getMaxLength() {
/* 305 */     return this.maxLength;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMaxLengthMet() {
/* 313 */     return this.maxLengthMet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getElementContentDisposition() {
/* 322 */     return this.elementContentDisposition;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getElementName() {
/* 331 */     return this.elementName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getElementCharset() {
/* 340 */     return this.elementCharset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getElementContentType() {
/* 350 */     return this.elementContentType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getElementFileName() {
/* 359 */     return this.elementFileName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isElementFile() {
/* 367 */     return (this.elementFileName != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBoundaryEncountered() {
/* 375 */     return this.boundaryEncountered;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFinalBoundaryEncountered() {
/* 383 */     return this.finalBoundaryEncountered;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEndOfStream() {
/* 391 */     return this.endOfStream;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLineSize(int size) {
/* 396 */     this.lineSize = size;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getBytesRead() {
/* 401 */     return this.bytesRead;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void readFirstElement() throws IOException {
/* 406 */     fillLine();
/* 407 */     if (!this.boundaryEncountered)
/*     */     {
/* 409 */       throw new IOException("Multipart data doesn't start with boundary");
/*     */     }
/* 411 */     fillLine();
/* 412 */     readElementHeaders();
/*     */   }
/*     */ 
/*     */   
/*     */   private final void readElementHeaders() throws IOException {
/* 417 */     readContentDisposition();
/* 418 */     resetCrlf();
/* 419 */     boolean hadContentType = readContentType();
/* 420 */     resetCrlf();
/* 421 */     if (hadContentType)
/*     */     {
/* 423 */       skipCurrentLineIfBlank();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void readContentDisposition() throws IOException {
/* 429 */     String line = readLine();
/* 430 */     if (line != null) {
/*     */       
/* 432 */       int colonIndex = line.indexOf(':');
/* 433 */       if (colonIndex != -1) {
/*     */         
/* 435 */         int firstSemiColonIndex = line.indexOf(';');
/* 436 */         if (firstSemiColonIndex != -1)
/*     */         {
/* 438 */           this.elementContentDisposition = line.substring(colonIndex + 1, firstSemiColonIndex).trim();
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 443 */         this.elementContentDisposition = "form-data";
/*     */       } 
/* 445 */       this.elementName = parseForParameter("name", line);
/* 446 */       this.elementFileName = parseForParameter("filename", line);
/*     */       
/* 448 */       if (this.elementFileName != null)
/*     */       {
/* 450 */         this.elementFileName = checkAndFixFilename(this.elementFileName);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final String checkAndFixFilename(String filename) {
/* 457 */     filename = (new File(filename)).getName();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 462 */     int colonIndex = filename.indexOf(":");
/* 463 */     if (colonIndex == -1)
/*     */     {
/* 465 */       colonIndex = filename.indexOf("\\\\");
/*     */     }
/* 467 */     int slashIndex = filename.lastIndexOf("\\");
/*     */     
/* 469 */     if (colonIndex > -1 && slashIndex > -1)
/*     */     {
/*     */ 
/*     */       
/* 473 */       filename = filename.substring(slashIndex + 1, filename.length());
/*     */     }
/* 475 */     return filename;
/*     */   }
/*     */ 
/*     */   
/*     */   private final String parseForParameter(String parameter, String parseString) {
/* 480 */     int nameIndex = parseString.indexOf(parameter + "=");
/* 481 */     if (nameIndex != -1) {
/*     */       
/* 483 */       nameIndex += parameter.length() + 1;
/* 484 */       int startIndex = -1;
/* 485 */       int endIndex = -1;
/* 486 */       if (parseString.charAt(nameIndex) == '"') {
/*     */         
/* 488 */         startIndex = nameIndex + 1;
/* 489 */         int endQuoteIndex = parseString.indexOf('"', startIndex);
/* 490 */         if (endQuoteIndex != -1)
/*     */         {
/* 492 */           endIndex = endQuoteIndex;
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 497 */         startIndex = nameIndex;
/* 498 */         int spaceIndex = parseString.indexOf(' ', startIndex);
/* 499 */         if (spaceIndex != -1) {
/*     */           
/* 501 */           endIndex = spaceIndex;
/*     */         }
/*     */         else {
/*     */           
/* 505 */           int carriageIndex = parseString.indexOf('\r', startIndex);
/* 506 */           if (carriageIndex != -1) {
/*     */             
/* 508 */             endIndex = carriageIndex;
/*     */           }
/*     */           else {
/*     */             
/* 512 */             endIndex = parseString.length();
/*     */           } 
/*     */         } 
/*     */       } 
/* 516 */       if (startIndex != -1 && endIndex != -1)
/*     */       {
/* 518 */         return parseString.substring(startIndex, endIndex);
/*     */       }
/*     */     } 
/* 521 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private final boolean readContentType() throws IOException {
/* 526 */     String line = readLine();
/* 527 */     if (line != null) {
/*     */ 
/*     */       
/* 530 */       if (line.length() > 2) {
/*     */         
/* 532 */         this.elementContentType = parseHeaderValue(line);
/* 533 */         if (this.elementContentType == null)
/*     */         {
/* 535 */           this.elementContentType = "application/octet-stream";
/*     */         }
/* 537 */         this.elementCharset = parseForParameter("charset", line);
/* 538 */         return true;
/*     */       } 
/*     */       
/* 541 */       this.elementContentType = "text/plain";
/*     */     } 
/* 543 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final String parseHeaderValue(String headerLine) {
/* 549 */     int colonIndex = headerLine.indexOf(':');
/* 550 */     if (colonIndex != -1) {
/*     */ 
/*     */ 
/*     */       
/* 554 */       int i, semiColonIndex = headerLine.indexOf(';', colonIndex);
/* 555 */       if (semiColonIndex != -1) {
/*     */         
/* 557 */         i = semiColonIndex;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 562 */         i = headerLine.indexOf('\r', colonIndex);
/*     */       } 
/* 564 */       if (i == -1)
/*     */       {
/*     */         
/* 567 */         i = headerLine.length();
/*     */       }
/*     */       
/* 570 */       return headerLine.substring(colonIndex + 1, i).trim();
/*     */     } 
/* 572 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void skipCurrentLineIfBlank() throws IOException {
/* 577 */     boolean fill = false;
/* 578 */     if (this.lineLength == 1) {
/*     */       
/* 580 */       if (this.line[0] == 10)
/*     */       {
/* 582 */         fill = true;
/*     */       }
/*     */     }
/* 585 */     else if (this.lineLength == 2) {
/*     */       
/* 587 */       if (equals(this.line, 0, 2, CRLF))
/*     */       {
/* 589 */         fill = true;
/*     */       }
/*     */     } 
/* 592 */     if (fill && !this.endOfStream)
/*     */     {
/* 594 */       fillLine();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void resetCrlf() {
/* 600 */     this.lineHasCarriage = false;
/* 601 */     this.lineHasNewline = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void resetStream() {
/* 606 */     this.line = new byte[this.lineSize];
/* 607 */     this.lineIndex = 0;
/* 608 */     this.lineLength = 0;
/* 609 */     this.lineHasCarriage = false;
/* 610 */     this.lineHasNewline = false;
/* 611 */     this.boundaryEncountered = false;
/* 612 */     this.finalBoundaryEncountered = false;
/* 613 */     this.endOfStream = false;
/* 614 */     this.maxLengthMet = false;
/* 615 */     this.bytesRead = 0L;
/*     */   }
/*     */ 
/*     */   
/*     */   private final String readLine() throws IOException {
/* 620 */     String line = null;
/* 621 */     if (availableInLine() > 0) {
/*     */       
/* 623 */       line = new String(this.line, 0, this.lineLength);
/* 624 */       if (!this.endOfStream)
/*     */       {
/* 626 */         fillLine();
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 631 */     else if (!this.endOfStream) {
/*     */       
/* 633 */       fillLine();
/* 634 */       line = readLine();
/*     */     } 
/*     */     
/* 637 */     return line;
/*     */   }
/*     */ 
/*     */   
/*     */   private final int readFromLine() throws IOException {
/* 642 */     if (!this.boundaryEncountered) {
/*     */       
/* 644 */       if (availableInLine() > 0)
/*     */       {
/* 646 */         return this.line[this.lineIndex++];
/*     */       }
/*     */ 
/*     */       
/* 650 */       if (!this.endOfStream) {
/*     */         
/* 652 */         fillLine();
/* 653 */         return readFromLine();
/*     */       } 
/*     */     } 
/*     */     
/* 657 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   private final int availableInLine() {
/* 662 */     return this.lineLength - this.lineIndex;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void fillLine() throws IOException {
/* 667 */     resetLine();
/* 668 */     if (!this.finalBoundaryEncountered && !this.endOfStream) {
/*     */       
/* 670 */       fillLineBuffer();
/* 671 */       checkForBoundary();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final void resetLine() {
/* 677 */     this.lineIndex = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void fillLineBuffer() throws IOException {
/* 682 */     int read = 0;
/* 683 */     int index = 0;
/*     */ 
/*     */     
/* 686 */     if (this.lineHasCarriage) {
/*     */       
/* 688 */       this.line[index++] = 13;
/* 689 */       this.lineHasCarriage = false;
/*     */     } 
/* 691 */     if (this.lineHasNewline) {
/*     */       
/* 693 */       this.line[index++] = 10;
/* 694 */       this.lineHasNewline = false;
/*     */     } 
/* 696 */     while (index < this.line.length && !this.maxLengthMet) {
/*     */       
/* 698 */       read = this.inputStream.read();
/* 699 */       byteRead();
/* 700 */       if (read != -1 || (read == -1 && this.inputStream.available() > 0 && !this.maxLengthMet)) {
/*     */         
/* 702 */         this.line[index++] = (byte)read;
/* 703 */         if (read == 10) {
/*     */ 
/*     */           
/* 706 */           this.lineHasNewline = true;
/* 707 */           index--;
/* 708 */           if (index > 0)
/*     */           {
/*     */             
/* 711 */             if (this.line[index - 1] == 13) {
/*     */               
/* 713 */               this.lineHasCarriage = true;
/* 714 */               index--;
/*     */             } 
/*     */           }
/*     */           
/*     */           break;
/*     */         } 
/*     */         continue;
/*     */       } 
/* 722 */       this.endOfStream = true;
/*     */       
/*     */       break;
/*     */     } 
/* 726 */     this.lineLength = index;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void byteRead() {
/* 731 */     this.bytesRead++;
/* 732 */     if (this.maxLength > -1L)
/*     */     {
/* 734 */       if (this.bytesRead >= this.maxLength) {
/*     */         
/* 736 */         this.maxLengthMet = true;
/* 737 */         this.endOfStream = true;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void checkForBoundary() {
/* 744 */     this.boundaryEncountered = false;
/* 745 */     int actualLength = this.lineLength;
/*     */     
/* 747 */     if (this.line[0] == 13 || this.line[0] == 10)
/*     */     {
/* 749 */       actualLength--;
/*     */     }
/* 751 */     if (this.line[1] == 10)
/*     */     {
/* 753 */       actualLength--;
/*     */     }
/* 755 */     int startIndex = this.lineLength - actualLength;
/* 756 */     if (actualLength == this.boundaryBytes.length) {
/*     */       
/* 758 */       if (equals(this.line, startIndex, this.boundaryBytes.length, this.boundaryBytes))
/*     */       {
/* 760 */         this.boundaryEncountered = true;
/*     */       }
/*     */     }
/* 763 */     else if (actualLength == this.boundaryBytes.length + 2) {
/*     */       
/* 765 */       if (equals(this.line, startIndex, this.finalBoundaryBytes.length, this.finalBoundaryBytes)) {
/*     */         
/* 767 */         this.boundaryEncountered = true;
/* 768 */         this.finalBoundaryEncountered = true;
/* 769 */         this.endOfStream = true;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final boolean equals(byte[] comp, int offset, int length, byte[] source) {
/* 785 */     if (length != source.length || comp.length - offset < length)
/*     */     {
/* 787 */       return false;
/*     */     }
/* 789 */     for (int i = 0; i < length; i++) {
/*     */       
/* 791 */       if (comp[offset + i] != source[i])
/*     */       {
/* 793 */         return false;
/*     */       }
/*     */     } 
/* 796 */     return true;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/MultipartBoundaryInputStream.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */