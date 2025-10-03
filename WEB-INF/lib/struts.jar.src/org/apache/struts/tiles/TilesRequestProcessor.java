/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.action.ActionServlet;
/*     */ import org.apache.struts.action.RequestProcessor;
/*     */ import org.apache.struts.config.ForwardConfig;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TilesRequestProcessor
/*     */   extends RequestProcessor
/*     */ {
/*     */   protected DefinitionsFactory definitionsFactory;
/* 103 */   protected static Log log = LogFactory.getLog(TilesRequestProcessor.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(ActionServlet servlet, ModuleConfig moduleConfig) throws ServletException {
/* 115 */     super.init(servlet, moduleConfig);
/* 116 */     initDefinitionsMapping();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDefinitionsMapping() throws ServletException {
/* 126 */     this.definitionsFactory = ((TilesUtilStrutsImpl)TilesUtil.getTilesUtil()).getDefinitionsFactory(getServletContext(), this.moduleConfig);
/* 127 */     if (this.definitionsFactory == null) {
/*     */       
/* 129 */       if (log.isInfoEnabled())
/*     */       {
/* 131 */         log.info("Definition Factory not found for module '" + this.moduleConfig.getPrefix() + "'. " + "Have you declared the appropriate plugin in struts-config.xml ?");
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 137 */     if (log.isInfoEnabled())
/*     */     {
/* 139 */       log.info("Tiles definition factory found for request processor '" + this.moduleConfig.getPrefix() + "'.");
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
/*     */ 
/*     */   
/*     */   protected boolean processTilesDefinition(String definitionName, boolean contextRelative, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 161 */     boolean doInclude = false;
/*     */     
/* 163 */     Controller controller = null;
/*     */     
/* 165 */     String uri = null;
/* 166 */     ComponentContext tileContext = null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 172 */       tileContext = ComponentContext.getContext((ServletRequest)request);
/* 173 */       doInclude = (tileContext != null);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 178 */       if (this.definitionsFactory != null) {
/*     */         
/* 180 */         ComponentDefinition definition = this.definitionsFactory.getDefinition(definitionName, (ServletRequest)request, getServletContext());
/* 181 */         if (definition != null) {
/*     */ 
/*     */ 
/*     */           
/* 185 */           uri = definition.getPath();
/* 186 */           controller = definition.getOrCreateController();
/* 187 */           if (tileContext == null) {
/*     */             
/* 189 */             tileContext = new ComponentContext(definition.getAttributes());
/* 190 */             ComponentContext.setContext(tileContext, (ServletRequest)request);
/*     */           } else {
/*     */             
/* 193 */             tileContext.addMissing(definition.getAttributes());
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 199 */       ComponentDefinition componentDefinition = DefinitionsUtil.getActionDefinition((ServletRequest)request);
/* 200 */       if (componentDefinition != null)
/*     */       {
/*     */ 
/*     */         
/* 204 */         if (componentDefinition.getPath() != null) {
/* 205 */           uri = componentDefinition.getPath();
/*     */         }
/* 207 */         if (componentDefinition.getOrCreateController() != null) {
/* 208 */           controller = componentDefinition.getOrCreateController();
/*     */         }
/* 210 */         if (tileContext == null) {
/*     */           
/* 212 */           tileContext = new ComponentContext(componentDefinition.getAttributes());
/* 213 */           ComponentContext.setContext(tileContext, (ServletRequest)request);
/*     */         } else {
/*     */           
/* 216 */           tileContext.addMissing(componentDefinition.getAttributes());
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     } catch (InstantiationException ex) {
/*     */       
/* 223 */       if (log.isErrorEnabled())
/*     */       {
/* 225 */         log.error("Can't create associated controller", ex);
/*     */       }
/* 227 */       throw new ServletException("Can't create associated controller", ex);
/*     */     }
/*     */     catch (DefinitionsFactoryException ex) {
/*     */       
/* 231 */       throw new ServletException(ex);
/*     */     } 
/*     */ 
/*     */     
/* 235 */     if (uri == null) {
/* 236 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 241 */     if (controller != null)
/*     */     {
/* 243 */       controller.perform(tileContext, request, response, getServletContext());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 248 */     if (log.isDebugEnabled()) {
/* 249 */       log.debug("uri=" + uri + " doInclude=" + doInclude);
/*     */     }
/* 251 */     if (doInclude) {
/* 252 */       doInclude(uri, request, response);
/*     */     } else {
/* 254 */       doForward(uri, request, response);
/*     */     } 
/*     */     
/* 257 */     return true;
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
/*     */   protected void doForward(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 271 */     if (response.isCommitted()) {
/* 272 */       doInclude(uri, request, response);
/*     */     } else {
/* 274 */       super.doForward(uri, request, response);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void processForwardConfig(HttpServletRequest request, HttpServletResponse response, ForwardConfig forward) throws IOException, ServletException {
/* 298 */     if (forward == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 303 */     if (log.isDebugEnabled()) {
/* 304 */       log.debug("processForwardConfig(" + forward.getPath() + ", " + forward.getContextRelative() + ")");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 309 */     if (processTilesDefinition(forward.getPath(), forward.getContextRelative(), request, response)) {
/*     */       
/* 311 */       if (log.isDebugEnabled()) {
/* 312 */         log.debug("  '" + forward.getPath() + "' - processed as definition");
/*     */       }
/*     */       return;
/*     */     } 
/* 316 */     if (log.isDebugEnabled()) {
/* 317 */       log.debug("  '" + forward.getPath() + "' - processed as uri");
/*     */     }
/*     */     
/* 320 */     super.processForwardConfig(request, response, forward);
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
/*     */   protected void internalModuleRelativeForward(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 341 */     if (processTilesDefinition(uri, false, request, response)) {
/*     */       return;
/*     */     }
/*     */     
/* 345 */     super.internalModuleRelativeForward(uri, request, response);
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
/*     */   protected void internalModuleRelativeInclude(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 363 */     if (processTilesDefinition(uri, false, request, response)) {
/*     */       return;
/*     */     }
/*     */     
/* 367 */     super.internalModuleRelativeInclude(uri, request, response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefinitionsFactory getDefinitionsFactory() {
/* 375 */     return this.definitionsFactory;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/TilesRequestProcessor.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */