/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.Modifier;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
/*     */ import org.apache.commons.beanutils.PropertyUtils;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Validator
/*     */   implements Serializable
/*     */ {
/*  95 */   protected static Log log = LogFactory.getLog(Validator.class);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 100 */   public static String BEAN_KEY = "java.lang.Object";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 108 */   public static String VALIDATOR_ACTION_KEY = "org.apache.commons.validator.ValidatorAction";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 117 */   public static String FIELD_KEY = "org.apache.commons.validator.Field";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   public static String VALIDATOR_KEY = "org.apache.commons.validator.Validator";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 133 */   public static String LOCALE_KEY = "java.util.Locale";
/*     */   
/* 135 */   protected ValidatorResources resources = null;
/* 136 */   protected String formName = null;
/* 137 */   protected HashMap hResources = new HashMap();
/* 138 */   protected int page = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 146 */   protected ClassLoader classLoader = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean useContextClassLoader = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Validator(ValidatorResources resources) {
/* 164 */     this.resources = resources;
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
/*     */   public Validator(ValidatorResources resources, String formName) {
/* 179 */     this.resources = resources;
/* 180 */     this.formName = formName;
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
/*     */   public void addResource(String key, Object value) {
/* 195 */     this.hResources.put(key, value);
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
/*     */   public Object getResource(String key) {
/* 208 */     return this.hResources.get(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFormName() {
/* 216 */     return this.formName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFormName(String formName) {
/* 224 */     this.formName = formName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPage() {
/* 235 */     return this.page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPage(int page) {
/* 246 */     this.page = page;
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
/*     */   public void clear() {
/* 261 */     this.formName = null;
/* 262 */     this.hResources = new HashMap();
/* 263 */     this.page = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getUseContextClassLoader() {
/* 271 */     return this.useContextClassLoader;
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
/*     */   public void setUseContextClassLoader(boolean use) {
/* 286 */     this.useContextClassLoader = use;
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
/*     */   public ClassLoader getClassLoader() {
/* 301 */     if (this.classLoader != null) {
/* 302 */       return this.classLoader;
/*     */     }
/*     */     
/* 305 */     if (this.useContextClassLoader) {
/* 306 */       ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
/* 307 */       if (classLoader != null) {
/* 308 */         return classLoader;
/*     */       }
/*     */     } 
/*     */     
/* 312 */     return getClass().getClassLoader();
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
/*     */   public void setClassLoader(ClassLoader classLoader) {
/* 324 */     this.classLoader = classLoader;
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
/*     */   private boolean validateFieldForRule(Field field, ValidatorAction va, ValidatorResults results, Map actions, int pos) throws ValidatorException {
/* 340 */     if (results.getValidatorResult(field.getKey()) != null) {
/* 341 */       ValidatorResult result = results.getValidatorResult(field.getKey());
/* 342 */       if (result.containsAction(va.getName())) {
/* 343 */         return result.isValid(va.getName());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 348 */     if (va.getDepends() != null) {
/* 349 */       StringTokenizer st = new StringTokenizer(va.getDepends(), ",");
/* 350 */       while (st.hasMoreTokens()) {
/* 351 */         String depend = st.nextToken().trim();
/*     */         
/* 353 */         ValidatorAction action = (ValidatorAction)actions.get(depend);
/* 354 */         if (action == null) {
/* 355 */           log.error("No ValidatorAction called " + depend + " found for field " + field.getProperty());
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 360 */           return false;
/*     */         } 
/*     */         
/* 363 */         if (!validateFieldForRule(field, action, results, actions, pos)) {
/* 364 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 372 */       this.hResources.put(VALIDATOR_ACTION_KEY, va);
/* 373 */       this.hResources.put(FIELD_KEY, field);
/*     */       
/* 375 */       Class c = getClassLoader().loadClass(va.getClassname());
/*     */       
/* 377 */       List lParams = va.getMethodParamsList();
/* 378 */       int size = lParams.size();
/* 379 */       int beanIndexPos = -1;
/* 380 */       int fieldIndexPos = -1;
/* 381 */       Class[] paramClass = new Class[size];
/* 382 */       Object[] paramValue = new Object[size];
/*     */       
/* 384 */       for (int x = 0; x < size; x++) {
/* 385 */         String paramKey = lParams.get(x);
/*     */         
/* 387 */         if (BEAN_KEY.equals(paramKey)) {
/* 388 */           beanIndexPos = x;
/*     */         }
/*     */         
/* 391 */         if (FIELD_KEY.equals(paramKey)) {
/* 392 */           fieldIndexPos = x;
/*     */         }
/*     */ 
/*     */         
/* 396 */         paramClass[x] = getClassLoader().loadClass(paramKey);
/*     */         
/* 398 */         paramValue[x] = this.hResources.get(paramKey);
/*     */       } 
/*     */       
/* 401 */       Method m = c.getMethod(va.getMethod(), paramClass);
/*     */ 
/*     */ 
/*     */       
/* 405 */       if (!Modifier.isStatic(m.getModifiers())) {
/*     */         try {
/* 407 */           if (va.getClassnameInstance() == null) {
/* 408 */             va.setClassnameInstance(c.newInstance());
/*     */           }
/*     */         } catch (Exception ex) {
/* 411 */           log.error("Couldn't load instance of class " + va.getClassname() + ".  " + ex.getMessage());
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 420 */       Object result = null;
/*     */       
/* 422 */       if (field.isIndexed()) {
/* 423 */         Object oIndexed = PropertyUtils.getProperty(this.hResources.get(BEAN_KEY), field.getIndexedListProperty());
/*     */ 
/*     */ 
/*     */         
/* 427 */         Object[] indexedList = new Object[0];
/*     */         
/* 429 */         if (oIndexed instanceof Collection) {
/* 430 */           indexedList = ((Collection)oIndexed).toArray();
/* 431 */         } else if (oIndexed.getClass().isArray()) {
/* 432 */           indexedList = (Object[])oIndexed;
/*     */         } 
/*     */ 
/*     */         
/* 436 */         paramValue[beanIndexPos] = indexedList[pos];
/*     */ 
/*     */ 
/*     */         
/* 440 */         Field indexedField = (Field)field.clone();
/* 441 */         indexedField.setKey(ValidatorUtil.replace(indexedField.getKey(), "[]", "[" + pos + "]"));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 446 */         paramValue[fieldIndexPos] = indexedField;
/*     */         
/* 448 */         result = m.invoke(va.getClassnameInstance(), paramValue);
/* 449 */         results.add(field, va.getName(), isValid(result), result);
/* 450 */         if (!isValid(result)) {
/* 451 */           return false;
/*     */         }
/*     */       } else {
/* 454 */         result = m.invoke(va.getClassnameInstance(), paramValue);
/* 455 */         results.add(field, va.getName(), isValid(result), result);
/* 456 */         if (!isValid(result)) {
/* 457 */           return false;
/*     */         }
/*     */       } 
/*     */     } catch (Exception e) {
/* 461 */       log.error("reflection: " + e.getMessage(), e);
/*     */       
/* 463 */       results.add(field, va.getName(), false);
/*     */       
/* 465 */       if (e instanceof ValidatorException) {
/* 466 */         throw (ValidatorException)e;
/*     */       }
/* 468 */       return false;
/*     */     } 
/* 470 */     return true;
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
/*     */   private void validateField(Field field, ValidatorResults allResults) throws ValidatorException {
/* 483 */     Map actions = this.resources.getValidatorActions();
/* 484 */     if (field.isIndexed()) {
/*     */       Object oIndexed;
/*     */       try {
/* 487 */         oIndexed = PropertyUtils.getProperty(this.hResources.get(BEAN_KEY), field.getIndexedListProperty());
/*     */       
/*     */       }
/*     */       catch (Exception e) {
/*     */         
/* 492 */         log.error("in validateField", e);
/*     */         
/*     */         return;
/*     */       } 
/* 496 */       Object[] indexedList = new Object[0];
/*     */       
/* 498 */       if (oIndexed instanceof Collection) {
/* 499 */         indexedList = ((Collection)oIndexed).toArray();
/* 500 */       } else if (oIndexed.getClass().isArray()) {
/* 501 */         indexedList = (Object[])oIndexed;
/*     */       } 
/*     */       
/* 504 */       for (int pos = 0; pos < indexedList.length; pos++) {
/* 505 */         ValidatorResults results = new ValidatorResults();
/* 506 */         StringTokenizer st = new StringTokenizer(field.getDepends(), ",");
/* 507 */         while (st.hasMoreTokens()) {
/* 508 */           String depend = st.nextToken().trim();
/*     */           
/* 510 */           ValidatorAction action = (ValidatorAction)actions.get(depend);
/* 511 */           if (action == null) {
/* 512 */             log.error("No ValidatorAction called " + depend + " found for field " + field.getProperty());
/*     */ 
/*     */ 
/*     */             
/*     */             return;
/*     */           } 
/*     */ 
/*     */           
/* 520 */           boolean good = validateFieldForRule(field, action, results, actions, pos);
/*     */           
/* 522 */           allResults.merge(results);
/* 523 */           if (!good) {
/*     */             return;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } else {
/* 529 */       ValidatorResults results = new ValidatorResults();
/* 530 */       StringTokenizer st = new StringTokenizer(field.getDepends(), ",");
/* 531 */       while (st.hasMoreTokens()) {
/* 532 */         String depend = st.nextToken().trim();
/*     */         
/* 534 */         ValidatorAction action = (ValidatorAction)actions.get(depend);
/* 535 */         if (action == null) {
/* 536 */           log.error("No ValidatorAction called " + depend + " found for field " + field.getProperty());
/*     */ 
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */ 
/*     */         
/* 544 */         boolean good = validateFieldForRule(field, action, results, actions, 0);
/* 545 */         allResults.merge(results);
/* 546 */         if (!good) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ValidatorResults validate() throws ValidatorException {
/* 561 */     ValidatorResults results = new ValidatorResults();
/* 562 */     Locale locale = null;
/*     */     
/* 564 */     if (this.hResources.containsKey(LOCALE_KEY)) {
/* 565 */       locale = (Locale)this.hResources.get(LOCALE_KEY);
/*     */     }
/* 567 */     this.hResources.put(VALIDATOR_KEY, this);
/*     */     
/* 569 */     if (locale == null) {
/* 570 */       locale = Locale.getDefault();
/*     */     }
/*     */     
/* 573 */     if (this.resources == null) {
/* 574 */       throw new ValidatorException("Resources not defined for Validator");
/*     */     }
/*     */     
/* 577 */     Form form = this.resources.get(locale, this.formName);
/* 578 */     if (form != null) {
/* 579 */       for (Iterator i = form.getFields().iterator(); i.hasNext(); ) {
/* 580 */         Field field = i.next();
/* 581 */         if (field.getPage() <= this.page && field.getDepends() != null) {
/* 582 */           validateField(field, results);
/*     */         }
/*     */       } 
/*     */     }
/* 586 */     return results;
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
/*     */   private boolean isValid(Object result) {
/* 598 */     boolean isValid = false;
/*     */     
/* 600 */     if (result instanceof Boolean) {
/* 601 */       Boolean valid = (Boolean)result;
/* 602 */       isValid = valid.booleanValue();
/*     */     } else {
/* 604 */       isValid = (result != null);
/*     */     } 
/*     */     
/* 607 */     return isValid;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/Validator.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */