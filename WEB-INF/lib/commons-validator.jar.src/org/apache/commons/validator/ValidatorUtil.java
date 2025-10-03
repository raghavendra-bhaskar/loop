/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import org.apache.commons.beanutils.PropertyUtils;
/*     */ import org.apache.commons.collections.FastHashMap;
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
/*     */ public class ValidatorUtil
/*     */ {
/*  84 */   protected static Log log = LogFactory.getLog(ValidatorUtil.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String replace(String value, String key, String replaceValue) {
/*  94 */     if (value != null && key != null && replaceValue != null) {
/*  95 */       int pos = value.indexOf(key);
/*     */       
/*  97 */       if (pos >= 0) {
/*  98 */         int length = value.length();
/*  99 */         int start = pos;
/* 100 */         int end = pos + key.length();
/*     */         
/* 102 */         if (length == key.length()) {
/* 103 */           value = replaceValue;
/* 104 */         } else if (end == length) {
/* 105 */           value = value.substring(0, start) + replaceValue;
/*     */         } else {
/* 107 */           value = value.substring(0, start) + replaceValue + replace(value.substring(end), key, replaceValue);
/*     */         } 
/*     */       } 
/*     */     } 
/* 111 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getValueAsString(Object bean, String property) {
/* 118 */     Object value = null;
/*     */     
/*     */     try {
/* 121 */       value = PropertyUtils.getProperty(bean, property);
/*     */     } catch (Exception e) {
/* 123 */       log.error(e.getMessage(), e);
/*     */     } 
/*     */     
/* 126 */     return (value != null) ? value.toString() : null;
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
/*     */   public static FastHashMap copyFastHashMap(FastHashMap map) {
/* 139 */     FastHashMap hResults = new FastHashMap();
/*     */     
/* 141 */     for (Iterator i = map.keySet().iterator(); i.hasNext(); ) {
/* 142 */       String key = i.next();
/* 143 */       Object value = map.get(key);
/*     */       
/* 145 */       if (value instanceof String) {
/* 146 */         hResults.put(key, new String((String)value)); continue;
/* 147 */       }  if (value instanceof Msg) {
/* 148 */         hResults.put(key, ((Msg)value).clone()); continue;
/* 149 */       }  if (value instanceof Arg) {
/* 150 */         hResults.put(key, ((Arg)value).clone()); continue;
/* 151 */       }  if (value instanceof Var) {
/* 152 */         hResults.put(key, ((Var)value).clone()); continue;
/*     */       } 
/* 154 */       hResults.put(key, value);
/*     */     } 
/*     */ 
/*     */     
/* 158 */     hResults.setFast(true);
/*     */     
/* 160 */     return hResults;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/ValidatorUtil.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */