/*     */ package org.apache.struts.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import java.util.Locale;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.commons.validator.Field;
/*     */ import org.apache.commons.validator.GenericTypeValidator;
/*     */ import org.apache.commons.validator.GenericValidator;
/*     */ import org.apache.commons.validator.Validator;
/*     */ import org.apache.commons.validator.ValidatorAction;
/*     */ import org.apache.commons.validator.ValidatorUtil;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FieldChecks
/*     */   implements Serializable
/*     */ {
/*  98 */   private static final Log log = LogFactory.getLog(FieldChecks.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String FIELD_TEST_NULL = "NULL";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String FIELD_TEST_NOTNULL = "NOTNULL";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String FIELD_TEST_EQUAL = "EQUAL";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean validateRequired(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 122 */     String value = null;
/* 123 */     if (isString(bean)) {
/* 124 */       value = (String)bean;
/*     */     } else {
/* 126 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 129 */     if (GenericValidator.isBlankOrNull(value)) {
/* 130 */       errors.add(field.getKey(), Resources.getActionError(request, va, field));
/* 131 */       return false;
/*     */     } 
/* 133 */     return true;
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
/*     */   public static boolean validateRequiredIf(Object bean, ValidatorAction va, Field field, ActionErrors errors, Validator validator, HttpServletRequest request) {
/* 159 */     Object form = validator.getResource(Validator.BEAN_KEY);
/* 160 */     String value = null;
/* 161 */     boolean required = false;
/*     */     
/* 163 */     if (isString(bean)) {
/* 164 */       value = (String)bean;
/*     */     } else {
/* 166 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 169 */     int i = 0;
/* 170 */     String fieldJoin = "AND";
/* 171 */     if (!GenericValidator.isBlankOrNull(field.getVarValue("fieldJoin"))) {
/* 172 */       fieldJoin = field.getVarValue("fieldJoin");
/*     */     }
/*     */     
/* 175 */     if (fieldJoin.equalsIgnoreCase("AND")) {
/* 176 */       required = true;
/*     */     }
/*     */     
/* 179 */     while (!GenericValidator.isBlankOrNull(field.getVarValue("field[" + i + "]"))) {
/* 180 */       String dependProp = field.getVarValue("field[" + i + "]");
/* 181 */       String dependTest = field.getVarValue("fieldTest[" + i + "]");
/* 182 */       String dependTestValue = field.getVarValue("fieldValue[" + i + "]");
/* 183 */       String dependIndexed = field.getVarValue("fieldIndexed[" + i + "]");
/*     */       
/* 185 */       if (dependIndexed == null) {
/* 186 */         dependIndexed = "false";
/*     */       }
/*     */       
/* 189 */       String dependVal = null;
/* 190 */       boolean thisRequired = false;
/* 191 */       if (field.isIndexed() && dependIndexed.equalsIgnoreCase("true")) {
/* 192 */         String key = field.getKey();
/* 193 */         if (key.indexOf("[") > -1 && key.indexOf("]") > -1) {
/* 194 */           String ind = key.substring(0, key.indexOf(".") + 1);
/* 195 */           dependProp = ind + dependProp;
/*     */         } 
/*     */       } 
/*     */       
/* 199 */       dependVal = ValidatorUtil.getValueAsString(form, dependProp);
/* 200 */       if (dependTest.equals("NULL")) {
/* 201 */         if (dependVal != null && dependVal.length() > 0) {
/* 202 */           thisRequired = false;
/*     */         } else {
/* 204 */           thisRequired = true;
/*     */         } 
/*     */       }
/*     */       
/* 208 */       if (dependTest.equals("NOTNULL")) {
/* 209 */         if (dependVal != null && dependVal.length() > 0) {
/* 210 */           thisRequired = true;
/*     */         } else {
/* 212 */           thisRequired = false;
/*     */         } 
/*     */       }
/*     */       
/* 216 */       if (dependTest.equals("EQUAL")) {
/* 217 */         thisRequired = dependTestValue.equalsIgnoreCase(dependVal);
/*     */       }
/*     */       
/* 220 */       if (fieldJoin.equalsIgnoreCase("AND")) {
/* 221 */         required = (required && thisRequired);
/*     */       } else {
/* 223 */         required = (required || thisRequired);
/*     */       } 
/*     */       
/* 226 */       i++;
/*     */     } 
/*     */     
/* 229 */     if (required) {
/* 230 */       if (GenericValidator.isBlankOrNull(value)) {
/* 231 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */ 
/*     */ 
/*     */         
/* 235 */         return false;
/*     */       } 
/*     */       
/* 238 */       return true;
/*     */     } 
/*     */     
/* 241 */     return true;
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
/*     */   public static boolean validateMask(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 262 */     String mask = field.getVarValue("mask");
/* 263 */     String value = null;
/* 264 */     if (isString(bean)) {
/* 265 */       value = (String)bean;
/*     */     } else {
/* 267 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/*     */     try {
/* 271 */       if (!GenericValidator.isBlankOrNull(value) && !GenericValidator.matchRegexp(value, mask)) {
/*     */ 
/*     */         
/* 274 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */ 
/*     */ 
/*     */         
/* 278 */         return false;
/*     */       } 
/* 280 */       return true;
/*     */     } catch (Exception e) {
/*     */       
/* 283 */       log.error(e.getMessage(), e);
/*     */       
/* 285 */       return true;
/*     */     } 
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
/*     */   public static Byte validateByte(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 306 */     Byte result = null;
/* 307 */     String value = null;
/* 308 */     if (isString(bean)) {
/* 309 */       value = (String)bean;
/*     */     } else {
/* 311 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 314 */     if (!GenericValidator.isBlankOrNull(value)) {
/* 315 */       result = GenericTypeValidator.formatByte(value);
/*     */       
/* 317 */       if (result == null) {
/* 318 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 322 */     return result;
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
/*     */   public static Short validateShort(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 342 */     Short result = null;
/* 343 */     String value = null;
/* 344 */     if (isString(bean)) {
/* 345 */       value = (String)bean;
/*     */     } else {
/* 347 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 350 */     if (!GenericValidator.isBlankOrNull(value)) {
/* 351 */       result = GenericTypeValidator.formatShort(value);
/*     */       
/* 353 */       if (result == null) {
/* 354 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 358 */     return result;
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
/*     */   public static Integer validateInteger(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 378 */     Integer result = null;
/* 379 */     String value = null;
/* 380 */     if (isString(bean)) {
/* 381 */       value = (String)bean;
/*     */     } else {
/* 383 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 386 */     if (!GenericValidator.isBlankOrNull(value)) {
/* 387 */       result = GenericTypeValidator.formatInt(value);
/*     */       
/* 389 */       if (result == null) {
/* 390 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 394 */     return result;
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
/*     */   public static Long validateLong(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 414 */     Long result = null;
/* 415 */     String value = null;
/* 416 */     if (isString(bean)) {
/* 417 */       value = (String)bean;
/*     */     } else {
/* 419 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 422 */     if (!GenericValidator.isBlankOrNull(value)) {
/* 423 */       result = GenericTypeValidator.formatLong(value);
/*     */       
/* 425 */       if (result == null) {
/* 426 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 430 */     return result;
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
/*     */   public static Float validateFloat(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 450 */     Float result = null;
/* 451 */     String value = null;
/* 452 */     if (isString(bean)) {
/* 453 */       value = (String)bean;
/*     */     } else {
/* 455 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 458 */     if (!GenericValidator.isBlankOrNull(value)) {
/* 459 */       result = GenericTypeValidator.formatFloat(value);
/*     */       
/* 461 */       if (result == null) {
/* 462 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 466 */     return result;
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
/*     */   public static Double validateDouble(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 486 */     Double result = null;
/* 487 */     String value = null;
/* 488 */     if (isString(bean)) {
/* 489 */       value = (String)bean;
/*     */     } else {
/* 491 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 494 */     if (!GenericValidator.isBlankOrNull(value)) {
/* 495 */       result = GenericTypeValidator.formatDouble(value);
/*     */       
/* 497 */       if (result == null) {
/* 498 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 502 */     return result;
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
/*     */   public static Date validateDate(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 529 */     Date result = null;
/* 530 */     String value = null;
/* 531 */     if (isString(bean)) {
/* 532 */       value = (String)bean;
/*     */     } else {
/* 534 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/* 536 */     String datePattern = field.getVarValue("datePattern");
/* 537 */     String datePatternStrict = field.getVarValue("datePatternStrict");
/* 538 */     Locale locale = Resources.getLocale(request);
/*     */     
/* 540 */     if (!GenericValidator.isBlankOrNull(value)) {
/*     */       try {
/* 542 */         if (datePattern != null && datePattern.length() > 0) {
/* 543 */           result = GenericTypeValidator.formatDate(value, datePattern, false);
/* 544 */         } else if (datePatternStrict != null && datePatternStrict.length() > 0) {
/* 545 */           result = GenericTypeValidator.formatDate(value, datePatternStrict, true);
/*     */         } else {
/* 547 */           result = GenericTypeValidator.formatDate(value, locale);
/*     */         } 
/*     */       } catch (Exception e) {
/* 550 */         log.error(e.getMessage(), e);
/*     */       } 
/*     */       
/* 553 */       if (result == null) {
/* 554 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 558 */     return result;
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
/*     */   public static boolean validateRange(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 579 */     return validateIntRange(bean, va, field, errors, request);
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
/*     */   public static boolean validateIntRange(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 600 */     String value = null;
/* 601 */     if (isString(bean)) {
/* 602 */       value = (String)bean;
/*     */     } else {
/* 604 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 607 */     if (!GenericValidator.isBlankOrNull(value)) {
/*     */       try {
/* 609 */         int intValue = Integer.parseInt(value);
/* 610 */         int min = Integer.parseInt(field.getVarValue("min"));
/* 611 */         int max = Integer.parseInt(field.getVarValue("max"));
/*     */         
/* 613 */         if (!GenericValidator.isInRange(intValue, min, max)) {
/* 614 */           errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */           
/* 616 */           return false;
/*     */         } 
/*     */       } catch (Exception e) {
/* 619 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/* 620 */         return false;
/*     */       } 
/*     */     }
/*     */     
/* 624 */     return true;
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
/*     */   public static boolean validateDoubleRange(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 645 */     String value = null;
/* 646 */     if (isString(bean)) {
/* 647 */       value = (String)bean;
/*     */     } else {
/* 649 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 652 */     if (!GenericValidator.isBlankOrNull(value)) {
/*     */       try {
/* 654 */         double doubleValue = Double.parseDouble(value);
/* 655 */         double min = Double.parseDouble(field.getVarValue("min"));
/* 656 */         double max = Double.parseDouble(field.getVarValue("max"));
/*     */         
/* 658 */         if (!GenericValidator.isInRange(doubleValue, min, max)) {
/* 659 */           errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */           
/* 661 */           return false;
/*     */         } 
/*     */       } catch (Exception e) {
/* 664 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/* 665 */         return false;
/*     */       } 
/*     */     }
/*     */     
/* 669 */     return true;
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
/*     */   public static boolean validateFloatRange(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 690 */     String value = null;
/* 691 */     if (isString(bean)) {
/* 692 */       value = (String)bean;
/*     */     } else {
/* 694 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 697 */     if (!GenericValidator.isBlankOrNull(value)) {
/*     */       try {
/* 699 */         float floatValue = Float.parseFloat(value);
/* 700 */         float min = Float.parseFloat(field.getVarValue("min"));
/* 701 */         float max = Float.parseFloat(field.getVarValue("max"));
/*     */         
/* 703 */         if (!GenericValidator.isInRange(floatValue, min, max)) {
/* 704 */           errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */           
/* 706 */           return false;
/*     */         } 
/*     */       } catch (Exception e) {
/* 709 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/* 710 */         return false;
/*     */       } 
/*     */     }
/*     */     
/* 714 */     return true;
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
/*     */   public static Long validateCreditCard(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 735 */     Long result = null;
/* 736 */     String value = null;
/* 737 */     if (isString(bean)) {
/* 738 */       value = (String)bean;
/*     */     } else {
/* 740 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 743 */     if (!GenericValidator.isBlankOrNull(value)) {
/* 744 */       result = GenericTypeValidator.formatCreditCard(value);
/*     */       
/* 746 */       if (result == null) {
/* 747 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */       }
/*     */     } 
/*     */     
/* 751 */     return result;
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
/*     */   public static boolean validateEmail(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 772 */     String value = null;
/* 773 */     if (isString(bean)) {
/* 774 */       value = (String)bean;
/*     */     } else {
/* 776 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 779 */     if (!GenericValidator.isBlankOrNull(value) && !GenericValidator.isEmail(value)) {
/* 780 */       errors.add(field.getKey(), Resources.getActionError(request, va, field));
/* 781 */       return false;
/*     */     } 
/* 783 */     return true;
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
/*     */   public static boolean validateMaxLength(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 806 */     String value = null;
/* 807 */     if (isString(bean)) {
/* 808 */       value = (String)bean;
/*     */     } else {
/* 810 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 813 */     if (value != null) {
/*     */       try {
/* 815 */         int max = Integer.parseInt(field.getVarValue("maxlength"));
/*     */         
/* 817 */         if (!GenericValidator.maxLength(value, max)) {
/* 818 */           errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */           
/* 820 */           return false;
/*     */         } 
/*     */       } catch (Exception e) {
/* 823 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/* 824 */         return false;
/*     */       } 
/*     */     }
/*     */     
/* 828 */     return true;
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
/*     */   public static boolean validateMinLength(Object bean, ValidatorAction va, Field field, ActionErrors errors, HttpServletRequest request) {
/* 850 */     String value = null;
/* 851 */     if (isString(bean)) {
/* 852 */       value = (String)bean;
/*     */     } else {
/* 854 */       value = ValidatorUtil.getValueAsString(bean, field.getProperty());
/*     */     } 
/*     */     
/* 857 */     if (!GenericValidator.isBlankOrNull(value)) {
/*     */       try {
/* 859 */         int min = Integer.parseInt(field.getVarValue("minlength"));
/*     */         
/* 861 */         if (!GenericValidator.minLength(value, min)) {
/* 862 */           errors.add(field.getKey(), Resources.getActionError(request, va, field));
/*     */           
/* 864 */           return false;
/*     */         } 
/*     */       } catch (Exception e) {
/* 867 */         errors.add(field.getKey(), Resources.getActionError(request, va, field));
/* 868 */         return false;
/*     */       } 
/*     */     }
/*     */     
/* 872 */     return true;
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
/*     */   protected static boolean isString(Object o) {
/* 884 */     return (o == null) ? true : String.class.isInstance(o);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/validator/FieldChecks.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */