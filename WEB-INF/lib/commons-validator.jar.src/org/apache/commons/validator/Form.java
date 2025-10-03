/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ public class Form
/*     */   implements Serializable
/*     */ {
/*  88 */   protected String name = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  96 */   protected List lFields = new ArrayList();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 101 */   protected FastHashMap hFields = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 107 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 114 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addField(Field f) {
/* 121 */     if (f != null && f.getProperty() != null && f.getProperty().length() > 0) {
/* 122 */       this.lFields.add(f);
/*     */       
/* 124 */       this.hFields.put(f.getKey(), f);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getFields() {
/* 133 */     return Collections.unmodifiableList(this.lFields);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getFieldMap() {
/* 141 */     return Collections.unmodifiableMap((Map)this.hFields);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void process(Map globalConstants, Map constants) {
/* 148 */     this.hFields.setFast(true);
/*     */     
/* 150 */     for (Iterator i = this.lFields.iterator(); i.hasNext(); ) {
/* 151 */       Field f = i.next();
/* 152 */       f.process(globalConstants, constants);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 160 */     StringBuffer results = new StringBuffer();
/*     */     
/* 162 */     results.append("Form: ");
/* 163 */     results.append(this.name);
/* 164 */     results.append("\n");
/*     */     
/* 166 */     for (Iterator i = this.lFields.iterator(); i.hasNext(); ) {
/* 167 */       results.append("\tField: \n");
/* 168 */       results.append(i.next());
/* 169 */       results.append("\n");
/*     */     } 
/*     */     
/* 172 */     return results.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/Form.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */