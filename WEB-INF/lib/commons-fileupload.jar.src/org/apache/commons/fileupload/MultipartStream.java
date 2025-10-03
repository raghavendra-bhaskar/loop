/*     */ package org.apache.commons.fileupload;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.UnsupportedEncodingException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultipartStream
/*     */ {
/*     */   public static final int HEADER_PART_SIZE_MAX = 10240;
/*     */   protected static final int DEFAULT_BUFSIZE = 4096;
/* 157 */   protected static final byte[] HEADER_SEPARATOR = new byte[] { 13, 10, 13, 10 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   protected static final byte[] FIELD_SEPARATOR = new byte[] { 13, 10 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 171 */   protected static final byte[] STREAM_TERMINATOR = new byte[] { 45, 45 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private InputStream input;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int boundaryLength;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int keepRegion;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private byte[] boundary;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int bufSize;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private byte[] buffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int head;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int tail;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String headerEncoding;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MultipartStream() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MultipartStream(InputStream input, byte[] boundary, int bufSize) {
/* 273 */     this.input = input;
/* 274 */     this.bufSize = bufSize;
/* 275 */     this.buffer = new byte[bufSize];
/*     */ 
/*     */ 
/*     */     
/* 279 */     this.boundary = new byte[boundary.length + 4];
/* 280 */     this.boundaryLength = boundary.length + 4;
/* 281 */     this.keepRegion = boundary.length + 3;
/* 282 */     this.boundary[0] = 13;
/* 283 */     this.boundary[1] = 10;
/* 284 */     this.boundary[2] = 45;
/* 285 */     this.boundary[3] = 45;
/* 286 */     System.arraycopy(boundary, 0, this.boundary, 4, boundary.length);
/*     */     
/* 288 */     this.head = 0;
/* 289 */     this.tail = 0;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MultipartStream(InputStream input, byte[] boundary) throws IOException {
/* 310 */     this(input, boundary, 4096);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHeaderEncoding() {
/* 327 */     return this.headerEncoding;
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
/*     */   public void setHeaderEncoding(String encoding) {
/* 340 */     this.headerEncoding = encoding;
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
/*     */ 
/*     */   
/*     */   public byte readByte() throws IOException {
/* 356 */     if (this.head == this.tail) {
/*     */       
/* 358 */       this.head = 0;
/*     */       
/* 360 */       this.tail = this.input.read(this.buffer, this.head, this.bufSize);
/* 361 */       if (this.tail == -1)
/*     */       {
/*     */         
/* 364 */         throw new IOException("No more data is available");
/*     */       }
/*     */     } 
/* 367 */     return this.buffer[this.head++];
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
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean readBoundary() throws MalformedStreamException {
/* 384 */     byte[] marker = new byte[2];
/* 385 */     boolean nextChunk = false;
/*     */     
/* 387 */     this.head += this.boundaryLength;
/*     */     
/*     */     try {
/* 390 */       marker[0] = readByte();
/* 391 */       marker[1] = readByte();
/* 392 */       if (arrayequals(marker, STREAM_TERMINATOR, 2))
/*     */       {
/* 394 */         nextChunk = false;
/*     */       }
/* 396 */       else if (arrayequals(marker, FIELD_SEPARATOR, 2))
/*     */       {
/* 398 */         nextChunk = true;
/*     */       }
/*     */       else
/*     */       {
/* 402 */         throw new MalformedStreamException(this, "Unexpected characters follow a boundary");
/*     */       }
/*     */     
/*     */     }
/*     */     catch (IOException e) {
/*     */       
/* 408 */       throw new MalformedStreamException(this, "Stream ended unexpectedly");
/*     */     } 
/* 410 */     return nextChunk;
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
/*     */   public void setBoundary(byte[] boundary) throws IllegalBoundaryException {
/* 436 */     if (boundary.length != this.boundaryLength - 4)
/*     */     {
/* 438 */       throw new IllegalBoundaryException(this, "The length of a boundary token can not be changed");
/*     */     }
/*     */     
/* 441 */     System.arraycopy(boundary, 0, this.boundary, 4, boundary.length);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String readHeaders() throws MalformedStreamException {
/* 463 */     int i = 0;
/* 464 */     byte[] b = new byte[1];
/*     */     
/* 466 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 467 */     int sizeMax = 10240;
/* 468 */     int size = 0;
/* 469 */     while (i < 4) {
/*     */ 
/*     */       
/*     */       try {
/* 473 */         b[0] = readByte();
/*     */       }
/*     */       catch (IOException e) {
/*     */         
/* 477 */         throw new MalformedStreamException(this, "Stream ended unexpectedly");
/*     */       } 
/* 479 */       size++;
/* 480 */       if (b[0] == HEADER_SEPARATOR[i]) {
/*     */         
/* 482 */         i++;
/*     */       }
/*     */       else {
/*     */         
/* 486 */         i = 0;
/*     */       } 
/* 488 */       if (size <= sizeMax)
/*     */       {
/* 490 */         baos.write(b[0]);
/*     */       }
/*     */     } 
/*     */     
/* 494 */     String headers = null;
/* 495 */     if (this.headerEncoding != null) {
/*     */       
/*     */       try
/*     */       {
/* 499 */         headers = baos.toString(this.headerEncoding);
/*     */       
/*     */       }
/*     */       catch (UnsupportedEncodingException e)
/*     */       {
/*     */         
/* 505 */         headers = baos.toString();
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 510 */       headers = baos.toString();
/*     */     } 
/*     */     
/* 513 */     return headers;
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
/*     */   public int readBodyData(OutputStream output) throws MalformedStreamException, IOException {
/* 537 */     boolean done = false;
/*     */ 
/*     */ 
/*     */     
/* 541 */     int total = 0;
/* 542 */     while (!done) {
/*     */ 
/*     */       
/* 545 */       int i, pos = findSeparator();
/* 546 */       if (pos != -1) {
/*     */ 
/*     */         
/* 549 */         output.write(this.buffer, this.head, pos - this.head);
/* 550 */         total += pos - this.head;
/* 551 */         this.head = pos;
/* 552 */         done = true;
/*     */ 
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 558 */       if (this.tail - this.head > this.keepRegion) {
/*     */         
/* 560 */         i = this.keepRegion;
/*     */       }
/*     */       else {
/*     */         
/* 564 */         i = this.tail - this.head;
/*     */       } 
/*     */       
/* 567 */       output.write(this.buffer, this.head, this.tail - this.head - i);
/*     */ 
/*     */       
/* 570 */       total += this.tail - this.head - i;
/* 571 */       System.arraycopy(this.buffer, this.tail - i, this.buffer, 0, i);
/*     */ 
/*     */       
/* 574 */       this.head = 0;
/* 575 */       int bytesRead = this.input.read(this.buffer, i, this.bufSize - i);
/*     */ 
/*     */       
/* 578 */       if (bytesRead != -1) {
/*     */         
/* 580 */         this.tail = i + bytesRead;
/*     */ 
/*     */         
/*     */         continue;
/*     */       } 
/*     */ 
/*     */       
/* 587 */       output.write(this.buffer, 0, i);
/* 588 */       output.flush();
/* 589 */       total += i;
/* 590 */       throw new MalformedStreamException(this, "Stream ended unexpectedly");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 595 */     output.flush();
/* 596 */     return total;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int discardBodyData() throws MalformedStreamException, IOException {
/* 616 */     boolean done = false;
/*     */ 
/*     */ 
/*     */     
/* 620 */     int total = 0;
/* 621 */     while (!done) {
/*     */ 
/*     */       
/* 624 */       int i, pos = findSeparator();
/* 625 */       if (pos != -1) {
/*     */ 
/*     */         
/* 628 */         total += pos - this.head;
/* 629 */         this.head = pos;
/* 630 */         done = true;
/*     */ 
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 636 */       if (this.tail - this.head > this.keepRegion) {
/*     */         
/* 638 */         i = this.keepRegion;
/*     */       }
/*     */       else {
/*     */         
/* 642 */         i = this.tail - this.head;
/*     */       } 
/* 644 */       total += this.tail - this.head - i;
/*     */ 
/*     */       
/* 647 */       System.arraycopy(this.buffer, this.tail - i, this.buffer, 0, i);
/*     */ 
/*     */       
/* 650 */       this.head = 0;
/* 651 */       int bytesRead = this.input.read(this.buffer, i, this.bufSize - i);
/*     */ 
/*     */       
/* 654 */       if (bytesRead != -1) {
/*     */         
/* 656 */         this.tail = i + bytesRead;
/*     */ 
/*     */         
/*     */         continue;
/*     */       } 
/*     */ 
/*     */       
/* 663 */       total += i;
/* 664 */       throw new MalformedStreamException(this, "Stream ended unexpectedly");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 669 */     return total;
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
/*     */ 
/*     */   
/*     */   public boolean skipPreamble() throws IOException {
/* 685 */     System.arraycopy(this.boundary, 2, this.boundary, 0, this.boundary.length - 2);
/* 686 */     this.boundaryLength = this.boundary.length - 2;
/*     */ 
/*     */     
/*     */     try {
/* 690 */       discardBodyData();
/*     */ 
/*     */ 
/*     */       
/* 694 */       return readBoundary();
/*     */     }
/*     */     catch (MalformedStreamException e) {
/*     */       
/* 698 */       return false;
/*     */     
/*     */     }
/*     */     finally {
/*     */       
/* 703 */       System.arraycopy(this.boundary, 0, this.boundary, 2, this.boundary.length - 2);
/* 704 */       this.boundaryLength = this.boundary.length;
/* 705 */       this.boundary[0] = 13;
/* 706 */       this.boundary[1] = 10;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean arrayequals(byte[] a, byte[] b, int count) {
/* 726 */     for (int i = 0; i < count; i++) {
/*     */       
/* 728 */       if (a[i] != b[i])
/*     */       {
/* 730 */         return false;
/*     */       }
/*     */     } 
/* 733 */     return true;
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected int findByte(byte value, int pos) {
/* 750 */     for (int i = pos; i < this.tail; i++) {
/*     */       
/* 752 */       if (this.buffer[i] == value)
/*     */       {
/* 754 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 758 */     return -1;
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
/*     */   
/*     */   protected int findSeparator() {
/* 773 */     int match = 0;
/* 774 */     int maxpos = this.tail - this.boundaryLength;
/* 775 */     int first = this.head;
/* 776 */     for (; first <= maxpos && match != this.boundaryLength; 
/* 777 */       first++) {
/*     */       
/* 779 */       first = findByte(this.boundary[0], first);
/* 780 */       if (first == -1 || first > maxpos)
/*     */       {
/* 782 */         return -1;
/*     */       }
/* 784 */       for (match = 1; match < this.boundaryLength; match++) {
/*     */         
/* 786 */         if (this.buffer[first + match] != this.boundary[match]) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 792 */     if (match == this.boundaryLength)
/*     */     {
/* 794 */       return first - 1;
/*     */     }
/* 796 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 806 */     StringBuffer sbTemp = new StringBuffer();
/* 807 */     sbTemp.append("boundary='");
/* 808 */     sbTemp.append(String.valueOf(this.boundary));
/* 809 */     sbTemp.append("'\nbufSize=");
/* 810 */     sbTemp.append(this.bufSize);
/* 811 */     return sbTemp.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class MalformedStreamException
/*     */     extends IOException
/*     */   {
/*     */     private final MultipartStream this$0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MalformedStreamException(MultipartStream this$0) {
/* 826 */       this.this$0 = this$0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MalformedStreamException(MultipartStream this$0, String message) {
/* 838 */       super(message);
/*     */       this.this$0 = this$0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class IllegalBoundaryException
/*     */     extends IOException
/*     */   {
/*     */     private final MultipartStream this$0;
/*     */ 
/*     */ 
/*     */     
/*     */     public IllegalBoundaryException(MultipartStream this$0) {
/* 854 */       this.this$0 = this$0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public IllegalBoundaryException(MultipartStream this$0, String message) {
/* 866 */       super(message);
/*     */       this.this$0 = this$0;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-fileupload.jar!/org/apache/commons/fileupload/MultipartStream.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */