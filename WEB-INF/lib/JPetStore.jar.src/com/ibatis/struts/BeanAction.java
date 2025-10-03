/*     */ package com.ibatis.struts;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.struts.action.Action;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BeanAction
/*     */   extends Action
/*     */ {
/*     */   public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 109 */     String forward = "success";
/*     */ 
/*     */     
/*     */     try {
/* 113 */       ActionContext.initialize(request, response);
/*     */       
/* 115 */       if (form != null) {
/*     */ 
/*     */         
/* 118 */         Method method = null;
/* 119 */         String methodName = mapping.getParameter();
/* 120 */         if (methodName != null && !"*".equals(methodName)) {
/*     */           try {
/* 122 */             method = form.getClass().getMethod(methodName, null);
/* 123 */             forward = (String)method.invoke(form, null);
/* 124 */           } catch (Exception e) {
/* 125 */             throw new BeanActionException("Error dispatching bean action via method parameter ('" + methodName + "').  Cause: " + e, e);
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/* 130 */         if (method == null && !"*".equals(methodName)) {
/* 131 */           methodName = mapping.getPath();
/* 132 */           if (methodName.length() > 1) {
/* 133 */             int slash = methodName.lastIndexOf("/") + 1;
/* 134 */             methodName = methodName.substring(slash);
/* 135 */             if (methodName.length() > 0) {
/*     */               try {
/* 137 */                 method = form.getClass().getMethod(methodName, null);
/* 138 */                 forward = (String)method.invoke(form, null);
/* 139 */               } catch (Exception e) {
/* 140 */                 throw new BeanActionException("Error dispatching bean action via URL pattern ('" + methodName + "').  Cause: " + e, e);
/*     */               }
/*     */             
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/* 147 */     } catch (Exception e) {
/* 148 */       request.setAttribute("BeanActionException", e);
/* 149 */       throw e;
/*     */     } 
/*     */     
/* 152 */     return mapping.findForward(forward);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/BeanAction.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */