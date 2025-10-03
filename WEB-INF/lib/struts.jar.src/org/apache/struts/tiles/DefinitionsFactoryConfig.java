/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import org.apache.commons.beanutils.BeanUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DefinitionsFactoryConfig
/*     */   implements Serializable
/*     */ {
/*  89 */   protected String factoryClassname = "org.apache.struts.tiles.xmlDefinition.I18nFactorySet";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  95 */   protected int debugLevel = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 102 */   protected int parserDebugLevel = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean parserValidate = true;
/*     */ 
/*     */ 
/*     */   
/*     */   protected String definitionConfigFiles;
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean moduleAware = true;
/*     */ 
/*     */ 
/*     */   
/*     */   protected String factoryName;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String PARSER_DETAILS_PARAMETER_NAME = "definitions-parser-details";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String PARSER_VALIDATE_PARAMETER_NAME = "definitions-parser-validate";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String FACTORY_CLASSNAME_PARAMETER_NAME = "definitions-factory-class";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String DEFINITIONS_CONFIG_PARAMETER_NAME = "definitions-config";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String TILES_DETAILS_PARAMETER_NAME = "definitions-debug";
/*     */ 
/*     */   
/* 141 */   private Map extraAttributes = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefinitionsFactoryConfig() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefinitionsFactoryConfig(Map initParameters) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isModuleAware() {
/* 170 */     return this.moduleAware;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setModuleAware(boolean moduleAware) {
/* 179 */     this.moduleAware = moduleAware;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFactoryClassname() {
/* 188 */     return this.factoryClassname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFactoryClassname(String aFactoryClassname) {
/* 197 */     this.factoryClassname = aFactoryClassname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDebugLevel() {
/* 207 */     return this.debugLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDebugLevel(int aDebugLevel) {
/* 217 */     this.debugLevel = aDebugLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getParserDebugLevel() {
/* 227 */     return this.parserDebugLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParserDebugLevel(int aParserDebugLevel) {
/* 237 */     this.parserDebugLevel = aParserDebugLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getParserValidate() {
/* 246 */     return this.parserValidate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParserValidate(boolean aParserValidate) {
/* 255 */     this.parserValidate = aParserValidate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDefinitionConfigFiles() {
/* 264 */     return this.definitionConfigFiles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDefinitionConfigFiles(String aDefinitionConfigFiles) {
/* 273 */     this.definitionConfigFiles = aDefinitionConfigFiles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttribute(String name, Object value) {
/* 283 */     this.extraAttributes.put(name, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getAttribute(String name) {
/* 293 */     return this.extraAttributes.get(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getAttributes() {
/* 302 */     Map map = new HashMap(this.extraAttributes);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 313 */     return map;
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
/*     */   public void populate(Map properties) throws IllegalAccessException, InvocationTargetException {
/* 348 */     linkOldPropertyNames(properties);
/* 349 */     BeanUtils.populate(this, properties);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void linkOldPropertyNames(Map properties) {
/* 360 */     Set entries = properties.entrySet();
/* 361 */     Map toAdd = new HashMap();
/* 362 */     Iterator i = entries.iterator();
/* 363 */     while (i.hasNext()) {
/*     */       
/* 365 */       Map.Entry entry = i.next();
/* 366 */       if ("definitions-config".equals(entry.getKey())) {
/* 367 */         toAdd.put("definitionConfigFiles", entry.getValue()); continue;
/* 368 */       }  if ("definitions-factory-class".equals(entry.getKey())) {
/* 369 */         toAdd.put("factoryClassname", entry.getValue()); continue;
/* 370 */       }  if ("definitions-parser-details".equals(entry.getKey())) {
/* 371 */         toAdd.put("parserDebugLevel", entry.getValue()); continue;
/* 372 */       }  if ("definitions-parser-validate".equals(entry.getKey())) {
/* 373 */         toAdd.put("parserValidate", entry.getValue()); continue;
/* 374 */       }  if ("definitions-debug".equals(entry.getKey()))
/* 375 */         toAdd.put("debugLevel", entry.getValue()); 
/*     */     } 
/* 377 */     if (toAdd.size() > 0) {
/* 378 */       properties.putAll(toAdd);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFactoryName() {
/* 386 */     return this.factoryName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFactoryName(String factoryName) {
/* 394 */     this.factoryName = factoryName;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/DefinitionsFactoryConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */