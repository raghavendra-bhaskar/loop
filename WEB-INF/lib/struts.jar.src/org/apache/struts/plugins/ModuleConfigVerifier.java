/*     */ package org.apache.struts.plugins;
/*     */ 
/*     */ import javax.servlet.ServletException;
/*     */ import org.apache.struts.action.ActionServlet;
/*     */ import org.apache.struts.action.PlugIn;
/*     */ import org.apache.struts.config.ForwardConfig;
/*     */ import org.apache.struts.config.MessageResourcesConfig;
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
/*     */ public class ModuleConfigVerifier
/*     */   implements PlugIn
/*     */ {
/* 102 */   protected ModuleConfig config = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 108 */   protected ActionServlet servlet = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean fatal = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFatal() {
/* 125 */     return this.fatal;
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
/*     */   public void setFatal(boolean fatal) {
/* 137 */     this.fatal = fatal;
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
/*     */   public void destroy() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(ActionServlet servlet, ModuleConfig config) throws ServletException {
/* 171 */     this.servlet = servlet;
/* 172 */     this.config = config;
/* 173 */     boolean ok = true;
/* 174 */     log(servlet.getInternal().getMessage("configVerifying"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 182 */     if (!verifyActionMappingClass()) {
/* 183 */       ok = false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     if (!verifyForwardConfigs()) {
/* 200 */       ok = false;
/*     */     }
/* 202 */     if (!verifyMessageResourcesConfigs()) {
/* 203 */       ok = false;
/*     */     }
/* 205 */     if (!verifyPlugInConfigs()) {
/* 206 */       ok = false;
/*     */     }
/*     */ 
/*     */     
/* 210 */     log(servlet.getInternal().getMessage("configCompleted"));
/* 211 */     if (!ok && isFatal()) {
/* 212 */       throw new ServletException(servlet.getInternal().getMessage("configFatal"));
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
/*     */   protected void log(String message) {
/* 232 */     String output = "[" + this.config.getPrefix() + "]: " + message;
/* 233 */     this.servlet.log(output);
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
/*     */   protected boolean verifyActionMappingClass() {
/* 245 */     String amcName = this.config.getActionMappingClass();
/* 246 */     if (amcName == null) {
/* 247 */       log(this.servlet.getInternal().getMessage("verifyActionMappingClass.missing"));
/*     */       
/* 249 */       return false;
/*     */     } 
/*     */     try {
/* 252 */       Class amcClass = RequestUtils.applicationClass(amcName);
/*     */     } catch (ClassNotFoundException e) {
/* 254 */       log(this.servlet.getInternal().getMessage("verifyActionMappingClass.invalid", amcName));
/*     */       
/* 256 */       return false;
/*     */     } 
/* 258 */     return true;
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
/*     */   protected boolean verifyForwardConfigs() {
/* 270 */     boolean ok = true;
/* 271 */     ForwardConfig[] fcs = this.config.findForwardConfigs();
/* 272 */     for (int i = 0; i < fcs.length; i++) {
/* 273 */       String path = fcs[i].getPath();
/* 274 */       if (path == null) {
/* 275 */         log(this.servlet.getInternal().getMessage("verifyForwardConfigs.missing", fcs[i].getName()));
/*     */ 
/*     */         
/* 278 */         ok = false;
/* 279 */       } else if (!path.startsWith("/")) {
/* 280 */         log(this.servlet.getInternal().getMessage("verifyForwardConfigs.invalid", path, fcs[i].getName()));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 285 */     return ok;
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
/*     */   protected boolean verifyMessageResourcesConfigs() {
/* 297 */     boolean ok = true;
/* 298 */     MessageResourcesConfig[] mrcs = this.config.findMessageResourcesConfigs();
/* 299 */     for (int i = 0; i < mrcs.length; i++) {
/* 300 */       String factory = mrcs[i].getFactory();
/* 301 */       if (factory == null) {
/* 302 */         log(this.servlet.getInternal().getMessage("verifyMessageResourcesConfigs.missing"));
/*     */         
/* 304 */         ok = false;
/*     */       } else {
/*     */         try {
/* 307 */           Class clazz = RequestUtils.applicationClass(factory);
/*     */         } catch (ClassNotFoundException e) {
/* 309 */           log(this.servlet.getInternal().getMessage("verifyMessageResourcesConfigs.invalid", factory));
/*     */ 
/*     */           
/* 312 */           ok = false;
/*     */         } 
/*     */       } 
/* 315 */       String key = mrcs[i].getKey();
/* 316 */       if (key == null) {
/* 317 */         log(this.servlet.getInternal().getMessage("verifyMessageResourcesConfigs.key"));
/*     */       }
/*     */     } 
/*     */     
/* 321 */     return ok;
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
/*     */   protected boolean verifyPlugInConfigs() {
/* 333 */     boolean ok = true;
/* 334 */     PlugInConfig[] pics = this.config.findPlugInConfigs();
/* 335 */     for (int i = 0; i < pics.length; i++) {
/* 336 */       String className = pics[i].getClassName();
/* 337 */       if (className == null) {
/* 338 */         log(this.servlet.getInternal().getMessage("verifyPlugInConfigs.missing"));
/*     */         
/* 340 */         ok = false;
/*     */       } else {
/*     */         try {
/* 343 */           Class clazz = RequestUtils.applicationClass(className);
/*     */         } catch (ClassNotFoundException e) {
/* 345 */           log(this.servlet.getInternal().getMessage("verifyPlugInConfigs.invalid", className));
/*     */           
/* 347 */           ok = false;
/*     */         } 
/*     */       } 
/*     */     } 
/* 351 */     return ok;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/plugins/ModuleConfigVerifier.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */