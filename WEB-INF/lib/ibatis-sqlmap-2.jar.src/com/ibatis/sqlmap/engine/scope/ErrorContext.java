/*     */ package com.ibatis.sqlmap.engine.scope;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ErrorContext
/*     */ {
/*     */   private String resource;
/*     */   private String activity;
/*     */   private String objectId;
/*     */   private String moreInfo;
/*     */   private Throwable cause;
/*     */   
/*     */   public String getResource() {
/*  17 */     return this.resource;
/*     */   }
/*     */   
/*     */   public void setResource(String resource) {
/*  21 */     this.resource = resource;
/*     */   }
/*     */   
/*     */   public String getActivity() {
/*  25 */     return this.activity;
/*     */   }
/*     */   
/*     */   public void setActivity(String activity) {
/*  29 */     this.activity = activity;
/*     */   }
/*     */   
/*     */   public String getObjectId() {
/*  33 */     return this.objectId;
/*     */   }
/*     */   
/*     */   public void setObjectId(String objectId) {
/*  37 */     this.objectId = objectId;
/*     */   }
/*     */   
/*     */   public String getMoreInfo() {
/*  41 */     return this.moreInfo;
/*     */   }
/*     */   
/*     */   public void setMoreInfo(String moreInfo) {
/*  45 */     this.moreInfo = moreInfo;
/*     */   }
/*     */   
/*     */   public Throwable getCause() {
/*  49 */     return this.cause;
/*     */   }
/*     */   
/*     */   public void setCause(Throwable cause) {
/*  53 */     this.cause = cause;
/*     */   }
/*     */   
/*     */   public String toString() {
/*  57 */     StringBuffer message = new StringBuffer();
/*     */ 
/*     */     
/*  60 */     if (this.resource != null) {
/*  61 */       message.append("  \n--- The error occurred in ");
/*  62 */       message.append(this.resource);
/*  63 */       message.append(".");
/*     */     } 
/*     */ 
/*     */     
/*  67 */     if (this.activity != null) {
/*  68 */       message.append("  \n--- The error occurred while ");
/*  69 */       message.append(this.activity);
/*  70 */       message.append(".");
/*     */     } 
/*     */ 
/*     */     
/*  74 */     if (this.objectId != null) {
/*  75 */       message.append("  \n--- Check the ");
/*  76 */       message.append(this.objectId);
/*  77 */       message.append(".");
/*     */     } 
/*     */ 
/*     */     
/*  81 */     if (this.moreInfo != null) {
/*  82 */       message.append("  \n--- ");
/*  83 */       message.append(this.moreInfo);
/*     */     } 
/*     */ 
/*     */     
/*  87 */     if (this.cause != null) {
/*  88 */       message.append("  \n--- Cause: ");
/*  89 */       message.append(this.cause.toString());
/*     */     } 
/*     */     
/*  92 */     return message.toString();
/*     */   }
/*     */   
/*     */   public void reset() {
/*  96 */     this.resource = null;
/*  97 */     this.activity = null;
/*  98 */     this.objectId = null;
/*  99 */     this.moreInfo = null;
/* 100 */     this.cause = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/scope/ErrorContext.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */