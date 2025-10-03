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
/*     */ public class MessageResourcesConfig
/*     */   implements Serializable
/*     */ {
/*     */   protected boolean configured = false;
/*  99 */   protected String factory = "org.apache.struts.util.PropertyMessageResourcesFactory";
/*     */ 
/*     */   
/*     */   public String getFactory() {
/* 103 */     return this.factory;
/*     */   }
/*     */   
/*     */   public void setFactory(String factory) {
/* 107 */     if (this.configured) {
/* 108 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 110 */     this.factory = factory;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 118 */   protected String key = "org.apache.struts.action.MESSAGE";
/*     */   
/*     */   public String getKey() {
/* 121 */     return this.key;
/*     */   }
/*     */   
/*     */   public void setKey(String key) {
/* 125 */     if (this.configured) {
/* 126 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 128 */     this.key = key;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean nullValue = true;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getNull() {
/* 138 */     return this.nullValue;
/*     */   }
/*     */   
/*     */   public void setNull(boolean nullValue) {
/* 142 */     if (this.configured) {
/* 143 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 145 */     this.nullValue = nullValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 153 */   protected String parameter = null;
/*     */   
/*     */   public String getParameter() {
/* 156 */     return this.parameter;
/*     */   }
/*     */   
/*     */   public void setParameter(String parameter) {
/* 160 */     if (this.configured) {
/* 161 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 163 */     this.parameter = parameter;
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
/* 175 */     this.configured = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 185 */     StringBuffer sb = new StringBuffer("MessageResourcesConfig[");
/* 186 */     sb.append("factory=");
/* 187 */     sb.append(this.factory);
/* 188 */     sb.append(",null=");
/* 189 */     sb.append(this.nullValue);
/* 190 */     sb.append(",parameter=");
/* 191 */     sb.append(this.parameter);
/* 192 */     sb.append("]");
/* 193 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/MessageResourcesConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */