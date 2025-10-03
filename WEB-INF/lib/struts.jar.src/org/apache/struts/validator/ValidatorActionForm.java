/*     */ package org.apache.struts.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.commons.validator.Validator;
/*     */ import org.apache.commons.validator.ValidatorException;
/*     */ import org.apache.struts.action.ActionErrors;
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
/*     */ public class ValidatorActionForm
/*     */   extends ValidatorForm
/*     */   implements Serializable
/*     */ {
/*  96 */   private static Log log = LogFactory.getLog(ValidatorActionForm.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 112 */     ServletContext application = getServlet().getServletContext();
/* 113 */     ActionErrors errors = new ActionErrors();
/*     */     
/* 115 */     Validator validator = Resources.initValidator(mapping.getPath(), this, application, request, errors, this.page);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 121 */       this.validatorResults = validator.validate();
/*     */     } catch (ValidatorException e) {
/* 123 */       log.error(e.getMessage(), (Throwable)e);
/*     */     } 
/*     */     
/* 126 */     return errors;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/validator/ValidatorActionForm.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */