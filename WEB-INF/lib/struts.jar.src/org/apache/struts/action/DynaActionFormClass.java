/*     */ package org.apache.struts.action;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.HashMap;
/*     */ import org.apache.commons.beanutils.DynaBean;
/*     */ import org.apache.commons.beanutils.DynaClass;
/*     */ import org.apache.commons.beanutils.DynaProperty;
/*     */ import org.apache.struts.config.FormBeanConfig;
/*     */ import org.apache.struts.config.FormPropertyConfig;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DynaActionFormClass
/*     */   implements DynaClass, Serializable
/*     */ {
/*     */   protected transient Class beanClass;
/*     */   protected FormBeanConfig config;
/*     */   protected String name;
/*     */   protected DynaProperty[] properties;
/*     */   protected HashMap propertiesMap;
/*     */   
/*     */   private DynaActionFormClass(FormBeanConfig config) {
/* 124 */     this.beanClass = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     this.config = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 136 */     this.name = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     this.properties = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 150 */     this.propertiesMap = new HashMap();
/*     */     introspect(config);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 160 */   protected static transient HashMap dynaClasses = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 167 */   protected static String lock = "";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 181 */     return this.name;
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
/*     */   public DynaProperty getDynaProperty(String name) {
/* 197 */     if (name == null) {
/* 198 */       throw new IllegalArgumentException("No property name specified");
/*     */     }
/*     */     
/* 201 */     return (DynaProperty)this.propertiesMap.get(name);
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
/*     */   public DynaProperty[] getDynaProperties() {
/* 217 */     return this.properties;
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
/*     */   public DynaBean newInstance() throws IllegalAccessException, InstantiationException {
/* 238 */     DynaActionForm dynaBean = getBeanClass().newInstance();
/*     */     
/* 240 */     dynaBean.setDynaActionFormClass(this);
/* 241 */     FormPropertyConfig[] props = this.config.findFormPropertyConfigs();
/* 242 */     for (int i = 0; i < props.length; i++) {
/* 243 */       dynaBean.set(props[i].getName(), props[i].initial());
/*     */     }
/* 245 */     return dynaBean;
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
/*     */   public String toString() {
/* 258 */     StringBuffer sb = new StringBuffer("DynaActionFormBean[name=");
/* 259 */     sb.append(this.name);
/* 260 */     DynaProperty[] props = getDynaProperties();
/* 261 */     if (props == null) {
/* 262 */       props = new DynaProperty[0];
/*     */     }
/* 264 */     for (int i = 0; i < props.length; i++) {
/* 265 */       sb.append(',');
/* 266 */       sb.append(props[i].getName());
/* 267 */       sb.append('/');
/* 268 */       sb.append(props[i].getType());
/*     */     } 
/* 270 */     sb.append("]");
/* 271 */     return sb.toString();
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
/*     */   public static void clear() {
/* 284 */     synchronized (lock) {
/* 285 */       if (dynaClasses == null) {
/* 286 */         dynaClasses = new HashMap();
/*     */       }
/* 288 */       dynaClasses.clear();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DynaActionFormClass createDynaActionFormClass(FormBeanConfig config) {
/* 308 */     synchronized (lock) {
/* 309 */       if (dynaClasses == null) {
/* 310 */         dynaClasses = new HashMap();
/*     */       }
/* 312 */       ModuleConfig moduleConfig = config.getModuleConfig();
/* 313 */       String key = config.getName();
/* 314 */       if (moduleConfig != null) {
/* 315 */         key = key + moduleConfig.getPrefix();
/*     */       }
/* 317 */       DynaActionFormClass dynaClass = (DynaActionFormClass)dynaClasses.get(key);
/*     */       
/* 319 */       if (dynaClass == null) {
/* 320 */         dynaClass = new DynaActionFormClass(config);
/* 321 */         dynaClasses.put(key, dynaClass);
/*     */       } 
/* 323 */       return dynaClass;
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
/*     */ 
/*     */   
/*     */   protected Class getBeanClass() {
/* 340 */     if (this.beanClass == null) {
/* 341 */       introspect(this.config);
/*     */     }
/* 343 */     return this.beanClass;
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
/*     */   protected void introspect(FormBeanConfig config) {
/* 361 */     this.config = config;
/*     */ 
/*     */     
/*     */     try {
/* 365 */       this.beanClass = RequestUtils.applicationClass(config.getType());
/*     */     } catch (Throwable t) {
/* 367 */       throw new IllegalArgumentException("Cannot instantiate ActionFormBean class '" + config.getType() + "': " + t);
/*     */     } 
/*     */ 
/*     */     
/* 371 */     if (!DynaActionForm.class.isAssignableFrom(this.beanClass)) {
/* 372 */       throw new IllegalArgumentException("Class '" + config.getType() + "' is not a subclass of " + "'org.apache.struts.action.DynaActionForm'");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 378 */     this.name = config.getName();
/*     */ 
/*     */     
/* 381 */     FormPropertyConfig[] descriptors = config.findFormPropertyConfigs();
/* 382 */     if (descriptors == null) {
/* 383 */       descriptors = new FormPropertyConfig[0];
/*     */     }
/*     */ 
/*     */     
/* 387 */     this.properties = new DynaProperty[descriptors.length];
/* 388 */     for (int i = 0; i < descriptors.length; i++) {
/* 389 */       this.properties[i] = new DynaProperty(descriptors[i].getName(), descriptors[i].getTypeClass());
/*     */ 
/*     */       
/* 392 */       this.propertiesMap.put(this.properties[i].getName(), this.properties[i]);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/DynaActionFormClass.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */