/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ValidatorResults
/*     */   implements Serializable
/*     */ {
/*  85 */   protected Map hResults = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void merge(ValidatorResults res) {
/*  92 */     this.hResults.putAll(res.hResults);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(Field field, String validatorName, boolean bResult) {
/* 100 */     add(field, validatorName, bResult, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(Field field, String validatorName, boolean bResult, Object value) {
/* 107 */     ValidatorResult result = null;
/*     */     
/* 109 */     if (this.hResults.containsKey(field.getKey())) {
/* 110 */       result = (ValidatorResult)this.hResults.get(field.getKey());
/*     */     } else {
/* 112 */       result = new ValidatorResult(field);
/*     */     } 
/*     */     
/* 115 */     result.add(validatorName, bResult, value);
/*     */     
/* 117 */     this.hResults.put(field.getKey(), result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 124 */     this.hResults.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean empty() {
/* 133 */     return (this.hResults.size() == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ValidatorResult getValidatorResult(String key) {
/* 144 */     return this.hResults.containsKey(key) ? (ValidatorResult)this.hResults.get(key) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator get() {
/* 153 */     if (this.hResults.size() == 0) {
/* 154 */       return Collections.EMPTY_LIST.iterator();
/*     */     }
/*     */     
/* 157 */     return this.hResults.keySet().iterator();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator properties() {
/* 199 */     return this.hResults.keySet().iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getResultValueMap() {
/* 207 */     Map results = new HashMap();
/*     */     
/* 209 */     for (Iterator i = this.hResults.keySet().iterator(); i.hasNext(); ) {
/* 210 */       String propertyKey = i.next();
/* 211 */       ValidatorResult vr = (ValidatorResult)this.hResults.get(propertyKey);
/*     */       
/* 213 */       Map hActions = vr.getActionMap();
/* 214 */       for (Iterator x = hActions.keySet().iterator(); x.hasNext(); ) {
/* 215 */         String actionKey = x.next();
/* 216 */         ValidatorResult.ResultStatus rs = (ValidatorResult.ResultStatus)hActions.get(actionKey);
/*     */         
/* 218 */         if (rs != null) {
/* 219 */           Object result = rs.getResult();
/*     */           
/* 221 */           if (result != null && !(result instanceof Boolean)) {
/* 222 */             results.put(propertyKey, result);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 228 */     return results;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/ValidatorResults.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */