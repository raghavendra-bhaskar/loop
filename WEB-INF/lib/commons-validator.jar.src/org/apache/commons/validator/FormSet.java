/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import org.apache.commons.collections.FastHashMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FormSet
/*     */   implements Serializable
/*     */ {
/*     */   private boolean bProcessed = false;
/*  91 */   private String language = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  96 */   private String country = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 101 */   private String variant = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 107 */   private FastHashMap hForms = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 113 */   private FastHashMap hConstants = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isProcessed() {
/* 120 */     return this.bProcessed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLanguage() {
/* 127 */     return this.language;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLanguage(String language) {
/* 134 */     this.language = language;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCountry() {
/* 141 */     return this.country;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCountry(String country) {
/* 148 */     this.country = country;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVariant() {
/* 155 */     return this.variant;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVariant(String variant) {
/* 162 */     this.variant = variant;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addConstant(Constant c) {
/* 169 */     if (c.getName() != null && c.getName().length() > 0 && c.getValue() != null && c.getValue().length() > 0)
/*     */     {
/* 171 */       this.hConstants.put(c.getName(), c.getValue());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addConstantParam(String name, String value) {
/* 179 */     if (name != null && name.length() > 0 && value != null && value.length() > 0)
/*     */     {
/* 181 */       this.hConstants.put(name, value);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addForm(Form f) {
/* 189 */     this.hForms.put(f.getName(), f);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Form getForm(Object key) {
/* 196 */     Form f = null;
/* 197 */     Object o = this.hForms.get(key);
/*     */     
/* 199 */     if (o != null) {
/* 200 */       f = (Form)o;
/*     */     }
/*     */     
/* 203 */     return f;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getForms() {
/* 211 */     return Collections.unmodifiableMap((Map)this.hForms);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void process(Map globalConstants) {
/* 219 */     for (Iterator i = this.hForms.values().iterator(); i.hasNext(); ) {
/* 220 */       Form f = i.next();
/* 221 */       f.process(globalConstants, (Map)this.hConstants);
/*     */     } 
/*     */     
/* 224 */     this.hForms.setFast(true);
/* 225 */     this.hConstants.setFast(true);
/*     */     
/* 227 */     this.bProcessed = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 234 */     StringBuffer results = new StringBuffer();
/*     */     
/* 236 */     results.append("FormSet: language=");
/* 237 */     results.append(this.language);
/* 238 */     results.append("  country=");
/* 239 */     results.append(this.country);
/* 240 */     results.append("  variant=");
/* 241 */     results.append(this.variant);
/* 242 */     results.append("\n");
/*     */     
/* 244 */     for (Iterator i = getForms().values().iterator(); i.hasNext(); ) {
/* 245 */       results.append("   ");
/* 246 */       results.append(i.next());
/* 247 */       results.append("\n");
/*     */     } 
/*     */     
/* 250 */     return results.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/FormSet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */