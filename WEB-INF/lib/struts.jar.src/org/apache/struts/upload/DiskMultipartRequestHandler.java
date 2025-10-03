/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.util.Enumeration;
/*     */ import java.util.Hashtable;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.http.HttpServletRequest;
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
/*     */ public class DiskMultipartRequestHandler
/*     */   implements MultipartRequestHandler
/*     */ {
/*  90 */   protected static Log log = LogFactory.getLog(DiskMultipartRequestHandler.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionServlet servlet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionMapping mapping;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Hashtable fileElements;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Hashtable textElements;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Hashtable allElements;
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
/*     */   public void handleRequest(HttpServletRequest request) throws ServletException {
/* 130 */     ModuleConfig moduleConfig = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/* 131 */     retrieveTempDir(moduleConfig);
/*     */     try {
/* 133 */       MultipartIterator iterator = new MultipartIterator(request, moduleConfig.getControllerConfig().getBufferSize(), getMaxSize(moduleConfig.getControllerConfig().getMaxFileSize()), this.tempDir);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 138 */       this.textElements = new Hashtable();
/* 139 */       this.fileElements = new Hashtable();
/* 140 */       this.allElements = new Hashtable();
/*     */       MultipartElement element;
/* 142 */       while ((element = iterator.getNextElement()) != null) {
/* 143 */         if (!element.isFile()) {
/* 144 */           createTextElement(request, element); continue;
/*     */         } 
/* 146 */         createDiskFile(element);
/*     */       } 
/*     */ 
/*     */       
/* 150 */       if (iterator.isMaxLengthExceeded()) {
/* 151 */         request.setAttribute("org.apache.struts.upload.MaxLengthExceeded", Boolean.TRUE);
/*     */       }
/*     */     } catch (IOException ioe) {
/* 154 */       throw new ServletException(ioe);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void createTextElement(HttpServletRequest request, MultipartElement element) {
/* 159 */     if (request instanceof MultipartRequestWrapper) {
/* 160 */       ((MultipartRequestWrapper)request).setParameter(element.getName(), element.getValue());
/*     */     }
/* 162 */     String[] textValues = (String[])this.textElements.get(element.getName());
/*     */     
/* 164 */     if (textValues != null) {
/* 165 */       String[] textValues2 = new String[textValues.length + 1];
/* 166 */       System.arraycopy(textValues, 0, textValues2, 0, textValues.length);
/* 167 */       textValues2[textValues.length] = element.getValue();
/* 168 */       textValues = textValues2;
/*     */     } else {
/* 170 */       textValues = new String[1];
/* 171 */       textValues[0] = element.getValue();
/*     */     } 
/* 173 */     this.textElements.put(element.getName(), textValues);
/* 174 */     this.allElements.put(element.getName(), textValues);
/*     */   }
/*     */   
/*     */   protected void createDiskFile(MultipartElement element) {
/* 178 */     File tempFile = element.getFile();
/* 179 */     if (tempFile.exists()) {
/* 180 */       DiskFile theFile = new DiskFile(tempFile.getAbsolutePath());
/* 181 */       theFile.setContentType(element.getContentType());
/* 182 */       theFile.setFileName(element.getFileName());
/* 183 */       theFile.setFileSize((int)tempFile.length());
/* 184 */       this.fileElements.put(element.getName(), theFile);
/* 185 */       this.allElements.put(element.getName(), theFile);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Hashtable getAllElements() {
/* 190 */     return this.allElements;
/*     */   }
/*     */   
/*     */   public Hashtable getTextElements() {
/* 194 */     return this.textElements;
/*     */   }
/*     */   
/*     */   public Hashtable getFileElements() {
/* 198 */     return this.fileElements;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollback() {
/* 205 */     Enumeration names = this.fileElements.keys();
/*     */     
/* 207 */     while (names.hasMoreElements()) {
/* 208 */       String name = names.nextElement();
/* 209 */       DiskFile theFile = (DiskFile)this.fileElements.get(name);
/* 210 */       theFile.destroy();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finish() {
/* 219 */     rollback();
/*     */   }
/*     */   
/*     */   public void setServlet(ActionServlet servlet) {
/* 223 */     this.servlet = servlet;
/*     */   }
/*     */   
/*     */   public void setMapping(ActionMapping mapping) {
/* 227 */     this.mapping = mapping;
/*     */   }
/*     */   
/*     */   public ActionServlet getServlet() {
/* 231 */     return this.servlet;
/*     */   }
/*     */   
/*     */   public ActionMapping getMapping() {
/* 235 */     return this.mapping;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected long getMaxSize(String stringSize) throws ServletException {
/* 243 */     long size = -1L;
/* 244 */     int multiplier = 1;
/*     */     
/* 246 */     if (stringSize.endsWith("K")) {
/* 247 */       multiplier = 1024;
/* 248 */       stringSize = stringSize.substring(0, stringSize.length() - 1);
/*     */     } 
/* 250 */     if (stringSize.endsWith("M")) {
/* 251 */       multiplier = 1048576;
/* 252 */       stringSize = stringSize.substring(0, stringSize.length() - 1);
/* 253 */     } else if (stringSize.endsWith("G")) {
/* 254 */       multiplier = 1073741824;
/* 255 */       stringSize = stringSize.substring(0, stringSize.length() - 1);
/*     */     } 
/*     */     
/*     */     try {
/* 259 */       size = Long.parseLong(stringSize);
/*     */     } catch (NumberFormatException nfe) {
/* 261 */       throw new ServletException("Invalid format for maximum file size");
/*     */     } 
/*     */     
/* 264 */     return size * multiplier;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void retrieveTempDir(ModuleConfig moduleConfig) {
/* 274 */     ActionServlet servlet = getServlet();
/* 275 */     if (servlet != null) {
/*     */       
/* 277 */       ServletContext context = servlet.getServletContext();
/*     */       
/*     */       try {
/* 280 */         this.tempDir = (String)context.getAttribute("javax.servlet.context.tempdir");
/*     */       } catch (ClassCastException cce) {
/*     */         
/* 283 */         this.tempDir = ((File)context.getAttribute("javax.servlet.context.tempdir")).getAbsolutePath();
/*     */       } 
/*     */     } 
/*     */     
/* 287 */     if (this.tempDir == null) {
/*     */       
/* 289 */       this.tempDir = moduleConfig.getControllerConfig().getTempDir();
/*     */       
/* 291 */       if (this.tempDir == null) {
/*     */         
/* 293 */         this.tempDir = System.getProperty("java.io.tmpdir");
/*     */         
/* 295 */         if (getServlet().getDebug() > 1)
/* 296 */           log.debug("DiskMultipartRequestHandler.handleRequest(): defaulting to java.io.tmpdir directory \"" + this.tempDir); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/DiskMultipartRequestHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */