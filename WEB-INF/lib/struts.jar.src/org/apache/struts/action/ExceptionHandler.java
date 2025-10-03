/*     */ package org.apache.struts.action;
/*     */ 
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.struts.config.ExceptionConfig;
/*     */ import org.apache.struts.util.ModuleException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExceptionHandler
/*     */ {
/*     */   public ActionForward execute(Exception ex, ExceptionConfig ae, ActionMapping mapping, ActionForm formInstance, HttpServletRequest request, HttpServletResponse response) throws ServletException {
/* 103 */     ActionForward forward = null;
/* 104 */     ActionError error = null;
/* 105 */     String property = null;
/*     */ 
/*     */ 
/*     */     
/* 109 */     if (ae.getPath() != null) {
/* 110 */       forward = new ActionForward(ae.getPath());
/*     */     } else {
/* 112 */       forward = mapping.getInputForward();
/*     */     } 
/*     */ 
/*     */     
/* 116 */     if (ex instanceof ModuleException) {
/* 117 */       error = ((ModuleException)ex).getError();
/* 118 */       property = ((ModuleException)ex).getProperty();
/*     */     } else {
/* 120 */       error = new ActionError(ae.getKey(), ex.getMessage());
/* 121 */       property = error.getKey();
/*     */     } 
/*     */ 
/*     */     
/* 125 */     request.setAttribute("org.apache.struts.action.EXCEPTION", ex);
/* 126 */     storeException(request, property, error, forward, ae.getScope());
/*     */     
/* 128 */     return forward;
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
/*     */ 
/*     */   
/*     */   protected void storeException(HttpServletRequest request, String property, ActionError error, ActionForward forward, String scope) {
/* 151 */     ActionErrors errors = new ActionErrors();
/* 152 */     errors.add(property, error);
/*     */     
/* 154 */     if ("request".equals(scope)) {
/* 155 */       request.setAttribute("org.apache.struts.action.ERROR", errors);
/*     */     } else {
/* 157 */       request.getSession().setAttribute("org.apache.struts.action.ERROR", errors);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/ExceptionHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */