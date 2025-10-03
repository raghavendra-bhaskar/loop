/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ControllerConfig
/*     */   implements Serializable
/*     */ {
/*     */   protected boolean configured = false;
/*  97 */   protected int bufferSize = 4096;
/*     */   
/*     */   public int getBufferSize() {
/* 100 */     return this.bufferSize;
/*     */   }
/*     */   
/*     */   public void setBufferSize(int bufferSize) {
/* 104 */     if (this.configured) {
/* 105 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 107 */     this.bufferSize = bufferSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected String contentType = "text/html";
/*     */   
/*     */   public String getContentType() {
/* 117 */     return this.contentType;
/*     */   }
/*     */   
/*     */   public void setContentType(String contentType) {
/* 121 */     if (this.configured) {
/* 122 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 124 */     this.contentType = contentType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 133 */   protected int debug = 0;
/*     */   
/*     */   public int getDebug() {
/* 136 */     return this.debug;
/*     */   }
/*     */   
/*     */   public void setDebug(int debug) {
/* 140 */     if (this.configured) {
/* 141 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 143 */     this.debug = debug;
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
/* 168 */   protected String forwardPattern = null;
/*     */   
/*     */   public String getForwardPattern() {
/* 171 */     return this.forwardPattern;
/*     */   }
/*     */   
/*     */   public void setForwardPattern(String forwardPattern) {
/* 175 */     this.forwardPattern = forwardPattern;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean inputForward = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getInputForward() {
/* 191 */     return this.inputForward;
/*     */   }
/*     */   
/*     */   public void setInputForward(boolean inputForward) {
/* 195 */     this.inputForward = inputForward;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean locale = true;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getLocale() {
/* 205 */     return this.locale;
/*     */   }
/*     */   
/*     */   public void setLocale(boolean locale) {
/* 209 */     if (this.configured) {
/* 210 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 212 */     this.locale = locale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 219 */   protected String maxFileSize = "250M";
/*     */   
/*     */   public String getMaxFileSize() {
/* 222 */     return this.maxFileSize;
/*     */   }
/*     */   
/*     */   public void setMaxFileSize(String maxFileSize) {
/* 226 */     if (this.configured) {
/* 227 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 229 */     this.maxFileSize = maxFileSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 236 */   protected String memFileSize = "256K";
/*     */   
/*     */   public String getMemFileSize() {
/* 239 */     return this.memFileSize;
/*     */   }
/*     */   
/*     */   public void setMemFileSize(String memFileSize) {
/* 243 */     if (this.configured) {
/* 244 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 246 */     this.memFileSize = memFileSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 254 */   protected String multipartClass = "org.apache.struts.upload.CommonsMultipartRequestHandler";
/*     */ 
/*     */   
/*     */   public String getMultipartClass() {
/* 258 */     return this.multipartClass;
/*     */   }
/*     */   
/*     */   public void setMultipartClass(String multipartClass) {
/* 262 */     if (this.configured) {
/* 263 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 265 */     this.multipartClass = multipartClass;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean nocache = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getNocache() {
/* 275 */     return this.nocache;
/*     */   }
/*     */   
/*     */   public void setNocache(boolean nocache) {
/* 279 */     if (this.configured) {
/* 280 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 282 */     this.nocache = nocache;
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
/* 308 */   protected String pagePattern = null;
/*     */   
/*     */   public String getPagePattern() {
/* 311 */     return this.pagePattern;
/*     */   }
/*     */   
/*     */   public void setPagePattern(String pagePattern) {
/* 315 */     this.pagePattern = pagePattern;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 323 */   protected String processorClass = "org.apache.struts.action.RequestProcessor";
/*     */ 
/*     */   
/*     */   public String getProcessorClass() {
/* 327 */     return this.processorClass;
/*     */   }
/*     */   
/*     */   public void setProcessorClass(String processorClass) {
/* 331 */     if (this.configured) {
/* 332 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 334 */     this.processorClass = processorClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 341 */   protected String tempDir = null;
/*     */   
/*     */   public String getTempDir() {
/* 344 */     return this.tempDir;
/*     */   }
/*     */   
/*     */   public void setTempDir(String tempDir) {
/* 348 */     if (this.configured) {
/* 349 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 351 */     this.tempDir = tempDir;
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
/*     */   public void freeze() {
/* 363 */     this.configured = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 373 */     StringBuffer sb = new StringBuffer("ControllerConfig[");
/* 374 */     sb.append("bufferSize=");
/* 375 */     sb.append(this.bufferSize);
/* 376 */     if (this.contentType != null) {
/* 377 */       sb.append(",contentType=");
/* 378 */       sb.append(this.contentType);
/*     */     } 
/* 380 */     if (this.forwardPattern != null) {
/* 381 */       sb.append(",forwardPattern=");
/* 382 */       sb.append(this.forwardPattern);
/*     */     } 
/* 384 */     sb.append(",inputForward=");
/* 385 */     sb.append(this.inputForward);
/* 386 */     sb.append(",locale=");
/* 387 */     sb.append(this.locale);
/* 388 */     if (this.maxFileSize != null) {
/* 389 */       sb.append(",maxFileSize=");
/* 390 */       sb.append(this.maxFileSize);
/*     */     } 
/* 392 */     if (this.memFileSize != null) {
/* 393 */       sb.append(",memFileSize=");
/* 394 */       sb.append(this.memFileSize);
/*     */     } 
/* 396 */     sb.append(",multipartClass=");
/* 397 */     sb.append(this.multipartClass);
/* 398 */     sb.append(",nocache=");
/* 399 */     sb.append(this.nocache);
/* 400 */     if (this.pagePattern != null) {
/* 401 */       sb.append(",pagePattern=");
/* 402 */       sb.append(this.pagePattern);
/*     */     } 
/* 404 */     sb.append(",processorClass=");
/* 405 */     sb.append(this.processorClass);
/* 406 */     if (this.tempDir != null) {
/* 407 */       sb.append(",tempDir=");
/* 408 */       sb.append(this.tempDir);
/*     */     } 
/* 410 */     sb.append("]");
/* 411 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ControllerConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */