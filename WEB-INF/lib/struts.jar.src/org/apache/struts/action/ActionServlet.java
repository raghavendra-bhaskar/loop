/*      */ package org.apache.struts.action;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.PrintWriter;
/*      */ import java.math.BigDecimal;
/*      */ import java.math.BigInteger;
/*      */ import java.net.MalformedURLException;
/*      */ import java.net.URL;
/*      */ import java.sql.SQLException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Enumeration;
/*      */ import java.util.Iterator;
/*      */ import java.util.MissingResourceException;
/*      */ import javax.servlet.ServletException;
/*      */ import javax.servlet.UnavailableException;
/*      */ import javax.servlet.http.HttpServlet;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import javax.servlet.http.HttpServletResponse;
/*      */ import javax.sql.DataSource;
/*      */ import org.apache.commons.beanutils.BeanUtils;
/*      */ import org.apache.commons.beanutils.ConvertUtils;
/*      */ import org.apache.commons.beanutils.Converter;
/*      */ import org.apache.commons.beanutils.PropertyUtils;
/*      */ import org.apache.commons.beanutils.converters.BigDecimalConverter;
/*      */ import org.apache.commons.beanutils.converters.BigIntegerConverter;
/*      */ import org.apache.commons.beanutils.converters.BooleanConverter;
/*      */ import org.apache.commons.beanutils.converters.ByteConverter;
/*      */ import org.apache.commons.beanutils.converters.CharacterConverter;
/*      */ import org.apache.commons.beanutils.converters.DoubleConverter;
/*      */ import org.apache.commons.beanutils.converters.FloatConverter;
/*      */ import org.apache.commons.beanutils.converters.IntegerConverter;
/*      */ import org.apache.commons.beanutils.converters.LongConverter;
/*      */ import org.apache.commons.beanutils.converters.ShortConverter;
/*      */ import org.apache.commons.collections.FastHashMap;
/*      */ import org.apache.commons.digester.Digester;
/*      */ import org.apache.commons.digester.RuleSet;
/*      */ import org.apache.commons.logging.Log;
/*      */ import org.apache.commons.logging.LogFactory;
/*      */ import org.apache.struts.config.ActionConfig;
/*      */ import org.apache.struts.config.ApplicationConfig;
/*      */ import org.apache.struts.config.ConfigRuleSet;
/*      */ import org.apache.struts.config.ControllerConfig;
/*      */ import org.apache.struts.config.DataSourceConfig;
/*      */ import org.apache.struts.config.FormBeanConfig;
/*      */ import org.apache.struts.config.ForwardConfig;
/*      */ import org.apache.struts.config.MessageResourcesConfig;
/*      */ import org.apache.struts.config.ModuleConfig;
/*      */ import org.apache.struts.config.ModuleConfigFactory;
/*      */ import org.apache.struts.config.PlugInConfig;
/*      */ import org.apache.struts.config.impl.ModuleConfigImpl;
/*      */ import org.apache.struts.util.GenericDataSource;
/*      */ import org.apache.struts.util.MessageResources;
/*      */ import org.apache.struts.util.MessageResourcesFactory;
/*      */ import org.apache.struts.util.RequestUtils;
/*      */ import org.apache.struts.util.ServletContextWriter;
/*      */ import org.xml.sax.InputSource;
/*      */ import org.xml.sax.SAXException;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ActionServlet
/*      */   extends HttpServlet
/*      */ {
/*  324 */   protected String config = "/WEB-INF/struts-config.xml";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  332 */   protected Digester configDigester = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean convertNull = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  348 */   protected FastHashMap dataSources = new FastHashMap();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  355 */   protected int debug = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  361 */   protected MessageResources internal = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  368 */   protected String internalName = "org.apache.struts.action.ActionResources";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  375 */   protected static Log log = LogFactory.getLog(ActionServlet.class);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  383 */   protected RequestProcessor processor = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  391 */   protected String[] registrations = new String[] { "-//Apache Software Foundation//DTD Struts Configuration 1.0//EN", "/org/apache/struts/resources/struts-config_1_0.dtd", "-//Apache Software Foundation//DTD Struts Configuration 1.1//EN", "/org/apache/struts/resources/struts-config_1_1.dtd", "-//Sun Microsystems, Inc.//DTD Web Application 2.2//EN", "/org/apache/struts/resources/web-app_2_2.dtd", "-//Sun Microsystems, Inc.//DTD Web Application 2.3//EN", "/org/apache/struts/resources/web-app_2_3.dtd" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  407 */   protected String servletMapping = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  414 */   protected String servletName = null;
/*      */ 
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
/*  426 */     if (log.isDebugEnabled()) {
/*  427 */       log.debug(this.internal.getMessage("finalizing"));
/*      */     }
/*      */     
/*  430 */     destroyModules();
/*  431 */     destroyDataSources();
/*  432 */     destroyInternal();
/*  433 */     getServletContext().removeAttribute("org.apache.struts.action.ACTION_SERVLET");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  438 */     ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
/*  439 */     if (classLoader == null) {
/*  440 */       classLoader = ActionServlet.class.getClassLoader();
/*      */     }
/*      */     try {
/*  443 */       LogFactory.release(classLoader);
/*      */     }
/*  445 */     catch (Throwable t) {}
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
/*      */   public void init() throws ServletException {
/*  464 */     initInternal();
/*  465 */     initOther();
/*  466 */     initServlet();
/*      */ 
/*      */     
/*  469 */     getServletContext().setAttribute("org.apache.struts.action.ACTION_SERVLET", this);
/*  470 */     ModuleConfig moduleConfig = initModuleConfig("", this.config);
/*  471 */     initModuleMessageResources(moduleConfig);
/*  472 */     initModuleDataSources(moduleConfig);
/*  473 */     initModulePlugIns(moduleConfig);
/*  474 */     moduleConfig.freeze();
/*  475 */     Enumeration names = getServletConfig().getInitParameterNames();
/*  476 */     while (names.hasMoreElements()) {
/*  477 */       String name = names.nextElement();
/*  478 */       if (!name.startsWith("config/")) {
/*      */         continue;
/*      */       }
/*  481 */       String prefix = name.substring(6);
/*  482 */       moduleConfig = initModuleConfig(prefix, getServletConfig().getInitParameter(name));
/*      */       
/*  484 */       initModuleMessageResources(moduleConfig);
/*  485 */       initModuleDataSources(moduleConfig);
/*  486 */       initModulePlugIns(moduleConfig);
/*  487 */       moduleConfig.freeze();
/*      */     } 
/*  489 */     destroyConfigDigester();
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
/*      */   public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/*  507 */     process(request, response);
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
/*      */   public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/*  525 */     process(request, response);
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
/*      */   public void addServletMapping(String servletName, String urlPattern) {
/*  542 */     if (log.isDebugEnabled()) {
/*  543 */       log.debug("Process servletName=" + servletName + ", urlPattern=" + urlPattern);
/*      */     }
/*      */     
/*  546 */     if (servletName == null) {
/*      */       return;
/*      */     }
/*  549 */     if (servletName.equals(this.servletName)) {
/*  550 */       this.servletMapping = urlPattern;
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
/*      */   public DataSource findDataSource(String key) {
/*  565 */     if (key == null) {
/*  566 */       return (DataSource)this.dataSources.get("org.apache.struts.action.DATA_SOURCE");
/*      */     }
/*  568 */     return (DataSource)this.dataSources.get(key);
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
/*      */   public ActionFormBean findFormBean(String name) {
/*  583 */     ActionFormBeans afb = (ActionFormBeans)getServletContext().getAttribute("org.apache.struts.action.FORM_BEANS");
/*      */     
/*  585 */     if (afb == null) {
/*  586 */       return null;
/*      */     }
/*  588 */     return afb.findFormBean(name);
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
/*      */   public ActionForward findForward(String name) {
/*  603 */     ActionForwards af = (ActionForwards)getServletContext().getAttribute("org.apache.struts.action.FORWARDS");
/*      */     
/*  605 */     if (af == null) {
/*  606 */       return null;
/*      */     }
/*  608 */     return af.findForward(name);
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
/*      */   public ActionMapping findMapping(String path) {
/*  623 */     ActionMappings am = (ActionMappings)getServletContext().getAttribute("org.apache.struts.action.MAPPINGS");
/*      */     
/*  625 */     if (am == null) {
/*  626 */       return null;
/*      */     }
/*  628 */     return am.findMapping(path);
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
/*      */   public int getDebug() {
/*  641 */     return this.debug;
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
/*      */   public MessageResources getInternal() {
/*  653 */     return this.internal;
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
/*      */   public MessageResources getResources() {
/*  668 */     return (MessageResources)getServletContext().getAttribute("org.apache.struts.action.MESSAGE");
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
/*      */   public void log(String message, int level) {
/*  685 */     if (this.debug >= level) {
/*  686 */       log(message);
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
/*      */   protected void destroyApplications() {
/*  702 */     destroyModules();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void destroyModules() {
/*  712 */     ArrayList values = new ArrayList();
/*  713 */     Enumeration names = getServletContext().getAttributeNames();
/*  714 */     while (names.hasMoreElements()) {
/*  715 */       values.add(names.nextElement());
/*      */     }
/*      */     
/*  718 */     Iterator keys = values.iterator();
/*  719 */     while (keys.hasNext()) {
/*  720 */       String name = keys.next();
/*  721 */       Object value = getServletContext().getAttribute(name);
/*  722 */       if (value instanceof ModuleConfig) {
/*  723 */         ModuleConfig config = (ModuleConfig)value;
/*      */         try {
/*  725 */           getRequestProcessor(config).destroy();
/*      */         } catch (ServletException e) {
/*  727 */           log.error(e);
/*      */         } 
/*      */         
/*  730 */         getServletContext().removeAttribute(name);
/*      */         
/*  732 */         PlugIn[] plugIns = (PlugIn[])getServletContext().getAttribute("org.apache.struts.action.PLUG_INS" + config.getPrefix());
/*      */ 
/*      */         
/*  735 */         if (plugIns != null) {
/*  736 */           for (int i = 0; i < plugIns.length; i++) {
/*  737 */             int j = plugIns.length - i + 1;
/*  738 */             plugIns[j].destroy();
/*      */           } 
/*  740 */           getServletContext().removeAttribute("org.apache.struts.action.PLUG_INS" + config.getPrefix());
/*      */         } 
/*      */       } 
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
/*      */   protected void destroyConfigDigester() {
/*  755 */     this.configDigester = null;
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
/*      */   protected void destroyDataSources() {
/*  768 */     synchronized (this.dataSources) {
/*  769 */       Iterator keys = this.dataSources.keySet().iterator();
/*  770 */       while (keys.hasNext()) {
/*  771 */         String key = keys.next();
/*  772 */         getServletContext().removeAttribute(key);
/*  773 */         DataSource dataSource = findDataSource(key);
/*  774 */         if (dataSource instanceof GenericDataSource) {
/*  775 */           if (log.isDebugEnabled()) {
/*  776 */             log.debug(this.internal.getMessage("dataSource.destroy", key));
/*      */           }
/*      */           try {
/*  779 */             ((GenericDataSource)dataSource).close();
/*      */           } catch (SQLException e) {
/*  781 */             log.error(this.internal.getMessage("destroyDataSource", key), e);
/*      */           } 
/*      */         } 
/*      */       } 
/*  785 */       this.dataSources.clear();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void destroyInternal() {
/*  796 */     this.internal = null;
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
/*      */   protected ApplicationConfig getApplicationConfig(HttpServletRequest request) {
/*  816 */     return new ApplicationConfig((ModuleConfigImpl)getModuleConfig(request));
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
/*      */   protected ModuleConfig getModuleConfig(HttpServletRequest request) {
/*  829 */     ModuleConfig config = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/*      */     
/*  831 */     if (config == null) {
/*  832 */       config = (ModuleConfig)getServletContext().getAttribute("org.apache.struts.action.MODULE");
/*      */     }
/*      */     
/*  835 */     return config;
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
/*      */   protected synchronized RequestProcessor getRequestProcessor(ModuleConfig config) throws ServletException {
/*  854 */     String key = "org.apache.struts.action.REQUEST_PROCESSOR" + config.getPrefix();
/*  855 */     RequestProcessor processor = (RequestProcessor)getServletContext().getAttribute(key);
/*      */ 
/*      */     
/*  858 */     if (processor == null) {
/*      */       try {
/*  860 */         processor = (RequestProcessor)RequestUtils.applicationInstance(config.getControllerConfig().getProcessorClass());
/*      */       
/*      */       }
/*      */       catch (Exception e) {
/*      */         
/*  865 */         throw new UnavailableException("Cannot initialize RequestProcessor of class " + config.getControllerConfig().getProcessorClass() + ": " + e);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  872 */       processor.init(this, config);
/*  873 */       getServletContext().setAttribute(key, processor);
/*      */     } 
/*      */     
/*  876 */     return processor;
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
/*      */   protected ApplicationConfig initApplicationConfig(String prefix, String path) throws ServletException {
/*  899 */     return new ApplicationConfig((ModuleConfigImpl)initModuleConfig(prefix, path));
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
/*      */   protected ModuleConfig initModuleConfig(String prefix, String paths) throws ServletException {
/*  915 */     if (log.isDebugEnabled()) {
/*  916 */       log.debug("Initializing module path '" + prefix + "' configuration from '" + paths + "'");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  926 */     ModuleConfigFactory factoryObject = ModuleConfigFactory.createFactory();
/*  927 */     ModuleConfig config = factoryObject.createModuleConfig(prefix);
/*      */ 
/*      */     
/*  930 */     String mapping = getServletConfig().getInitParameter("mapping");
/*  931 */     if (mapping != null) {
/*  932 */       config.setActionMappingClass(mapping);
/*      */     }
/*      */ 
/*      */     
/*  936 */     Digester digester = initConfigDigester();
/*      */ 
/*      */     
/*  939 */     while (paths.length() > 0) {
/*  940 */       digester.push(config);
/*  941 */       String path = null;
/*  942 */       int comma = paths.indexOf(',');
/*  943 */       if (comma >= 0) {
/*  944 */         path = paths.substring(0, comma).trim();
/*  945 */         paths = paths.substring(comma + 1);
/*      */       } else {
/*  947 */         path = paths.trim();
/*  948 */         paths = "";
/*      */       } 
/*      */       
/*  951 */       if (path.length() < 1) {
/*      */         break;
/*      */       }
/*      */       
/*  955 */       parseModuleConfigFile(prefix, paths, config, digester, path);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  960 */     FormBeanConfig[] fbs = config.findFormBeanConfigs();
/*  961 */     for (int i = 0; i < fbs.length; i++) {
/*  962 */       if (fbs[i].getDynamic()) {
/*  963 */         DynaActionFormClass.createDynaActionFormClass(fbs[i]);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  969 */     if (prefix.length() < 1) {
/*  970 */       defaultControllerConfig(config);
/*  971 */       defaultMessageResourcesConfig(config);
/*  972 */       defaultFormBeansConfig(config);
/*  973 */       defaultForwardsConfig(config);
/*  974 */       defaultMappingsConfig(config);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  979 */     return config;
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
/*      */   private void parseModuleConfigFile(String prefix, String paths, ModuleConfig config, Digester digester, String path) throws UnavailableException {
/* 1000 */     InputStream input = null;
/*      */     try {
/* 1002 */       URL url = getServletContext().getResource(path);
/* 1003 */       InputSource is = new InputSource(url.toExternalForm());
/* 1004 */       input = getServletContext().getResourceAsStream(path);
/* 1005 */       is.setByteStream(input);
/* 1006 */       digester.parse(is);
/* 1007 */       getServletContext().setAttribute("org.apache.struts.action.MODULE" + prefix, config);
/*      */     } catch (MalformedURLException e) {
/*      */       
/* 1010 */       handleConfigException(paths, e);
/*      */     } catch (IOException e) {
/* 1012 */       handleConfigException(paths, e);
/*      */     } catch (SAXException e) {
/* 1014 */       handleConfigException(paths, e);
/*      */     } finally {
/* 1016 */       if (input != null) {
/*      */         try {
/* 1018 */           input.close();
/*      */         } catch (IOException e) {
/* 1020 */           throw new UnavailableException(e.getMessage());
/*      */         } 
/*      */       }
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
/*      */   private void handleConfigException(String paths, Exception e) throws UnavailableException {
/* 1034 */     log.error(this.internal.getMessage("configParse", paths), e);
/* 1035 */     throw new UnavailableException(this.internal.getMessage("configParse", paths));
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
/*      */   protected void initApplicationDataSources(ModuleConfig config) throws ServletException {
/* 1048 */     initModuleDataSources(config);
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
/*      */   protected void initModuleDataSources(ModuleConfig config) throws ServletException {
/* 1061 */     if (log.isDebugEnabled()) {
/* 1062 */       log.debug("Initializing module path '" + config.getPrefix() + "' data sources");
/*      */     }
/*      */ 
/*      */     
/* 1066 */     ServletContextWriter scw = new ServletContextWriter(getServletContext());
/*      */     
/* 1068 */     DataSourceConfig[] dscs = config.findDataSourceConfigs();
/* 1069 */     if (dscs == null) {
/* 1070 */       dscs = new DataSourceConfig[0];
/*      */     }
/*      */     
/* 1073 */     this.dataSources.setFast(false);
/* 1074 */     for (int i = 0; i < dscs.length; i++) {
/* 1075 */       if (log.isDebugEnabled()) {
/* 1076 */         log.debug("Initializing module path '" + config.getPrefix() + "' data source '" + dscs[i].getKey() + "'");
/*      */       }
/*      */       
/* 1079 */       DataSource ds = null;
/*      */       try {
/* 1081 */         ds = (DataSource)RequestUtils.applicationInstance(dscs[i].getType());
/*      */         
/* 1083 */         BeanUtils.populate(ds, dscs[i].getProperties());
/* 1084 */         if (ds instanceof GenericDataSource) {
/* 1085 */           ((GenericDataSource)ds).open();
/*      */         }
/* 1087 */         ds.setLogWriter((PrintWriter)scw);
/*      */       } catch (Exception e) {
/*      */         
/* 1090 */         log.error(this.internal.getMessage("dataSource.init", dscs[i].getKey()), e);
/* 1091 */         throw new UnavailableException(this.internal.getMessage("dataSource.init", dscs[i].getKey()));
/*      */       } 
/*      */       
/* 1094 */       getServletContext().setAttribute(dscs[i].getKey() + config.getPrefix(), ds);
/*      */       
/* 1096 */       this.dataSources.put(dscs[i].getKey(), ds);
/*      */     } 
/* 1098 */     this.dataSources.setFast(true);
/*      */ 
/*      */     
/* 1101 */     if ("".equals(config.getPrefix())) {
/* 1102 */       initDataSources();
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
/*      */   protected void initApplicationPlugIns(ModuleConfig config) throws ServletException {
/* 1119 */     initModulePlugIns(config);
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
/*      */   protected void initModulePlugIns(ModuleConfig config) throws ServletException {
/* 1132 */     if (log.isDebugEnabled()) {
/* 1133 */       log.debug("Initializing module path '" + config.getPrefix() + "' plug ins");
/*      */     }
/*      */     
/* 1136 */     PlugInConfig[] plugInConfigs = config.findPlugInConfigs();
/* 1137 */     PlugIn[] plugIns = new PlugIn[plugInConfigs.length];
/*      */     
/* 1139 */     getServletContext().setAttribute("org.apache.struts.action.PLUG_INS" + config.getPrefix(), plugIns);
/* 1140 */     for (int i = 0; i < plugIns.length; i++) {
/*      */       try {
/* 1142 */         plugIns[i] = (PlugIn)RequestUtils.applicationInstance(plugInConfigs[i].getClassName());
/*      */         
/* 1144 */         BeanUtils.populate(plugIns[i], plugInConfigs[i].getProperties());
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/* 1149 */           PropertyUtils.setProperty(plugIns[i], "currentPlugInConfigObject", plugInConfigs[i]);
/*      */ 
/*      */         
/*      */         }
/* 1153 */         catch (Exception e) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1158 */         plugIns[i].init(this, config);
/*      */       } catch (ServletException e) {
/*      */         
/* 1161 */         throw e;
/*      */       } catch (Exception e) {
/* 1163 */         String errMsg = this.internal.getMessage("plugIn.init", plugInConfigs[i].getClassName());
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1168 */         log(errMsg, e);
/* 1169 */         throw new UnavailableException(errMsg);
/*      */       } 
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
/*      */   protected void initApplicationMessageResources(ModuleConfig config) throws ServletException {
/* 1187 */     initModuleMessageResources(config);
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
/*      */   protected void initModuleMessageResources(ModuleConfig config) throws ServletException {
/* 1202 */     MessageResourcesConfig[] mrcs = config.findMessageResourcesConfigs();
/* 1203 */     for (int i = 0; i < mrcs.length; i++) {
/* 1204 */       if (mrcs[i].getFactory() != null && mrcs[i].getParameter() != null) {
/*      */ 
/*      */ 
/*      */         
/* 1208 */         if (log.isDebugEnabled()) {
/* 1209 */           log.debug("Initializing module path '" + config.getPrefix() + "' message resources from '" + mrcs[i].getParameter() + "'");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1217 */         String factory = mrcs[i].getFactory();
/* 1218 */         MessageResourcesFactory.setFactoryClass(factory);
/* 1219 */         MessageResourcesFactory factoryObject = MessageResourcesFactory.createFactory();
/*      */ 
/*      */         
/* 1222 */         MessageResources resources = factoryObject.createResources(mrcs[i].getParameter());
/*      */         
/* 1224 */         resources.setReturnNull(mrcs[i].getNull());
/* 1225 */         getServletContext().setAttribute(mrcs[i].getKey() + config.getPrefix(), resources);
/*      */       } 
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
/*      */   protected Digester initConfigDigester() throws ServletException {
/* 1245 */     if (this.configDigester != null) {
/* 1246 */       return this.configDigester;
/*      */     }
/*      */ 
/*      */     
/* 1250 */     boolean validating = true;
/* 1251 */     String value = getServletConfig().getInitParameter("validating");
/* 1252 */     if ("false".equalsIgnoreCase(value) || "no".equalsIgnoreCase(value) || "n".equalsIgnoreCase(value) || "0".equalsIgnoreCase(value))
/*      */     {
/*      */ 
/*      */ 
/*      */       
/* 1257 */       validating = false;
/*      */     }
/*      */ 
/*      */     
/* 1261 */     this.configDigester = new Digester();
/* 1262 */     this.configDigester.setNamespaceAware(true);
/* 1263 */     this.configDigester.setValidating(validating);
/* 1264 */     this.configDigester.setUseContextClassLoader(true);
/* 1265 */     this.configDigester.addRuleSet((RuleSet)new ConfigRuleSet());
/* 1266 */     for (int i = 0; i < this.registrations.length; i += 2) {
/* 1267 */       URL url = getClass().getResource(this.registrations[i + 1]);
/* 1268 */       if (url != null) {
/* 1269 */         this.configDigester.register(this.registrations[i], url.toString());
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1274 */     String rulesets = getServletConfig().getInitParameter("rulesets");
/* 1275 */     if (rulesets == null) {
/* 1276 */       rulesets = "";
/*      */     }
/* 1278 */     rulesets = rulesets.trim();
/* 1279 */     String ruleset = null;
/* 1280 */     while (rulesets.length() > 0) {
/* 1281 */       int comma = rulesets.indexOf(",");
/* 1282 */       if (comma < 0) {
/* 1283 */         ruleset = rulesets.trim();
/* 1284 */         rulesets = "";
/*      */       } else {
/* 1286 */         ruleset = rulesets.substring(0, comma).trim();
/* 1287 */         rulesets = rulesets.substring(comma + 1).trim();
/*      */       } 
/* 1289 */       if (log.isDebugEnabled()) {
/* 1290 */         log.debug("Configuring custom Digester Ruleset of type " + ruleset);
/*      */       }
/*      */       try {
/* 1293 */         RuleSet instance = (RuleSet)RequestUtils.applicationInstance(ruleset);
/* 1294 */         this.configDigester.addRuleSet(instance);
/*      */       } catch (Exception e) {
/* 1296 */         log.error("Exception configuring custom Digester RuleSet", e);
/* 1297 */         throw new ServletException(e);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1302 */     return this.configDigester;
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
/*      */   protected void initDataSources() throws ServletException {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void initInternal() throws ServletException {
/*      */     try {
/* 1329 */       this.internal = MessageResources.getMessageResources(this.internalName);
/*      */     } catch (MissingResourceException e) {
/* 1331 */       log.error("Cannot load internal resources from '" + this.internalName + "'", e);
/*      */       
/* 1333 */       throw new UnavailableException("Cannot load internal resources from '" + this.internalName + "'");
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
/*      */   protected void initOther() throws ServletException {
/* 1347 */     String value = null;
/* 1348 */     value = getServletConfig().getInitParameter("config");
/* 1349 */     if (value != null) {
/* 1350 */       this.config = value;
/*      */     }
/*      */     
/* 1353 */     value = getServletConfig().getInitParameter("debug");
/* 1354 */     if (value != null) {
/*      */       try {
/* 1356 */         this.debug = Integer.parseInt(value);
/*      */       }
/*      */       catch (NumberFormatException e) {
/*      */         
/* 1360 */         this.debug = 0;
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1366 */     value = getServletConfig().getInitParameter("convertNull");
/* 1367 */     if ("true".equalsIgnoreCase(value) || "yes".equalsIgnoreCase(value) || "on".equalsIgnoreCase(value) || "y".equalsIgnoreCase(value) || "1".equalsIgnoreCase(value))
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1373 */       this.convertNull = true;
/*      */     }
/*      */     
/* 1376 */     if (this.convertNull) {
/* 1377 */       ConvertUtils.deregister();
/* 1378 */       ConvertUtils.register((Converter)new BigDecimalConverter(null), BigDecimal.class);
/* 1379 */       ConvertUtils.register((Converter)new BigIntegerConverter(null), BigInteger.class);
/* 1380 */       ConvertUtils.register((Converter)new BooleanConverter(null), Boolean.class);
/* 1381 */       ConvertUtils.register((Converter)new ByteConverter(null), Byte.class);
/* 1382 */       ConvertUtils.register((Converter)new CharacterConverter(null), Character.class);
/* 1383 */       ConvertUtils.register((Converter)new DoubleConverter(null), Double.class);
/* 1384 */       ConvertUtils.register((Converter)new FloatConverter(null), Float.class);
/* 1385 */       ConvertUtils.register((Converter)new IntegerConverter(null), Integer.class);
/* 1386 */       ConvertUtils.register((Converter)new LongConverter(null), Long.class);
/* 1387 */       ConvertUtils.register((Converter)new ShortConverter(null), Short.class);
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
/*      */   protected void initServlet() throws ServletException {
/* 1402 */     this.servletName = getServletConfig().getServletName();
/*      */ 
/*      */     
/* 1405 */     Digester digester = new Digester();
/* 1406 */     digester.push(this);
/* 1407 */     digester.setNamespaceAware(true);
/* 1408 */     digester.setValidating(false);
/*      */ 
/*      */     
/* 1411 */     for (int i = 0; i < this.registrations.length; i += 2) {
/* 1412 */       URL url = getClass().getResource(this.registrations[i + 1]);
/* 1413 */       if (url != null) {
/* 1414 */         digester.register(this.registrations[i], url.toString());
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1419 */     digester.addCallMethod("web-app/servlet-mapping", "addServletMapping", 2);
/*      */     
/* 1421 */     digester.addCallParam("web-app/servlet-mapping/servlet-name", 0);
/* 1422 */     digester.addCallParam("web-app/servlet-mapping/url-pattern", 1);
/*      */ 
/*      */     
/* 1425 */     if (log.isDebugEnabled()) {
/* 1426 */       log.debug("Scanning web.xml for controller servlet mapping");
/*      */     }
/*      */     
/* 1429 */     InputStream input = getServletContext().getResourceAsStream("/WEB-INF/web.xml");
/*      */ 
/*      */     
/*      */     try {
/* 1433 */       digester.parse(input);
/*      */     } catch (IOException e) {
/*      */       
/* 1436 */       log.error(this.internal.getMessage("configWebXml"), e);
/* 1437 */       throw new ServletException(e);
/*      */     } catch (SAXException e) {
/*      */       
/* 1440 */       log.error(this.internal.getMessage("configWebXml"), e);
/* 1441 */       throw new ServletException(e);
/*      */     } finally {
/*      */       
/* 1444 */       if (input != null) {
/*      */         try {
/* 1446 */           input.close();
/*      */         } catch (IOException e) {
/* 1448 */           log.error(this.internal.getMessage("configWebXml"), e);
/* 1449 */           throw new ServletException(e);
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1455 */     if (log.isDebugEnabled()) {
/* 1456 */       log.debug("Mapping for servlet '" + this.servletName + "' = '" + this.servletMapping + "'");
/*      */     }
/*      */ 
/*      */     
/* 1460 */     if (this.servletMapping != null) {
/* 1461 */       getServletContext().setAttribute("org.apache.struts.action.SERVLET_MAPPING", this.servletMapping);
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
/*      */   protected void process(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
/* 1481 */     RequestUtils.selectModule(request, getServletContext());
/* 1482 */     getRequestProcessor(getModuleConfig(request)).process(request, response);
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
/*      */   private void defaultControllerConfig(ModuleConfig config) {
/* 1503 */     String value = null;
/* 1504 */     ControllerConfig cc = config.getControllerConfig();
/*      */     
/* 1506 */     value = getServletConfig().getInitParameter("bufferSize");
/* 1507 */     if (value != null) {
/* 1508 */       cc.setBufferSize(Integer.parseInt(value));
/*      */     }
/*      */     
/* 1511 */     value = getServletConfig().getInitParameter("content");
/* 1512 */     if (value != null) {
/* 1513 */       cc.setContentType(value);
/*      */     }
/*      */     
/* 1516 */     value = getServletConfig().getInitParameter("locale");
/*      */     
/* 1518 */     if (value != null) {
/* 1519 */       if ("true".equalsIgnoreCase(value) || "yes".equalsIgnoreCase(value)) {
/* 1520 */         cc.setLocale(true);
/*      */       } else {
/* 1522 */         cc.setLocale(false);
/*      */       } 
/*      */     }
/*      */     
/* 1526 */     value = getServletConfig().getInitParameter("maxFileSize");
/* 1527 */     if (value != null) {
/* 1528 */       cc.setMaxFileSize(value);
/*      */     }
/*      */     
/* 1531 */     value = getServletConfig().getInitParameter("nocache");
/* 1532 */     if (value != null) {
/* 1533 */       if ("true".equalsIgnoreCase(value) || "yes".equalsIgnoreCase(value)) {
/* 1534 */         cc.setNocache(true);
/*      */       } else {
/* 1536 */         cc.setNocache(false);
/*      */       } 
/*      */     }
/*      */     
/* 1540 */     value = getServletConfig().getInitParameter("multipartClass");
/* 1541 */     if (value != null) {
/* 1542 */       cc.setMultipartClass(value);
/*      */     }
/*      */     
/* 1545 */     value = getServletConfig().getInitParameter("tempDir");
/* 1546 */     if (value != null) {
/* 1547 */       cc.setTempDir(value);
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
/*      */   private void defaultFormBeansConfig(ModuleConfig config) {
/* 1566 */     FormBeanConfig[] fbcs = config.findFormBeanConfigs();
/* 1567 */     ActionFormBeans afb = new ActionFormBeans();
/* 1568 */     afb.setFast(false);
/* 1569 */     for (int i = 0; i < fbcs.length; i++) {
/* 1570 */       afb.addFormBean((ActionFormBean)fbcs[i]);
/*      */     }
/* 1572 */     afb.setFast(true);
/* 1573 */     getServletContext().setAttribute("org.apache.struts.action.FORM_BEANS", afb);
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
/*      */   private void defaultForwardsConfig(ModuleConfig config) {
/* 1591 */     ForwardConfig[] fcs = config.findForwardConfigs();
/* 1592 */     ActionForwards af = new ActionForwards();
/* 1593 */     af.setFast(false);
/* 1594 */     for (int i = 0; i < fcs.length; i++) {
/* 1595 */       af.addForward((ActionForward)fcs[i]);
/*      */     }
/* 1597 */     af.setFast(true);
/* 1598 */     getServletContext().setAttribute("org.apache.struts.action.FORWARDS", af);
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
/*      */   private void defaultMappingsConfig(ModuleConfig config) {
/* 1616 */     ActionConfig[] acs = config.findActionConfigs();
/* 1617 */     ActionMappings am = new ActionMappings();
/* 1618 */     am.setServlet(this);
/* 1619 */     am.setFast(false);
/* 1620 */     for (int i = 0; i < acs.length; i++) {
/* 1621 */       am.addMapping((ActionMapping)acs[i]);
/*      */     }
/* 1623 */     am.setFast(true);
/* 1624 */     getServletContext().setAttribute("org.apache.struts.action.MAPPINGS", am);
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
/*      */   private void defaultMessageResourcesConfig(ModuleConfig config) {
/* 1641 */     String value = null;
/*      */     
/* 1643 */     MessageResourcesConfig mrc = config.findMessageResourcesConfig("org.apache.struts.action.MESSAGE");
/*      */     
/* 1645 */     if (mrc == null) {
/* 1646 */       mrc = new MessageResourcesConfig();
/* 1647 */       mrc.setKey("org.apache.struts.action.MESSAGE");
/* 1648 */       config.addMessageResourcesConfig(mrc);
/*      */     } 
/* 1650 */     value = getServletConfig().getInitParameter("application");
/* 1651 */     if (value != null) {
/* 1652 */       mrc.setParameter(value);
/*      */     }
/* 1654 */     value = getServletConfig().getInitParameter("factory");
/* 1655 */     if (value != null) {
/* 1656 */       mrc.setFactory(value);
/*      */     }
/* 1658 */     value = getServletConfig().getInitParameter("null");
/* 1659 */     if (value != null)
/* 1660 */       if (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("yes")) {
/*      */         
/* 1662 */         mrc.setNull(true);
/*      */       } else {
/* 1664 */         mrc.setNull(false);
/*      */       }  
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/ActionServlet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */