/*     */ package org.apache.commons.fileupload;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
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
/*     */ public class DefaultFileItem
/*     */   implements FileItem
/*     */ {
/* 110 */   private static int counter = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String fieldName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String contentType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isFormField;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String fileName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int sizeThreshold;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private File repository;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private byte[] cachedContent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private DeferredFileOutputStream dfos;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   DefaultFileItem(String fieldName, String contentType, boolean isFormField, String fileName, int sizeThreshold, File repository) {
/* 185 */     this.fieldName = fieldName;
/* 186 */     this.contentType = contentType;
/* 187 */     this.isFormField = isFormField;
/* 188 */     this.fileName = fileName;
/* 189 */     this.sizeThreshold = sizeThreshold;
/* 190 */     this.repository = repository;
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
/*     */   public InputStream getInputStream() throws IOException {
/* 209 */     if (!this.dfos.isInMemory())
/*     */     {
/* 211 */       return new FileInputStream(this.dfos.getFile());
/*     */     }
/*     */     
/* 214 */     if (this.cachedContent == null)
/*     */     {
/* 216 */       this.cachedContent = this.dfos.getData();
/*     */     }
/* 218 */     return new ByteArrayInputStream(this.cachedContent);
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
/*     */   public String getContentType() {
/* 231 */     return this.contentType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 242 */     return this.fileName;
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
/*     */   public boolean isInMemory() {
/* 258 */     return this.dfos.isInMemory();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getSize() {
/* 269 */     if (this.cachedContent != null)
/*     */     {
/* 271 */       return this.cachedContent.length;
/*     */     }
/* 273 */     if (this.dfos.isInMemory())
/*     */     {
/* 275 */       return (this.dfos.getData()).length;
/*     */     }
/*     */ 
/*     */     
/* 279 */     return this.dfos.getFile().length();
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
/*     */   public byte[] get() {
/* 293 */     if (this.dfos.isInMemory()) {
/*     */       
/* 295 */       if (this.cachedContent == null)
/*     */       {
/* 297 */         this.cachedContent = this.dfos.getData();
/*     */       }
/* 299 */       return this.cachedContent;
/*     */     } 
/*     */     
/* 302 */     byte[] fileData = new byte[(int)getSize()];
/* 303 */     FileInputStream fis = null;
/*     */ 
/*     */     
/*     */     try {
/* 307 */       fis = new FileInputStream(this.dfos.getFile());
/* 308 */       fis.read(fileData);
/*     */     }
/*     */     catch (IOException e) {
/*     */       
/* 312 */       fileData = null;
/*     */     }
/*     */     finally {
/*     */       
/* 316 */       if (fis != null) {
/*     */         
/*     */         try {
/*     */           
/* 320 */           fis.close();
/*     */         
/*     */         }
/* 323 */         catch (IOException e) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 329 */     return fileData;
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
/*     */   public String getString(String encoding) throws UnsupportedEncodingException {
/* 348 */     return new String(get(), encoding);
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
/*     */   public String getString() {
/* 361 */     return new String(get());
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
/*     */   public void write(File file) throws Exception {
/* 387 */     if (isInMemory()) {
/*     */       
/* 389 */       FileOutputStream fout = null;
/*     */       
/*     */       try {
/* 392 */         fout = new FileOutputStream(file);
/* 393 */         fout.write(get());
/*     */       }
/*     */       finally {
/*     */         
/* 397 */         if (fout != null)
/*     */         {
/* 399 */           fout.close();
/*     */         }
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 405 */       File outputFile = getStoreLocation();
/* 406 */       if (outputFile != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 413 */         if (!outputFile.renameTo(file))
/*     */         {
/* 415 */           BufferedInputStream in = null;
/* 416 */           BufferedOutputStream out = null;
/*     */           
/*     */           try {
/* 419 */             in = new BufferedInputStream(new FileInputStream(outputFile));
/*     */             
/* 421 */             out = new BufferedOutputStream(new FileOutputStream(file));
/*     */             
/* 423 */             byte[] bytes = new byte[2048];
/* 424 */             int s = 0;
/* 425 */             while ((s = in.read(bytes)) != -1)
/*     */             {
/* 427 */               out.write(bytes, 0, s);
/*     */             }
/*     */           } finally {
/*     */ 
/*     */             
/*     */             try {
/*     */               
/* 434 */               in.close();
/*     */             
/*     */             }
/* 437 */             catch (IOException e) {}
/*     */ 
/*     */ 
/*     */             
/*     */             try {
/* 442 */               out.close();
/*     */             
/*     */             }
/* 445 */             catch (IOException e) {}
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/* 457 */         throw new FileUploadException("Cannot write uploaded file to disk!");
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
/*     */   public void delete() {
/* 473 */     this.cachedContent = null;
/* 474 */     File outputFile = getStoreLocation();
/* 475 */     if (outputFile != null && outputFile.exists())
/*     */     {
/* 477 */       outputFile.delete();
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
/*     */   public String getFieldName() {
/* 493 */     return this.fieldName;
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
/*     */   public void setFieldName(String fieldName) {
/* 507 */     this.fieldName = fieldName;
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
/*     */   public boolean isFormField() {
/* 523 */     return this.isFormField;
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
/*     */   public void setFormField(boolean state) {
/* 539 */     this.isFormField = state;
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
/*     */   public OutputStream getOutputStream() throws IOException {
/* 555 */     if (this.dfos == null) {
/*     */       
/* 557 */       File outputFile = getTempFile();
/* 558 */       this.dfos = new DeferredFileOutputStream(this.sizeThreshold, outputFile);
/*     */     } 
/* 560 */     return this.dfos;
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
/*     */   public File getStoreLocation() {
/* 582 */     return this.dfos.getFile();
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
/*     */   protected void finalize() {
/* 594 */     File outputFile = this.dfos.getFile();
/*     */     
/* 596 */     if (outputFile != null && outputFile.exists())
/*     */     {
/* 598 */       outputFile.delete();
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
/*     */   protected File getTempFile() {
/* 611 */     File tempDir = this.repository;
/* 612 */     if (tempDir == null)
/*     */     {
/* 614 */       tempDir = new File(System.getProperty("java.io.tmpdir"));
/*     */     }
/*     */     
/* 617 */     String fileName = "upload_" + getUniqueId() + ".tmp";
/*     */     
/* 619 */     File f = new File(tempDir, fileName);
/* 620 */     f.deleteOnExit();
/* 621 */     return f;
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
/*     */   private static String getUniqueId() {
/*     */     int current;
/* 637 */     synchronized (DefaultFileItem.class) {
/*     */       
/* 639 */       current = counter++;
/*     */     } 
/* 641 */     String id = Integer.toString(current);
/*     */ 
/*     */ 
/*     */     
/* 645 */     if (current < 100000000)
/*     */     {
/* 647 */       id = ("00000000" + id).substring(id.length());
/*     */     }
/* 649 */     return id;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-fileupload.jar!/org/apache/commons/fileupload/DefaultFileItem.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */