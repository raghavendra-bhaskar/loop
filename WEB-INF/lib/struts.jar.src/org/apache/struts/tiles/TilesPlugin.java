/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.UnavailableException;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.action.ActionServlet;
/*     */ import org.apache.struts.action.PlugIn;
/*     */ import org.apache.struts.action.RequestProcessor;
/*     */ import org.apache.struts.config.ControllerConfig;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ import org.apache.struts.config.PlugInConfig;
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
/*     */ public class TilesPlugin
/*     */   implements PlugIn
/*     */ {
/* 106 */   protected static Log log = LogFactory.getLog(TilesPlugin.class);
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean moduleAware = false;
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected String tilesUtilImplClassname = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefinitionsFactory definitionFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected PlugInConfig currentPlugInConfigObject;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isModuleAware() {
/* 130 */     return this.moduleAware;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setModuleAware(boolean moduleAware) {
/* 141 */     this.moduleAware = moduleAware;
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
/*     */   public void init(ActionServlet servlet, ModuleConfig moduleConfig) throws ServletException {
/* 159 */     DefinitionsFactoryConfig factoryConfig = readFactoryConfig(servlet, moduleConfig);
/*     */ 
/*     */     
/* 162 */     factoryConfig.setFactoryName(moduleConfig.getPrefix());
/*     */     
/* 164 */     initRequestProcessorClass(moduleConfig);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     if (!TilesUtil.isTilesUtilImplSet())
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 176 */       if (getTilesUtilImplClassname() == null) {
/*     */         
/* 178 */         if (isModuleAware()) {
/*     */           
/* 180 */           TilesUtil.setTilesUtil(new TilesUtilStrutsModulesImpl());
/*     */         }
/*     */         else {
/*     */           
/* 184 */           TilesUtil.setTilesUtil(new TilesUtilStrutsImpl());
/*     */         } 
/*     */       } else {
/*     */ 
/*     */         
/*     */         try {
/*     */           
/* 191 */           TilesUtilStrutsImpl impl = RequestUtils.applicationClass(getTilesUtilImplClassname()).newInstance();
/*     */ 
/*     */ 
/*     */           
/* 195 */           TilesUtil.setTilesUtil(impl);
/*     */         }
/*     */         catch (ClassCastException ex) {
/*     */           
/* 199 */           throw new ServletException("Can't set TilesUtil implementation to '" + getTilesUtilImplClassname() + "'. TilesUtil implementation should be a subclass of '" + TilesUtilStrutsImpl.class.getName() + "'");
/*     */ 
/*     */         
/*     */         }
/*     */         catch (Exception ex) {
/*     */ 
/*     */ 
/*     */           
/* 207 */           throw new ServletException("Can't set TilesUtil implementation.", ex);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 214 */     this.definitionFactory = ((TilesUtilStrutsImpl)TilesUtil.getTilesUtil()).getDefinitionsFactory(servlet.getServletContext(), moduleConfig);
/* 215 */     if (this.definitionFactory != null) {
/*     */       
/* 217 */       if (log.isInfoEnabled()) {
/* 218 */         log.info("Factory already exists for module '" + moduleConfig.getPrefix() + "'. The factory found is from module '" + this.definitionFactory.getConfig().getFactoryName() + "'. No new creation.");
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 230 */       this.definitionFactory = TilesUtil.createDefinitionsFactory(servlet.getServletContext(), factoryConfig);
/*     */     }
/*     */     catch (DefinitionsFactoryException ex) {
/*     */       
/* 234 */       log.error("Can't create Tiles definition factory for module '" + moduleConfig.getPrefix() + "'.");
/* 235 */       throw new ServletException(ex);
/*     */     } 
/*     */     
/* 238 */     log.info("Tiles definition factory loaded for module '" + moduleConfig.getPrefix() + "'.");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void destroy() {
/* 245 */     this.definitionFactory.destroy();
/* 246 */     this.definitionFactory = null;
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
/*     */   protected DefinitionsFactoryConfig readFactoryConfig(ActionServlet servlet, ModuleConfig config) throws ServletException {
/* 263 */     DefinitionsFactoryConfig factoryConfig = new DefinitionsFactoryConfig();
/*     */ 
/*     */     
/*     */     try {
/* 267 */       DefinitionsUtil.populateDefinitionsFactoryConfig(factoryConfig, servlet.getServletConfig());
/*     */     }
/*     */     catch (Exception ex) {
/*     */       
/* 271 */       if (log.isDebugEnabled())
/* 272 */         log.debug("", ex); 
/* 273 */       ex.printStackTrace();
/* 274 */       throw new UnavailableException("Can't populate DefinitionsFactoryConfig class from 'web.xml': " + ex.getMessage());
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 279 */       Map strutsProperties = findStrutsPlugInConfigProperties(servlet, config);
/* 280 */       factoryConfig.populate(strutsProperties);
/*     */     }
/*     */     catch (Exception ex) {
/*     */       
/* 284 */       if (log.isDebugEnabled())
/* 285 */         log.debug("", ex); 
/* 286 */       throw new UnavailableException("Can't populate DefinitionsFactoryConfig class from '" + config.getPrefix() + "/struts-config.xml':" + ex.getMessage());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 291 */     return factoryConfig;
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
/*     */   protected Map findStrutsPlugInConfigProperties(ActionServlet servlet, ModuleConfig config) throws ServletException {
/* 309 */     return this.currentPlugInConfigObject.getProperties();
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
/*     */   protected void initRequestProcessorClass(ModuleConfig config) throws ServletException {
/*     */     Class configProcessorClass;
/* 324 */     String tilesProcessorClassname = TilesRequestProcessor.class.getName();
/* 325 */     ControllerConfig ctrlConfig = config.getControllerConfig();
/* 326 */     String configProcessorClassname = ctrlConfig.getProcessorClass();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 332 */       configProcessorClass = RequestUtils.applicationClass(configProcessorClassname);
/*     */     }
/*     */     catch (ClassNotFoundException ex) {
/*     */       
/* 336 */       log.fatal("Can't set TilesRequestProcessor: bad class name '" + configProcessorClassname + "'.");
/*     */ 
/*     */       
/* 339 */       throw new ServletException(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 344 */     if (configProcessorClassname.equals(RequestProcessor.class.getName()) || configProcessorClassname.endsWith(tilesProcessorClassname)) {
/*     */ 
/*     */       
/* 347 */       ctrlConfig.setProcessorClass(tilesProcessorClassname);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 352 */     Class tilesProcessorClass = TilesRequestProcessor.class;
/* 353 */     if (!tilesProcessorClass.isAssignableFrom(configProcessorClass)) {
/*     */       
/* 355 */       String msg = "TilesPlugin : Specified RequestProcessor not compatible with TilesRequestProcessor";
/* 356 */       if (log.isFatalEnabled())
/*     */       {
/* 358 */         log.fatal(msg);
/*     */       }
/* 360 */       throw new ServletException(msg);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTilesUtilImplClassname(String tilesUtilImplClassname) {
/* 371 */     this.tilesUtilImplClassname = tilesUtilImplClassname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTilesUtilImplClassname() {
/* 379 */     return this.tilesUtilImplClassname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCurrentPlugInConfigObject(PlugInConfig plugInConfigObject) {
/* 389 */     this.currentPlugInConfigObject = plugInConfigObject;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/TilesPlugin.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */