/*    */ package com.ibatis.struts;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import javax.servlet.ServletRequest;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import org.apache.struts.action.ActionError;
/*    */ import org.apache.struts.action.ActionErrors;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BaseBean
/*    */   extends ActionForm
/*    */ {
/*    */   public void reset(ActionMapping mapping, ServletRequest request) {
/* 32 */     ActionContext.initialize((HttpServletRequest)request, null);
/* 33 */     reset();
/*    */   }
/*    */   
/*    */   public void reset(ActionMapping mapping, HttpServletRequest request) {
/* 37 */     ActionContext.initialize(request, null);
/* 38 */     reset();
/*    */   }
/*    */   
/*    */   public ActionErrors validate(ActionMapping mapping, ServletRequest request) {
/* 42 */     ActionContext.initialize((HttpServletRequest)request, null);
/* 43 */     ActionContext ctx = ActionContext.getActionContext();
/* 44 */     Map requestMap = ctx.getRequestMap();
/*    */     
/* 46 */     List errorList = null;
/* 47 */     requestMap.put("errors", errorList);
/* 48 */     validate();
/* 49 */     errorList = requestMap.get("errors");
/* 50 */     ActionErrors actionErrors = null;
/* 51 */     if (errorList != null && !errorList.isEmpty()) {
/* 52 */       actionErrors = new ActionErrors();
/* 53 */       actionErrors.add("org.apache.struts.action.GLOBAL_ERROR", new ActionError("global.error"));
/*    */     } 
/* 55 */     return actionErrors;
/*    */   }
/*    */   
/*    */   public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
/* 59 */     ActionContext.initialize(request, null);
/* 60 */     ActionContext ctx = ActionContext.getActionContext();
/* 61 */     Map requestMap = ctx.getRequestMap();
/*    */     
/* 63 */     List errorList = null;
/* 64 */     requestMap.put("errors", errorList);
/* 65 */     validate();
/* 66 */     errorList = requestMap.get("errors");
/* 67 */     ActionErrors actionErrors = null;
/* 68 */     if (errorList != null && !errorList.isEmpty()) {
/* 69 */       actionErrors = new ActionErrors();
/* 70 */       actionErrors.add("org.apache.struts.action.GLOBAL_ERROR", new ActionError("global.error"));
/*    */     } 
/* 72 */     return actionErrors;
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate() {}
/*    */ 
/*    */   
/*    */   public void reset() {}
/*    */ 
/*    */   
/*    */   public void clear() {}
/*    */   
/*    */   protected void validateRequiredField(String value, String errorMessage) {
/* 85 */     if (value == null || value.trim().length() < 1)
/* 86 */       ActionContext.getActionContext().addSimpleError(errorMessage); 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/BaseBean.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */