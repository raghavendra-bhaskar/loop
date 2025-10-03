/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.HashMap;
/*     */ import org.apache.struts.action.DynaActionForm;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FormBeanConfig
/*     */   implements Serializable
/*     */ {
/*     */   protected boolean configured = false;
/*  97 */   protected HashMap formProperties = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean dynamic = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getDynamic() {
/* 110 */     return this.dynamic;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDynamic(boolean dynamic) {
/* 118 */     if (this.configured) {
/* 119 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 129 */   protected ModuleConfig moduleConfig = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleConfig getModuleConfig() {
/* 137 */     return this.moduleConfig;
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
/*     */   public void setModuleConfig(ModuleConfig moduleConfig) {
/* 149 */     if (this.configured) {
/* 150 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 152 */     this.moduleConfig = moduleConfig;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 161 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 164 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 168 */     if (this.configured) {
/* 169 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 171 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 179 */   protected String type = null;
/*     */   
/*     */   public String getType() {
/* 182 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 186 */     if (this.configured) {
/* 187 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 189 */     this.type = type;
/* 190 */     Class dynaBeanClass = DynaActionForm.class;
/* 191 */     Class formBeanClass = formBeanClass();
/* 192 */     if (formBeanClass != null) {
/* 193 */       if (dynaBeanClass.isAssignableFrom(formBeanClass)) {
/* 194 */         this.dynamic = true;
/*     */       } else {
/* 196 */         this.dynamic = false;
/*     */       } 
/*     */     } else {
/* 199 */       this.dynamic = false;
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
/*     */   public void addFormPropertyConfig(FormPropertyConfig config) {
/* 218 */     if (this.configured) {
/* 219 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 221 */     if (this.formProperties.containsKey(config.getName())) {
/* 222 */       throw new IllegalArgumentException("Property " + config.getName() + " already defined");
/*     */     }
/*     */ 
/*     */     
/* 226 */     this.formProperties.put(config.getName(), config);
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
/*     */   public FormPropertyConfig findFormPropertyConfig(String name) {
/* 239 */     return (FormPropertyConfig)this.formProperties.get(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FormPropertyConfig[] findFormPropertyConfigs() {
/* 250 */     FormPropertyConfig[] results = new FormPropertyConfig[this.formProperties.size()];
/*     */     
/* 252 */     return (FormPropertyConfig[])this.formProperties.values().toArray((Object[])results);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void freeze() {
/* 262 */     this.configured = true;
/*     */     
/* 264 */     FormPropertyConfig[] fpconfigs = findFormPropertyConfigs();
/* 265 */     for (int i = 0; i < fpconfigs.length; i++) {
/* 266 */       fpconfigs[i].freeze();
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
/*     */   public void removeFormPropertyConfig(FormPropertyConfig config) {
/* 279 */     if (this.configured) {
/* 280 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 282 */     this.formProperties.remove(config.getName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 292 */     StringBuffer sb = new StringBuffer("FormBeanConfig[");
/* 293 */     sb.append("name=");
/* 294 */     sb.append(this.name);
/* 295 */     sb.append(",type=");
/* 296 */     sb.append(this.type);
/* 297 */     sb.append("]");
/* 298 */     return sb.toString();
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
/*     */   protected Class formBeanClass() {
/* 314 */     ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
/*     */     
/* 316 */     if (classLoader == null) {
/* 317 */       classLoader = getClass().getClassLoader();
/*     */     }
/*     */     try {
/* 320 */       return classLoader.loadClass(getType());
/*     */     } catch (Exception e) {
/* 322 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/FormBeanConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */