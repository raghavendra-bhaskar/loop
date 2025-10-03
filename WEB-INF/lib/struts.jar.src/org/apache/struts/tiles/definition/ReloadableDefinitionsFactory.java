/*     */ package org.apache.struts.tiles.definition;
/*     */ 
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletConfig;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletRequest;
/*     */ import org.apache.struts.tiles.ComponentDefinition;
/*     */ import org.apache.struts.tiles.ComponentDefinitionsFactory;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.FactoryNotFoundException;
/*     */ import org.apache.struts.tiles.TilesUtil;
/*     */ import org.apache.struts.tiles.xmlDefinition.I18nFactorySet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReloadableDefinitionsFactory
/*     */   implements ComponentDefinitionsFactory
/*     */ {
/*     */   protected ComponentDefinitionsFactory factory;
/*     */   protected Map properties;
/*     */   public static final String DEFINITIONS_FACTORY_CLASSNAME = "definitions-factory-class";
/*     */   
/*     */   public ReloadableDefinitionsFactory(ServletContext servletContext, ServletConfig servletConfig) throws DefinitionsFactoryException {
/* 111 */     this.properties = new ServletPropertiesMap(this, servletConfig);
/* 112 */     this.factory = createFactory(servletContext, this.properties);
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
/*     */   public ReloadableDefinitionsFactory(ServletContext servletContext, Map properties) throws DefinitionsFactoryException {
/* 125 */     this.properties = properties;
/* 126 */     this.factory = createFactory(servletContext, properties);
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
/*     */   public ComponentDefinitionsFactory createFactoryFromClassname(ServletContext servletContext, Map properties, String classname) throws DefinitionsFactoryException {
/* 144 */     if (classname == null) {
/* 145 */       return createFactory(servletContext, properties);
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/* 150 */       Class factoryClass = TilesUtil.applicationClass(classname);
/* 151 */       ComponentDefinitionsFactory factory = factoryClass.newInstance();
/* 152 */       factory.initFactory(servletContext, properties);
/* 153 */       return factory;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 157 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Factory class '" + classname + " must implements 'ComponentDefinitionsFactory'.", ex);
/*     */     
/*     */     }
/*     */     catch (ClassNotFoundException ex) {
/*     */       
/* 162 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Bad class name '" + classname + "'.", ex);
/*     */     
/*     */     }
/*     */     catch (InstantiationException ex) {
/*     */       
/* 167 */       throw new DefinitionsFactoryException(ex);
/*     */     }
/*     */     catch (IllegalAccessException ex) {
/*     */       
/* 171 */       throw new DefinitionsFactoryException(ex);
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
/*     */   public ComponentDefinitionsFactory createDefaultFactory(ServletContext servletContext, Map properties) throws DefinitionsFactoryException {
/* 188 */     return (ComponentDefinitionsFactory)new I18nFactorySet(servletContext, properties);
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
/*     */   public ComponentDefinitionsFactory createFactory(ServletContext servletContext, Map properties) throws DefinitionsFactoryException {
/* 203 */     String classname = (String)properties.get("definitions-factory-class");
/* 204 */     if (classname != null) {
/* 205 */       return createFactoryFromClassname(servletContext, properties, classname);
/*     */     }
/* 207 */     return (ComponentDefinitionsFactory)new I18nFactorySet(servletContext, properties);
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
/*     */   public ComponentDefinition getDefinition(String definitionName, ServletRequest request, ServletContext servletContext) throws FactoryNotFoundException, DefinitionsFactoryException {
/* 224 */     return this.factory.getDefinition(definitionName, request, servletContext);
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
/*     */   public void reload(ServletContext servletContext) throws DefinitionsFactoryException {
/* 237 */     ComponentDefinitionsFactory newInstance = createFactory(servletContext, this.properties);
/* 238 */     this.factory = newInstance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentDefinitionsFactory getFactory() {
/* 247 */     return this.factory;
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
/*     */   public void initFactory(ServletContext servletContext, Map properties) throws DefinitionsFactoryException {}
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
/* 270 */     return this.factory.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   class ServletPropertiesMap
/*     */     extends HashMap
/*     */   {
/*     */     private final ReloadableDefinitionsFactory this$0;
/*     */ 
/*     */ 
/*     */     
/*     */     ServletPropertiesMap(ReloadableDefinitionsFactory this$0, ServletConfig config) {
/* 284 */       this.this$0 = this$0;
/*     */ 
/*     */ 
/*     */       
/* 288 */       Enumeration enum = config.getInitParameterNames();
/* 289 */       while (enum.hasMoreElements()) {
/*     */         
/* 291 */         String key = enum.nextElement();
/* 292 */         put((K)key, (V)config.getInitParameter(key));
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/definition/ReloadableDefinitionsFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */