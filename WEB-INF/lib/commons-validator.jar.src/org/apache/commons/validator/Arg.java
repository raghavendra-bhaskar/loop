/*     */ package org.apache.commons.validator;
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
/*     */ public class Arg
/*     */   implements Cloneable, Serializable
/*     */ {
/*  88 */   protected String name = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  93 */   protected String key = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean resource = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 106 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 113 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getKey() {
/* 120 */     return this.key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setKey(String key) {
/* 127 */     this.key = key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getResource() {
/* 134 */     return this.resource;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setResource(boolean resource) {
/* 141 */     this.resource = resource;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/* 149 */       Arg arg = (Arg)super.clone();
/*     */       
/* 151 */       if (this.name != null) {
/* 152 */         arg.setName(new String(this.name));
/*     */       }
/*     */       
/* 155 */       if (this.key != null) {
/* 156 */         arg.setKey(new String(this.key));
/*     */       }
/*     */       
/* 159 */       arg.setResource(this.resource);
/*     */       
/* 161 */       return arg;
/*     */     } catch (CloneNotSupportedException e) {
/* 163 */       throw new InternalError(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 171 */     StringBuffer results = new StringBuffer();
/*     */     
/* 173 */     results.append("Arg: name=");
/* 174 */     results.append(this.name);
/* 175 */     results.append("  key=");
/* 176 */     results.append(this.key);
/* 177 */     results.append("  resource=");
/* 178 */     results.append(this.resource);
/* 179 */     results.append("\n");
/*     */     
/* 181 */     return results.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/Arg.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */