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
/*     */ public class DynaValidatorActionForm
/*     */   extends DynaValidatorForm
/*     */   implements DynaBean, Serializable
/*     */ {
/*  98 */   private static Log log = LogFactory.getLog(DynaValidatorActionForm.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 113 */     Map props = getMap();
/* 114 */     if (props.containsKey("page")) {
/* 115 */       this.page = ((Integer)props.get("page")).intValue();
/*     */     }
/*     */     
/* 118 */     ServletContext application = getServlet().getServletContext();
/* 119 */     ActionErrors errors = new ActionErrors();
/*     */     
/* 121 */     Validator validator = Resources.initValidator(mapping.getPath(), this, application, request, errors, this.page);
/*     */ 
/*     */     
/*     */     try {
/* 125 */       this.validatorResults = validator.validate();
/*     */     } catch (ValidatorException e) {
/* 127 */       log.error(e.getMessage(), (Throwable)e);
/*     */     } 
/*     */     
/* 130 */     return errors;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/validator/DynaValidatorActionForm.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */