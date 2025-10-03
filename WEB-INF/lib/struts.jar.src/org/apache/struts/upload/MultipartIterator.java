/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import javax.servlet.ServletInputStream;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultipartIterator
/*     */ {
/*     */   private static final String DEFAULT_ENCODING = "iso-8859-1";
/*     */   private static final int TEXT_BUFFER_SIZE = 1000;
/* 110 */   public static String HEADER_CONTENT_TYPE = "Content-Type";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String HEADER_CONTENT_DISPOSITION = "Content-Disposition";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String MESSAGE_CANNOT_RETRIEVE_BOUNDARY = "MultipartIterator: cannot retrieve boundary for multipart request";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String PARAMETER_BOUNDARY = "boundary=";
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String FILE_PREFIX = "strts";
/*     */ 
/*     */ 
/*     */   
/*     */   protected HttpServletRequest request;
/*     */ 
/*     */ 
/*     */   
/*     */   protected MultipartBoundaryInputStream inputStream;
/*     */ 
/*     */ 
/*     */   
/*     */   protected String boundary;
/*     */ 
/*     */ 
/*     */   
/* 145 */   protected long maxSize = -1L;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int contentLength;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 155 */   protected int diskBufferSize = 20480;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 162 */   protected int bufferSize = 4096;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String tempDir;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String contentType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean maxLengthExceeded;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MultipartIterator(HttpServletRequest request) throws IOException {
/* 187 */     this(request, -1);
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
/*     */   public MultipartIterator(HttpServletRequest request, int bufferSize) throws IOException {
/* 200 */     this(request, bufferSize, -1L);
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
/*     */   public MultipartIterator(HttpServletRequest request, int bufferSize, long maxSize) throws IOException {
/* 214 */     this(request, bufferSize, maxSize, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public MultipartIterator(HttpServletRequest request, int bufferSize, long maxSize, String tempDir) throws IOException {
/* 219 */     this.request = request;
/* 220 */     this.maxSize = maxSize;
/* 221 */     if (bufferSize > -1)
/*     */     {
/* 223 */       this.bufferSize = bufferSize;
/*     */     }
/* 225 */     if (tempDir != null) {
/*     */       
/* 227 */       this.tempDir = tempDir;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 232 */       this.tempDir = System.getProperty("java.io.tmpdir");
/*     */     } 
/* 234 */     this.maxLengthExceeded = false;
/* 235 */     this.inputStream = new MultipartBoundaryInputStream();
/* 236 */     parseRequest();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void parseRequest() throws IOException {
/* 245 */     getContentTypeOfRequest();
/*     */ 
/*     */     
/* 248 */     this.contentLength = this.request.getContentLength();
/*     */     
/* 250 */     getBoundaryFromContentType();
/*     */     
/* 252 */     this.inputStream.setMaxLength((this.contentLength + 1));
/*     */     
/* 254 */     if (this.maxSize > -1L && this.contentLength > this.maxSize) {
/*     */       
/* 256 */       this.maxLengthExceeded = true;
/*     */     }
/*     */     else {
/*     */       
/* 260 */       ServletInputStream servletInputStream = this.request.getInputStream();
/*     */       
/* 262 */       if (servletInputStream.markSupported())
/*     */       {
/* 264 */         servletInputStream.mark(this.contentLength + 1);
/*     */       }
/* 266 */       this.inputStream.setBoundary(this.boundary);
/* 267 */       this.inputStream.setInputStream((InputStream)servletInputStream);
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
/*     */   public MultipartElement getNextElement() throws IOException {
/* 283 */     MultipartElement element = null;
/* 284 */     if (!isMaxLengthExceeded())
/*     */     {
/* 286 */       if (!this.inputStream.isFinalBoundaryEncountered()) {
/*     */         
/* 288 */         if (this.inputStream.isElementFile()) {
/*     */ 
/*     */           
/* 291 */           element = createFileMultipartElement();
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 296 */           String encoding = getElementEncoding();
/* 297 */           element = createTextMultipartElement(encoding);
/*     */         } 
/* 299 */         this.inputStream.resetForNextBoundary();
/*     */       } 
/*     */     }
/* 302 */     return element;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String getElementEncoding() {
/* 310 */     String encoding = this.inputStream.getElementCharset();
/* 311 */     if (encoding == null) {
/*     */       
/* 313 */       encoding = this.request.getCharacterEncoding();
/* 314 */       if (encoding == null)
/*     */       {
/* 316 */         encoding = "iso-8859-1";
/*     */       }
/*     */     } 
/* 319 */     return encoding;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected MultipartElement createTextMultipartElement(String encoding) throws IOException {
/* 330 */     int read = 0;
/* 331 */     byte[] buffer = new byte[1000];
/* 332 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 333 */     while ((read = this.inputStream.read(buffer, 0, 1000)) > 0)
/*     */     {
/* 335 */       baos.write(buffer, 0, read);
/*     */     }
/*     */     
/* 338 */     String value = baos.toString(encoding);
/* 339 */     MultipartElement element = new MultipartElement(this.inputStream.getElementName(), value);
/* 340 */     return element;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected MultipartElement createFileMultipartElement() throws IOException {
/* 350 */     File elementFile = createLocalFile();
/* 351 */     MultipartElement element = new MultipartElement(this.inputStream.getElementName(), this.inputStream.getElementFileName(), this.inputStream.getElementContentType(), elementFile);
/*     */     
/* 353 */     return element;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBufferSize(int bufferSize) {
/* 362 */     this.bufferSize = bufferSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBufferSize() {
/* 371 */     return this.bufferSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxSize(long maxSize) {
/* 380 */     this.maxSize = maxSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getMaxSize() {
/* 389 */     return this.maxSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMaxLengthExceeded() {
/* 397 */     return (this.maxLengthExceeded || this.inputStream.isMaxLengthMet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void getBoundaryFromContentType() throws IOException {
/* 406 */     if (this.contentType.lastIndexOf("boundary=") != -1) {
/*     */       
/* 408 */       String _boundary = this.contentType.substring(this.contentType.lastIndexOf("boundary=") + 9);
/* 409 */       if (_boundary.endsWith("\n"))
/*     */       {
/*     */         
/* 412 */         this.boundary = _boundary.substring(0, _boundary.length() - 1);
/*     */       }
/* 414 */       this.boundary = _boundary;
/*     */     }
/*     */     else {
/*     */       
/* 418 */       this.boundary = null;
/*     */     } 
/*     */     
/* 421 */     if (this.boundary == null || this.boundary.length() < 1)
/*     */     {
/* 423 */       throw new IOException("MultipartIterator: cannot retrieve boundary for multipart request");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void getContentTypeOfRequest() {
/* 431 */     this.contentType = this.request.getContentType();
/* 432 */     if (this.contentType == null)
/*     */     {
/* 434 */       this.contentType = this.request.getHeader(HEADER_CONTENT_TYPE);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected File createLocalFile() throws IOException {
/* 443 */     File tempFile = File.createTempFile("strts", null, new File(this.tempDir));
/* 444 */     BufferedOutputStream fos = new BufferedOutputStream(new FileOutputStream(tempFile), this.diskBufferSize);
/* 445 */     int read = 0;
/* 446 */     byte[] buffer = new byte[this.diskBufferSize];
/* 447 */     while ((read = this.inputStream.read(buffer, 0, this.diskBufferSize)) > 0)
/*     */     {
/* 449 */       fos.write(buffer, 0, read);
/*     */     }
/* 451 */     fos.flush();
/* 452 */     fos.close();
/* 453 */     return tempFile;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/MultipartIterator.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */