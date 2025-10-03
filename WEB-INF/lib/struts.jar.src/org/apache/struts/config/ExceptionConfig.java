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
/*     */ 
/*     */ 
/*     */ public class ExceptionConfig
/*     */   implements Serializable
/*     */ {
/*     */   protected boolean configured = false;
/*  99 */   protected String bundle = null;
/*     */   
/*     */   public String getBundle() {
/* 102 */     return this.bundle;
/*     */   }
/*     */   
/*     */   public void setBundle(String bundle) {
/* 106 */     if (this.configured) {
/* 107 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 109 */     this.bundle = bundle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 117 */   protected String handler = "org.apache.struts.action.ExceptionHandler";
/*     */   
/*     */   public String getHandler() {
/* 120 */     return this.handler;
/*     */   }
/*     */   
/*     */   public void setHandler(String handler) {
/* 124 */     if (this.configured) {
/* 125 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 127 */     this.handler = handler;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 135 */   protected String key = null;
/*     */   
/*     */   public String getKey() {
/* 138 */     return this.key;
/*     */   }
/*     */   
/*     */   public void setKey(String key) {
/* 142 */     if (this.configured) {
/* 143 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 145 */     this.key = key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 153 */   protected String path = null;
/*     */   
/*     */   public String getPath() {
/* 156 */     return this.path;
/*     */   }
/*     */   
/*     */   public void setPath(String path) {
/* 160 */     if (this.configured) {
/* 161 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 163 */     this.path = path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 171 */   protected String scope = "request";
/*     */   
/*     */   public String getScope() {
/* 174 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 178 */     if (this.configured) {
/* 179 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 181 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 189 */   protected String type = null;
/*     */   
/*     */   public String getType() {
/* 192 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 196 */     if (this.configured) {
/* 197 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 199 */     this.type = type;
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
/* 211 */     this.configured = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 221 */     StringBuffer sb = new StringBuffer("ExceptionConfig[");
/* 222 */     sb.append("type=");
/* 223 */     sb.append(this.type);
/* 224 */     if (this.bundle != null) {
/* 225 */       sb.append(",bundle=");
/* 226 */       sb.append(this.bundle);
/*     */     } 
/* 228 */     sb.append(",key=");
/* 229 */     sb.append(this.key);
/* 230 */     sb.append(",path=");
/* 231 */     sb.append(this.path);
/* 232 */     sb.append(",scope=");
/* 233 */     sb.append(this.scope);
/* 234 */     sb.append("]");
/* 235 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ExceptionConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */