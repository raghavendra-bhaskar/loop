/*     */ package org.apache.struts.validator;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.StringTokenizer;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.UnavailableException;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.commons.validator.ValidatorResources;
/*     */ import org.apache.commons.validator.ValidatorResourcesInitializer;
/*     */ import org.apache.struts.action.ActionServlet;
/*     */ import org.apache.struts.action.PlugIn;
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
/*     */ public class ValidatorPlugIn
/*     */   implements PlugIn
/*     */ {
/*  92 */   private static Log log = LogFactory.getLog(ValidatorPlugIn.class);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  97 */   private ModuleConfig config = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 102 */   private ActionServlet servlet = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String RESOURCE_DELIM = ",";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String VALIDATOR_KEY = "org.apache.commons.validator.VALIDATOR_RESOURCES";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 118 */   protected ValidatorResources resources = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 126 */   private String pathnames = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPathnames() {
/* 133 */     return this.pathnames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPathnames(String pathnames) {
/* 141 */     this.pathnames = pathnames;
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
/*     */   public void init(ActionServlet servlet, ModuleConfig config) throws ServletException {
/* 156 */     this.config = config;
/* 157 */     this.servlet = servlet;
/*     */ 
/*     */     
/*     */     try {
/* 161 */       initResources();
/* 162 */       servlet.getServletContext().setAttribute("org.apache.commons.validator.VALIDATOR_RESOURCES" + config.getPrefix(), this.resources);
/*     */     
/*     */     }
/*     */     catch (Exception e) {
/*     */       
/* 167 */       log.error(e.getMessage(), e);
/* 168 */       throw new UnavailableException("Cannot load a validator resource from '" + this.pathnames + "'");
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
/*     */   public void destroy() {
/* 180 */     if (log.isDebugEnabled()) {
/* 181 */       log.debug("Destroying ValidatorPlugin");
/*     */     }
/*     */     
/* 184 */     this.servlet = null;
/* 185 */     this.config = null;
/*     */     
/* 187 */     destroyResources();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initResources() throws IOException, ServletException {
/* 197 */     this.resources = new ValidatorResources();
/*     */     
/* 199 */     if (this.pathnames == null || this.pathnames.length() <= 0) {
/*     */       return;
/*     */     }
/*     */     
/* 203 */     StringTokenizer st = new StringTokenizer(this.pathnames, ",");
/*     */     
/* 205 */     while (st.hasMoreTokens()) {
/* 206 */       String validatorRules = st.nextToken().trim();
/*     */       
/* 208 */       if (log.isInfoEnabled()) {
/* 209 */         log.info("Loading validation rules file from '" + validatorRules + "'");
/*     */       }
/*     */ 
/*     */       
/* 213 */       InputStream input = this.servlet.getServletContext().getResourceAsStream(validatorRules);
/*     */ 
/*     */       
/* 216 */       if (input != null) {
/* 217 */         BufferedInputStream bis = new BufferedInputStream(input);
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/* 222 */           ValidatorResourcesInitializer.initialize(this.resources, bis, false);
/*     */         } catch (IOException e) {
/* 224 */           log.error(e.getMessage(), e);
/*     */         } finally {
/* 226 */           bis.close();
/*     */         } 
/*     */         continue;
/*     */       } 
/* 230 */       log.error("Skipping validation rules file from '" + validatorRules + "'.  No stream could be opened.");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 237 */     this.resources.process();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void destroyResources() {
/* 245 */     this.resources = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/validator/ValidatorPlugIn.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */