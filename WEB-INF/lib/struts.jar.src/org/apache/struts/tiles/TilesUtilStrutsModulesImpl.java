/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.ServletResponse;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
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
/*     */ public class TilesUtilStrutsModulesImpl
/*     */   extends TilesUtilStrutsImpl
/*     */ {
/*     */   public void doForward(String uri, HttpServletRequest request, HttpServletResponse response, ServletContext servletContext) throws IOException, ServletException {
/* 105 */     request.getRequestDispatcher(uri).forward((ServletRequest)request, (ServletResponse)response);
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
/* 122 */     request.getRequestDispatcher(uri).include((ServletRequest)request, (ServletResponse)response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefinitionsFactory getDefinitionsFactory(ServletRequest request, ServletContext servletContext) {
/* 133 */     return getDefinitionsFactory(servletContext, getModuleConfig((HttpServletRequest)request, servletContext));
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
/*     */   public DefinitionsFactory getDefinitionsFactory(ServletContext servletContext, ModuleConfig moduleConfig) {
/* 145 */     return (DefinitionsFactory)servletContext.getAttribute("org.apache.struts.tiles.DEFINITIONS_FACTORY" + moduleConfig.getPrefix());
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
/*     */   protected void makeDefinitionsFactoryAccessible(DefinitionsFactory factory, ServletContext servletContext) {
/* 180 */     String prefix = factory.getConfig().getFactoryName();
/* 181 */     servletContext.setAttribute("org.apache.struts.tiles.DEFINITIONS_FACTORY" + prefix, factory);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected TilesRequestProcessor getRequestProcessor(HttpServletRequest request, ServletContext servletContext) {
/* 192 */     ModuleConfig moduleConfig = getModuleConfig(request, servletContext);
/* 193 */     return (TilesRequestProcessor)servletContext.getAttribute("org.apache.struts.action.REQUEST_PROCESSOR" + moduleConfig.getPrefix());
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
/*     */   protected ModuleConfig getModuleConfig(HttpServletRequest request, ServletContext servletContext) {
/* 207 */     ModuleConfig moduleConfig = RequestUtils.getRequestModuleConfig(request);
/* 208 */     if (moduleConfig == null) {
/*     */ 
/*     */       
/* 211 */       RequestUtils.selectModule(request, servletContext);
/* 212 */       moduleConfig = RequestUtils.getRequestModuleConfig(request);
/*     */     } 
/*     */     
/* 215 */     return moduleConfig;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/TilesUtilStrutsModulesImpl.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */