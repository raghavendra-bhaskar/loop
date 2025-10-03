/*      */ package org.apache.struts.action;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.Locale;
/*      */ import javax.servlet.RequestDispatcher;
/*      */ import javax.servlet.ServletContext;
/*      */ import javax.servlet.ServletException;
/*      */ import javax.servlet.ServletRequest;
/*      */ import javax.servlet.ServletResponse;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import javax.servlet.http.HttpServletResponse;
/*      */ import javax.servlet.http.HttpSession;
/*      */ import org.apache.commons.logging.Log;
/*      */ import org.apache.commons.logging.LogFactory;
/*      */ import org.apache.struts.config.ActionConfig;
/*      */ import org.apache.struts.config.ExceptionConfig;
/*      */ import org.apache.struts.config.ForwardConfig;
/*      */ import org.apache.struts.config.ModuleConfig;
/*      */ import org.apache.struts.upload.MultipartRequestWrapper;
/*      */ import org.apache.struts.util.MessageResources;
/*      */ import org.apache.struts.util.RequestUtils;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class RequestProcessor
/*      */ {
/*      */   public static final String INCLUDE_PATH_INFO = "javax.servlet.include.path_info";
/*      */   public static final String INCLUDE_SERVLET_PATH = "javax.servlet.include.servlet_path";
/*  133 */   protected HashMap actions = new HashMap();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  140 */   protected ModuleConfig appConfig = null;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  145 */   protected ModuleConfig moduleConfig = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  151 */   protected static Log log = LogFactory.getLog(RequestProcessor.class);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  157 */   protected ActionServlet servlet = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void destroy() {
/*  168 */     synchronized (this.actions) {
/*  169 */       Iterator actions = this.actions.values().iterator();
/*  170 */       while (actions.hasNext()) {
/*  171 */         Action action = actions.next();
/*  172 */         action.setServlet(null);
/*      */       } 
/*  174 */       this.actions.clear();
/*      */     } 
/*  176 */     this.servlet = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void init(ActionServlet servlet, ModuleConfig moduleConfig) throws ServletException {
/*  192 */     synchronized (this.actions) {
/*  193 */       this.actions.clear();
/*      */     } 
/*  195 */     this.servlet = servlet;
/*  196 */     this.appConfig = moduleConfig;
/*  197 */     this.moduleConfig = moduleConfig;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void process(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/*  217 */     request = processMultipart(request);
/*      */ 
/*      */     
/*  220 */     String path = processPath(request, response);
/*  221 */     if (path == null) {
/*      */       return;
/*      */     }
/*  224 */     if (log.isDebugEnabled()) {
/*  225 */       log.debug("Processing a '" + request.getMethod() + "' for path '" + path + "'");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  230 */     processLocale(request, response);
/*      */ 
/*      */     
/*  233 */     processContent(request, response);
/*  234 */     processNoCache(request, response);
/*      */ 
/*      */     
/*  237 */     if (!processPreprocess(request, response)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  242 */     ActionMapping mapping = processMapping(request, response, path);
/*  243 */     if (mapping == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  248 */     if (!processRoles(request, response, mapping)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  253 */     ActionForm form = processActionForm(request, response, mapping);
/*  254 */     processPopulate(request, response, form, mapping);
/*  255 */     if (!processValidate(request, response, form, mapping)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  260 */     if (!processForward(request, response, mapping)) {
/*      */       return;
/*      */     }
/*  263 */     if (!processInclude(request, response, mapping)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  268 */     Action action = processActionCreate(request, response, mapping);
/*  269 */     if (action == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  274 */     ActionForward forward = processActionPerform(request, response, action, form, mapping);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  279 */     processForwardConfig(request, response, forward);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Action processActionCreate(HttpServletRequest request, HttpServletResponse response, ActionMapping mapping) throws IOException {
/*  303 */     String className = mapping.getType();
/*  304 */     if (log.isDebugEnabled()) {
/*  305 */       log.debug(" Looking for Action instance for class " + className);
/*      */     }
/*      */     
/*  308 */     Action instance = null;
/*  309 */     synchronized (this.actions) {
/*      */ 
/*      */       
/*  312 */       instance = (Action)this.actions.get(className);
/*  313 */       if (instance != null) {
/*  314 */         if (log.isTraceEnabled()) {
/*  315 */           log.trace("  Returning existing Action instance");
/*      */         }
/*  317 */         return instance;
/*      */       } 
/*      */ 
/*      */       
/*  321 */       if (log.isTraceEnabled()) {
/*  322 */         log.trace("  Creating new Action instance");
/*      */       }
/*      */       
/*      */       try {
/*  326 */         instance = (Action)RequestUtils.applicationInstance(className);
/*      */       }
/*      */       catch (Exception e) {
/*      */         
/*  330 */         log.error(getInternal().getMessage("actionCreate", mapping.getPath()), e);
/*      */ 
/*      */ 
/*      */         
/*  334 */         response.sendError(500, getInternal().getMessage("actionCreate", mapping.getPath()));
/*      */ 
/*      */ 
/*      */         
/*  338 */         return null;
/*      */       } 
/*      */       
/*  341 */       instance.setServlet(this.servlet);
/*  342 */       this.actions.put(className, instance);
/*      */     } 
/*      */     
/*  345 */     return instance;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ActionForm processActionForm(HttpServletRequest request, HttpServletResponse response, ActionMapping mapping) {
/*  364 */     ActionForm instance = RequestUtils.createActionForm(request, mapping, this.moduleConfig, this.servlet);
/*      */     
/*  366 */     if (instance == null) {
/*  367 */       return null;
/*      */     }
/*      */ 
/*      */     
/*  371 */     if (log.isDebugEnabled()) {
/*  372 */       log.debug(" Storing ActionForm bean instance in scope '" + mapping.getScope() + "' under attribute key '" + mapping.getAttribute() + "'");
/*      */     }
/*      */ 
/*      */     
/*  376 */     if ("request".equals(mapping.getScope())) {
/*  377 */       request.setAttribute(mapping.getAttribute(), instance);
/*      */     } else {
/*  379 */       HttpSession session = request.getSession();
/*  380 */       session.setAttribute(mapping.getAttribute(), instance);
/*      */     } 
/*  382 */     return instance;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void processActionForward(HttpServletRequest request, HttpServletResponse response, ActionForward forward) throws IOException, ServletException {
/*  407 */     processForwardConfig(request, response, forward);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void processForwardConfig(HttpServletRequest request, HttpServletResponse response, ForwardConfig forward) throws IOException, ServletException {
/*  428 */     if (forward == null) {
/*      */       return;
/*      */     }
/*      */     
/*  432 */     if (log.isDebugEnabled()) {
/*  433 */       log.debug("processForwardConfig(" + forward + ")");
/*      */     }
/*      */     
/*  436 */     String forwardPath = forward.getPath();
/*  437 */     String uri = null;
/*      */ 
/*      */ 
/*      */     
/*  441 */     if (forwardPath.startsWith("/")) {
/*  442 */       uri = RequestUtils.forwardURL(request, forward);
/*      */     } else {
/*  444 */       uri = forwardPath;
/*      */     } 
/*      */     
/*  447 */     if (forward.getRedirect()) {
/*      */       
/*  449 */       if (uri.startsWith("/")) {
/*  450 */         uri = request.getContextPath() + uri;
/*      */       }
/*  452 */       response.sendRedirect(response.encodeRedirectURL(uri));
/*      */     } else {
/*      */       
/*  455 */       doForward(uri, request, response);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ActionForward processActionPerform(HttpServletRequest request, HttpServletResponse response, Action action, ActionForm form, ActionMapping mapping) throws IOException, ServletException {
/*      */     try {
/*  484 */       return action.execute(mapping, form, request, response);
/*      */     } catch (Exception e) {
/*  486 */       return processException(request, response, e, form, mapping);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void processContent(HttpServletRequest request, HttpServletResponse response) {
/*  506 */     String contentType = this.moduleConfig.getControllerConfig().getContentType();
/*  507 */     if (contentType != null) {
/*  508 */       response.setContentType(contentType);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ActionForward processException(HttpServletRequest request, HttpServletResponse response, Exception exception, ActionForm form, ActionMapping mapping) throws IOException, ServletException {
/*  536 */     ExceptionConfig config = mapping.findException(exception.getClass());
/*  537 */     if (config == null) {
/*  538 */       log.warn(getInternal().getMessage("unhandledException", exception.getClass()));
/*      */       
/*  540 */       if (exception instanceof IOException)
/*  541 */         throw (IOException)exception; 
/*  542 */       if (exception instanceof ServletException) {
/*  543 */         throw (ServletException)exception;
/*      */       }
/*  545 */       throw new ServletException(exception);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  551 */       ExceptionHandler handler = (ExceptionHandler)RequestUtils.applicationInstance(config.getHandler());
/*      */       
/*  553 */       return handler.execute(exception, config, mapping, form, request, response);
/*      */     } catch (Exception e) {
/*      */       
/*  556 */       throw new ServletException(e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean processForward(HttpServletRequest request, HttpServletResponse response, ActionMapping mapping) throws IOException, ServletException {
/*  577 */     String forward = mapping.getForward();
/*  578 */     if (forward == null) {
/*  579 */       return true;
/*      */     }
/*      */     
/*  582 */     internalModuleRelativeForward(forward, request, response);
/*  583 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean processInclude(HttpServletRequest request, HttpServletResponse response, ActionMapping mapping) throws IOException, ServletException {
/*  603 */     String include = mapping.getInclude();
/*  604 */     if (include == null) {
/*  605 */       return true;
/*      */     }
/*      */     
/*  608 */     internalModuleRelativeInclude(include, request, response);
/*  609 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void processLocale(HttpServletRequest request, HttpServletResponse response) {
/*  626 */     if (!this.moduleConfig.getControllerConfig().getLocale()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  631 */     HttpSession session = request.getSession();
/*  632 */     if (session.getAttribute("org.apache.struts.action.LOCALE") != null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  637 */     Locale locale = request.getLocale();
/*  638 */     if (locale != null) {
/*  639 */       if (log.isDebugEnabled()) {
/*  640 */         log.debug(" Setting user locale '" + locale + "'");
/*      */       }
/*  642 */       session.setAttribute("org.apache.struts.action.LOCALE", locale);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ActionMapping processMapping(HttpServletRequest request, HttpServletResponse response, String path) throws IOException {
/*  665 */     ActionMapping mapping = (ActionMapping)this.moduleConfig.findActionConfig(path);
/*      */     
/*  667 */     if (mapping != null) {
/*  668 */       request.setAttribute("org.apache.struts.action.mapping.instance", mapping);
/*  669 */       return mapping;
/*      */     } 
/*      */ 
/*      */     
/*  673 */     ActionConfig[] configs = this.moduleConfig.findActionConfigs();
/*  674 */     for (int i = 0; i < configs.length; i++) {
/*  675 */       if (configs[i].getUnknown()) {
/*  676 */         mapping = (ActionMapping)configs[i];
/*  677 */         request.setAttribute("org.apache.struts.action.mapping.instance", mapping);
/*  678 */         return mapping;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  683 */     log.error(getInternal().getMessage("processInvalid", path));
/*  684 */     response.sendError(400, getInternal().getMessage("processInvalid", path));
/*      */ 
/*      */     
/*  687 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected HttpServletRequest processMultipart(HttpServletRequest request) {
/*  700 */     if (!"POST".equalsIgnoreCase(request.getMethod())) {
/*  701 */       return request;
/*      */     }
/*      */     
/*  704 */     String contentType = request.getContentType();
/*  705 */     if (contentType != null && contentType.startsWith("multipart/form-data"))
/*      */     {
/*  707 */       return (HttpServletRequest)new MultipartRequestWrapper(request);
/*      */     }
/*  709 */     return request;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void processNoCache(HttpServletRequest request, HttpServletResponse response) {
/*  727 */     if (this.moduleConfig.getControllerConfig().getNocache()) {
/*  728 */       response.setHeader("Pragma", "No-cache");
/*  729 */       response.setHeader("Cache-Control", "no-cache");
/*  730 */       response.setDateHeader("Expires", 1L);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String processPath(HttpServletRequest request, HttpServletResponse response) throws IOException {
/*  751 */     String path = null;
/*      */ 
/*      */     
/*  754 */     path = (String)request.getAttribute("javax.servlet.include.path_info");
/*  755 */     if (path == null) {
/*  756 */       path = request.getPathInfo();
/*      */     }
/*  758 */     if (path != null && path.length() > 0) {
/*  759 */       return path;
/*      */     }
/*      */ 
/*      */     
/*  763 */     path = (String)request.getAttribute("javax.servlet.include.servlet_path");
/*  764 */     if (path == null) {
/*  765 */       path = request.getServletPath();
/*      */     }
/*  767 */     String prefix = this.moduleConfig.getPrefix();
/*  768 */     if (!path.startsWith(prefix)) {
/*  769 */       log.error(getInternal().getMessage("processPath", request.getRequestURI()));
/*      */       
/*  771 */       response.sendError(400, getInternal().getMessage("processPath", request.getRequestURI()));
/*      */ 
/*      */       
/*  774 */       return null;
/*      */     } 
/*  776 */     path = path.substring(prefix.length());
/*  777 */     int slash = path.lastIndexOf("/");
/*  778 */     int period = path.lastIndexOf(".");
/*  779 */     if (period >= 0 && period > slash) {
/*  780 */       path = path.substring(0, period);
/*      */     }
/*  782 */     return path;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void processPopulate(HttpServletRequest request, HttpServletResponse response, ActionForm form, ActionMapping mapping) throws ServletException {
/*  807 */     if (form == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  812 */     if (log.isDebugEnabled()) {
/*  813 */       log.debug(" Populating bean properties from this request");
/*      */     }
/*  815 */     form.setServlet(this.servlet);
/*  816 */     form.reset(mapping, request);
/*  817 */     if (mapping.getMultipartClass() != null) {
/*  818 */       request.setAttribute("org.apache.struts.action.mapping.multipartclass", mapping.getMultipartClass());
/*      */     }
/*      */     
/*  821 */     RequestUtils.populate(form, mapping.getPrefix(), mapping.getSuffix(), request);
/*      */ 
/*      */ 
/*      */     
/*  825 */     if (request.getParameter("org.apache.struts.taglib.html.CANCEL") != null || request.getParameter("org.apache.struts.taglib.html.CANCEL.x") != null)
/*      */     {
/*  827 */       request.setAttribute("org.apache.struts.action.CANCEL", Boolean.TRUE);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean processPreprocess(HttpServletRequest request, HttpServletResponse response) {
/*  845 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean processRoles(HttpServletRequest request, HttpServletResponse response, ActionMapping mapping) throws IOException, ServletException {
/*  869 */     String[] roles = mapping.getRoleNames();
/*  870 */     if (roles == null || roles.length < 1) {
/*  871 */       return true;
/*      */     }
/*      */ 
/*      */     
/*  875 */     for (int i = 0; i < roles.length; i++) {
/*  876 */       if (request.isUserInRole(roles[i])) {
/*  877 */         if (log.isDebugEnabled()) {
/*  878 */           log.debug(" User '" + request.getRemoteUser() + "' has role '" + roles[i] + "', granting access");
/*      */         }
/*      */         
/*  881 */         return true;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  886 */     if (log.isDebugEnabled()) {
/*  887 */       log.debug(" User '" + request.getRemoteUser() + "' does not have any required role, denying access");
/*      */     }
/*      */     
/*  890 */     response.sendError(400, getInternal().getMessage("notAuthorized", mapping.getPath()));
/*      */ 
/*      */     
/*  893 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean processValidate(HttpServletRequest request, HttpServletResponse response, ActionForm form, ActionMapping mapping) throws IOException, ServletException {
/*  921 */     if (form == null) {
/*  922 */       return true;
/*      */     }
/*      */ 
/*      */     
/*  926 */     if (request.getAttribute("org.apache.struts.action.CANCEL") != null) {
/*  927 */       if (log.isDebugEnabled()) {
/*  928 */         log.debug(" Cancelled transaction, skipping validation");
/*      */       }
/*  930 */       return true;
/*      */     } 
/*      */ 
/*      */     
/*  934 */     if (!mapping.getValidate()) {
/*  935 */       return true;
/*      */     }
/*      */ 
/*      */     
/*  939 */     if (log.isDebugEnabled()) {
/*  940 */       log.debug(" Validating input form properties");
/*      */     }
/*  942 */     ActionErrors errors = form.validate(mapping, request);
/*  943 */     if (errors == null || errors.isEmpty()) {
/*  944 */       if (log.isTraceEnabled()) {
/*  945 */         log.trace("  No errors detected, accepting input");
/*      */       }
/*  947 */       return true;
/*      */     } 
/*      */ 
/*      */     
/*  951 */     if (form.getMultipartRequestHandler() != null) {
/*  952 */       if (log.isTraceEnabled()) {
/*  953 */         log.trace("  Rolling back multipart request");
/*      */       }
/*  955 */       form.getMultipartRequestHandler().rollback();
/*      */     } 
/*      */ 
/*      */     
/*  959 */     String input = mapping.getInput();
/*  960 */     if (input == null) {
/*  961 */       if (log.isTraceEnabled()) {
/*  962 */         log.trace("  Validation failed but no input form available");
/*      */       }
/*  964 */       response.sendError(500, getInternal().getMessage("noInput", mapping.getPath()));
/*      */ 
/*      */       
/*  967 */       return false;
/*      */     } 
/*      */ 
/*      */     
/*  971 */     if (log.isDebugEnabled()) {
/*  972 */       log.debug(" Validation failed, returning to '" + input + "'");
/*      */     }
/*  974 */     request.setAttribute("org.apache.struts.action.ERROR", errors);
/*      */     
/*  976 */     if (this.moduleConfig.getControllerConfig().getInputForward()) {
/*  977 */       ForwardConfig forward = mapping.findForward(input);
/*  978 */       processForwardConfig(request, response, forward);
/*      */     } else {
/*  980 */       internalModuleRelativeForward(input, request, response);
/*      */     } 
/*      */     
/*  983 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void internalModuleRelativeForward(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 1005 */     uri = this.moduleConfig.getPrefix() + uri;
/*      */ 
/*      */ 
/*      */     
/* 1009 */     if (log.isDebugEnabled()) {
/* 1010 */       log.debug(" Delegating via forward to '" + uri + "'");
/*      */     }
/* 1012 */     doForward(uri, request, response);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void internalModuleRelativeInclude(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 1033 */     uri = this.moduleConfig.getPrefix() + uri;
/*      */ 
/*      */ 
/*      */     
/* 1037 */     if (log.isDebugEnabled()) {
/* 1038 */       log.debug(" Delegating via include to '" + uri + "'");
/*      */     }
/* 1040 */     doInclude(uri, request, response);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void doForward(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 1058 */     if (request instanceof MultipartRequestWrapper) {
/* 1059 */       request = ((MultipartRequestWrapper)request).getRequest();
/*      */     }
/*      */     
/* 1062 */     RequestDispatcher rd = getServletContext().getRequestDispatcher(uri);
/* 1063 */     if (rd == null) {
/* 1064 */       response.sendError(500, getInternal().getMessage("requestDispatcher", uri));
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1069 */     rd.forward((ServletRequest)request, (ServletResponse)response);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void doInclude(String uri, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 1088 */     if (request instanceof MultipartRequestWrapper) {
/* 1089 */       request = ((MultipartRequestWrapper)request).getRequest();
/*      */     }
/*      */     
/* 1092 */     RequestDispatcher rd = getServletContext().getRequestDispatcher(uri);
/* 1093 */     if (rd == null) {
/* 1094 */       response.sendError(500, getInternal().getMessage("requestDispatcher", uri));
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1099 */     rd.include((ServletRequest)request, (ServletResponse)response);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDebug() {
/* 1115 */     return this.servlet.getDebug();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected MessageResources getInternal() {
/* 1126 */     return this.servlet.getInternal();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ServletContext getServletContext() {
/* 1136 */     return this.servlet.getServletContext();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void log(String message) {
/* 1148 */     this.servlet.log(message);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void log(String message, Throwable exception) {
/* 1162 */     this.servlet.log(message, exception);
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/RequestProcessor.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */