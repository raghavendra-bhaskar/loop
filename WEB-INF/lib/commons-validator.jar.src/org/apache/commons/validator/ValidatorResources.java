/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import org.apache.commons.collections.FastHashMap;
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
/*     */ 
/*     */ public class ValidatorResources
/*     */   implements Serializable
/*     */ {
/*  93 */   protected static Log log = LogFactory.getLog(ValidatorResources.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  99 */   protected FastHashMap hFormSets = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected FastHashMap hConstants = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 111 */   protected FastHashMap hActions = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 116 */   protected static Locale defaultLocale = Locale.getDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void put(FormSet fs) {
/* 124 */     if (fs != null) {
/* 125 */       String key = buildKey(fs);
/* 126 */       List formsets = (List)this.hFormSets.get(key);
/*     */       
/* 128 */       if (formsets == null) {
/* 129 */         formsets = new ArrayList();
/* 130 */         this.hFormSets.put(key, formsets);
/*     */       } 
/*     */       
/* 133 */       if (!formsets.contains(fs)) {
/* 134 */         if (log.isDebugEnabled()) {
/* 135 */           log.debug("Adding FormSet '" + fs.toString() + "'.");
/*     */         }
/* 137 */         formsets.add(fs);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addConstant(Constant c) {
/* 146 */     if (c != null && c.getName() != null && c.getName().length() > 0 && c.getValue() != null && c.getValue().length() > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 152 */       if (log.isDebugEnabled()) {
/* 153 */         log.debug("Adding Global Constant: " + c.getName() + "," + c.getValue());
/*     */       }
/*     */ 
/*     */       
/* 157 */       this.hConstants.put(c.getName(), c.getValue());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addConstantParam(String name, String value) {
/* 165 */     if (name != null && name.length() > 0 && value != null && value.length() > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 170 */       if (log.isDebugEnabled()) {
/* 171 */         log.debug("Adding Global Constant: " + name + "," + value);
/*     */       }
/*     */       
/* 174 */       this.hConstants.put(name, value);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addValidatorAction(ValidatorAction va) {
/* 184 */     if (va != null && va.getName() != null && va.getName().length() > 0 && va.getClassname() != null && va.getClassname().length() > 0 && va.getMethod() != null && va.getMethod().length() > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 192 */       va.process((Map)this.hConstants);
/*     */       
/* 194 */       this.hActions.put(va.getName(), va);
/*     */       
/* 196 */       if (log.isDebugEnabled()) {
/* 197 */         log.debug("Add ValidatorAction: " + va.getName() + "," + va.getClassname());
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
/*     */   public ValidatorAction getValidatorAction(String key) {
/* 210 */     return (ValidatorAction)this.hActions.get(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getValidatorActions() {
/* 217 */     return Collections.unmodifiableMap((Map)this.hActions);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String buildKey(FormSet fs) {
/* 225 */     String lang = fs.getLanguage();
/* 226 */     String country = fs.getCountry();
/* 227 */     String variant = fs.getVariant();
/*     */     
/* 229 */     String key = (lang != null && lang.length() > 0) ? lang : "";
/* 230 */     key = key + ((country != null && country.length() > 0) ? ("_" + country) : "");
/* 231 */     key = key + ((variant != null && variant.length() > 0) ? ("_" + variant) : "");
/*     */     
/* 233 */     if (key.length() == 0) {
/* 234 */       key = defaultLocale.toString();
/*     */     }
/*     */     
/* 237 */     return key;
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
/*     */   public Form get(Locale locale, Object formKey) {
/* 252 */     return get(locale.getLanguage(), locale.getCountry(), locale.getVariant(), formKey);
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
/*     */   public Form get(String language, String country, String variant, Object formKey) {
/* 276 */     String key = null;
/*     */     
/* 278 */     key = (language != null && language.length() > 0) ? language : "";
/* 279 */     key = key + ((country != null && country.length() > 0) ? ("_" + country) : "");
/* 280 */     key = key + ((variant != null && variant.length() > 0) ? ("_" + variant) : "");
/*     */     
/* 282 */     List v = (List)this.hFormSets.get(key);
/*     */     
/* 284 */     if (v == null) {
/* 285 */       key = (language != null && language.length() > 0) ? language : "";
/* 286 */       key = key + ((country != null && country.length() > 0) ? ("_" + country) : "");
/* 287 */       v = (List)this.hFormSets.get(key);
/*     */     } 
/*     */     
/* 290 */     if (v == null) {
/* 291 */       key = (language != null && language.length() > 0) ? language : "";
/* 292 */       v = (List)this.hFormSets.get(key);
/*     */     } 
/*     */     
/* 295 */     if (v == null) {
/* 296 */       key = defaultLocale.toString();
/* 297 */       v = (List)this.hFormSets.get(key);
/*     */     } 
/*     */     
/* 300 */     if (v == null) {
/* 301 */       return null;
/*     */     }
/*     */     
/* 304 */     Iterator formsets = v.iterator();
/* 305 */     while (formsets.hasNext()) {
/* 306 */       FormSet set = formsets.next();
/*     */       
/* 308 */       if (set != null && set.getForm(formKey) != null) {
/* 309 */         return set.getForm(formKey);
/*     */       }
/*     */     } 
/*     */     
/* 313 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void process() {
/* 323 */     this.hFormSets.setFast(true);
/* 324 */     this.hConstants.setFast(true);
/* 325 */     this.hActions.setFast(true);
/*     */     
/* 327 */     processForms();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void processForms() {
/* 337 */     String defaultKey = defaultLocale.toString();
/*     */ 
/*     */     
/* 340 */     for (Iterator i = this.hFormSets.keySet().iterator(); i.hasNext(); ) {
/* 341 */       String key = i.next();
/*     */       
/* 343 */       if (key.equals(defaultKey)) {
/*     */         continue;
/*     */       }
/* 346 */       List formsets = (List)this.hFormSets.get(key);
/* 347 */       Iterator formsetsIterator = formsets.iterator();
/* 348 */       while (formsetsIterator.hasNext()) {
/* 349 */         FormSet fs = formsetsIterator.next();
/*     */ 
/*     */         
/* 352 */         for (Iterator x = fs.getForms().keySet().iterator(); x.hasNext(); ) {
/* 353 */           String formKey = x.next();
/* 354 */           Form form = (Form)fs.getForms().get(formKey);
/*     */ 
/*     */           
/* 357 */           Form newForm = new Form();
/* 358 */           newForm.setName(form.getName());
/*     */ 
/*     */ 
/*     */           
/* 362 */           Form defaultForm = get(defaultLocale, formKey);
/*     */           
/* 364 */           Iterator defaultFields = defaultForm.getFields().iterator();
/* 365 */           while (defaultFields.hasNext()) {
/*     */             
/* 367 */             Field defaultField = defaultFields.next();
/* 368 */             String fieldKey = defaultField.getKey();
/*     */             
/* 370 */             if (form.getFieldMap().containsKey(fieldKey)) {
/* 371 */               newForm.addField((Field)form.getFieldMap().get(fieldKey));
/*     */               continue;
/*     */             } 
/* 374 */             Field field = getClosestLocaleField(fs, formKey, fieldKey);
/*     */             
/* 376 */             newForm.addField((Field)field.clone());
/*     */           } 
/*     */ 
/*     */           
/* 380 */           fs.addForm(newForm);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 385 */     for (Iterator iterator = this.hFormSets.values().iterator(); iterator.hasNext(); ) {
/* 386 */       List formsets = iterator.next();
/* 387 */       Iterator formsetsIterator = formsets.iterator();
/* 388 */       while (formsetsIterator.hasNext()) {
/* 389 */         FormSet fs = formsetsIterator.next();
/*     */         
/* 391 */         if (!fs.isProcessed()) {
/* 392 */           fs.process((Map)this.hConstants);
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected Field getClosestLocaleField(FormSet fs, String formKey, String fieldKey) {
/* 409 */     Field field = null;
/* 410 */     String language = fs.getLanguage();
/* 411 */     String country = fs.getCountry();
/* 412 */     String variant = fs.getVariant();
/*     */     
/* 414 */     if (!GenericValidator.isBlankOrNull(language) && !GenericValidator.isBlankOrNull(country) && !GenericValidator.isBlankOrNull(variant)) {
/*     */ 
/*     */ 
/*     */       
/* 418 */       Form form = get(language, country, variant, formKey);
/*     */       
/* 420 */       if (form.getFieldMap().containsKey(fieldKey)) {
/* 421 */         field = (Field)form.getFieldMap().get(fieldKey);
/*     */       }
/*     */     } 
/*     */     
/* 425 */     if (field == null && 
/* 426 */       !GenericValidator.isBlankOrNull(language) && !GenericValidator.isBlankOrNull(country)) {
/*     */ 
/*     */       
/* 429 */       Form form = get(language, country, null, formKey);
/*     */       
/* 431 */       if (form.getFieldMap().containsKey(fieldKey)) {
/* 432 */         field = (Field)form.getFieldMap().get(fieldKey);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 437 */     if (field == null && 
/* 438 */       !GenericValidator.isBlankOrNull(language)) {
/* 439 */       Form form = get(language, null, null, formKey);
/*     */       
/* 441 */       if (form.getFieldMap().containsKey(fieldKey)) {
/* 442 */         field = (Field)form.getFieldMap().get(fieldKey);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 447 */     if (field == null) {
/* 448 */       Form form = get(defaultLocale, formKey);
/*     */       
/* 450 */       if (form.getFieldMap().containsKey(fieldKey)) {
/* 451 */         field = (Field)form.getFieldMap().get(fieldKey);
/*     */       }
/*     */     } 
/*     */     
/* 455 */     return field;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/ValidatorResources.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */