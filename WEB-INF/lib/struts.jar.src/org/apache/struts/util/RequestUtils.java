/*      */ package org.apache.struts.util;
/*      */ 
/*      */ import java.lang.reflect.InvocationTargetException;
/*      */ import java.lang.reflect.Method;
/*      */ import java.net.MalformedURLException;
/*      */ import java.net.URL;
/*      */ import java.net.URLEncoder;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collections;
/*      */ import java.util.Enumeration;
/*      */ import java.util.HashMap;
/*      */ import java.util.Hashtable;
/*      */ import java.util.Iterator;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import javax.servlet.ServletContext;
/*      */ import javax.servlet.ServletException;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import javax.servlet.http.HttpServletResponse;
/*      */ import javax.servlet.http.HttpSession;
/*      */ import javax.servlet.jsp.JspException;
/*      */ import javax.servlet.jsp.PageContext;
/*      */ import org.apache.commons.beanutils.BeanUtils;
/*      */ import org.apache.commons.beanutils.DynaBean;
/*      */ import org.apache.commons.beanutils.PropertyUtils;
/*      */ import org.apache.commons.logging.Log;
/*      */ import org.apache.commons.logging.LogFactory;
/*      */ import org.apache.struts.action.ActionError;
/*      */ import org.apache.struts.action.ActionErrors;
/*      */ import org.apache.struts.action.ActionForm;
/*      */ import org.apache.struts.action.ActionMapping;
/*      */ import org.apache.struts.action.ActionMessage;
/*      */ import org.apache.struts.action.ActionMessages;
/*      */ import org.apache.struts.action.ActionServlet;
/*      */ import org.apache.struts.action.ActionServletWrapper;
/*      */ import org.apache.struts.action.DynaActionForm;
/*      */ import org.apache.struts.action.DynaActionFormClass;
/*      */ import org.apache.struts.config.ActionConfig;
/*      */ import org.apache.struts.config.FormBeanConfig;
/*      */ import org.apache.struts.config.ForwardConfig;
/*      */ import org.apache.struts.config.ModuleConfig;
/*      */ import org.apache.struts.upload.MultipartRequestHandler;
/*      */ import org.apache.struts.upload.MultipartRequestWrapper;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class RequestUtils
/*      */ {
/*  129 */   protected static Log log = LogFactory.getLog(RequestUtils.class);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  134 */   private static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.util.LocalStrings");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final String PREFIXES_KEY = "org.apache.struts.util.PREFIXES";
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  145 */   private static Method encode = null;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  150 */   private static Map scopes = new HashMap();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*      */     try {
/*  159 */       Class[] args = { String.class, String.class };
/*  160 */       encode = URLEncoder.class.getMethod("encode", args);
/*      */     } catch (NoSuchMethodException e) {
/*  162 */       log.debug("Could not find Java 1.4 encode method.  Using deprecated version.", e);
/*      */     } 
/*      */     
/*  165 */     scopes.put("page", new Integer(1));
/*  166 */     scopes.put("request", new Integer(2));
/*  167 */     scopes.put("session", new Integer(3));
/*  168 */     scopes.put("application", new Integer(4));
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
/*      */   public static URL absoluteURL(HttpServletRequest request, String path) throws MalformedURLException {
/*  186 */     return new URL(serverURL(request), request.getContextPath() + path);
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
/*      */   public static Class applicationClass(String className) throws ClassNotFoundException {
/*  201 */     ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
/*  202 */     if (classLoader == null) {
/*  203 */       classLoader = RequestUtils.class.getClassLoader();
/*      */     }
/*      */ 
/*      */     
/*  207 */     return classLoader.loadClass(className);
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
/*      */   public static Object applicationInstance(String className) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
/*  231 */     return applicationClass(className).newInstance();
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Map computeParameters(PageContext pageContext, String paramId, String paramName, String paramProperty, String paramScope, String name, String property, String scope, boolean transaction) throws JspException {
/*  278 */     if (paramId == null && name == null && !transaction) {
/*  279 */       return null;
/*      */     }
/*      */ 
/*      */     
/*  283 */     Map map = null;
/*      */     try {
/*  285 */       if (name != null) {
/*  286 */         map = (Map)lookup(pageContext, name, property, scope);
/*      */       }
/*      */     } catch (ClassCastException e) {
/*  289 */       saveException(pageContext, e);
/*  290 */       throw new JspException(messages.getMessage("parameters.multi", name, property, scope));
/*      */     } catch (JspException e) {
/*  292 */       saveException(pageContext, (Throwable)e);
/*  293 */       throw e;
/*      */     } 
/*      */ 
/*      */     
/*  297 */     Map results = null;
/*  298 */     if (map != null) {
/*  299 */       results = new HashMap(map);
/*      */     } else {
/*  301 */       results = new HashMap();
/*      */     } 
/*      */ 
/*      */     
/*  305 */     if (paramId != null && paramName != null) {
/*      */       
/*  307 */       Object paramValue = null;
/*      */       try {
/*  309 */         paramValue = lookup(pageContext, paramName, paramProperty, paramScope);
/*      */       } catch (JspException e) {
/*  311 */         saveException(pageContext, (Throwable)e);
/*  312 */         throw e;
/*      */       } 
/*      */       
/*  315 */       if (paramValue != null) {
/*      */         
/*  317 */         String paramString = null;
/*  318 */         if (paramValue instanceof String) {
/*  319 */           paramString = (String)paramValue;
/*      */         } else {
/*  321 */           paramString = paramValue.toString();
/*      */         } 
/*      */         
/*  324 */         Object mapValue = results.get(paramId);
/*  325 */         if (mapValue == null) {
/*  326 */           results.put(paramId, paramString);
/*  327 */         } else if (mapValue instanceof String) {
/*  328 */           String[] newValues = new String[2];
/*  329 */           newValues[0] = (String)mapValue;
/*  330 */           newValues[1] = paramString;
/*  331 */           results.put(paramId, newValues);
/*      */         } else {
/*  333 */           String[] oldValues = (String[])mapValue;
/*  334 */           String[] newValues = new String[oldValues.length + 1];
/*  335 */           System.arraycopy(oldValues, 0, newValues, 0, oldValues.length);
/*  336 */           newValues[oldValues.length] = paramString;
/*  337 */           results.put(paramId, newValues);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  345 */     if (transaction) {
/*  346 */       HttpSession session = pageContext.getSession();
/*  347 */       String token = null;
/*  348 */       if (session != null) {
/*  349 */         token = (String)session.getAttribute("org.apache.struts.action.TOKEN");
/*      */       }
/*  351 */       if (token != null) {
/*  352 */         results.put("org.apache.struts.taglib.html.TOKEN", token);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  357 */     return results;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String computeURL(PageContext pageContext, String forward, String href, String page, Map params, String anchor, boolean redirect) throws MalformedURLException {
/*  396 */     return computeURL(pageContext, forward, href, page, null, params, anchor, redirect);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String computeURL(PageContext pageContext, String forward, String href, String page, String action, Map params, String anchor, boolean redirect) throws MalformedURLException {
/*  436 */     return computeURL(pageContext, forward, href, page, action, params, anchor, redirect, true);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String computeURL(PageContext pageContext, String forward, String href, String page, String action, Map params, String anchor, boolean redirect, boolean encodeSeparator) throws MalformedURLException {
/*  491 */     int n = 0;
/*  492 */     if (forward != null) {
/*  493 */       n++;
/*      */     }
/*  495 */     if (href != null) {
/*  496 */       n++;
/*      */     }
/*  498 */     if (page != null) {
/*  499 */       n++;
/*      */     }
/*  501 */     if (action != null) {
/*  502 */       n++;
/*      */     }
/*  504 */     if (n != 1) {
/*  505 */       throw new MalformedURLException(messages.getMessage("computeURL.specifier"));
/*      */     }
/*      */ 
/*      */     
/*  509 */     ModuleConfig config = (ModuleConfig)pageContext.getRequest().getAttribute("org.apache.struts.action.MODULE");
/*      */     
/*  511 */     if (config == null) {
/*  512 */       config = (ModuleConfig)pageContext.getServletContext().getAttribute("org.apache.struts.action.MODULE");
/*      */       
/*  514 */       pageContext.getRequest().setAttribute("org.apache.struts.action.MODULE", config);
/*      */     } 
/*      */ 
/*      */     
/*  518 */     StringBuffer url = new StringBuffer();
/*  519 */     HttpServletRequest request = (HttpServletRequest)pageContext.getRequest();
/*  520 */     if (forward != null) {
/*  521 */       ForwardConfig fc = config.findForwardConfig(forward);
/*  522 */       if (fc == null) {
/*  523 */         throw new MalformedURLException(messages.getMessage("computeURL.forward", forward));
/*      */       }
/*  525 */       if (fc.getRedirect()) {
/*  526 */         redirect = true;
/*      */       }
/*  528 */       if (fc.getPath().startsWith("/")) {
/*  529 */         url.append(request.getContextPath());
/*  530 */         url.append(forwardURL(request, fc));
/*      */       } else {
/*  532 */         url.append(fc.getPath());
/*      */       } 
/*  534 */     } else if (href != null) {
/*  535 */       url.append(href);
/*  536 */     } else if (action != null) {
/*  537 */       url.append(getActionMappingURL(action, pageContext));
/*      */     } else {
/*      */       
/*  540 */       url.append(request.getContextPath());
/*  541 */       url.append(pageURL(request, page));
/*      */     } 
/*      */ 
/*      */     
/*  545 */     if (anchor != null) {
/*  546 */       String temp = url.toString();
/*  547 */       int hash = temp.indexOf('#');
/*  548 */       if (hash >= 0) {
/*  549 */         url.setLength(hash);
/*      */       }
/*  551 */       url.append('#');
/*  552 */       url.append(encodeURL(anchor));
/*      */     } 
/*      */ 
/*      */     
/*  556 */     if (params != null && params.size() > 0) {
/*      */ 
/*      */       
/*  559 */       String temp = url.toString();
/*  560 */       int hash = temp.indexOf('#');
/*  561 */       if (hash >= 0) {
/*  562 */         anchor = temp.substring(hash + 1);
/*  563 */         url.setLength(hash);
/*  564 */         temp = url.toString();
/*      */       } else {
/*  566 */         anchor = null;
/*      */       } 
/*      */ 
/*      */       
/*  570 */       String separator = null;
/*  571 */       if (redirect) {
/*  572 */         separator = "&";
/*  573 */       } else if (encodeSeparator) {
/*  574 */         separator = "&amp;";
/*      */       } else {
/*  576 */         separator = "&";
/*      */       } 
/*      */ 
/*      */       
/*  580 */       boolean question = (temp.indexOf('?') >= 0);
/*  581 */       Iterator keys = params.keySet().iterator();
/*  582 */       while (keys.hasNext()) {
/*  583 */         String key = keys.next();
/*  584 */         Object value = params.get(key);
/*  585 */         if (value == null) {
/*  586 */           if (!question) {
/*  587 */             url.append('?');
/*  588 */             question = true;
/*      */           } else {
/*  590 */             url.append(separator);
/*      */           } 
/*  592 */           url.append(encodeURL(key));
/*  593 */           url.append('='); continue;
/*  594 */         }  if (value instanceof String) {
/*  595 */           if (!question) {
/*  596 */             url.append('?');
/*  597 */             question = true;
/*      */           } else {
/*  599 */             url.append(separator);
/*      */           } 
/*  601 */           url.append(encodeURL(key));
/*  602 */           url.append('=');
/*  603 */           url.append(encodeURL((String)value)); continue;
/*  604 */         }  if (value instanceof String[]) {
/*  605 */           String[] values = (String[])value;
/*  606 */           for (int i = 0; i < values.length; i++) {
/*  607 */             if (!question) {
/*  608 */               url.append('?');
/*  609 */               question = true;
/*      */             } else {
/*  611 */               url.append(separator);
/*      */             } 
/*  613 */             url.append(encodeURL(key));
/*  614 */             url.append('=');
/*  615 */             url.append(encodeURL(values[i]));
/*      */           }  continue;
/*      */         } 
/*  618 */         if (!question) {
/*  619 */           url.append('?');
/*  620 */           question = true;
/*      */         } else {
/*  622 */           url.append(separator);
/*      */         } 
/*  624 */         url.append(encodeURL(key));
/*  625 */         url.append('=');
/*  626 */         url.append(encodeURL(value.toString()));
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  631 */       if (anchor != null) {
/*  632 */         url.append('#');
/*  633 */         url.append(encodeURL(anchor));
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  639 */     if (pageContext.getSession() != null) {
/*  640 */       HttpServletResponse response = (HttpServletResponse)pageContext.getResponse();
/*  641 */       if (redirect) {
/*  642 */         return response.encodeRedirectURL(url.toString());
/*      */       }
/*  644 */       return response.encodeURL(url.toString());
/*      */     } 
/*      */     
/*  647 */     return url.toString();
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
/*      */   public static String getActionMappingName(String action) {
/*  665 */     String value = action;
/*  666 */     int question = action.indexOf("?");
/*  667 */     if (question >= 0) {
/*  668 */       value = value.substring(0, question);
/*      */     }
/*  670 */     int slash = value.lastIndexOf("/");
/*  671 */     int period = value.lastIndexOf(".");
/*  672 */     if (period >= 0 && period > slash) {
/*  673 */       value = value.substring(0, period);
/*      */     }
/*  675 */     if (value.startsWith("/")) {
/*  676 */       return value;
/*      */     }
/*  678 */     return "/" + value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getActionMappingURL(String action, PageContext pageContext) {
/*  687 */     HttpServletRequest request = (HttpServletRequest)pageContext.getRequest();
/*  688 */     StringBuffer value = new StringBuffer(request.getContextPath());
/*  689 */     ModuleConfig config = (ModuleConfig)pageContext.getRequest().getAttribute("org.apache.struts.action.MODULE");
/*      */     
/*  691 */     if (config != null) {
/*  692 */       value.append(config.getPrefix());
/*      */     }
/*      */ 
/*      */     
/*  696 */     String servletMapping = (String)pageContext.getAttribute("org.apache.struts.action.SERVLET_MAPPING", 4);
/*      */     
/*  698 */     if (servletMapping != null) {
/*  699 */       String queryString = null;
/*  700 */       int question = action.indexOf("?");
/*  701 */       if (question >= 0) {
/*  702 */         queryString = action.substring(question);
/*      */       }
/*  704 */       String actionMapping = getActionMappingName(action);
/*  705 */       if (servletMapping.startsWith("*.")) {
/*  706 */         value.append(actionMapping);
/*  707 */         value.append(servletMapping.substring(1));
/*  708 */       } else if (servletMapping.endsWith("/*")) {
/*  709 */         value.append(servletMapping.substring(0, servletMapping.length() - 2));
/*  710 */         value.append(actionMapping);
/*  711 */       } else if (servletMapping.equals("/")) {
/*  712 */         value.append(actionMapping);
/*      */       } 
/*  714 */       if (queryString != null) {
/*  715 */         value.append(queryString);
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  722 */       if (!action.startsWith("/")) {
/*  723 */         value.append("/");
/*      */       }
/*  725 */       value.append(action);
/*      */     } 
/*      */ 
/*      */     
/*  729 */     return value.toString();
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
/*      */   public static ActionForm createActionForm(HttpServletRequest request, ActionMapping mapping, ModuleConfig moduleConfig, ActionServlet servlet) {
/*  750 */     String attribute = mapping.getAttribute();
/*  751 */     if (attribute == null) {
/*  752 */       return null;
/*      */     }
/*      */ 
/*      */     
/*  756 */     String name = mapping.getName();
/*  757 */     FormBeanConfig config = moduleConfig.findFormBeanConfig(name);
/*  758 */     if (config == null) {
/*  759 */       return null;
/*      */     }
/*      */ 
/*      */     
/*  763 */     if (log.isDebugEnabled()) {
/*  764 */       log.debug(" Looking for ActionForm bean instance in scope '" + mapping.getScope() + "' under attribute key '" + attribute + "'");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  771 */     ActionForm instance = null;
/*  772 */     HttpSession session = null;
/*  773 */     if ("request".equals(mapping.getScope())) {
/*  774 */       instance = (ActionForm)request.getAttribute(attribute);
/*      */     } else {
/*  776 */       session = request.getSession();
/*  777 */       instance = (ActionForm)session.getAttribute(attribute);
/*      */     } 
/*      */ 
/*      */     
/*  781 */     if (instance != null) {
/*  782 */       if (config.getDynamic()) {
/*  783 */         String className = ((DynaBean)instance).getDynaClass().getName();
/*  784 */         if (className.equals(config.getName())) {
/*  785 */           if (log.isDebugEnabled()) {
/*  786 */             log.debug(" Recycling existing DynaActionForm instance of type '" + className + "'");
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  791 */             log.trace(" --> " + instance);
/*      */           } 
/*  793 */           return instance;
/*      */         } 
/*      */       } else {
/*      */         try {
/*  797 */           Class configClass = applicationClass(config.getType());
/*  798 */           if (configClass.isAssignableFrom(instance.getClass())) {
/*  799 */             if (log.isDebugEnabled()) {
/*  800 */               log.debug(" Recycling existing ActionForm instance of class '" + instance.getClass().getName() + "'");
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  805 */               log.trace(" --> " + instance);
/*      */             } 
/*  807 */             return instance;
/*      */           } 
/*      */         } catch (Throwable t) {
/*  810 */           log.error(servlet.getInternal().getMessage("formBean", config.getType()), t);
/*  811 */           return null;
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  817 */     if (config.getDynamic()) {
/*      */       try {
/*  819 */         DynaActionFormClass dynaClass = DynaActionFormClass.createDynaActionFormClass(config);
/*      */         
/*  821 */         instance = (ActionForm)dynaClass.newInstance();
/*  822 */         ((DynaActionForm)instance).initialize(mapping);
/*  823 */         if (log.isDebugEnabled()) {
/*  824 */           log.debug(" Creating new DynaActionForm instance of type '" + config.getType() + "'");
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  829 */           log.trace(" --> " + instance);
/*      */         } 
/*      */       } catch (Throwable t) {
/*  832 */         log.error(servlet.getInternal().getMessage("formBean", config.getType()), t);
/*  833 */         return null;
/*      */       } 
/*      */     } else {
/*      */       try {
/*  837 */         instance = (ActionForm)applicationInstance(config.getType());
/*  838 */         if (log.isDebugEnabled()) {
/*  839 */           log.debug(" Creating new ActionForm instance of type '" + config.getType() + "'");
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  844 */           log.trace(" --> " + instance);
/*      */         } 
/*      */       } catch (Throwable t) {
/*  847 */         log.error(servlet.getInternal().getMessage("formBean", config.getType()), t);
/*  848 */         return null;
/*      */       } 
/*      */     } 
/*  851 */     instance.setServlet(servlet);
/*  852 */     return instance;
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
/*      */   public static Object lookup(PageContext pageContext, String name, String scopeName) throws JspException {
/*  873 */     if (scopeName == null) {
/*  874 */       return pageContext.findAttribute(name);
/*      */     }
/*      */     
/*      */     try {
/*  878 */       return pageContext.getAttribute(name, getScope(scopeName));
/*      */     } catch (JspException e) {
/*      */       
/*  881 */       saveException(pageContext, (Throwable)e);
/*  882 */       throw e;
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
/*      */   public static int getScope(String scopeName) throws JspException {
/*  896 */     Integer scope = (Integer)scopes.get(scopeName.toLowerCase());
/*      */     
/*  898 */     if (scope == null) {
/*  899 */       throw new JspException(messages.getMessage("lookup.scope", scope));
/*      */     }
/*      */     
/*  902 */     return scope.intValue();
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object lookup(PageContext pageContext, String name, String property, String scope) throws JspException {
/*  934 */     Object bean = lookup(pageContext, name, scope);
/*  935 */     if (bean == null) {
/*  936 */       JspException e = null;
/*  937 */       if (scope == null) {
/*  938 */         e = new JspException(messages.getMessage("lookup.bean.any", name));
/*      */       } else {
/*  940 */         e = new JspException(messages.getMessage("lookup.bean", name, scope));
/*      */       } 
/*  942 */       saveException(pageContext, (Throwable)e);
/*  943 */       throw e;
/*      */     } 
/*      */     
/*  946 */     if (property == null) {
/*  947 */       return bean;
/*      */     }
/*      */ 
/*      */     
/*      */     try {
/*  952 */       return PropertyUtils.getProperty(bean, property);
/*      */     } catch (IllegalAccessException e) {
/*      */       
/*  955 */       saveException(pageContext, e);
/*  956 */       throw new JspException(messages.getMessage("lookup.access", property, name));
/*      */     } catch (InvocationTargetException e) {
/*      */       
/*  959 */       Throwable t = e.getTargetException();
/*  960 */       if (t == null) {
/*  961 */         t = e;
/*      */       }
/*  963 */       saveException(pageContext, t);
/*  964 */       throw new JspException(messages.getMessage("lookup.target", property, name));
/*      */     } catch (NoSuchMethodException e) {
/*      */       
/*  967 */       saveException(pageContext, e);
/*  968 */       throw new JspException(messages.getMessage("lookup.method", property, name));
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
/*      */   public static Locale retrieveUserLocale(PageContext pageContext, String locale) {
/*  982 */     Locale userLocale = null;
/*  983 */     HttpSession session = pageContext.getSession();
/*      */     
/*  985 */     if (locale == null) {
/*  986 */       locale = "org.apache.struts.action.LOCALE";
/*      */     }
/*      */ 
/*      */     
/*  990 */     if (session != null) {
/*  991 */       userLocale = (Locale)session.getAttribute(locale);
/*      */     }
/*      */     
/*  994 */     if (userLocale == null)
/*      */     {
/*  996 */       userLocale = pageContext.getRequest().getLocale();
/*      */     }
/*      */     
/*  999 */     return userLocale;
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
/*      */   public static String message(PageContext pageContext, String bundle, String locale, String key) throws JspException {
/* 1018 */     return message(pageContext, bundle, locale, key, null);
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
/*      */   public static String message(PageContext pageContext, String bundle, String locale, String key, Object[] args) throws JspException {
/* 1043 */     MessageResources resources = retrieveMessageResources(pageContext, bundle, false);
/*      */ 
/*      */     
/* 1046 */     Locale userLocale = retrieveUserLocale(pageContext, locale);
/*      */     
/* 1048 */     if (args == null) {
/* 1049 */       return resources.getMessage(userLocale, key);
/*      */     }
/* 1051 */     return resources.getMessage(userLocale, key, args);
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
/*      */   private static MessageResources retrieveMessageResources(PageContext pageContext, String bundle, boolean checkPageScope) throws JspException {
/* 1075 */     MessageResources resources = null;
/*      */     
/* 1077 */     if (bundle == null) {
/* 1078 */       bundle = "org.apache.struts.action.MESSAGE";
/*      */     }
/*      */     
/* 1081 */     if (checkPageScope) {
/* 1082 */       resources = (MessageResources)pageContext.getAttribute(bundle, 1);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1088 */     if (resources == null) {
/* 1089 */       resources = (MessageResources)pageContext.getAttribute(bundle, 2);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1095 */     if (resources == null) {
/* 1096 */       resources = (MessageResources)pageContext.getAttribute(bundle, 4);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1102 */     if (resources == null) {
/* 1103 */       JspException e = new JspException(messages.getMessage("message.bundle", bundle));
/*      */       
/* 1105 */       saveException(pageContext, (Throwable)e);
/* 1106 */       throw e;
/*      */     } 
/*      */     
/* 1109 */     return resources;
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
/*      */   public static void populate(Object bean, HttpServletRequest request) throws ServletException {
/* 1128 */     populate(bean, null, null, request);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void populate(Object bean, String prefix, String suffix, HttpServletRequest request) throws ServletException {
/* 1165 */     HashMap properties = new HashMap();
/*      */     
/* 1167 */     Enumeration names = null;
/*      */     
/* 1169 */     Map multipartParameters = null;
/*      */     
/* 1171 */     String contentType = request.getContentType();
/* 1172 */     String method = request.getMethod();
/* 1173 */     boolean isMultipart = false;
/*      */     
/* 1175 */     if (contentType != null && contentType.startsWith("multipart/form-data") && method.equalsIgnoreCase("POST")) {
/*      */       ActionServletWrapper servlet;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1181 */       if (bean instanceof ActionForm) {
/* 1182 */         servlet = ((ActionForm)bean).getServletWrapper();
/*      */       } else {
/* 1184 */         throw new ServletException("bean that's supposed to be populated from a multipart request is not of type \"org.apache.struts.action.ActionForm\", but type \"" + bean.getClass().getName() + "\"");
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1194 */       MultipartRequestHandler multipartHandler = getMultipartHandler(request);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1200 */       ((ActionForm)bean).setMultipartRequestHandler(multipartHandler);
/*      */       
/* 1202 */       if (multipartHandler != null) {
/* 1203 */         isMultipart = true;
/*      */         
/* 1205 */         servlet.setServletFor(multipartHandler);
/* 1206 */         multipartHandler.setMapping((ActionMapping)request.getAttribute("org.apache.struts.action.mapping.instance"));
/*      */ 
/*      */         
/* 1209 */         multipartHandler.handleRequest(request);
/*      */         
/* 1211 */         Boolean maxLengthExceeded = (Boolean)request.getAttribute("org.apache.struts.upload.MaxLengthExceeded");
/*      */ 
/*      */         
/* 1214 */         if (maxLengthExceeded != null && maxLengthExceeded.booleanValue()) {
/*      */           return;
/*      */         }
/*      */         
/* 1218 */         multipartParameters = getAllParametersForMultipartRequest(request, multipartHandler);
/*      */         
/* 1220 */         names = Collections.enumeration(multipartParameters.keySet());
/*      */       } 
/*      */     } 
/*      */     
/* 1224 */     if (!isMultipart) {
/* 1225 */       names = request.getParameterNames();
/*      */     }
/*      */     
/* 1228 */     while (names.hasMoreElements()) {
/* 1229 */       String name = (String)names.nextElement();
/* 1230 */       String stripped = name;
/* 1231 */       if (prefix != null) {
/* 1232 */         if (!stripped.startsWith(prefix)) {
/*      */           continue;
/*      */         }
/* 1235 */         stripped = stripped.substring(prefix.length());
/*      */       } 
/* 1237 */       if (suffix != null) {
/* 1238 */         if (!stripped.endsWith(suffix)) {
/*      */           continue;
/*      */         }
/* 1241 */         stripped = stripped.substring(0, stripped.length() - suffix.length());
/*      */       } 
/* 1243 */       if (isMultipart) {
/* 1244 */         properties.put(stripped, multipartParameters.get(name)); continue;
/*      */       } 
/* 1246 */       properties.put(stripped, request.getParameterValues(name));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/* 1252 */       BeanUtils.populate(bean, properties);
/*      */     } catch (Exception e) {
/* 1254 */       throw new ServletException("BeanUtils.populate", e);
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
/*      */   private static MultipartRequestHandler getMultipartHandler(HttpServletRequest request) throws ServletException {
/* 1275 */     MultipartRequestHandler multipartHandler = null;
/* 1276 */     String multipartClass = (String)request.getAttribute("org.apache.struts.action.mapping.multipartclass");
/* 1277 */     request.removeAttribute("org.apache.struts.action.mapping.multipartclass");
/*      */ 
/*      */     
/* 1280 */     if (multipartClass != null) {
/*      */       try {
/* 1282 */         multipartHandler = (MultipartRequestHandler)applicationInstance(multipartClass);
/*      */       } catch (ClassNotFoundException cnfe) {
/* 1284 */         log.error("MultipartRequestHandler class \"" + multipartClass + "\" in mapping class not found, " + "defaulting to global multipart class");
/*      */       
/*      */       }
/*      */       catch (InstantiationException ie) {
/*      */ 
/*      */         
/* 1290 */         log.error("InstantiaionException when instantiating MultipartRequestHandler \"" + multipartClass + "\", " + "defaulting to global multipart class, exception: " + ie.getMessage());
/*      */ 
/*      */       
/*      */       }
/*      */       catch (IllegalAccessException iae) {
/*      */ 
/*      */ 
/*      */         
/* 1298 */         log.error("IllegalAccessException when instantiating MultipartRequestHandler \"" + multipartClass + "\", " + "defaulting to global multipart class, exception: " + iae.getMessage());
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1307 */       if (multipartHandler != null) {
/* 1308 */         return multipartHandler;
/*      */       }
/*      */     } 
/*      */     
/* 1312 */     ModuleConfig moduleConfig = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/* 1313 */     multipartClass = moduleConfig.getControllerConfig().getMultipartClass();
/*      */ 
/*      */     
/* 1316 */     if (multipartClass != null) {
/*      */       try {
/* 1318 */         multipartHandler = (MultipartRequestHandler)applicationInstance(multipartClass);
/*      */       } catch (ClassNotFoundException cnfe) {
/* 1320 */         throw new ServletException("Cannot find multipart class \"" + multipartClass + "\"" + ", exception: " + cnfe.getMessage());
/*      */ 
/*      */       
/*      */       }
/*      */       catch (InstantiationException ie) {
/*      */ 
/*      */         
/* 1327 */         throw new ServletException("InstantiaionException when instantiating multipart class \"" + multipartClass + "\", exception: " + ie.getMessage());
/*      */ 
/*      */       
/*      */       }
/*      */       catch (IllegalAccessException iae) {
/*      */ 
/*      */         
/* 1334 */         throw new ServletException("IllegalAccessException when instantiating multipart class \"" + multipartClass + "\", exception: " + iae.getMessage());
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1342 */       if (multipartHandler != null) {
/* 1343 */         return multipartHandler;
/*      */       }
/*      */     } 
/*      */     
/* 1347 */     return multipartHandler;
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
/*      */   private static Map getAllParametersForMultipartRequest(HttpServletRequest request, MultipartRequestHandler multipartHandler) {
/* 1364 */     Map parameters = new HashMap();
/*      */ 
/*      */     
/* 1367 */     Hashtable elements = multipartHandler.getAllElements();
/* 1368 */     Enumeration enum = elements.keys();
/* 1369 */     while (enum.hasMoreElements()) {
/* 1370 */       String key = enum.nextElement();
/* 1371 */       parameters.put(key, elements.get(key));
/*      */     } 
/*      */     
/* 1374 */     if (request instanceof MultipartRequestWrapper) {
/* 1375 */       request = ((MultipartRequestWrapper)request).getRequest();
/* 1376 */       enum = request.getParameterNames();
/* 1377 */       while (enum.hasMoreElements()) {
/* 1378 */         String key = enum.nextElement();
/* 1379 */         parameters.put(key, request.getParameterValues(key));
/*      */       } 
/*      */     } else {
/* 1382 */       log.debug("Gathering multipart parameters for unwrapped request");
/*      */     } 
/*      */     
/* 1385 */     return parameters;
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
/*      */   public static boolean present(PageContext pageContext, String bundle, String locale, String key) throws JspException {
/* 1408 */     MessageResources resources = retrieveMessageResources(pageContext, bundle, true);
/*      */ 
/*      */     
/* 1411 */     Locale userLocale = retrieveUserLocale(pageContext, locale);
/*      */     
/* 1413 */     return resources.isPresent(userLocale, key);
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
/*      */   public static String printableURL(URL url) {
/* 1427 */     if (url.getHost() != null) {
/* 1428 */       return url.toString();
/*      */     }
/*      */     
/* 1431 */     String file = url.getFile();
/* 1432 */     String ref = url.getRef();
/* 1433 */     if (ref == null) {
/* 1434 */       return file;
/*      */     }
/* 1436 */     StringBuffer sb = new StringBuffer(file);
/* 1437 */     sb.append('#');
/* 1438 */     sb.append(ref);
/* 1439 */     return sb.toString();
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
/*      */   public static String actionURL(HttpServletRequest request, ActionConfig action, String pattern) {
/* 1461 */     StringBuffer sb = new StringBuffer();
/* 1462 */     if (pattern.endsWith("/*")) {
/* 1463 */       sb.append(pattern.substring(0, pattern.length() - 2));
/* 1464 */       sb.append(action.getPath());
/* 1465 */     } else if (pattern.startsWith("*.")) {
/* 1466 */       ModuleConfig appConfig = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/* 1467 */       sb.append(appConfig.getPrefix());
/* 1468 */       sb.append(action.getPath());
/* 1469 */       sb.append(pattern.substring(1));
/*      */     } else {
/* 1471 */       throw new IllegalArgumentException(pattern);
/*      */     } 
/* 1473 */     return sb.toString();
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String forwardURL(HttpServletRequest request, ForwardConfig forward) {
/* 1520 */     String path = forward.getPath();
/*      */ 
/*      */     
/* 1523 */     StringBuffer sb = new StringBuffer();
/* 1524 */     if (forward.getContextRelative()) {
/* 1525 */       if (!path.startsWith("/")) {
/* 1526 */         sb.append("/");
/*      */       }
/* 1528 */       sb.append(path);
/* 1529 */       return sb.toString();
/*      */     } 
/*      */ 
/*      */     
/* 1533 */     ModuleConfig moduleConfig = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/* 1534 */     String forwardPattern = moduleConfig.getControllerConfig().getForwardPattern();
/* 1535 */     if (forwardPattern == null) {
/*      */       
/* 1537 */       sb.append(moduleConfig.getPrefix());
/*      */       
/* 1539 */       if (!path.startsWith("/")) {
/* 1540 */         sb.append("/");
/*      */       }
/* 1542 */       sb.append(path);
/*      */     } else {
/* 1544 */       boolean dollar = false;
/* 1545 */       for (int i = 0; i < forwardPattern.length(); i++) {
/* 1546 */         char ch = forwardPattern.charAt(i);
/* 1547 */         if (dollar) {
/* 1548 */           switch (ch) {
/*      */             case 'M':
/* 1550 */               sb.append(moduleConfig.getPrefix());
/*      */               break;
/*      */             
/*      */             case 'P':
/* 1554 */               if (!path.startsWith("/")) {
/* 1555 */                 sb.append("/");
/*      */               }
/* 1557 */               sb.append(path);
/*      */               break;
/*      */             case '$':
/* 1560 */               sb.append('$');
/*      */               break;
/*      */           } 
/*      */ 
/*      */           
/* 1565 */           dollar = false;
/*      */         }
/* 1567 */         else if (ch == '$') {
/* 1568 */           dollar = true;
/*      */         } else {
/* 1570 */           sb.append(ch);
/*      */         } 
/*      */       } 
/*      */     } 
/* 1574 */     return sb.toString();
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
/*      */   public static String pageURL(HttpServletRequest request, String page) {
/* 1594 */     StringBuffer sb = new StringBuffer();
/* 1595 */     ModuleConfig moduleConfig = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/* 1596 */     String pagePattern = moduleConfig.getControllerConfig().getPagePattern();
/* 1597 */     if (pagePattern == null) {
/* 1598 */       sb.append(moduleConfig.getPrefix());
/* 1599 */       sb.append(page);
/*      */     } else {
/* 1601 */       boolean dollar = false;
/* 1602 */       for (int i = 0; i < pagePattern.length(); i++) {
/* 1603 */         char ch = pagePattern.charAt(i);
/* 1604 */         if (dollar) {
/* 1605 */           switch (ch) {
/*      */             case 'M':
/* 1607 */               sb.append(moduleConfig.getPrefix());
/*      */               break;
/*      */             case 'P':
/* 1610 */               sb.append(page);
/*      */               break;
/*      */             case '$':
/* 1613 */               sb.append('$');
/*      */               break;
/*      */           } 
/*      */ 
/*      */           
/* 1618 */           dollar = false;
/*      */         }
/* 1620 */         else if (ch == '$') {
/* 1621 */           dollar = true;
/*      */         } else {
/* 1623 */           sb.append(ch);
/*      */         } 
/*      */       } 
/*      */     } 
/* 1627 */     return sb.toString();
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
/*      */   public static URL requestURL(HttpServletRequest request) throws MalformedURLException {
/* 1641 */     StringBuffer url = new StringBuffer();
/* 1642 */     String scheme = request.getScheme();
/* 1643 */     int port = request.getServerPort();
/* 1644 */     if (port < 0) {
/* 1645 */       port = 80;
/*      */     }
/* 1647 */     url.append(scheme);
/* 1648 */     url.append("://");
/* 1649 */     url.append(request.getServerName());
/* 1650 */     if ((scheme.equals("http") && port != 80) || (scheme.equals("https") && port != 443)) {
/* 1651 */       url.append(':');
/* 1652 */       url.append(port);
/*      */     } 
/* 1654 */     url.append(request.getRequestURI());
/* 1655 */     return new URL(url.toString());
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
/*      */   public static URL serverURL(HttpServletRequest request) throws MalformedURLException {
/* 1671 */     StringBuffer url = new StringBuffer();
/* 1672 */     String scheme = request.getScheme();
/* 1673 */     int port = request.getServerPort();
/* 1674 */     if (port < 0) {
/* 1675 */       port = 80;
/*      */     }
/* 1677 */     url.append(scheme);
/* 1678 */     url.append("://");
/* 1679 */     url.append(request.getServerName());
/* 1680 */     if ((scheme.equals("http") && port != 80) || (scheme.equals("https") && port != 443)) {
/* 1681 */       url.append(':');
/* 1682 */       url.append(port);
/*      */     } 
/* 1684 */     return new URL(url.toString());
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
/*      */   public static void saveException(PageContext pageContext, Throwable exception) {
/* 1696 */     pageContext.setAttribute("org.apache.struts.action.EXCEPTION", exception, 2);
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
/*      */   public static void selectApplication(String prefix, HttpServletRequest request, ServletContext context) {
/* 1713 */     selectModule(prefix, request, context);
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
/*      */   public static void selectModule(String prefix, HttpServletRequest request, ServletContext context) {
/* 1731 */     ModuleConfig config = (ModuleConfig)context.getAttribute("org.apache.struts.action.MODULE" + prefix);
/* 1732 */     if (config != null) {
/* 1733 */       request.setAttribute("org.apache.struts.action.MODULE", config);
/*      */     } else {
/* 1735 */       request.removeAttribute("org.apache.struts.action.MODULE");
/*      */     } 
/* 1737 */     MessageResources resources = (MessageResources)context.getAttribute("org.apache.struts.action.MESSAGE" + prefix);
/*      */     
/* 1739 */     if (resources != null) {
/* 1740 */       request.setAttribute("org.apache.struts.action.MESSAGE", resources);
/*      */     } else {
/* 1742 */       request.removeAttribute("org.apache.struts.action.MESSAGE");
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
/*      */   public static void selectApplication(HttpServletRequest request, ServletContext context) {
/* 1756 */     selectModule(request, context);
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
/*      */   public static void selectModule(HttpServletRequest request, ServletContext context) {
/* 1768 */     String prefix = getModuleName(request, context);
/*      */     
/* 1770 */     selectModule(prefix, request, context);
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
/*      */   public static String getModuleName(HttpServletRequest request, ServletContext context) {
/* 1783 */     String matchPath = (String)request.getAttribute("javax.servlet.include.servlet_path");
/*      */     
/* 1785 */     if (matchPath == null) {
/* 1786 */       matchPath = request.getServletPath();
/*      */     }
/* 1788 */     return getModuleName(matchPath, context);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getModuleName(String matchPath, ServletContext context) {
/* 1798 */     if (log.isDebugEnabled()) {
/* 1799 */       log.debug("Get module name for path " + matchPath);
/*      */     }
/*      */     
/* 1802 */     String prefix = "";
/* 1803 */     String[] prefixes = getModulePrefixes(context);
/* 1804 */     int lastSlash = 0;
/*      */     
/* 1806 */     while (prefix.equals("") && (lastSlash = matchPath.lastIndexOf("/")) > 0) {
/*      */ 
/*      */       
/* 1809 */       matchPath = matchPath.substring(0, lastSlash);
/*      */ 
/*      */       
/* 1812 */       for (int i = 0; i < prefixes.length; i++) {
/* 1813 */         if (matchPath.equals(prefixes[i])) {
/* 1814 */           prefix = prefixes[i];
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/* 1820 */     if (log.isDebugEnabled()) {
/* 1821 */       log.debug("Module name found: " + (prefix.equals("") ? "default" : prefix));
/*      */     }
/* 1823 */     return prefix;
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
/*      */   public static ModuleConfig getRequestModuleConfig(HttpServletRequest request) {
/* 1840 */     return (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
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
/*      */   public static ModuleConfig getModuleConfig(HttpServletRequest request, ServletContext context) {
/* 1854 */     ModuleConfig moduleConfig = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/* 1855 */     if (moduleConfig == null) {
/* 1856 */       moduleConfig = (ModuleConfig)context.getAttribute("org.apache.struts.action.MODULE");
/*      */     }
/* 1858 */     return moduleConfig;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ModuleConfig getModuleConfig(PageContext pageContext) {
/* 1868 */     return getModuleConfig((HttpServletRequest)pageContext.getRequest(), pageContext.getServletContext());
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
/*      */   public static String[] getApplicationPrefixes(ServletContext context) {
/* 1883 */     return getModulePrefixes(context);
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
/*      */   public static synchronized String[] getModulePrefixes(ServletContext context) {
/* 1899 */     String[] prefixes = (String[])context.getAttribute("org.apache.struts.util.PREFIXES");
/* 1900 */     if (prefixes != null) {
/* 1901 */       return prefixes;
/*      */     }
/*      */     
/* 1904 */     ArrayList list = new ArrayList();
/* 1905 */     Enumeration names = context.getAttributeNames();
/* 1906 */     while (names.hasMoreElements()) {
/* 1907 */       String name = names.nextElement();
/* 1908 */       if (!name.startsWith("org.apache.struts.action.MODULE")) {
/*      */         continue;
/*      */       }
/* 1911 */       String prefix = name.substring("org.apache.struts.action.MODULE".length());
/* 1912 */       if (prefix.length() > 0) {
/* 1913 */         list.add(prefix);
/*      */       }
/*      */     } 
/* 1916 */     prefixes = list.<String>toArray(new String[list.size()]);
/* 1917 */     context.setAttribute("org.apache.struts.util.PREFIXES", prefixes);
/* 1918 */     return prefixes;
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
/*      */   public static ActionMessages getActionMessages(PageContext pageContext, String paramName) throws JspException {
/* 1934 */     ActionMessages am = new ActionMessages();
/*      */     
/* 1936 */     Object value = pageContext.findAttribute(paramName);
/*      */     
/*      */     try {
/* 1939 */       if (value != null)
/*      */       {
/* 1941 */         if (value instanceof String) {
/* 1942 */           am.add("org.apache.struts.action.GLOBAL_MESSAGE", new ActionMessage((String)value));
/* 1943 */         } else if (value instanceof String[]) {
/* 1944 */           String[] keys = (String[])value;
/* 1945 */           for (int i = 0; i < keys.length; i++)
/* 1946 */             am.add("org.apache.struts.action.GLOBAL_MESSAGE", new ActionMessage(keys[i])); 
/* 1947 */         } else if (value instanceof ErrorMessages) {
/* 1948 */           String[] keys = ((ErrorMessages)value).getErrors();
/* 1949 */           if (keys == null) {
/* 1950 */             keys = new String[0];
/*      */           }
/* 1952 */           for (int i = 0; i < keys.length; i++) {
/* 1953 */             am.add("org.apache.struts.action.GLOBAL_ERROR", (ActionMessage)new ActionError(keys[i]));
/*      */           }
/* 1955 */         } else if (value instanceof ActionMessages) {
/* 1956 */           am = (ActionMessages)value;
/*      */         } else {
/* 1958 */           throw new JspException(messages.getMessage("actionMessages.errors", value.getClass().getName()));
/*      */         } 
/*      */       }
/*      */     } catch (JspException e) {
/* 1962 */       throw e;
/*      */     }
/* 1964 */     catch (Exception e) {}
/*      */ 
/*      */     
/* 1967 */     return am;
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
/*      */   public static ActionErrors getActionErrors(PageContext pageContext, String paramName) throws JspException {
/* 1982 */     ActionErrors errors = new ActionErrors();
/*      */     
/* 1984 */     Object value = pageContext.findAttribute(paramName);
/*      */     
/*      */     try {
/* 1987 */       if (value != null)
/*      */       {
/* 1989 */         if (value instanceof String) {
/* 1990 */           errors.add("org.apache.struts.action.GLOBAL_ERROR", new ActionError((String)value));
/* 1991 */         } else if (value instanceof String[]) {
/* 1992 */           String[] keys = (String[])value;
/* 1993 */           for (int i = 0; i < keys.length; i++) {
/* 1994 */             errors.add("org.apache.struts.action.GLOBAL_ERROR", new ActionError(keys[i]));
/*      */           }
/* 1996 */         } else if (value instanceof ErrorMessages) {
/* 1997 */           String[] keys = ((ErrorMessages)value).getErrors();
/* 1998 */           if (keys == null) {
/* 1999 */             keys = new String[0];
/*      */           }
/* 2001 */           for (int i = 0; i < keys.length; i++) {
/* 2002 */             errors.add("org.apache.struts.action.GLOBAL_ERROR", new ActionError(keys[i]));
/*      */           }
/* 2004 */         } else if (value instanceof ActionErrors) {
/* 2005 */           errors = (ActionErrors)value;
/*      */         } else {
/* 2007 */           throw new JspException(messages.getMessage("actionErrors.errors", value.getClass().getName()));
/*      */         } 
/*      */       }
/*      */     } catch (JspException e) {
/* 2011 */       throw e;
/*      */     } catch (Exception e) {
/* 2013 */       log.debug(e, e);
/*      */     } 
/*      */     
/* 2016 */     return errors;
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
/*      */   public static String encodeURL(String url) {
/*      */     try {
/* 2030 */       if (encode != null) {
/* 2031 */         return (String)encode.invoke(null, new Object[] { url, "UTF-8" });
/*      */       }
/*      */     } catch (IllegalAccessException e) {
/*      */       
/* 2035 */       log.debug("Could not find Java 1.4 encode method.  Using deprecated version.", e);
/*      */     } catch (InvocationTargetException e) {
/* 2037 */       log.debug("Could not find Java 1.4 encode method. Using deprecated version.", e);
/*      */     } 
/*      */     
/* 2040 */     return URLEncoder.encode(url);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isXhtml(PageContext pageContext) {
/* 2048 */     String xhtml = (String)pageContext.getAttribute("org.apache.struts.globals.XHTML", 1);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2053 */     return "true".equalsIgnoreCase(xhtml);
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/util/RequestUtils.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */