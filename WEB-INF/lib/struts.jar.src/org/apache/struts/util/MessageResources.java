/*     */ package org.apache.struts.util;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.text.MessageFormat;
/*     */ import java.util.HashMap;
/*     */ import java.util.Locale;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class MessageResources
/*     */   implements Serializable
/*     */ {
/* 105 */   protected static Log log = LogFactory.getLog(MessageResources.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 111 */   protected String config = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getConfig() {
/* 118 */     return this.config;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected Locale defaultLocale = Locale.getDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 131 */   protected MessageResourcesFactory factory = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MessageResourcesFactory getFactory() {
/* 138 */     return this.factory;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 146 */   protected HashMap formats = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean returnNull = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getReturnNull() {
/* 161 */     return this.returnNull;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setReturnNull(boolean returnNull) {
/* 171 */     this.returnNull = returnNull;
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
/*     */   public MessageResources(MessageResourcesFactory factory, String config) {
/* 186 */     this(factory, config, false);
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
/*     */   public MessageResources(MessageResourcesFactory factory, String config, boolean returnNull) {
/* 202 */     this.factory = factory;
/* 203 */     this.config = config;
/* 204 */     this.returnNull = returnNull;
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
/*     */   public String getMessage(String key) {
/* 220 */     return getMessage((Locale)null, key);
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
/*     */   public String getMessage(String key, Object[] args) {
/* 234 */     return getMessage((Locale)null, key, args);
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
/*     */   public String getMessage(String key, Object arg0) {
/* 248 */     return getMessage((Locale)null, key, arg0);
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
/*     */   public String getMessage(String key, Object arg0, Object arg1) {
/* 263 */     return getMessage((Locale)null, key, arg0, arg1);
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
/*     */   public String getMessage(String key, Object arg0, Object arg1, Object arg2) {
/* 280 */     return getMessage((Locale)null, key, arg0, arg1, arg2);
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
/*     */   public String getMessage(String key, Object arg0, Object arg1, Object arg2, Object arg3) {
/* 298 */     return getMessage((Locale)null, key, arg0, arg1, arg2, arg3);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMessage(Locale locale, String key, Object[] args) {
/* 332 */     if (locale == null)
/* 333 */       locale = this.defaultLocale; 
/* 334 */     MessageFormat format = null;
/* 335 */     String formatKey = messageKey(locale, key);
/* 336 */     synchronized (this.formats) {
/* 337 */       format = (MessageFormat)this.formats.get(formatKey);
/* 338 */       if (format == null) {
/* 339 */         String formatString = getMessage(locale, key);
/* 340 */         if (formatString == null) {
/* 341 */           if (this.returnNull) {
/* 342 */             return null;
/*     */           }
/* 344 */           return "???" + formatKey + "???";
/*     */         } 
/* 346 */         format = new MessageFormat(escape(formatString));
/* 347 */         this.formats.put(formatKey, format);
/*     */       } 
/*     */     } 
/*     */     
/* 351 */     return format.format(args);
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
/*     */   public String getMessage(Locale locale, String key, Object arg0) {
/* 368 */     Object[] args = new Object[1];
/* 369 */     args[0] = arg0;
/* 370 */     return getMessage(locale, key, args);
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
/*     */   public String getMessage(Locale locale, String key, Object arg0, Object arg1) {
/* 389 */     Object[] args = new Object[2];
/* 390 */     args[0] = arg0;
/* 391 */     args[1] = arg1;
/* 392 */     return getMessage(locale, key, args);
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
/*     */   public String getMessage(Locale locale, String key, Object arg0, Object arg1, Object arg2) {
/* 413 */     Object[] args = new Object[3];
/* 414 */     args[0] = arg0;
/* 415 */     args[1] = arg1;
/* 416 */     args[2] = arg2;
/* 417 */     return getMessage(locale, key, args);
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
/*     */   public String getMessage(Locale locale, String key, Object arg0, Object arg1, Object arg2, Object arg3) {
/* 439 */     Object[] args = new Object[4];
/* 440 */     args[0] = arg0;
/* 441 */     args[1] = arg1;
/* 442 */     args[2] = arg2;
/* 443 */     args[3] = arg3;
/* 444 */     return getMessage(locale, key, args);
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
/*     */   public boolean isPresent(String key) {
/* 457 */     return isPresent(null, key);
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
/*     */   public boolean isPresent(Locale locale, String key) {
/* 472 */     String message = getMessage(locale, key);
/* 473 */     if (message == null)
/* 474 */       return false; 
/* 475 */     if (message.startsWith("???") && message.endsWith("???")) {
/* 476 */       return false;
/*     */     }
/* 478 */     return true;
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
/*     */   protected String escape(String string) {
/* 494 */     if (string == null || string.indexOf('\'') < 0)
/* 495 */       return string; 
/* 496 */     int n = string.length();
/* 497 */     StringBuffer sb = new StringBuffer(n);
/* 498 */     for (int i = 0; i < n; i++) {
/* 499 */       char ch = string.charAt(i);
/* 500 */       if (ch == '\'')
/* 501 */         sb.append('\''); 
/* 502 */       sb.append(ch);
/*     */     } 
/* 504 */     return sb.toString();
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
/*     */   protected String localeKey(Locale locale) {
/* 518 */     if (locale == null) {
/* 519 */       return "";
/*     */     }
/*     */ 
/*     */     
/* 523 */     return locale.toString();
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
/*     */   protected String messageKey(Locale locale, String key) {
/* 537 */     return localeKey(locale) + "." + key;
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
/*     */   protected String messageKey(String localeKey, String key) {
/* 551 */     return localeKey + "." + key;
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
/* 563 */   protected static MessageResourcesFactory defaultFactory = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static synchronized MessageResources getMessageResources(String config) {
/* 575 */     if (defaultFactory == null)
/* 576 */       defaultFactory = MessageResourcesFactory.createFactory(); 
/* 577 */     return defaultFactory.createResources(config);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void log(String message) {
/* 588 */     log.debug(message);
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
/*     */   public void log(String message, Throwable throwable) {
/* 600 */     log.debug(message, throwable);
/*     */   }
/*     */   
/*     */   public abstract String getMessage(Locale paramLocale, String paramString);
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/util/MessageResources.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */