/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import javax.servlet.ServletException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class MultipartValueStream
/*     */   extends InputStream
/*     */ {
/*     */   public static final String HEADER_ENCODING = "iso-8859-1";
/*     */   private InputStream in;
/*     */   private byte[] boundaryBytes;
/*     */   private int matchedBoundaryBytes;
/*     */   private byte[] readAheadBytes;
/*     */   private int readAheadBufferStartI;
/*     */   private int readAheadBufferEndI;
/*     */   private boolean boundaryReached = false;
/*     */   private boolean finalBoundaryReached = false;
/*     */   
/*     */   public MultipartValueStream(InputStream in, String boundary) throws IOException {
/* 119 */     this.in = in;
/* 120 */     this.boundaryBytes = ("\r\n" + boundary).getBytes("iso-8859-1");
/* 121 */     this.matchedBoundaryBytes = 0;
/* 122 */     this.readAheadBytes = new byte[this.boundaryBytes.length];
/*     */ 
/*     */     
/* 125 */     if (in.read(this.readAheadBytes, 0, this.readAheadBytes.length) != this.readAheadBytes.length) {
/* 126 */       throw new IOException("end of stream before boundary found!");
/*     */     }
/*     */ 
/*     */     
/* 130 */     for (int i = 0; i < this.readAheadBytes.length; i++) {
/* 131 */       if (this.readAheadBytes[i] == this.boundaryBytes[this.matchedBoundaryBytes]) {
/* 132 */         this.matchedBoundaryBytes++;
/*     */       } else {
/* 134 */         this.matchedBoundaryBytes = 0;
/* 135 */         if (this.readAheadBytes[i] == this.boundaryBytes[0]) {
/* 136 */           this.matchedBoundaryBytes = 1;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 141 */     this.readAheadBufferStartI = 0;
/* 142 */     this.readAheadBufferEndI = this.readAheadBytes.length - 1;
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
/*     */   public int read() throws IOException {
/* 155 */     if (this.boundaryReached) {
/* 156 */       return -1;
/*     */     }
/* 158 */     if (this.matchedBoundaryBytes == this.boundaryBytes.length) {
/*     */       
/* 160 */       this.boundaryReached = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 171 */       byte[] buf = new byte[2];
/* 172 */       if (this.in.read(buf) != 2) {
/* 173 */         throw new IOException("end of stream before boundary found!");
/*     */       }
/*     */       
/* 176 */       String readStr = new String(buf, "iso-8859-1");
/* 177 */       if (readStr.equals("--")) {
/*     */         
/* 179 */         if (this.in.read(buf) != 2) {
/* 180 */           throw new IOException("invalid end of final boundary found!");
/*     */         }
/* 182 */         readStr = new String(buf, "iso-8859-1");
/* 183 */         if (!readStr.equals("\r\n")) {
/* 184 */           throw new IOException("invalid end of final boundary found!");
/*     */         }
/* 186 */         this.finalBoundaryReached = true;
/*     */       }
/* 188 */       else if (readStr.equals("\r\n")) {
/* 189 */         this.finalBoundaryReached = false;
/*     */       } else {
/* 191 */         throw new IOException("invalid end of boundary found!");
/*     */       } 
/*     */       
/* 194 */       return -1;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 203 */     int returnByte = (char)this.readAheadBytes[this.readAheadBufferStartI];
/*     */ 
/*     */     
/* 206 */     this.readAheadBufferStartI++;
/* 207 */     if (this.readAheadBufferStartI == this.readAheadBytes.length) {
/* 208 */       this.readAheadBufferStartI = 0;
/*     */     }
/*     */ 
/*     */     
/* 212 */     int underlyingRead = this.in.read();
/* 213 */     if (underlyingRead == -1) {
/* 214 */       throw new IOException("end of stream before boundary found!");
/*     */     }
/*     */ 
/*     */     
/* 218 */     this.readAheadBufferEndI++;
/* 219 */     if (this.readAheadBufferEndI == this.readAheadBytes.length) {
/* 220 */       this.readAheadBufferEndI = 0;
/*     */     }
/* 222 */     this.readAheadBytes[this.readAheadBufferEndI] = (byte)underlyingRead;
/*     */     
/* 224 */     if (this.readAheadBytes[this.readAheadBufferEndI] == this.boundaryBytes[this.matchedBoundaryBytes]) {
/* 225 */       this.matchedBoundaryBytes++;
/*     */     } else {
/* 227 */       this.matchedBoundaryBytes = 0;
/* 228 */       if (this.readAheadBytes[this.readAheadBufferEndI] == this.boundaryBytes[0]) {
/* 229 */         this.matchedBoundaryBytes = 1;
/*     */       }
/*     */     } 
/* 232 */     return returnByte;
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
/*     */   public boolean encounteredFinalBoundary() throws ServletException {
/* 245 */     if (!this.boundaryReached) {
/* 246 */       throw new ServletException("have not reached boundary yet!");
/*     */     }
/* 248 */     return this.finalBoundaryReached;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/MultipartValueStream.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */