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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Var
/*     */   implements Cloneable, Serializable
/*     */ {
/*     */   public static final String JSTYPE_INT = "int";
/*     */   public static final String JSTYPE_STRING = "string";
/*     */   public static final String JSTYPE_REGEXP = "regexp";
/*  98 */   private String name = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 103 */   private String value = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 108 */   private String jsType = null;
/*     */   
/*     */   public Var() {}
/*     */   
/*     */   public Var(String name, String value, String jsType) {
/* 113 */     this.name = name;
/* 114 */     this.value = value;
/* 115 */     this.jsType = jsType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 122 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 129 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 136 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(String value) {
/* 143 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getJsType() {
/* 150 */     return this.jsType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setJsType(String jsType) {
/* 157 */     this.jsType = jsType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/* 165 */       Var var = (Var)super.clone();
/*     */       
/* 167 */       if (this.name != null) {
/* 168 */         var.setName(new String(this.name));
/*     */       }
/*     */       
/* 171 */       if (this.value != null) {
/* 172 */         var.setValue(new String(this.value));
/*     */       }
/*     */       
/* 175 */       if (this.jsType != null) {
/* 176 */         var.setJsType(new String(this.jsType));
/*     */       }
/*     */       
/* 179 */       return var;
/*     */     } catch (CloneNotSupportedException e) {
/* 181 */       throw new InternalError(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 189 */     StringBuffer results = new StringBuffer();
/*     */     
/* 191 */     results.append("Var: name=");
/* 192 */     results.append(this.name);
/* 193 */     results.append("  value=");
/* 194 */     results.append(this.value);
/* 195 */     results.append("  jsType=");
/* 196 */     results.append(this.jsType);
/* 197 */     results.append("\n");
/*     */     
/* 199 */     return results.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/Var.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */