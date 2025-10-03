/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BufferedMultipartInputStream
/*     */   extends InputStream
/*     */ {
/*     */   protected InputStream inputStream;
/*     */   protected byte[] buffer;
/*  88 */   protected int bufferOffset = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  93 */   protected int bufferSize = 8192;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  99 */   protected int bufferLength = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   protected int totalLength = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected long contentLength;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected long maxSize = -1L;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean contentLengthMet = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean maxLengthMet = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BufferedMultipartInputStream(InputStream inputStream, int bufferSize, long contentLength, long maxSize) throws IOException {
/* 141 */     this.inputStream = inputStream;
/* 142 */     this.bufferSize = bufferSize;
/* 143 */     this.contentLength = contentLength;
/* 144 */     this.maxSize = maxSize;
/*     */     
/* 146 */     if (maxSize != -1L && maxSize < contentLength) {
/* 147 */       throw new MaxLengthExceededException(maxSize);
/*     */     }
/* 149 */     this.buffer = new byte[bufferSize];
/* 150 */     fill();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int available() {
/* 158 */     return this.bufferLength - this.bufferOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 165 */     this.inputStream.close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mark(int position) {
/* 172 */     this.inputStream.mark(position);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean markSupported() {
/* 180 */     return this.inputStream.markSupported();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean maxLengthMet() {
/* 187 */     return this.maxLengthMet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contentLengthMet() {
/* 194 */     return this.contentLengthMet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/* 204 */     if (this.maxLengthMet) {
/* 205 */       throw new MaxLengthExceededException(this.maxSize);
/*     */     }
/* 207 */     if (this.contentLengthMet) {
/* 208 */       throw new ContentLengthExceededException(this.contentLength);
/*     */     }
/* 210 */     if (this.buffer == null) {
/* 211 */       return -1;
/*     */     }
/*     */     
/* 214 */     if (this.bufferOffset < this.bufferLength) {
/* 215 */       return (char)this.buffer[this.bufferOffset++];
/*     */     }
/* 217 */     fill();
/* 218 */     return read();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] b) throws IOException {
/* 226 */     return read(b, 0, b.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] b, int offset, int length) throws IOException {
/* 235 */     int count = 0;
/* 236 */     int read = read();
/* 237 */     if (read == -1) {
/* 238 */       return -1;
/*     */     }
/*     */     
/* 241 */     while (read != -1 && count < length) {
/* 242 */       b[offset] = (byte)read;
/* 243 */       read = read();
/* 244 */       count++;
/* 245 */       offset++;
/*     */     } 
/* 247 */     return count;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int readLine(byte[] b, int offset, int length) throws IOException {
/* 257 */     int count = 0;
/* 258 */     int read = read();
/* 259 */     if (read == -1) {
/* 260 */       return -1;
/*     */     }
/*     */     
/* 263 */     while (read != -1 && count < length && 
/* 264 */       read != 10) {
/*     */       
/* 266 */       b[offset] = (byte)read;
/* 267 */       count++;
/* 268 */       offset++;
/* 269 */       read = read();
/*     */     } 
/* 271 */     return count;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] readLine() throws IOException {
/* 280 */     int read = read();
/* 281 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */ 
/*     */     
/* 284 */     if (-1 == read) {
/* 285 */       return null;
/*     */     }
/* 287 */     while (read != -1 && read != 10) {
/* 288 */       baos.write(read);
/* 289 */       read = read();
/*     */     } 
/*     */     
/* 292 */     return baos.toByteArray();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() throws IOException {
/* 300 */     this.inputStream.reset();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fill() throws IOException {
/* 310 */     if (this.bufferOffset > -1 && this.bufferLength > -1) {
/* 311 */       int length = Math.min(this.bufferSize, (int)this.contentLength + 1 - this.totalLength);
/* 312 */       if (length == 0) {
/* 313 */         this.contentLengthMet = true;
/*     */       }
/* 315 */       if (this.maxSize > -1L && length > 0) {
/* 316 */         length = Math.min(length, (int)this.maxSize - this.totalLength);
/* 317 */         if (length == 0) {
/* 318 */           this.maxLengthMet = true;
/*     */         }
/*     */       } 
/*     */       
/* 322 */       int bytesRead = -1;
/* 323 */       if (length > 0) {
/* 324 */         bytesRead = this.inputStream.read(this.buffer, 0, length);
/*     */       }
/* 326 */       if (bytesRead == -1) {
/* 327 */         this.buffer = null;
/* 328 */         this.bufferOffset = -1;
/* 329 */         this.bufferLength = -1;
/*     */       } else {
/*     */         
/* 332 */         this.bufferLength = bytesRead;
/* 333 */         this.totalLength += bytesRead;
/* 334 */         this.bufferOffset = 0;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/BufferedMultipartInputStream.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */