/*     */ package org.apache.struts.util;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Locale;
/*     */ import java.util.Properties;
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
/*     */ public class PropertyMessageResources
/*     */   extends MessageResources
/*     */ {
/*     */   protected HashMap locales;
/*     */   
/*     */   public PropertyMessageResources(MessageResourcesFactory factory, String config) {
/* 109 */     super(factory, config);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 140 */     this.locales = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 154 */     this.messages = new HashMap(); log.info("Initializing, config='" + config + "'"); } public PropertyMessageResources(MessageResourcesFactory factory, String config, boolean returnNull) { super(factory, config, returnNull); this.locales = new HashMap(); this.messages = new HashMap();
/*     */     log.info("Initializing, config='" + config + "', returnNull=" + returnNull); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static final Log log = LogFactory.getLog(PropertyMessageResources.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected HashMap messages;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMessage(Locale locale, String key) {
/* 176 */     if (log.isDebugEnabled()) {
/* 177 */       log.debug("getMessage(" + locale + "," + key + ")");
/*     */     }
/*     */ 
/*     */     
/* 181 */     String localeKey = localeKey(locale);
/* 182 */     String originalKey = messageKey(localeKey, key);
/* 183 */     String messageKey = null;
/* 184 */     String message = null;
/* 185 */     int underscore = 0;
/* 186 */     boolean addIt = false;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     while (true) {
/* 192 */       loadLocale(localeKey);
/*     */ 
/*     */       
/* 195 */       messageKey = messageKey(localeKey, key);
/* 196 */       synchronized (this.messages) {
/* 197 */         message = (String)this.messages.get(messageKey);
/* 198 */         if (message != null) {
/* 199 */           if (addIt) {
/* 200 */             this.messages.put(originalKey, message);
/*     */           }
/* 202 */           return message;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 207 */       addIt = true;
/* 208 */       underscore = localeKey.lastIndexOf("_");
/* 209 */       if (underscore < 0) {
/*     */         break;
/*     */       }
/* 212 */       localeKey = localeKey.substring(0, underscore);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 217 */     if (!this.defaultLocale.equals(locale)) {
/* 218 */       localeKey = localeKey(this.defaultLocale);
/* 219 */       messageKey = messageKey(localeKey, key);
/* 220 */       loadLocale(localeKey);
/* 221 */       synchronized (this.messages) {
/* 222 */         message = (String)this.messages.get(messageKey);
/* 223 */         if (message != null) {
/* 224 */           this.messages.put(originalKey, message);
/* 225 */           return message;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 231 */     localeKey = "";
/* 232 */     messageKey = messageKey(localeKey, key);
/* 233 */     loadLocale(localeKey);
/* 234 */     synchronized (this.messages) {
/* 235 */       message = (String)this.messages.get(messageKey);
/* 236 */       if (message != null) {
/* 237 */         this.messages.put(originalKey, message);
/* 238 */         return message;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 243 */     if (this.returnNull) {
/* 244 */       return null;
/*     */     }
/* 246 */     return "???" + messageKey(locale, key) + "???";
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
/*     */   protected synchronized void loadLocale(String localeKey) {
/* 268 */     if (log.isTraceEnabled()) {
/* 269 */       log.trace("loadLocale(" + localeKey + ")");
/*     */     }
/*     */ 
/*     */     
/* 273 */     if (this.locales.get(localeKey) != null) {
/*     */       return;
/*     */     }
/* 276 */     this.locales.put(localeKey, localeKey);
/*     */ 
/*     */     
/* 279 */     String name = this.config.replace('.', '/');
/* 280 */     if (localeKey.length() > 0) {
/* 281 */       name = name + "_" + localeKey;
/*     */     }
/* 283 */     name = name + ".properties";
/* 284 */     InputStream is = null;
/* 285 */     Properties props = new Properties();
/*     */ 
/*     */     
/* 288 */     if (log.isTraceEnabled()) {
/* 289 */       log.trace("  Loading resource '" + name + "'");
/*     */     }
/*     */     
/* 292 */     ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
/* 293 */     if (classLoader == null) {
/* 294 */       classLoader = getClass().getClassLoader();
/*     */     }
/*     */     
/* 297 */     is = classLoader.getResourceAsStream(name);
/* 298 */     if (is != null) {
/*     */       try {
/* 300 */         props.load(is);
/*     */       } catch (IOException e) {
/*     */         
/* 303 */         log.error("loadLocale()", e);
/*     */       } finally {
/*     */         try {
/* 306 */           is.close();
/*     */         } catch (IOException e) {
/* 308 */           log.error("loadLocale()", e);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 313 */     if (log.isTraceEnabled()) {
/* 314 */       log.trace("  Loading resource completed");
/*     */     }
/*     */ 
/*     */     
/* 318 */     if (props.size() < 1) {
/*     */       return;
/*     */     }
/*     */     
/* 322 */     synchronized (this.messages) {
/* 323 */       Iterator names = props.keySet().iterator();
/* 324 */       while (names.hasNext()) {
/* 325 */         String key = names.next();
/* 326 */         if (log.isTraceEnabled()) {
/* 327 */           log.trace("  Saving message key '" + messageKey(localeKey, key));
/*     */         }
/* 329 */         this.messages.put(messageKey(localeKey, key), props.getProperty(key));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/util/PropertyMessageResources.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */