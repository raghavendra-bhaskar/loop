/*     */ package com.ibatis.struts;
/*     */ 
/*     */ import com.ibatis.struts.httpmap.ApplicationMap;
/*     */ import com.ibatis.struts.httpmap.CookieMap;
/*     */ import com.ibatis.struts.httpmap.ParameterMap;
/*     */ import com.ibatis.struts.httpmap.RequestMap;
/*     */ import com.ibatis.struts.httpmap.SessionMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ActionContext
/*     */ {
/*  32 */   private static final ThreadLocal localContext = new ThreadLocal();
/*     */   
/*     */   private HttpServletRequest request;
/*     */   
/*     */   private HttpServletResponse response;
/*     */   
/*     */   private Map cookieMap;
/*     */   
/*     */   private Map parameterMap;
/*     */   
/*     */   private Map requestMap;
/*     */   private Map sessionMap;
/*     */   private Map applicationMap;
/*     */   
/*     */   protected static void initialize(HttpServletRequest request, HttpServletResponse response) {
/*  47 */     ActionContext ctx = getActionContext();
/*  48 */     ctx.request = request;
/*  49 */     ctx.response = response;
/*  50 */     ctx.cookieMap = null;
/*  51 */     ctx.parameterMap = null;
/*  52 */     ctx.requestMap = null;
/*  53 */     ctx.sessionMap = null;
/*  54 */     ctx.applicationMap = null;
/*     */   }
/*     */   
/*     */   public void setSimpleMessage(String message) {
/*  58 */     getRequestMap().put("message", message);
/*     */   }
/*     */   
/*     */   public void addSimpleError(String message) {
/*  62 */     List errors = (List)getRequestMap().get("errors");
/*  63 */     if (errors == null) {
/*  64 */       errors = new ArrayList();
/*  65 */       getRequestMap().put("errors", errors);
/*     */     } 
/*  67 */     errors.add(message);
/*     */   }
/*     */   
/*     */   public boolean isSimpleErrorsExist() {
/*  71 */     List errors = (List)getRequestMap().get("errors");
/*  72 */     return (errors != null && errors.size() > 0);
/*     */   }
/*     */   
/*     */   public Map getCookieMap() {
/*  76 */     if (this.cookieMap == null) {
/*  77 */       this.cookieMap = (Map)new CookieMap(this.request);
/*     */     }
/*  79 */     return this.cookieMap;
/*     */   }
/*     */   
/*     */   public Map getParameterMap() {
/*  83 */     if (this.parameterMap == null) {
/*  84 */       this.parameterMap = (Map)new ParameterMap(this.request);
/*     */     }
/*  86 */     return this.parameterMap;
/*     */   }
/*     */   
/*     */   public Map getRequestMap() {
/*  90 */     if (this.requestMap == null) {
/*  91 */       this.requestMap = (Map)new RequestMap(this.request);
/*     */     }
/*  93 */     return this.requestMap;
/*     */   }
/*     */   
/*     */   public Map getSessionMap() {
/*  97 */     if (this.sessionMap == null) {
/*  98 */       this.sessionMap = (Map)new SessionMap(this.request);
/*     */     }
/* 100 */     return this.sessionMap;
/*     */   }
/*     */   
/*     */   public Map getApplicationMap() {
/* 104 */     if (this.applicationMap == null) {
/* 105 */       this.applicationMap = (Map)new ApplicationMap(this.request);
/*     */     }
/* 107 */     return this.applicationMap;
/*     */   }
/*     */   
/*     */   public HttpServletRequest getRequest() {
/* 111 */     return this.request;
/*     */   }
/*     */   
/*     */   public HttpServletResponse getResponse() {
/* 115 */     return this.response;
/*     */   }
/*     */   
/*     */   public static ActionContext getActionContext() {
/* 119 */     ActionContext ctx = localContext.get();
/* 120 */     if (ctx == null) {
/* 121 */       ctx = new ActionContext();
/* 122 */       localContext.set(ctx);
/*     */     } 
/* 124 */     return ctx;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/ActionContext.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */