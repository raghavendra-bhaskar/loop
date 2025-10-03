/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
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
/*     */ public class DiskFile
/*     */   implements FormFile
/*     */ {
/*     */   protected String filePath;
/*     */   protected String contentType;
/*     */   protected int fileSize;
/*     */   protected String fileName;
/*     */   
/*     */   public DiskFile(String filePath) {
/*  94 */     this.filePath = filePath;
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
/*     */   public byte[] getFileData() throws FileNotFoundException, IOException {
/* 112 */     byte[] bytes = new byte[getFileSize()];
/*     */     
/* 114 */     FileInputStream fis = new FileInputStream(this.filePath);
/* 115 */     fis.read(bytes);
/* 116 */     fis.close();
/* 117 */     return bytes;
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
/*     */   public byte[] getFileData(int bufferSize) throws FileNotFoundException, IOException {
/* 131 */     ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
/* 132 */     FileInputStream fis = new FileInputStream(this.filePath);
/*     */     
/* 134 */     int readLength = 0;
/* 135 */     int totalLength = 0;
/* 136 */     int offset = 0;
/*     */     
/* 138 */     byte[] bytes = new byte[bufferSize];
/*     */     
/* 140 */     while ((readLength = fis.read(bytes, offset, bufferSize)) != -1) {
/*     */       
/* 142 */       byteStream.write(bytes, offset, bufferSize);
/* 143 */       totalLength += readLength;
/* 144 */       offset += readLength;
/*     */     } 
/*     */     
/* 147 */     bytes = byteStream.toByteArray();
/*     */     
/* 149 */     fis.close();
/* 150 */     byteStream.close();
/*     */     
/* 152 */     return bytes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void destroy() {
/* 161 */     File tempFile = new File(this.filePath);
/*     */     
/* 163 */     if (tempFile.exists()) {
/* 164 */       tempFile.delete();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFilePath() {
/* 173 */     return this.filePath;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFileName(String filename) {
/* 180 */     this.fileName = filename;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setContentType(String contentType) {
/* 187 */     this.contentType = contentType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFileSize(int fileSize) {
/* 195 */     this.fileSize = fileSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFileName() {
/* 202 */     return this.fileName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getContentType() {
/* 209 */     return this.contentType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFileSize() {
/* 217 */     return this.fileSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream getInputStream() throws FileNotFoundException, IOException {
/* 224 */     return new FileInputStream(this.filePath);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/DiskFile.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */