/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.RequestDispatcher;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.ServletResponse;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.action.ActionServlet;
/*     */ import org.apache.struts.upload.MultipartRequestWrapper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ActionComponentServlet
/*     */   extends ActionServlet
/*     */ {
/*     */   private DefinitionsFactory definitionsFactory;
/*     */   
/*     */   public void init() throws ServletException {
/* 104 */     super.init();
/* 105 */     initComponentDefinitionsMapping();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initComponentDefinitionsMapping() throws ServletException {
/*     */     try {
/* 117 */       Class plugInClass = TilesUtil.applicationClass("org.apache.struts.action.PlugIn");
/*     */       
/* 119 */       log("Warning - ActionComponentServlet class: This class is to be used with Struts1.0.x only. Please modify web.xml to use regular ActionServlet class instead in conjugaison with appropriate plugin declared in struts-config.xml.");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 126 */     catch (ClassNotFoundException ex) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 132 */       this.definitionsFactory = DefinitionsUtil.createDefinitionsFactory(getServletContext(), getServletConfig(), true);
/*     */     }
/*     */     catch (DefinitionsFactoryException ex) {
/*     */       
/* 136 */       log("Fail to load Tiles definition factory from ActionComponentServlet", ex);
/* 137 */       throw new ServletException(ex.getMessage(), ex);
/*     */     } 
/* 139 */     log("Tiles definition factory loaded from ActionComponentServlet");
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
/*     */   protected void processActionForward(ActionForward forward, ActionMapping mapping, ActionForm formInstance, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 169 */     if (forward != null) {
/*     */       
/* 171 */       String path = forward.getPath();
/* 172 */       if (forward.getRedirect()) {
/*     */         
/* 174 */         if (path.startsWith("/"))
/* 175 */           path = request.getContextPath() + path; 
/* 176 */         response.sendRedirect(response.encodeRedirectURL(path));
/*     */       }
/*     */       else {
/*     */         
/* 180 */         doForward(path, request, response);
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean processValidate(ActionMapping mapping, ActionForm formInstance, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 212 */     if (formInstance == null)
/* 213 */       return true; 
/* 214 */     if (this.debug >= 1) {
/* 215 */       log(" Validating input form properties");
/*     */     }
/*     */     
/* 218 */     if (request.getParameter("org.apache.struts.taglib.html.CANCEL") != null || request.getParameter("org.apache.struts.taglib.html.CANCEL.x") != null) {
/*     */       
/* 220 */       if (this.debug >= 1)
/* 221 */         log("  Cancelled transaction, no validation"); 
/* 222 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 226 */     if (!mapping.getValidate()) {
/* 227 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 232 */     ActionErrors errors = formInstance.validate(mapping, request);
/* 233 */     if (errors == null || errors.empty()) {
/* 234 */       if (this.debug >= 1)
/* 235 */         log("  No errors detected, accepting input"); 
/* 236 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 240 */     if (formInstance.getMultipartRequestHandler() != null) {
/*     */       
/* 242 */       if (this.debug > 1) {
/* 243 */         log("  Rolling back the multipart request");
/*     */       }
/*     */       
/* 246 */       formInstance.getMultipartRequestHandler().rollback();
/*     */     } 
/*     */ 
/*     */     
/* 250 */     String uri = mapping.getInput();
/* 251 */     if (uri == null) {
/* 252 */       if (this.debug >= 1)
/* 253 */         log("  No input form, but validation returned errors"); 
/* 254 */       response.sendError(500, this.internal.getMessage("noInput", mapping.getPath()));
/*     */ 
/*     */       
/* 257 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 261 */     if (this.debug >= 1)
/* 262 */       log("  Validation error(s), redirecting to: " + uri); 
/* 263 */     request.setAttribute("org.apache.struts.action.ERROR", errors);
/* 264 */     doForward(uri, request, response);
/* 265 */     return false;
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
/*     */   protected boolean processForward(ActionMapping mapping, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 294 */     String forward = mapping.getForward();
/* 295 */     if (forward == null) {
/* 296 */       return true;
/*     */     }
/*     */     
/* 299 */     doForward(forward, request, response);
/* 300 */     return false;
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
/*     */   protected boolean processInclude(ActionMapping mapping, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 329 */     String include = mapping.getInclude();
/* 330 */     if (include == null) {
/* 331 */       return true;
/*     */     }
/*     */     
/* 334 */     doForward(include, request, response);
/* 335 */     return false;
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
/*     */   protected void processForward(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 352 */     doForward(uri, request, response);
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
/*     */   protected void doForward(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 368 */     boolean doInclude = false;
/*     */     
/* 370 */     Controller controller = null;
/* 371 */     ComponentContext tileContext = null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 377 */       tileContext = ComponentContext.getContext((ServletRequest)request);
/* 378 */       doInclude = (tileContext != null);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 383 */       if (this.definitionsFactory != null) {
/*     */         
/* 385 */         ComponentDefinition definition = this.definitionsFactory.getDefinition(uri, (ServletRequest)request, getServletContext());
/* 386 */         if (definition != null) {
/*     */ 
/*     */ 
/*     */           
/* 390 */           uri = definition.getPath();
/* 391 */           controller = definition.getOrCreateController();
/* 392 */           if (tileContext == null) {
/*     */             
/* 394 */             tileContext = new ComponentContext(definition.getAttributes());
/* 395 */             ComponentContext.setContext(tileContext, (ServletRequest)request);
/*     */           } else {
/*     */             
/* 398 */             tileContext.addMissing(definition.getAttributes());
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 403 */       ComponentDefinition componentDefinition = DefinitionsUtil.getActionDefinition((ServletRequest)request);
/* 404 */       if (componentDefinition != null) {
/*     */ 
/*     */ 
/*     */         
/* 408 */         if (componentDefinition.getPath() != null)
/* 409 */           uri = componentDefinition.getPath(); 
/* 410 */         if (componentDefinition.getOrCreateController() != null)
/* 411 */           controller = componentDefinition.getOrCreateController(); 
/* 412 */         if (tileContext == null) {
/*     */           
/* 414 */           tileContext = new ComponentContext(componentDefinition.getAttributes());
/* 415 */           ComponentContext.setContext(tileContext, (ServletRequest)request);
/*     */         } else {
/*     */           
/* 418 */           tileContext.addMissing(componentDefinition.getAttributes());
/*     */         }
/*     */       
/*     */       } 
/*     */     } catch (InstantiationException ex) {
/*     */       
/* 424 */       throw new ServletException("Can't create associated controller", ex);
/*     */     }
/*     */     catch (DefinitionsFactoryException ex) {
/*     */       
/* 428 */       throw new ServletException(ex);
/*     */     } 
/*     */ 
/*     */     
/* 432 */     if (controller != null)
/*     */     {
/* 434 */       controller.perform(tileContext, request, response, getServletContext());
/*     */     }
/*     */ 
/*     */     
/* 438 */     RequestDispatcher rd = getServletContext().getRequestDispatcher(uri);
/* 439 */     if (rd == null) {
/*     */       
/* 441 */       response.sendError(500, this.internal.getMessage("requestDispatcher", uri));
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 447 */     if (request instanceof MultipartRequestWrapper) {
/* 448 */       request = ((MultipartRequestWrapper)request).getRequest();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 453 */     if (doInclude) {
/* 454 */       rd.include((ServletRequest)request, (ServletResponse)response);
/*     */     } else {
/* 456 */       rd.forward((ServletRequest)request, (ServletResponse)response);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/ActionComponentServlet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */