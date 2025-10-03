/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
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
/*     */ public class ValidatorAction
/*     */   implements Serializable
/*     */ {
/*  91 */   private String name = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  98 */   private String classname = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   private String method = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 120 */   private String methodParams = Validator.BEAN_KEY + "," + Validator.VALIDATOR_ACTION_KEY + "," + Validator.FIELD_KEY;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 130 */   private String depends = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 136 */   private String msg = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 142 */   private String jsFunctionName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 149 */   private String javascript = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 157 */   private Object instance = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   private FastHashMap hDependencies = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 169 */   private List lMethodParams = new ArrayList();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 175 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 182 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClassname() {
/* 189 */     return this.classname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClassname(String classname) {
/* 196 */     this.classname = classname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMethod() {
/* 203 */     return this.method;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMethod(String method) {
/* 210 */     this.method = method;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMethodParams() {
/* 217 */     return this.methodParams;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMethodParams(String methodParams) {
/* 224 */     this.methodParams = methodParams;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getMethodParamsList() {
/* 231 */     return Collections.unmodifiableList(this.lMethodParams);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDepends() {
/* 238 */     return this.depends;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDepends(String depends) {
/* 245 */     this.depends = depends;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMsg() {
/* 252 */     return this.msg;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMsg(String msg) {
/* 259 */     this.msg = msg;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getJsFunctionName() {
/* 268 */     return this.jsFunctionName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setJsFunctionName(String jsFunctionName) {
/* 277 */     this.jsFunctionName = jsFunctionName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getJavascript() {
/* 285 */     return this.javascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setJavascript(String javascript) {
/* 293 */     this.javascript = javascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getClassnameInstance() {
/* 300 */     return this.instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClassnameInstance(Object instance) {
/* 307 */     this.instance = instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void process(Map globalConstants) {
/* 316 */     if (getDepends() != null) {
/* 317 */       if (this.hDependencies == null) {
/* 318 */         this.hDependencies = new FastHashMap();
/*     */       }
/*     */       
/* 321 */       StringTokenizer st = new StringTokenizer(getDepends(), ",");
/* 322 */       String value = "";
/* 323 */       while (st.hasMoreTokens()) {
/* 324 */         String depend = st.nextToken().trim();
/*     */         
/* 326 */         if (depend != null && depend.length() > 0) {
/* 327 */           this.hDependencies.put(depend, value);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 332 */       this.hDependencies.setFast(true);
/*     */     } 
/*     */ 
/*     */     
/* 336 */     if (getMethodParams() != null) {
/* 337 */       if (this.lMethodParams == null) {
/* 338 */         this.lMethodParams = new ArrayList();
/*     */       }
/*     */       
/* 341 */       StringTokenizer st = new StringTokenizer(getMethodParams(), ",");
/*     */       
/* 343 */       while (st.hasMoreTokens()) {
/* 344 */         String value = st.nextToken().trim();
/*     */         
/* 346 */         if (value != null && value.length() > 0) {
/* 347 */           this.lMethodParams.add(value);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDependency(String key) {
/* 357 */     if (this.hDependencies != null) {
/* 358 */       return this.hDependencies.containsKey(key);
/*     */     }
/* 360 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection getDependencies() {
/* 368 */     return Collections.unmodifiableMap((Map)this.hDependencies).keySet();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 375 */     StringBuffer results = new StringBuffer();
/*     */     
/* 377 */     results.append("ValidatorAction: ");
/* 378 */     results.append(this.name);
/* 379 */     results.append("\n");
/*     */     
/* 381 */     return results.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/ValidatorAction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */