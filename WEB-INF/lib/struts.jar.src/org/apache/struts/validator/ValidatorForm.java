/*     */ package org.apache.struts.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.commons.validator.Validator;
/*     */ import org.apache.commons.validator.ValidatorException;
/*     */ import org.apache.commons.validator.ValidatorResults;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ValidatorForm
/*     */   extends ActionForm
/*     */   implements Serializable
/*     */ {
/*  99 */   private static Log log = LogFactory.getLog(ValidatorForm.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected ValidatorResults validatorResults = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 110 */   protected int page = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPage() {
/* 117 */     return this.page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPage(int page) {
/* 125 */     this.page = page;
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
/*     */   public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
/* 143 */     ServletContext application = getServlet().getServletContext();
/* 144 */     ActionErrors errors = new ActionErrors();
/*     */     
/* 146 */     Validator validator = Resources.initValidator(mapping.getAttribute(), this, application, request, errors, this.page);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 152 */       this.validatorResults = validator.validate();
/*     */     } catch (ValidatorException e) {
/* 154 */       log.error(e.getMessage(), (Throwable)e);
/*     */     } 
/*     */     
/* 157 */     return errors;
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
/* 169 */     if (getServlet().getDebug() >= 1) {
/* 170 */       getServlet().log(message);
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
/* 184 */     if (getServlet().getDebug() >= 1) {
/* 185 */       getServlet().log(message, throwable);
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
/* 196 */     super.reset(mapping, request);
/* 197 */     this.page = 0;
/* 198 */     this.validatorResults = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ValidatorResults getValidatorResults() {
/* 207 */     return this.validatorResults;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValidatorResults(ValidatorResults validatorResults) {
/* 216 */     this.validatorResults = validatorResults;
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
/* 227 */     return (this.validatorResults != null) ? this.validatorResults.getResultValueMap() : null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/validator/ValidatorForm.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */