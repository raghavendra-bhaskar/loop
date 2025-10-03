/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.Locale;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.http.HttpSession;
/*     */ import javax.sql.DataSource;
/*     */ import org.apache.struts.action.ActionError;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionFormBean;
/*     */ import org.apache.struts.action.ActionFormBeans;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionForwards;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.action.ActionMappings;
/*     */ import org.apache.struts.action.ActionMessages;
/*     */ import org.apache.struts.upload.MultipartRequestWrapper;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConfigHelper
/*     */   implements ConfigHelperInterface
/*     */ {
/* 123 */   private ServletContext application = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setApplication(ServletContext application) {
/* 130 */     this.application = application;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 136 */   private HttpSession session = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSession(HttpSession session) {
/* 142 */     this.session = session;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 148 */   private HttpServletRequest request = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRequest(HttpServletRequest request) {
/* 155 */     this.request = request;
/* 156 */     if (this.request == null) {
/* 157 */       setSession(null);
/*     */     } else {
/* 159 */       setSession(this.request.getSession());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 165 */   private HttpServletResponse response = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setResponse(HttpServletResponse response) {
/* 172 */     this.response = response;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 178 */   private ActionForward forward = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setForward(ActionForward forward) {
/* 184 */     this.forward = forward;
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
/*     */   public void setResources(ServletContext application, HttpServletRequest request, HttpServletResponse response) {
/* 205 */     setApplication(application);
/* 206 */     setRequest(request);
/* 207 */     setResponse(response);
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
/*     */   public DataSource getDataSource() {
/* 220 */     if (this.application == null)
/* 221 */       return null; 
/* 222 */     return (DataSource)this.application.getAttribute("org.apache.struts.action.DATA_SOURCE");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionMessages getActionMessages() {
/* 228 */     if (this.application == null)
/* 229 */       return null; 
/* 230 */     return (ActionMessages)this.application.getAttribute("org.apache.struts.action.ACTION_MESSAGE");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionFormBeans getActionFormBeans() {
/* 240 */     if (this.application == null) {
/* 241 */       return null;
/*     */     }
/* 243 */     return (ActionFormBeans)this.application.getAttribute("org.apache.struts.action.FORM_BEANS");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionForwards getActionForwards() {
/* 253 */     if (this.application == null) {
/* 254 */       return null;
/*     */     }
/* 256 */     return (ActionForwards)this.application.getAttribute("org.apache.struts.action.FORWARDS");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionMappings getActionMappings() {
/* 267 */     if (this.application == null) {
/* 268 */       return null;
/*     */     }
/* 270 */     return (ActionMappings)this.application.getAttribute("org.apache.struts.action.MAPPINGS");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MessageResources getMessageResources() {
/* 278 */     if (this.application == null) {
/* 279 */       return null;
/*     */     }
/* 281 */     return (MessageResources)this.application.getAttribute("org.apache.struts.action.MESSAGE");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getServletMapping() {
/* 292 */     if (this.application == null) {
/* 293 */       return null;
/*     */     }
/* 295 */     return (String)this.application.getAttribute("org.apache.struts.action.SERVLET_MAPPING");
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
/*     */   public Locale getLocale() {
/* 309 */     Locale locale = null;
/*     */     
/* 311 */     if (this.session != null) {
/* 312 */       locale = (Locale)this.session.getAttribute("org.apache.struts.action.LOCALE");
/*     */     }
/*     */     
/* 315 */     if (locale == null && this.request != null) {
/* 316 */       locale = this.request.getLocale();
/*     */     }
/*     */     
/* 319 */     return locale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getToken() {
/* 327 */     if (this.session == null) {
/* 328 */       return null;
/*     */     }
/* 330 */     return (String)this.session.getAttribute("org.apache.struts.action.TOKEN");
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
/*     */   public ActionErrors getActionErrors() {
/* 342 */     if (this.request == null) {
/* 343 */       return null;
/*     */     }
/* 345 */     return (ActionErrors)this.request.getAttribute("org.apache.struts.action.ERROR");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Throwable getException() {
/* 356 */     if (this.request == null) {
/* 357 */       return null;
/*     */     }
/* 359 */     return (Throwable)this.request.getAttribute("org.apache.struts.action.EXCEPTION");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MultipartRequestWrapper getMultipartRequestWrapper() {
/* 368 */     if (this.request == null) {
/* 369 */       return null;
/*     */     }
/* 371 */     return (MultipartRequestWrapper)this.request.getAttribute("org.apache.struts.action.mapping.multipartclass");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionMapping getMapping() {
/* 380 */     if (this.request == null) {
/* 381 */       return null;
/*     */     }
/* 383 */     return (ActionMapping)this.request.getAttribute("org.apache.struts.action.mapping.instance");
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
/*     */   public boolean isMessage(String key) {
/* 398 */     MessageResources resources = getMessageResources();
/*     */     
/* 400 */     if (resources == null) {
/* 401 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 405 */     return resources.isPresent(getLocale(), key);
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
/*     */   public ActionForm getActionForm() {
/* 418 */     ActionMapping mapping = getMapping();
/* 419 */     if (mapping == null) {
/* 420 */       return null;
/*     */     }
/*     */     
/* 423 */     String attribute = mapping.getAttribute();
/* 424 */     if (attribute == null) {
/* 425 */       return null;
/*     */     }
/*     */     
/* 428 */     ActionForm instance = null;
/* 429 */     if ("request".equals(mapping.getScope())) {
/* 430 */       instance = (ActionForm)this.request.getAttribute(attribute);
/*     */     } else {
/* 432 */       instance = (ActionForm)this.session.getAttribute(attribute);
/*     */     } 
/*     */     
/* 435 */     return instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionFormBean getFormBean(String name) {
/* 446 */     ActionFormBeans formBeans = getActionFormBeans();
/*     */     
/* 448 */     if (formBeans == null)
/* 449 */       return null; 
/* 450 */     return formBeans.findFormBean(name);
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
/*     */   public ActionForward getActionForward(String name) {
/* 462 */     ActionForwards forwards = getActionForwards();
/*     */     
/* 464 */     if (forwards == null)
/* 465 */       return null; 
/* 466 */     return forwards.findForward(name);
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
/*     */   public ActionMapping getActionMapping(String path) {
/* 478 */     ActionMappings mappings = getActionMappings();
/*     */     
/* 480 */     if (mappings == null)
/* 481 */       return null; 
/* 482 */     return mappings.findMapping(path);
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
/*     */   public String getActionMappingName(String action) {
/* 499 */     String value = action;
/* 500 */     int question = action.indexOf("?");
/* 501 */     if (question >= 0)
/* 502 */       value = value.substring(0, question); 
/* 503 */     int slash = value.lastIndexOf("/");
/* 504 */     int period = value.lastIndexOf(".");
/* 505 */     if (period >= 0 && period > slash)
/* 506 */       value = value.substring(0, period); 
/* 507 */     if (value.startsWith("/")) {
/* 508 */       return value;
/*     */     }
/* 510 */     return "/" + value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getActionMappingURL(String action) {
/* 519 */     StringBuffer value = new StringBuffer(this.request.getContextPath());
/*     */ 
/*     */     
/* 522 */     String servletMapping = getServletMapping();
/*     */     
/* 524 */     if (servletMapping != null) {
/* 525 */       String queryString = null;
/* 526 */       int question = action.indexOf("?");
/* 527 */       if (question >= 0)
/* 528 */         queryString = action.substring(question); 
/* 529 */       String actionMapping = getActionMappingName(action);
/* 530 */       if (servletMapping.startsWith("*.")) {
/* 531 */         value.append(actionMapping);
/* 532 */         value.append(servletMapping.substring(1));
/* 533 */       } else if (servletMapping.endsWith("/*")) {
/* 534 */         value.append(servletMapping.substring(0, servletMapping.length() - 2));
/* 535 */         value.append(actionMapping);
/*     */       } 
/* 537 */       if (queryString != null) {
/* 538 */         value.append(queryString);
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 544 */       if (!action.startsWith("/"))
/* 545 */         value.append("/"); 
/* 546 */       value.append(action);
/*     */     } 
/*     */ 
/*     */     
/* 550 */     return value.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEncodeURL(String url) {
/* 559 */     if (this.session != null && this.response != null) {
/*     */       
/* 561 */       boolean redirect = false;
/* 562 */       if (this.forward != null) {
/* 563 */         redirect = this.forward.getRedirect();
/*     */       }
/* 565 */       if (redirect) {
/* 566 */         return this.response.encodeRedirectURL(url);
/*     */       }
/* 568 */       return this.response.encodeURL(url);
/*     */     } 
/* 570 */     return url;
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
/*     */   public String getOrigRef() {
/* 582 */     if (this.request == null) {
/* 583 */       return null;
/*     */     }
/* 585 */     StringBuffer result = new StringBuffer();
/* 586 */     result.append(this.request.getScheme());
/* 587 */     result.append("://");
/* 588 */     result.append(this.request.getServerName());
/* 589 */     if (!"http".equals(this.request.getScheme()) || 80 != this.request.getServerPort())
/*     */     {
/* 591 */       if (!"https".equals(this.request.getScheme()) || 443 != this.request.getServerPort()) {
/*     */ 
/*     */         
/* 594 */         result.append(":");
/* 595 */         result.append(this.request.getServerPort());
/*     */       }  } 
/* 597 */     result.append(this.request.getRequestURI());
/*     */     
/* 599 */     return result.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBaseRef() {
/* 607 */     if (this.request == null) {
/* 608 */       return null;
/*     */     }
/* 610 */     StringBuffer result = new StringBuffer();
/* 611 */     result.append(this.request.getScheme());
/* 612 */     result.append("://");
/* 613 */     result.append(this.request.getServerName());
/* 614 */     if (!"http".equals(this.request.getScheme()) || 80 != this.request.getServerPort())
/*     */     {
/* 616 */       if (!"https".equals(this.request.getScheme()) || 443 != this.request.getServerPort()) {
/*     */ 
/*     */         
/* 619 */         result.append(":");
/* 620 */         result.append(this.request.getServerPort());
/*     */       }  } 
/* 622 */     String path = null;
/* 623 */     if (this.forward == null) {
/* 624 */       path = this.request.getRequestURI();
/*     */     } else {
/* 626 */       path = this.request.getContextPath() + this.forward.getPath();
/* 627 */     }  result.append(path);
/*     */     
/* 629 */     return result.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLink(String name) {
/* 640 */     ActionForward forward = getActionForward(name);
/* 641 */     if (forward == null) {
/* 642 */       return null;
/*     */     }
/* 644 */     StringBuffer path = new StringBuffer(this.request.getContextPath());
/* 645 */     path.append(forward.getPath());
/*     */ 
/*     */ 
/*     */     
/* 649 */     return getEncodeURL(path.toString());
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
/*     */   public String getMessage(String key) {
/* 661 */     MessageResources resources = getMessageResources();
/* 662 */     if (resources == null)
/* 663 */       return null; 
/* 664 */     return resources.getMessage(getLocale(), key);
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
/*     */   public String getMessage(String key, Object[] args) {
/* 676 */     MessageResources resources = getMessageResources();
/*     */     
/* 678 */     if (resources == null) {
/* 679 */       return null;
/*     */     }
/*     */     
/* 682 */     if (args == null) {
/* 683 */       return resources.getMessage(getLocale(), key);
/*     */     }
/* 685 */     return resources.getMessage(getLocale(), key, args);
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
/*     */   public String getAction(String path) {
/* 697 */     return getEncodeURL(getActionMappingURL(path));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getErrorSize() {
/* 706 */     ActionErrors actionErrors = getActionErrors();
/*     */     
/* 708 */     if (actionErrors == null) {
/* 709 */       return 0;
/*     */     }
/* 711 */     return actionErrors.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getErrorsEmpty() {
/* 719 */     ActionErrors actionErrors = getActionErrors();
/*     */     
/* 721 */     if (actionErrors == null) {
/* 722 */       return false;
/*     */     }
/* 724 */     return actionErrors.isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator getErrors() {
/* 732 */     ActionErrors actionErrors = getActionErrors();
/*     */     
/* 734 */     if (actionErrors == null) {
/* 735 */       return null;
/*     */     }
/* 737 */     return actionErrors.get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator getErrors(String property) {
/* 747 */     ActionErrors actionErrors = getActionErrors();
/*     */     
/* 749 */     if (actionErrors == null) {
/* 750 */       return null;
/*     */     }
/* 752 */     return actionErrors.get(property);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getErrorSize(String property) {
/* 762 */     ActionErrors actionErrors = getActionErrors();
/*     */     
/* 764 */     if (actionErrors == null) {
/* 765 */       return 0;
/*     */     }
/* 767 */     return actionErrors.size(property);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getErrorOutput(String property) {
/* 777 */     ActionErrors errors = getActionErrors();
/*     */     
/* 779 */     if (errors == null || errors.isEmpty()) {
/* 780 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 784 */     boolean headerPresent = isMessage("errors.header");
/* 785 */     boolean footerPresent = isMessage("errors.footer");
/*     */ 
/*     */     
/* 788 */     StringBuffer results = new StringBuffer();
/* 789 */     String message = null;
/* 790 */     if (headerPresent)
/* 791 */       message = getMessage("errors.header"); 
/* 792 */     Iterator reports = null;
/*     */     
/* 794 */     if (property == null) {
/* 795 */       reports = errors.get();
/*     */     } else {
/* 797 */       reports = errors.get(property);
/*     */     } 
/*     */     
/* 800 */     boolean propertyMsgPresent = reports.hasNext();
/* 801 */     if ((message != null && property == null) || propertyMsgPresent) {
/* 802 */       results.append(message);
/* 803 */       results.append("\r\n");
/*     */     } 
/*     */     
/* 806 */     while (reports.hasNext()) {
/* 807 */       ActionError report = reports.next();
/* 808 */       message = getMessage(report.getKey(), report.getValues());
/* 809 */       if (message != null) {
/* 810 */         results.append(message);
/* 811 */         results.append("\r\n");
/*     */       } 
/*     */     } 
/* 814 */     message = null;
/* 815 */     if (footerPresent) {
/* 816 */       message = getMessage("errors.footer");
/*     */     }
/* 818 */     if ((message != null && property == null) || propertyMsgPresent) {
/* 819 */       results.append(message);
/* 820 */       results.append("\r\n");
/*     */     } 
/*     */ 
/*     */     
/* 824 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getErrorOutput() {
/* 832 */     return getErrorOutput(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String link(String name) {
/* 843 */     return getLink(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String message(String key) {
/* 852 */     return getMessage(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String message(String key, Object[] args) {
/* 862 */     return getMessage(key, args);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String action(String path) {
/* 871 */     return getAction(path);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int errorSize() {
/* 878 */     return getErrorSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean errorsEmpty() {
/* 885 */     return getErrorsEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator errors() {
/* 892 */     return errors();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator errors(String property) {
/* 899 */     return getErrors(property);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int errorSize(String property) {
/* 908 */     return getErrorSize(property);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String errorOutput(String property) {
/* 915 */     return getErrorOutput(property);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String errorOutput() {
/* 922 */     return getErrorOutput();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigHelper() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigHelper(ServletContext application, HttpServletRequest request, HttpServletResponse response) {
/* 936 */     setResources(application, request, response);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ConfigHelper.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */