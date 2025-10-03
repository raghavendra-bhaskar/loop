/*     */ package org.apache.struts.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.beanutils.DynaBean;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.commons.validator.Validator;
/*     */ import org.apache.commons.validator.ValidatorException;
/*     */ import org.apache.commons.validator.ValidatorResults;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.action.DynaActionForm;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DynaValidatorForm
/*     */   extends DynaActionForm
/*     */   implements DynaBean, Serializable
/*     */ {
/*  97 */   private static Log log = LogFactory.getLog(DynaValidatorForm.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 103 */   protected ValidatorResults validatorResults = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 108 */   protected int page = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPage() {
/* 115 */     return this.page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPage(int page) {
/* 123 */     this.page = page;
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
/*     */   public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
/* 139 */     Map props = getMap();
/* 140 */     if (props.containsKey("page")) {
/* 141 */       this.page = ((Integer)props.get("page")).intValue();
/*     */     }
/*     */     
/* 144 */     ServletContext application = getServlet().getServletContext();
/* 145 */     ActionErrors errors = new ActionErrors();
/*     */     
/* 147 */     Validator validator = Resources.initValidator(mapping.getAttribute(), this, application, request, errors, this.page);
/*     */ 
/*     */     
/*     */     try {
/* 151 */       this.validatorResults = validator.validate();
/*     */     } catch (ValidatorException e) {
/* 153 */       log.error(e.getMessage(), (Throwable)e);
/*     */     } 
/*     */     
/* 156 */     return errors;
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
/*     */   protected void log(String message) {
/* 168 */     if (getServlet().getDebug() >= 1) {
/* 169 */       getServlet().log(message);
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
/*     */   protected void log(String message, Throwable throwable) {
/* 183 */     if (getServlet().getDebug() >= 1) {
/* 184 */       getServlet().log(message, throwable);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset(ActionMapping mapping, HttpServletRequest request) {
/* 195 */     super.reset(mapping, request);
/* 196 */     this.page = 0;
/* 197 */     this.validatorResults = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ValidatorResults getValidatorResults() {
/* 206 */     return this.validatorResults;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValidatorResults(ValidatorResults validatorResults) {
/* 215 */     this.validatorResults = validatorResults;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getResultValueMap() {
/* 226 */     return (this.validatorResults != null) ? this.validatorResults.getResultValueMap() : null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/validator/DynaValidatorForm.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */