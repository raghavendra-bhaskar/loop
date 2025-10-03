/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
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
/*     */ 
/*     */ 
/*     */ public class ValidatorResult
/*     */   implements Serializable
/*     */ {
/*  86 */   protected Map hAction = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  91 */   protected Field field = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ValidatorResult(Field field) {
/*  98 */     this.field = field;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(String validatorName, boolean result) {
/* 105 */     add(validatorName, result, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(String validatorName, boolean result, Object value) {
/* 112 */     this.hAction.put(validatorName, new ResultStatus(this, result, value));
/*     */   }
/*     */   
/*     */   public boolean containsAction(String validatorName) {
/* 116 */     return this.hAction.containsKey(validatorName);
/*     */   }
/*     */   
/*     */   public boolean isValid(String validatorName) {
/* 120 */     Object o = this.hAction.get(validatorName);
/*     */     
/* 122 */     return (o != null) ? ((ResultStatus)o).getValid() : false;
/*     */   }
/*     */   
/*     */   public Map getActionMap() {
/* 126 */     return Collections.unmodifiableMap(this.hAction);
/*     */   }
/*     */   
/*     */   protected class ResultStatus
/*     */     implements Serializable {
/*     */     private boolean valid;
/*     */     private Object result;
/*     */     private final ValidatorResult this$0;
/*     */     
/*     */     public ResultStatus(ValidatorResult this$0, boolean valid, Object result) {
/* 136 */       this.this$0 = this$0; this.valid = false; this.result = null;
/* 137 */       this.valid = valid;
/* 138 */       this.result = result;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean getValid() {
/* 145 */       return this.valid;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setValid(boolean valid) {
/* 152 */       this.valid = valid;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Object getResult() {
/* 161 */       return this.result;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setResult(Object result) {
/* 170 */       this.result = result;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/ValidatorResult.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */