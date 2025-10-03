/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.text.DateFormat;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.Locale;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GenericTypeValidator
/*     */   implements Serializable
/*     */ {
/*     */   public static Byte formatByte(String value) {
/*  90 */     Byte result = null;
/*     */     
/*     */     try {
/*  93 */       result = new Byte(value);
/*  94 */     } catch (Exception e) {}
/*     */ 
/*     */     
/*  97 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Short formatShort(String value) {
/* 106 */     Short result = null;
/*     */     
/*     */     try {
/* 109 */       result = new Short(value);
/* 110 */     } catch (Exception e) {}
/*     */ 
/*     */     
/* 113 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Integer formatInt(String value) {
/* 122 */     Integer result = null;
/*     */     
/*     */     try {
/* 125 */       result = new Integer(value);
/* 126 */     } catch (Exception e) {}
/*     */ 
/*     */     
/* 129 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long formatLong(String value) {
/* 138 */     Long result = null;
/*     */     
/*     */     try {
/* 141 */       result = new Long(value);
/* 142 */     } catch (Exception e) {}
/*     */ 
/*     */     
/* 145 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Float formatFloat(String value) {
/* 154 */     Float result = null;
/*     */     
/*     */     try {
/* 157 */       result = new Float(value);
/* 158 */     } catch (Exception e) {}
/*     */ 
/*     */     
/* 161 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Double formatDouble(String value) {
/* 170 */     Double result = null;
/*     */     
/*     */     try {
/* 173 */       result = new Double(value);
/* 174 */     } catch (Exception e) {}
/*     */ 
/*     */     
/* 177 */     return result;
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
/*     */   public static Date formatDate(String value, Locale locale) {
/* 189 */     Date date = null;
/*     */     
/* 191 */     if (value != null) {
/*     */       try {
/* 193 */         DateFormat formatter = null;
/* 194 */         if (locale != null) {
/* 195 */           formatter = DateFormat.getDateInstance(3, locale);
/*     */         } else {
/* 197 */           formatter = DateFormat.getDateInstance(3, Locale.getDefault());
/*     */         } 
/*     */         
/* 200 */         formatter.setLenient(false);
/*     */         
/* 202 */         date = formatter.parse(value);
/* 203 */       } catch (ParseException e) {}
/*     */     }
/*     */ 
/*     */     
/* 207 */     return date;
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
/*     */   public static Date formatDate(String value, String datePattern, boolean strict) {
/* 222 */     Date date = null;
/*     */     
/* 224 */     if (value != null && datePattern != null && datePattern.length() > 0) {
/*     */       try {
/* 226 */         SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
/* 227 */         formatter.setLenient(false);
/*     */         
/* 229 */         date = formatter.parse(value);
/*     */         
/* 231 */         if (strict && 
/* 232 */           datePattern.length() != value.length()) {
/* 233 */           date = null;
/*     */         }
/*     */       }
/* 236 */       catch (ParseException e) {}
/*     */     }
/*     */ 
/*     */     
/* 240 */     return date;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long formatCreditCard(String value) {
/* 251 */     Long result = null;
/*     */     
/*     */     try {
/* 254 */       if (GenericValidator.validateCreditCardLuhnCheck(value) && GenericValidator.validateCreditCardPrefixCheck(value)) {
/* 255 */         result = new Long(value);
/*     */       }
/* 257 */     } catch (Exception e) {}
/*     */ 
/*     */     
/* 260 */     return result;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/GenericTypeValidator.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */