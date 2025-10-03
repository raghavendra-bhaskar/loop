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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ForwardConfig
/*     */   implements Serializable
/*     */ {
/*     */   public ForwardConfig() {}
/*     */   
/*     */   public ForwardConfig(String name, String path, boolean redirect) {
/* 105 */     setName(name);
/* 106 */     setPath(path);
/* 107 */     setRedirect(redirect);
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
/*     */   public ForwardConfig(String name, String path, boolean redirect, boolean contextRelative) {
/* 124 */     setName(name);
/* 125 */     setPath(path);
/* 126 */     setRedirect(redirect);
/* 127 */     setContextRelative(contextRelative);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean configured = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean contextRelative = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getContextRelative() {
/* 152 */     return this.contextRelative;
/*     */   }
/*     */   
/*     */   public void setContextRelative(boolean contextRelative) {
/* 156 */     if (this.configured) {
/* 157 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 159 */     this.contextRelative = contextRelative;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 167 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 170 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 174 */     if (this.configured) {
/* 175 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 177 */     this.name = name;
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
/* 200 */   protected String path = null;
/*     */   
/*     */   public String getPath() {
/* 203 */     return this.path;
/*     */   }
/*     */   
/*     */   public void setPath(String path) {
/* 207 */     if (this.configured) {
/* 208 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 210 */     this.path = path;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean redirect = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getRedirect() {
/* 220 */     return this.redirect;
/*     */   }
/*     */   
/*     */   public void setRedirect(boolean redirect) {
/* 224 */     if (this.configured) {
/* 225 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 227 */     this.redirect = redirect;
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
/* 239 */     this.configured = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 249 */     StringBuffer sb = new StringBuffer("ForwardConfig[");
/* 250 */     sb.append("name=");
/* 251 */     sb.append(this.name);
/* 252 */     sb.append(",path=");
/* 253 */     sb.append(this.path);
/* 254 */     sb.append(",redirect=");
/* 255 */     sb.append(this.redirect);
/* 256 */     sb.append(",contextRelative=");
/* 257 */     sb.append(this.contextRelative);
/* 258 */     sb.append("]");
/* 259 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ForwardConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */