/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.Format;
/*     */ import java.text.NumberFormat;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Locale;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ import org.apache.struts.util.ResponseUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WriteTag
/*     */   extends TagSupport
/*     */ {
/*     */   public static final String SQL_TIMESTAMP_FORMAT_KEY = "org.apache.struts.taglib.bean.format.sql.timestamp";
/*     */   public static final String SQL_DATE_FORMAT_KEY = "org.apache.struts.taglib.bean.format.sql.date";
/*     */   public static final String SQL_TIME_FORMAT_KEY = "org.apache.struts.taglib.bean.format.sql.time";
/*     */   public static final String DATE_FORMAT_KEY = "org.apache.struts.taglib.bean.format.date";
/*     */   public static final String INT_FORMAT_KEY = "org.apache.struts.taglib.bean.format.int";
/*     */   public static final String FLOAT_FORMAT_KEY = "org.apache.struts.taglib.bean.format.float";
/* 139 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean filter = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getFilter() {
/* 152 */     return this.filter;
/*     */   }
/*     */   
/*     */   public void setFilter(boolean filter) {
/* 156 */     this.filter = filter;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean ignore = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getIgnore() {
/* 166 */     return this.ignore;
/*     */   }
/*     */   
/*     */   public void setIgnore(boolean ignore) {
/* 170 */     this.ignore = ignore;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 178 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 181 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 185 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 192 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 195 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 199 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 206 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 209 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 213 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 220 */   protected String formatStr = null;
/*     */   
/*     */   public String getFormat() {
/* 223 */     return this.formatStr;
/*     */   }
/*     */   
/*     */   public void setFormat(String formatStr) {
/* 227 */     this.formatStr = formatStr;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 233 */   protected String formatKey = null;
/*     */   
/*     */   public String getFormatKey() {
/* 236 */     return this.formatKey;
/*     */   }
/*     */   
/*     */   public void setFormatKey(String formatKey) {
/* 240 */     this.formatKey = formatKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 246 */   protected String localeKey = null;
/*     */   
/*     */   public String getLocale() {
/* 249 */     return this.localeKey;
/*     */   }
/*     */   
/*     */   public void setLocale(String localeKey) {
/* 253 */     this.localeKey = localeKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 259 */   protected String bundle = null;
/*     */   
/*     */   public String getBundle() {
/* 262 */     return this.bundle;
/*     */   }
/*     */   
/*     */   public void setBundle(String bundle) {
/* 266 */     this.bundle = bundle;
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
/*     */   public int doStartTag() throws JspException {
/* 280 */     if (this.ignore && 
/* 281 */       RequestUtils.lookup(this.pageContext, this.name, this.scope) == null) {
/* 282 */       return 0;
/*     */     }
/*     */ 
/*     */     
/* 286 */     Object value = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */     
/* 288 */     if (value == null) {
/* 289 */       return 0;
/*     */     }
/*     */     
/* 292 */     String output = formatValue(value);
/*     */ 
/*     */     
/* 295 */     if (this.filter) {
/* 296 */       ResponseUtils.write(this.pageContext, ResponseUtils.filter(output));
/*     */     } else {
/* 298 */       ResponseUtils.write(this.pageContext, output);
/*     */     } 
/*     */     
/* 301 */     return 0;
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
/*     */   protected String retrieveFormatString(String formatKey) throws JspException {
/* 313 */     String result = RequestUtils.message(this.pageContext, this.bundle, this.localeKey, formatKey);
/*     */     
/* 315 */     if (result != null && (!result.startsWith("???") || !result.endsWith("???")))
/*     */     {
/*     */       
/* 318 */       return result;
/*     */     }
/* 320 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String formatValue(Object valueToFormat) throws JspException {
/* 331 */     Format format = null;
/* 332 */     Object value = valueToFormat;
/* 333 */     Locale locale = RequestUtils.retrieveUserLocale(this.pageContext, this.localeKey);
/*     */     
/* 335 */     boolean formatStrFromResources = false;
/* 336 */     String formatString = this.formatStr;
/*     */ 
/*     */     
/* 339 */     if (value instanceof String) {
/* 340 */       return (String)value;
/*     */     }
/*     */ 
/*     */     
/* 344 */     if (formatString == null && this.formatKey != null) {
/* 345 */       formatString = retrieveFormatString(this.formatKey);
/* 346 */       if (formatString != null) {
/* 347 */         formatStrFromResources = true;
/*     */       }
/*     */     } 
/*     */     
/* 351 */     if (value instanceof Number) {
/*     */       
/* 353 */       if (formatString == null) {
/* 354 */         if (value instanceof Byte || value instanceof Short || value instanceof Integer || value instanceof Long || value instanceof java.math.BigInteger) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 359 */           formatString = retrieveFormatString("org.apache.struts.taglib.bean.format.int");
/* 360 */         } else if (value instanceof Float || value instanceof Double || value instanceof java.math.BigDecimal) {
/*     */ 
/*     */           
/* 363 */           formatString = retrieveFormatString("org.apache.struts.taglib.bean.format.float");
/* 364 */         }  if (formatString != null) {
/* 365 */           formatStrFromResources = true;
/*     */         }
/*     */       } 
/* 368 */       if (formatString != null) {
/*     */         
/* 370 */         try { format = NumberFormat.getNumberInstance(locale);
/* 371 */           if (formatStrFromResources) {
/* 372 */             ((DecimalFormat)format).applyLocalizedPattern(formatString);
/*     */           } else {
/* 374 */             ((DecimalFormat)format).applyPattern(formatString);
/*     */           }  }
/* 376 */         catch (IllegalArgumentException _e) { JspException e = new JspException(messages.getMessage("write.format", formatString));
/* 377 */           RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 378 */           throw e; }
/*     */ 
/*     */       
/*     */       }
/* 382 */     } else if (value instanceof java.util.Date) {
/*     */       
/* 384 */       if (formatString == null) {
/*     */         
/* 386 */         if (value instanceof java.sql.Timestamp) {
/* 387 */           formatString = retrieveFormatString("org.apache.struts.taglib.bean.format.sql.timestamp");
/* 388 */         } else if (value instanceof java.sql.Date) {
/* 389 */           formatString = retrieveFormatString("org.apache.struts.taglib.bean.format.sql.date");
/* 390 */         } else if (value instanceof java.sql.Time) {
/* 391 */           formatString = retrieveFormatString("org.apache.struts.taglib.bean.format.sql.time");
/* 392 */         } else if (value instanceof java.util.Date) {
/* 393 */           formatString = retrieveFormatString("org.apache.struts.taglib.bean.format.date");
/*     */         } 
/*     */         
/* 396 */         if (formatString != null) {
/* 397 */           formatStrFromResources = true;
/*     */         }
/*     */       } 
/*     */       
/* 401 */       if (formatString != null) {
/* 402 */         if (formatStrFromResources) {
/* 403 */           format = new SimpleDateFormat(formatString, locale);
/*     */         } else {
/* 405 */           format = new SimpleDateFormat(formatString);
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 412 */     if (format != null) {
/* 413 */       return format.format(value);
/*     */     }
/* 415 */     return value.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 424 */     super.release();
/* 425 */     this.filter = true;
/* 426 */     this.ignore = false;
/* 427 */     this.name = null;
/* 428 */     this.property = null;
/* 429 */     this.scope = null;
/* 430 */     this.formatStr = null;
/* 431 */     this.formatKey = null;
/* 432 */     this.localeKey = null;
/* 433 */     this.bundle = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/WriteTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */