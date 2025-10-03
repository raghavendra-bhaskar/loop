/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.Serializable;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.ServletResponse;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.jsp.PageContext;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.tiles.definition.ComponentDefinitionsFactoryWrapper;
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
/*     */ public class TilesUtilImpl
/*     */   implements Serializable
/*     */ {
/*  87 */   protected Log log = LogFactory.getLog(TilesUtil.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String DEFINITIONS_FACTORY = "org.apache.struts.tiles.DEFINITIONS_FACTORY";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doForward(String uri, HttpServletRequest request, HttpServletResponse response, ServletContext servletContext) throws IOException, ServletException {
/* 104 */     request.getRequestDispatcher(uri).forward((ServletRequest)request, (ServletResponse)response);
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
/*     */   public void doInclude(String uri, HttpServletRequest request, HttpServletResponse response, ServletContext servletContext) throws IOException, ServletException {
/* 121 */     request.getRequestDispatcher(uri).include((ServletRequest)request, (ServletResponse)response);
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
/*     */   public static void doInclude(String uri, PageContext pageContext) throws IOException, ServletException {
/* 137 */     pageContext.include(uri);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefinitionsFactory getDefinitionsFactory(ServletRequest request, ServletContext servletContext) {
/* 146 */     return (DefinitionsFactory)servletContext.getAttribute("org.apache.struts.tiles.DEFINITIONS_FACTORY");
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
/*     */   public DefinitionsFactory createDefinitionsFactory(ServletContext servletContext, DefinitionsFactoryConfig factoryConfig) throws DefinitionsFactoryException {
/* 167 */     DefinitionsFactory factory = createDefinitionFactoryInstance(factoryConfig.getFactoryClassname());
/* 168 */     factory.init(factoryConfig, servletContext);
/*     */     
/* 170 */     makeDefinitionsFactoryAccessible(factory, servletContext);
/* 171 */     return factory;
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
/*     */   protected DefinitionsFactory createDefinitionFactoryInstance(String classname) throws DefinitionsFactoryException {
/*     */     try {
/* 188 */       Class factoryClass = applicationClass(classname);
/* 189 */       Object factory = factoryClass.newInstance();
/*     */ 
/*     */ 
/*     */       
/* 193 */       if (factory instanceof ComponentDefinitionsFactory)
/*     */       {
/* 195 */         factory = new ComponentDefinitionsFactoryWrapper((ComponentDefinitionsFactory)factory);
/*     */       }
/* 197 */       return (DefinitionsFactory)factory;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 201 */       throw new DefinitionsFactoryException("Error - createDefinitionsFactory : Factory class '" + classname + " must implement 'TilesDefinitionsFactory'.", ex);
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
/*     */   protected void makeDefinitionsFactoryAccessible(DefinitionsFactory factory, ServletContext servletContext) {
/* 226 */     servletContext.setAttribute("org.apache.struts.tiles.DEFINITIONS_FACTORY", factory);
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
/*     */   public Class applicationClass(String className) throws ClassNotFoundException {
/* 240 */     return RequestUtils.applicationClass(className);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/TilesUtilImpl.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */