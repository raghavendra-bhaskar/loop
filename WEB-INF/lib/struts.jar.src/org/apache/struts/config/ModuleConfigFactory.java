/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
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
/*     */ public abstract class ModuleConfigFactory
/*     */ {
/*     */   public abstract ModuleConfig createModuleConfig(String paramString);
/*     */   
/*     */   public static String getFactoryClass() {
/*  94 */     return factoryClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setFactoryClass(String factoryClass) {
/* 104 */     ModuleConfigFactory.factoryClass = factoryClass;
/* 105 */     clazz = null;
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
/*     */   public static ModuleConfigFactory createFactory() {
/*     */     try {
/* 121 */       if (clazz == null) {
/* 122 */         clazz = RequestUtils.applicationClass(factoryClass);
/*     */       }
/*     */       
/* 125 */       ModuleConfigFactory factory = clazz.newInstance();
/*     */ 
/*     */       
/* 128 */       return factory;
/*     */     } catch (Throwable t) {
/*     */       
/* 131 */       LOG.error("ModuleConfigFactory.createFactory", t);
/* 132 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 142 */   protected static Class clazz = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 147 */   private static Log LOG = LogFactory.getLog(ModuleConfigFactory.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 154 */   protected static String factoryClass = "org.apache.struts.config.impl.DefaultModuleConfigFactory";
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ModuleConfigFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */