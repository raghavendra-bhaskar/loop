/*     */ package org.apache.commons.fileupload;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public abstract class FileUploadBase
/*     */ {
/*     */   public static final String CONTENT_TYPE = "Content-type";
/*     */   public static final String CONTENT_DISPOSITION = "Content-disposition";
/*     */   public static final String FORM_DATA = "form-data";
/*     */   public static final String ATTACHMENT = "attachment";
/*     */   public static final String MULTIPART = "multipart/";
/*     */   public static final String MULTIPART_FORM_DATA = "multipart/form-data";
/*     */   public static final String MULTIPART_MIXED = "multipart/mixed";
/*     */   public static final int MAX_HEADER_SIZE = 1024;
/*     */   
/*     */   public static final boolean isMultipartContent(HttpServletRequest req) {
/* 116 */     String contentType = req.getHeader("Content-type");
/* 117 */     if (contentType == null)
/*     */     {
/* 119 */       return false;
/*     */     }
/* 121 */     if (contentType.startsWith("multipart/"))
/*     */     {
/* 123 */       return true;
/*     */     }
/* 125 */     return false;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 188 */   private long sizeMax = -1L;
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
/*     */   public abstract FileItemFactory getFileItemFactory();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void setFileItemFactory(FileItemFactory paramFileItemFactory);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getSizeMax() {
/* 226 */     return this.sizeMax;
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
/*     */   public void setSizeMax(long sizeMax) {
/* 240 */     this.sizeMax = sizeMax;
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
/*     */   public String getHeaderEncoding() {
/* 253 */     return this.headerEncoding;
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
/* 266 */     this.headerEncoding = encoding;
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
/*     */   public List parseRequest(HttpServletRequest req) throws FileUploadException {
/* 289 */     if (null == req)
/*     */     {
/* 291 */       throw new NullPointerException("req parameter");
/*     */     }
/*     */     
/* 294 */     ArrayList items = new ArrayList();
/* 295 */     String contentType = req.getHeader("Content-type");
/*     */     
/* 297 */     if (null == contentType || !contentType.startsWith("multipart/"))
/*     */     {
/* 299 */       throw new InvalidContentTypeException("the request doesn't contain a multipart/form-data or multipart/mixed stream, content type header is " + contentType);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 307 */     int requestSize = req.getContentLength();
/*     */     
/* 309 */     if (requestSize == -1)
/*     */     {
/* 311 */       throw new UnknownSizeException("the request was rejected because it's size is unknown");
/*     */     }
/*     */ 
/*     */     
/* 315 */     if (this.sizeMax >= 0L && requestSize > this.sizeMax)
/*     */     {
/* 317 */       throw new SizeLimitExceededException("the request was rejected because it's size exceeds allowed range");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 324 */       int boundaryIndex = contentType.indexOf("boundary=");
/* 325 */       if (boundaryIndex < 0)
/*     */       {
/* 327 */         throw new FileUploadException("the request was rejected because no multipart boundary was found");
/*     */       }
/*     */ 
/*     */       
/* 331 */       byte[] boundary = contentType.substring(boundaryIndex + 9).getBytes();
/*     */ 
/*     */       
/* 334 */       ServletInputStream servletInputStream = req.getInputStream();
/*     */       
/* 336 */       MultipartStream multi = new MultipartStream((InputStream)servletInputStream, boundary);
/* 337 */       multi.setHeaderEncoding(this.headerEncoding);
/*     */       
/* 339 */       boolean nextPart = multi.skipPreamble();
/* 340 */       while (nextPart)
/*     */       {
/* 342 */         Map headers = parseHeaders(multi.readHeaders());
/* 343 */         String fieldName = getFieldName(headers);
/* 344 */         if (fieldName != null) {
/*     */           
/* 346 */           String subContentType = getHeader(headers, "Content-type");
/* 347 */           if (subContentType != null && subContentType.startsWith("multipart/mixed"))
/*     */           {
/*     */ 
/*     */             
/* 351 */             byte[] subBoundary = subContentType.substring(subContentType.indexOf("boundary=") + 9).getBytes();
/*     */ 
/*     */ 
/*     */             
/* 355 */             multi.setBoundary(subBoundary);
/* 356 */             boolean nextSubPart = multi.skipPreamble();
/* 357 */             while (nextSubPart) {
/*     */               
/* 359 */               headers = parseHeaders(multi.readHeaders());
/* 360 */               if (getFileName(headers) != null) {
/*     */                 
/* 362 */                 FileItem item = createItem(headers, false);
/*     */                 
/* 364 */                 OutputStream os = item.getOutputStream();
/*     */                 
/*     */                 try {
/* 367 */                   multi.readBodyData(os);
/*     */                 }
/*     */                 finally {
/*     */                   
/* 371 */                   os.close();
/*     */                 } 
/* 373 */                 items.add(item);
/*     */               
/*     */               }
/*     */               else {
/*     */ 
/*     */                 
/* 379 */                 multi.discardBodyData();
/*     */               } 
/* 381 */               nextSubPart = multi.readBoundary();
/*     */             } 
/* 383 */             multi.setBoundary(boundary);
/*     */ 
/*     */           
/*     */           }
/* 387 */           else if (getFileName(headers) != null)
/*     */           {
/*     */             
/* 390 */             FileItem item = createItem(headers, false);
/* 391 */             OutputStream os = item.getOutputStream();
/*     */             
/*     */             try {
/* 394 */               multi.readBodyData(os);
/*     */             }
/*     */             finally {
/*     */               
/* 398 */               os.close();
/*     */             } 
/* 400 */             items.add(item);
/*     */           
/*     */           }
/*     */           else
/*     */           {
/* 405 */             FileItem item = createItem(headers, true);
/* 406 */             OutputStream os = item.getOutputStream();
/*     */             
/*     */             try {
/* 409 */               multi.readBodyData(os);
/*     */             }
/*     */             finally {
/*     */               
/* 413 */               os.close();
/*     */             } 
/* 415 */             items.add(item);
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 422 */           multi.discardBodyData();
/*     */         } 
/* 424 */         nextPart = multi.readBoundary();
/*     */       }
/*     */     
/*     */     } catch (IOException e) {
/*     */       
/* 429 */       throw new FileUploadException("Processing of multipart/form-data request failed. " + e.getMessage());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 434 */     return items;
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
/*     */   protected String getFileName(Map headers) {
/* 451 */     String fileName = null;
/* 452 */     String cd = getHeader(headers, "Content-disposition");
/* 453 */     if (cd.startsWith("form-data") || cd.startsWith("attachment")) {
/*     */       
/* 455 */       int start = cd.indexOf("filename=\"");
/* 456 */       int end = cd.indexOf('"', start + 10);
/* 457 */       if (start != -1 && end != -1)
/*     */       {
/* 459 */         fileName = cd.substring(start + 10, end).trim();
/*     */       }
/*     */     } 
/* 462 */     return fileName;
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
/*     */   protected String getFieldName(Map headers) {
/* 476 */     String fieldName = null;
/* 477 */     String cd = getHeader(headers, "Content-disposition");
/* 478 */     if (cd != null && cd.startsWith("form-data")) {
/*     */       
/* 480 */       int start = cd.indexOf("name=\"");
/* 481 */       int end = cd.indexOf('"', start + 6);
/* 482 */       if (start != -1 && end != -1)
/*     */       {
/* 484 */         fieldName = cd.substring(start + 6, end);
/*     */       }
/*     */     } 
/* 487 */     return fieldName;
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
/*     */   protected FileItem createItem(Map headers, boolean isFormField) throws FileUploadException {
/* 507 */     return getFileItemFactory().createItem(getFieldName(headers), getHeader(headers, "Content-type"), isFormField, getFileName(headers));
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
/*     */   protected Map parseHeaders(String headerPart) {
/* 528 */     Map headers = new HashMap();
/* 529 */     char[] buffer = new char[1024];
/* 530 */     boolean done = false;
/* 531 */     int j = 0;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 536 */       while (!done)
/*     */       {
/* 538 */         int i = 0;
/*     */ 
/*     */         
/* 541 */         while (i < 2 || buffer[i - 2] != '\r' || buffer[i - 1] != '\n')
/*     */         {
/* 543 */           buffer[i++] = headerPart.charAt(j++);
/*     */         }
/* 545 */         String header = new String(buffer, 0, i - 2);
/* 546 */         if (header.equals("")) {
/*     */           
/* 548 */           done = true;
/*     */           
/*     */           continue;
/*     */         } 
/* 552 */         if (header.indexOf(':') == -1) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */         
/* 557 */         String headerName = header.substring(0, header.indexOf(':')).trim().toLowerCase();
/*     */         
/* 559 */         String headerValue = header.substring(header.indexOf(':') + 1).trim();
/*     */         
/* 561 */         if (getHeader(headers, headerName) != null) {
/*     */ 
/*     */ 
/*     */           
/* 565 */           headers.put(headerName, getHeader(headers, headerName) + ',' + headerValue);
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 571 */         headers.put(headerName, headerValue);
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 577 */     catch (IndexOutOfBoundsException e) {}
/*     */ 
/*     */ 
/*     */     
/* 581 */     return headers;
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
/*     */   protected final String getHeader(Map headers, String name) {
/* 598 */     return (String)headers.get(name.toLowerCase());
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
/*     */   public static class InvalidContentTypeException
/*     */     extends FileUploadException
/*     */   {
/*     */     public InvalidContentTypeException() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InvalidContentTypeException(String message) {
/* 625 */       super(message);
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
/*     */   public static class UnknownSizeException
/*     */     extends FileUploadException
/*     */   {
/*     */     public UnknownSizeException() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public UnknownSizeException(String message) {
/* 653 */       super(message);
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
/*     */   public static class SizeLimitExceededException
/*     */     extends FileUploadException
/*     */   {
/*     */     public SizeLimitExceededException() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public SizeLimitExceededException(String message) {
/* 681 */       super(message);
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-fileupload.jar!/org/apache/commons/fileupload/FileUploadBase.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */