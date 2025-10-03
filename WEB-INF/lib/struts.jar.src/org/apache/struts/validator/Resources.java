/*     */ package org.apache.struts.validator;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.validator.Arg;
/*     */ import org.apache.commons.validator.Field;
/*     */ import org.apache.commons.validator.Validator;
/*     */ import org.apache.commons.validator.ValidatorAction;
/*     */ import org.apache.commons.validator.ValidatorResources;
/*     */ import org.apache.struts.action.ActionError;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Resources
/*     */ {
/*  93 */   public static String SERVLET_CONTEXT_KEY = "javax.servlet.ServletContext";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  98 */   public static String HTTP_SERVLET_REQUEST_KEY = "javax.servlet.http.HttpServletRequest";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 103 */   public static String ACTION_ERRORS_KEY = "org.apache.struts.action.ActionErrors";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ValidatorResources getValidatorResources(ServletContext application) {
/* 114 */     return (ValidatorResources)application.getAttribute("org.apache.commons.validator.VALIDATOR_RESOURCES");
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
/*     */   public static ValidatorResources getValidatorResources(ServletContext application, HttpServletRequest request) {
/* 126 */     String prefix = ((ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE")).getPrefix();
/*     */ 
/*     */     
/* 129 */     return (ValidatorResources)application.getAttribute("org.apache.commons.validator.VALIDATOR_RESOURCES" + prefix);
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
/*     */   public static MessageResources getMessageResources(ServletContext application) {
/* 142 */     return (MessageResources)application.getAttribute("org.apache.struts.action.MESSAGE");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MessageResources getMessageResources(HttpServletRequest request) {
/* 150 */     return (MessageResources)request.getAttribute("org.apache.struts.action.MESSAGE");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Locale getLocale(HttpServletRequest request) {
/* 158 */     Locale locale = null;
/*     */     try {
/* 160 */       locale = (Locale)request.getSession().getAttribute("org.apache.struts.action.LOCALE");
/* 161 */     } catch (IllegalStateException e) {}
/*     */ 
/*     */ 
/*     */     
/* 165 */     return (locale == null) ? Locale.getDefault() : locale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMessage(MessageResources messages, Locale locale, String key) {
/* 175 */     String message = null;
/*     */     
/* 177 */     if (messages != null) {
/* 178 */       message = messages.getMessage(locale, key);
/*     */     }
/*     */     
/* 181 */     return (message == null) ? "" : message;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMessage(HttpServletRequest request, String key) {
/* 190 */     MessageResources messages = getMessageResources(request);
/*     */     
/* 192 */     return getMessage(messages, getLocale(request), key);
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
/*     */   public static String getMessage(MessageResources messages, Locale locale, ValidatorAction va, Field field) {
/* 206 */     String[] arg = getArgs(va.getName(), messages, locale, field);
/* 207 */     String msg = (field.getMsg(va.getName()) != null) ? field.getMsg(va.getName()) : va.getMsg();
/*     */     
/* 209 */     return messages.getMessage(locale, msg, arg[0], arg[1], arg[2], arg[3]);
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
/*     */   public static ActionError getActionError(HttpServletRequest request, ValidatorAction va, Field field) {
/* 222 */     String[] arg = getArgs(va.getName(), getMessageResources(request), getLocale(request), field);
/* 223 */     String msg = (field.getMsg(va.getName()) != null) ? field.getMsg(va.getName()) : va.getMsg();
/*     */     
/* 225 */     return new ActionError(msg, arg[0], arg[1], arg[2], arg[3]);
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
/*     */   public static String[] getArgs(String actionName, MessageResources messages, Locale locale, Field field) {
/* 239 */     Arg arg0 = field.getArg0(actionName);
/* 240 */     Arg arg1 = field.getArg1(actionName);
/* 241 */     Arg arg2 = field.getArg2(actionName);
/* 242 */     Arg arg3 = field.getArg3(actionName);
/*     */     
/* 244 */     String sArg0 = null;
/* 245 */     String sArg1 = null;
/* 246 */     String sArg2 = null;
/* 247 */     String sArg3 = null;
/*     */     
/* 249 */     if (arg0 != null) {
/* 250 */       if (arg0.getResource()) {
/* 251 */         sArg0 = getMessage(messages, locale, arg0.getKey());
/*     */       } else {
/* 253 */         sArg0 = arg0.getKey();
/*     */       } 
/*     */     }
/*     */     
/* 257 */     if (arg1 != null) {
/* 258 */       if (arg1.getResource()) {
/* 259 */         sArg1 = getMessage(messages, locale, arg1.getKey());
/*     */       } else {
/* 261 */         sArg1 = arg1.getKey();
/*     */       } 
/*     */     }
/*     */     
/* 265 */     if (arg2 != null) {
/* 266 */       if (arg2.getResource()) {
/* 267 */         sArg2 = getMessage(messages, locale, arg2.getKey());
/*     */       } else {
/* 269 */         sArg2 = arg2.getKey();
/*     */       } 
/*     */     }
/*     */     
/* 273 */     if (arg3 != null) {
/* 274 */       if (arg3.getResource()) {
/* 275 */         sArg3 = getMessage(messages, locale, arg3.getKey());
/*     */       } else {
/* 277 */         sArg3 = arg3.getKey();
/*     */       } 
/*     */     }
/*     */     
/* 281 */     return new String[] { sArg0, sArg1, sArg2, sArg3 };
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
/*     */ 
/*     */   
/*     */   public static Validator initValidator(String key, Object bean, ServletContext application, HttpServletRequest request, ActionErrors errors, int page) {
/* 306 */     ValidatorResources resources = getValidatorResources(application, request);
/*     */ 
/*     */     
/* 309 */     Locale locale = getLocale(request);
/*     */     
/* 311 */     Validator validator = new Validator(resources, key);
/* 312 */     validator.setUseContextClassLoader(true);
/*     */     
/* 314 */     validator.setPage(page);
/*     */     
/* 316 */     validator.addResource(SERVLET_CONTEXT_KEY, application);
/* 317 */     validator.addResource(HTTP_SERVLET_REQUEST_KEY, request);
/* 318 */     validator.addResource(Validator.LOCALE_KEY, locale);
/* 319 */     validator.addResource(ACTION_ERRORS_KEY, errors);
/* 320 */     validator.addResource(Validator.BEAN_KEY, bean);
/*     */     
/* 322 */     return validator;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/validator/Resources.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */