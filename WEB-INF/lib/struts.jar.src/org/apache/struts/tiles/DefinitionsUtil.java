/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletConfig;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.jsp.PageContext;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.taglib.tiles.ComponentConstants;
/*     */ import org.apache.struts.tiles.definition.ComponentDefinitionsFactoryWrapper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DefinitionsUtil
/*     */   extends TilesUtil
/*     */   implements ComponentConstants
/*     */ {
/*  90 */   protected static Log log = LogFactory.getLog(DefinitionsUtil.class);
/*     */ 
/*     */   
/*  93 */   public static int userDebugLevel = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int NO_DEBUG = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String INSTANCES_CONFIG_USER_DEBUG_LEVEL = "instances-debug";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String DEFINITIONS_CONFIG_USER_DEBUG_LEVEL = "definitions-debug";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String DEFINITIONS_FACTORY_CLASSNAME = "definitions-factory-class";
/*     */ 
/*     */   
/*     */   public static final String DEFINITIONS_FACTORY = "org.apache.struts.tiles.DEFINITIONS_FACTORY";
/*     */ 
/*     */   
/*     */   public static final String ACTION_DEFINITION = "org.apache.struts.tiles.ACTION_DEFINITION";
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setUserDebugLevel(int level) {
/* 120 */     userDebugLevel = level;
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
/*     */   public static void initUserDebugLevel(ServletConfig servletConfig) {
/*     */     try {
/* 133 */       String str = servletConfig.getInitParameter("definitions-debug");
/* 134 */       if (str == null)
/*     */       {
/* 136 */         str = servletConfig.getInitParameter("instances-debug");
/*     */       }
/* 138 */       if (str != null) {
/*     */         
/* 140 */         int level = Integer.parseInt(str);
/* 141 */         setUserDebugLevel(level);
/* 142 */         if (userDebugLevel > 1) {
/* 143 */           log.debug("Component Definitions debug level = " + userDebugLevel);
/*     */         }
/*     */       } 
/*     */     } catch (Exception ex) {
/*     */       
/* 148 */       log.debug("Set user level fail");
/* 149 */       ex.printStackTrace();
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
/*     */   public static DefinitionsFactory createDefinitionsFactory(ServletContext servletContext, Map properties, String classname) throws DefinitionsFactoryException {
/* 168 */     DefinitionsFactoryConfig factoryConfig = new DefinitionsFactoryConfig();
/*     */ 
/*     */     
/*     */     try {
/* 172 */       factoryConfig.populate(properties);
/*     */     }
/*     */     catch (Exception ex) {
/*     */       
/* 176 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Can't populate config object from properties map", ex);
/*     */     } 
/*     */     
/* 179 */     if (classname != null) {
/* 180 */       factoryConfig.setFactoryClassname(classname);
/*     */     }
/* 182 */     return TilesUtil.createDefinitionsFactory(servletContext, factoryConfig);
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
/*     */   public static DefinitionsFactory createDefinitionsFactory(ServletContext servletContext, Map properties) throws DefinitionsFactoryException {
/* 195 */     return createDefinitionsFactory(servletContext, properties, (String)null);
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
/*     */   public static DefinitionsFactory createDefinitionsFactory(ServletContext servletContext, ServletConfig servletConfig) throws DefinitionsFactoryException {
/* 214 */     DefinitionsFactoryConfig factoryConfig = readFactoryConfig(servletConfig);
/*     */     
/* 216 */     return TilesUtil.createDefinitionsFactory(servletContext, factoryConfig);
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
/*     */   public static DefinitionsFactory createDefinitionsFactory(ServletContext servletContext, ServletConfig servletConfig, boolean checkIfExist) throws DefinitionsFactoryException {
/* 241 */     if (checkIfExist) {
/*     */ 
/*     */       
/* 244 */       DefinitionsFactory factory = getDefinitionsFactory(servletContext);
/* 245 */       if (factory != null) {
/* 246 */         return factory;
/*     */       }
/*     */     } 
/* 249 */     return createDefinitionsFactory(servletContext, servletConfig);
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
/*     */   public static DefinitionsFactory createDefinitionFactoryInstance(String classname) throws DefinitionsFactoryException {
/*     */     try {
/* 266 */       Class factoryClass = TilesUtil.applicationClass(classname);
/* 267 */       Object factory = factoryClass.newInstance();
/*     */ 
/*     */       
/* 270 */       if (factory instanceof ComponentDefinitionsFactory)
/*     */       {
/* 272 */         factory = new ComponentDefinitionsFactoryWrapper((ComponentDefinitionsFactory)factory);
/*     */       }
/* 274 */       return (DefinitionsFactory)factory;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 278 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Factory class '" + classname + " must implements 'TilesDefinitionsFactory'.", ex);
/*     */     
/*     */     }
/*     */     catch (ClassNotFoundException ex) {
/*     */       
/* 283 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Bad class name '" + classname + "'.", ex);
/*     */     
/*     */     }
/*     */     catch (InstantiationException ex) {
/*     */       
/* 288 */       throw new DefinitionsFactoryException(ex);
/*     */     }
/*     */     catch (IllegalAccessException ex) {
/*     */       
/* 292 */       throw new DefinitionsFactoryException(ex);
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
/*     */   protected static void setDefinitionsFactory(ComponentDefinitionsFactory factory, ServletContext servletContext) {
/* 305 */     servletContext.setAttribute("org.apache.struts.tiles.DEFINITIONS_FACTORY", factory);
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
/*     */   public static ComponentDefinition getDefinition(String definitionName, PageContext pageContext) throws FactoryNotFoundException, DefinitionsFactoryException {
/* 322 */     return TilesUtil.getDefinition(definitionName, pageContext.getRequest(), pageContext.getServletContext());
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
/*     */   public static DefinitionsFactory getDefinitionsFactory(ServletContext servletContext) {
/* 335 */     return (DefinitionsFactory)servletContext.getAttribute("org.apache.struts.tiles.DEFINITIONS_FACTORY");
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
/*     */   public static void makeDefinitionsFactoryAccessible(DefinitionsFactory factory, ServletContext servletContext) {
/* 348 */     servletContext.setAttribute("org.apache.struts.tiles.DEFINITIONS_FACTORY", factory);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ComponentDefinition getActionDefinition(ServletRequest request) {
/* 357 */     return (ComponentDefinition)request.getAttribute("org.apache.struts.tiles.ACTION_DEFINITION");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setActionDefinition(ServletRequest request, ComponentDefinition definition) {
/* 366 */     request.setAttribute("org.apache.struts.tiles.ACTION_DEFINITION", definition);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void removeActionDefinition(ServletRequest request, ComponentDefinition definition) {
/* 375 */     request.removeAttribute("org.apache.struts.tiles.ACTION_DEFINITION");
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
/*     */   public static void populateDefinitionsFactoryConfig(DefinitionsFactoryConfig factoryConfig, ServletConfig servletConfig) throws IllegalAccessException, InvocationTargetException {
/* 392 */     Map properties = new ServletPropertiesMap(servletConfig);
/* 393 */     factoryConfig.populate(properties);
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
/*     */   protected static DefinitionsFactoryConfig readFactoryConfig(ServletConfig servletConfig) throws DefinitionsFactoryException {
/* 408 */     DefinitionsFactoryConfig factoryConfig = new DefinitionsFactoryConfig();
/*     */ 
/*     */     
/*     */     try {
/* 412 */       populateDefinitionsFactoryConfig(factoryConfig, servletConfig);
/*     */     }
/*     */     catch (Exception ex) {
/*     */       
/* 416 */       ex.printStackTrace();
/* 417 */       throw new DefinitionsFactoryException("Can't populate DefinitionsFactoryConfig class from 'web.xml'.", ex);
/*     */     } 
/* 419 */     return factoryConfig;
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
/*     */   static class ServletPropertiesMap
/*     */     extends HashMap
/*     */   {
/*     */     ServletPropertiesMap(ServletConfig config) {
/* 437 */       Enumeration enum = config.getInitParameterNames();
/* 438 */       while (enum.hasMoreElements()) {
/*     */         
/* 440 */         String key = enum.nextElement();
/* 441 */         put((K)key, (V)config.getInitParameter(key));
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/DefinitionsUtil.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */