/*     */ package org.apache.struts.tiles.definition;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletRequest;
/*     */ import org.apache.struts.tiles.ComponentDefinition;
/*     */ import org.apache.struts.tiles.ComponentDefinitionsFactory;
/*     */ import org.apache.struts.tiles.DefinitionsFactory;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryConfig;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.NoSuchDefinitionException;
/*     */ import org.apache.struts.tiles.TilesUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComponentDefinitionsFactoryWrapper
/*     */   implements DefinitionsFactory
/*     */ {
/*     */   private ComponentDefinitionsFactory factory;
/*     */   private DefinitionsFactoryConfig config;
/*     */   
/*     */   public ComponentDefinitionsFactoryWrapper(ComponentDefinitionsFactory factory) {
/* 101 */     this.factory = factory;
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
/*     */   public ComponentDefinitionsFactoryWrapper() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentDefinition getDefinition(String name, ServletRequest request, ServletContext servletContext) throws NoSuchDefinitionException, DefinitionsFactoryException {
/* 124 */     return this.factory.getDefinition(name, request, servletContext);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(DefinitionsFactoryConfig config, ServletContext servletContext) throws DefinitionsFactoryException {
/* 135 */     this.config = config;
/*     */     
/* 137 */     if (this.factory == null)
/* 138 */       this.factory = createFactoryInstance(config.getFactoryClassname()); 
/* 139 */     this.factory.initFactory(servletContext, createConfigMap(config));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void destroy() {
/* 147 */     this.factory = null;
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
/*     */   public void setConfig(DefinitionsFactoryConfig config, ServletContext servletContext) throws DefinitionsFactoryException {
/* 160 */     ComponentDefinitionsFactory newFactory = createFactoryInstance(config.getFactoryClassname());
/* 161 */     newFactory.initFactory(servletContext, createConfigMap(config));
/* 162 */     this.factory = newFactory;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefinitionsFactoryConfig getConfig() {
/* 171 */     return this.config;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentDefinitionsFactory getInternalFactory() {
/* 180 */     return this.factory;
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
/*     */   protected ComponentDefinitionsFactory createFactoryInstance(String classname) throws DefinitionsFactoryException {
/*     */     try {
/* 195 */       Class factoryClass = TilesUtil.applicationClass(classname);
/* 196 */       Object factory = factoryClass.newInstance();
/* 197 */       return (ComponentDefinitionsFactory)factory;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 201 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Factory class '" + classname + " must implement 'DefinitionsFactory'.", ex);
/*     */     
/*     */     }
/*     */     catch (ClassNotFoundException ex) {
/*     */       
/* 206 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Bad class name '" + classname + "'.", ex);
/*     */     
/*     */     }
/*     */     catch (InstantiationException ex) {
/*     */       
/* 211 */       throw new DefinitionsFactoryException(ex);
/*     */     }
/*     */     catch (IllegalAccessException ex) {
/*     */       
/* 215 */       throw new DefinitionsFactoryException(ex);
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
/*     */   public String toString() {
/* 227 */     return getInternalFactory().toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map createConfigMap(DefinitionsFactoryConfig config) {
/* 238 */     Map map = new HashMap(config.getAttributes());
/*     */     
/* 240 */     map.put("definitions-config", config.getDefinitionConfigFiles());
/* 241 */     map.put("definitions-debug", Integer.toString(config.getDebugLevel()));
/* 242 */     map.put("definitions-parser-details", Integer.toString(config.getParserDebugLevel()));
/* 243 */     map.put("definitions-parser-validate", (new Boolean(config.getParserValidate())).toString());
/*     */     
/* 245 */     if (!"org.apache.struts.tiles.xmlDefinition.I18nFactorySet".equals(config.getFactoryClassname())) {
/* 246 */       map.put("definitions-factory-class", config.getFactoryClassname());
/*     */     }
/* 248 */     return map;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/definition/ComponentDefinitionsFactoryWrapper.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */