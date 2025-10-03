/*     */ package org.apache.struts.util;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.validator.Field;
/*     */ import org.apache.commons.validator.Validator;
/*     */ import org.apache.commons.validator.ValidatorAction;
/*     */ import org.apache.commons.validator.ValidatorResources;
/*     */ import org.apache.struts.action.ActionError;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ import org.apache.struts.validator.Resources;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StrutsValidatorUtil
/*     */ {
/*  91 */   public static String SERVLET_CONTEXT_KEY = "javax.servlet.ServletContext";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  96 */   public static String HTTP_SERVLET_REQUEST_KEY = "javax.servlet.http.HttpServletRequest";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 101 */   public static String ACTION_ERRORS_KEY = "org.apache.struts.action.ActionErrors";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ValidatorResources getValidatorResources(ServletContext application) {
/* 111 */     return Resources.getValidatorResources(application);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ValidatorResources getValidatorResources(ServletContext application, HttpServletRequest request) {
/* 118 */     return Resources.getValidatorResources(application, request);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MessageResources getMessageResources(ServletContext application) {
/* 129 */     return Resources.getMessageResources(application);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MessageResources getMessageResources(HttpServletRequest request) {
/* 136 */     return Resources.getMessageResources(request);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Locale getLocale(HttpServletRequest request) {
/* 143 */     return Resources.getLocale(request);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMessage(MessageResources messages, Locale locale, String key) {
/* 150 */     return Resources.getMessage(messages, locale, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMessage(HttpServletRequest request, String key) {
/* 157 */     return Resources.getMessage(request, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMessage(MessageResources messages, Locale locale, ValidatorAction va, Field field) {
/* 167 */     return Resources.getMessage(messages, locale, va, field);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ActionError getActionError(HttpServletRequest request, ValidatorAction va, Field field) {
/* 178 */     return Resources.getActionError(request, va, field);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String[] getArgs(String actionName, MessageResources messages, Locale locale, Field field) {
/* 189 */     return Resources.getArgs(actionName, messages, locale, field);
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
/*     */   public static Validator initValidator(String key, Object bean, ServletContext application, HttpServletRequest request, ActionErrors errors, int page) {
/* 205 */     return Resources.initValidator(key, bean, application, request, errors, page);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/util/StrutsValidatorUtil.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */