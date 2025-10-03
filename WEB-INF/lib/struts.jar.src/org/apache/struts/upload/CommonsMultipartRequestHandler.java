/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.Hashtable;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.fileupload.DiskFileUpload;
/*     */ import org.apache.commons.fileupload.FileItem;
/*     */ import org.apache.commons.fileupload.FileUploadBase;
/*     */ import org.apache.commons.fileupload.FileUploadException;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.action.ActionServlet;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CommonsMultipartRequestHandler
/*     */   implements MultipartRequestHandler
/*     */ {
/*     */   public static final long DEFAULT_SIZE_MAX = 262144000L;
/*     */   public static final int DEFAULT_SIZE_THRESHOLD = 262144;
/* 122 */   protected static Log log = LogFactory.getLog(CommonsMultipartRequestHandler.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Hashtable elementsAll;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Hashtable elementsFile;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Hashtable elementsText;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ActionMapping mapping;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ActionServlet servlet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionServlet getServlet() {
/* 165 */     return this.servlet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setServlet(ActionServlet servlet) {
/* 175 */     this.servlet = servlet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionMapping getMapping() {
/* 185 */     return this.mapping;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMapping(ActionMapping mapping) {
/* 195 */     this.mapping = mapping;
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
/*     */   public void handleRequest(HttpServletRequest request) throws ServletException {
/* 213 */     ModuleConfig ac = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/*     */ 
/*     */ 
/*     */     
/* 217 */     DiskFileUpload upload = new DiskFileUpload();
/*     */     
/* 219 */     upload.setSizeMax((int)getSizeMax(ac));
/*     */     
/* 221 */     upload.setSizeThreshold((int)getSizeThreshold(ac));
/*     */     
/* 223 */     upload.setRepositoryPath(getRepositoryPath(ac));
/*     */ 
/*     */     
/* 226 */     this.elementsText = new Hashtable();
/* 227 */     this.elementsFile = new Hashtable();
/* 228 */     this.elementsAll = new Hashtable();
/*     */ 
/*     */     
/* 231 */     List items = null;
/*     */     try {
/* 233 */       items = upload.parseRequest(request);
/*     */     } catch (org.apache.commons.fileupload.FileUploadBase.SizeLimitExceededException e) {
/*     */       
/* 236 */       request.setAttribute("org.apache.struts.upload.MaxLengthExceeded", Boolean.TRUE);
/*     */ 
/*     */       
/*     */       return;
/*     */     } catch (FileUploadException e) {
/* 241 */       log.error("Failed to parse multipart request", (Throwable)e);
/* 242 */       throw new ServletException(e);
/*     */     } 
/*     */ 
/*     */     
/* 246 */     Iterator iter = items.iterator();
/* 247 */     while (iter.hasNext()) {
/* 248 */       FileItem item = iter.next();
/*     */       
/* 250 */       if (item.isFormField()) {
/* 251 */         addTextParameter(request, item); continue;
/*     */       } 
/* 253 */       addFileParameter(item);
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
/*     */   public Hashtable getTextElements() {
/* 266 */     return this.elementsText;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Hashtable getFileElements() {
/* 277 */     return this.elementsFile;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Hashtable getAllElements() {
/* 287 */     return this.elementsAll;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollback() {
/* 295 */     Iterator iter = this.elementsFile.values().iterator();
/*     */     
/* 297 */     while (iter.hasNext()) {
/* 298 */       FormFile formFile = iter.next();
/*     */       
/* 300 */       formFile.destroy();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finish() {
/* 309 */     rollback();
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
/*     */   protected long getSizeMax(ModuleConfig mc) {
/* 325 */     return convertSizeToBytes(mc.getControllerConfig().getMaxFileSize(), 262144000L);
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
/*     */   protected long getSizeThreshold(ModuleConfig mc) {
/* 340 */     return convertSizeToBytes(mc.getControllerConfig().getMemFileSize(), 262144L);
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
/*     */   protected long convertSizeToBytes(String sizeString, long defaultSize) {
/* 360 */     int multiplier = 1;
/*     */     
/* 362 */     if (sizeString.endsWith("K")) {
/* 363 */       multiplier = 1024;
/* 364 */     } else if (sizeString.endsWith("M")) {
/* 365 */       multiplier = 1048576;
/* 366 */     } else if (sizeString.endsWith("G")) {
/* 367 */       multiplier = 1073741824;
/*     */     } 
/* 369 */     if (multiplier != 1) {
/* 370 */       sizeString = sizeString.substring(0, sizeString.length() - 1);
/*     */     }
/*     */     
/* 373 */     long size = 0L;
/*     */     try {
/* 375 */       size = Long.parseLong(sizeString);
/*     */     } catch (NumberFormatException nfe) {
/* 377 */       log.warn("Invalid format for file size ('" + sizeString + "'). Using default.");
/*     */       
/* 379 */       size = defaultSize;
/* 380 */       multiplier = 1;
/*     */     } 
/*     */     
/* 383 */     return size * multiplier;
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
/*     */   
/*     */   protected String getRepositoryPath(ModuleConfig mc) {
/* 410 */     String tempDir = mc.getControllerConfig().getTempDir();
/*     */ 
/*     */     
/* 413 */     if (tempDir == null || tempDir.length() == 0) {
/* 414 */       if (this.servlet != null) {
/* 415 */         ServletContext context = this.servlet.getServletContext();
/* 416 */         File tempDirFile = (File)context.getAttribute("javax.servlet.context.tempdir");
/*     */         
/* 418 */         tempDir = tempDirFile.getAbsolutePath();
/*     */       } 
/*     */ 
/*     */       
/* 422 */       if (tempDir == null || tempDir.length() == 0) {
/* 423 */         tempDir = System.getProperty("java.io.tmpdir");
/*     */       }
/*     */     } 
/*     */     
/* 427 */     if (log.isTraceEnabled()) {
/* 428 */       log.trace("File upload temp dir: " + tempDir);
/*     */     }
/*     */     
/* 431 */     return tempDir;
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
/*     */   protected void addTextParameter(HttpServletRequest request, FileItem item) {
/* 445 */     String arrayOfString1[], name = item.getFieldName();
/* 446 */     String value = null;
/*     */     
/*     */     try {
/* 449 */       value = item.getString(request.getCharacterEncoding());
/*     */     } catch (Exception e) {
/* 451 */       value = item.getString();
/*     */     } 
/*     */     
/* 454 */     if (request instanceof MultipartRequestWrapper) {
/* 455 */       MultipartRequestWrapper wrapper = (MultipartRequestWrapper)request;
/* 456 */       wrapper.setParameter(name, value);
/*     */     } 
/*     */     
/* 459 */     String[] oldArray = (String[])this.elementsText.get(name);
/*     */ 
/*     */     
/* 462 */     if (oldArray != null) {
/* 463 */       arrayOfString1 = new String[oldArray.length + 1];
/* 464 */       System.arraycopy(oldArray, 0, arrayOfString1, 0, oldArray.length);
/* 465 */       arrayOfString1[oldArray.length] = value;
/*     */     } else {
/* 467 */       arrayOfString1 = new String[] { value };
/*     */     } 
/*     */     
/* 470 */     this.elementsText.put(name, arrayOfString1);
/* 471 */     this.elementsAll.put(name, arrayOfString1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void addFileParameter(FileItem item) {
/* 482 */     FormFile formFile = new CommonsFormFile(item);
/*     */     
/* 484 */     this.elementsFile.put(item.getFieldName(), formFile);
/* 485 */     this.elementsAll.put(item.getFieldName(), formFile);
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
/*     */   static class CommonsFormFile
/*     */     implements FormFile
/*     */   {
/*     */     FileItem fileItem;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CommonsFormFile(FileItem fileItem) {
/* 513 */       this.fileItem = fileItem;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String getContentType() {
/* 523 */       return this.fileItem.getContentType();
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
/*     */     public void setContentType(String contentType) {
/* 535 */       throw new UnsupportedOperationException("The setContentType() method is not supported.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getFileSize() {
/* 546 */       return (int)this.fileItem.getSize();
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
/*     */     public void setFileSize(int filesize) {
/* 558 */       throw new UnsupportedOperationException("The setFileSize() method is not supported.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String getFileName() {
/* 569 */       return getBaseFileName(this.fileItem.getName());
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
/*     */     public void setFileName(String fileName) {
/* 581 */       throw new UnsupportedOperationException("The setFileName() method is not supported.");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public byte[] getFileData() throws FileNotFoundException, IOException {
/* 600 */       return this.fileItem.get();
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
/*     */     public InputStream getInputStream() throws FileNotFoundException, IOException {
/* 612 */       return this.fileItem.getInputStream();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void destroy() {
/* 622 */       this.fileItem.delete();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected String getBaseFileName(String filePath) {
/* 639 */       String fileName = (new File(filePath)).getName();
/*     */ 
/*     */       
/* 642 */       int colonIndex = fileName.indexOf(":");
/* 643 */       if (colonIndex == -1)
/*     */       {
/* 645 */         colonIndex = fileName.indexOf("\\\\");
/*     */       }
/* 647 */       int backslashIndex = fileName.lastIndexOf("\\");
/*     */       
/* 649 */       if (colonIndex > -1 && backslashIndex > -1)
/*     */       {
/*     */         
/* 652 */         fileName = fileName.substring(backslashIndex + 1);
/*     */       }
/*     */       
/* 655 */       return fileName;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 664 */       return getFileName();
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/CommonsMultipartRequestHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */