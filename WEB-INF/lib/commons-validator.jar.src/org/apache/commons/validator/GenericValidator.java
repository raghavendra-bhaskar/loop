/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.text.DateFormat;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Locale;
/*     */ import org.apache.oro.text.perl.Perl5Util;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GenericValidator
/*     */   implements Serializable
/*     */ {
/*     */   public static final String REGEXP_DELIM = "/";
/*     */   
/*     */   public static boolean isBlankOrNull(String value) {
/*  94 */     return (value == null || value.trim().length() == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean matchRegexp(String value, String regexp) {
/* 104 */     boolean match = false;
/*     */     
/* 106 */     if (regexp != null && regexp.length() > 0) {
/* 107 */       Perl5Util r = new Perl5Util();
/* 108 */       match = r.match(getDelimittedRegexp(regexp), value);
/*     */     } 
/*     */     
/* 111 */     return match;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isByte(String value) {
/* 120 */     return (GenericTypeValidator.formatByte(value) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isShort(String value) {
/* 129 */     return (GenericTypeValidator.formatShort(value) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isInt(String value) {
/* 138 */     return (GenericTypeValidator.formatInt(value) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLong(String value) {
/* 147 */     return (GenericTypeValidator.formatLong(value) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isFloat(String value) {
/* 156 */     return (GenericTypeValidator.formatFloat(value) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isDouble(String value) {
/* 165 */     return (GenericTypeValidator.formatDouble(value) != null);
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
/*     */   public static boolean isDate(String value, Locale locale) {
/* 177 */     boolean bValid = true;
/*     */     
/* 179 */     if (value != null) {
/*     */       try {
/* 181 */         DateFormat formatter = null;
/* 182 */         if (locale != null) {
/* 183 */           formatter = DateFormat.getDateInstance(3, locale);
/*     */         } else {
/* 185 */           formatter = DateFormat.getDateInstance(3, Locale.getDefault());
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 191 */         formatter.setLenient(false);
/*     */         
/* 193 */         formatter.parse(value);
/*     */       } catch (ParseException e) {
/* 195 */         bValid = false;
/*     */       } 
/*     */     } else {
/* 198 */       bValid = false;
/*     */     } 
/*     */     
/* 201 */     return bValid;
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
/*     */   public static boolean isDate(String value, String datePattern, boolean strict) {
/* 217 */     boolean bValid = true;
/*     */     
/* 219 */     if (value != null && datePattern != null && datePattern.length() > 0) {
/*     */       try {
/* 221 */         SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
/* 222 */         formatter.setLenient(false);
/*     */         
/* 224 */         formatter.parse(value);
/*     */         
/* 226 */         if (strict && 
/* 227 */           datePattern.length() != value.length()) {
/* 228 */           bValid = false;
/*     */         }
/*     */       }
/*     */       catch (ParseException e) {
/*     */         
/* 233 */         bValid = false;
/*     */       } 
/*     */     } else {
/* 236 */       bValid = false;
/*     */     } 
/*     */     
/* 239 */     return bValid;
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
/*     */   public static boolean isInRange(int value, int min, int max) {
/* 251 */     return (value >= min && value <= max);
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
/*     */   public static boolean isInRange(float value, float min, float max) {
/* 263 */     return (value >= min && value <= max);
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
/*     */   public static boolean isInRange(short value, short min, short max) {
/* 275 */     return (value >= min && value <= max);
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
/*     */   public static boolean isInRange(double value, double min, double max) {
/* 287 */     return (value >= min && value <= max);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isCreditCard(String value) {
/* 298 */     return (validateCreditCardLuhnCheck(value) && validateCreditCardPrefixCheck(value));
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
/*     */   protected static boolean validateCreditCardLuhnCheck(String cardNumber) {
/* 312 */     int digits = cardNumber.length();
/* 313 */     int oddoeven = digits & 0x1;
/* 314 */     long sum = 0L;
/* 315 */     for (int count = 0; count < digits; count++) {
/* 316 */       int digit = 0;
/*     */       try {
/* 318 */         digit = Integer.parseInt(String.valueOf(cardNumber.charAt(count)));
/*     */       } catch (NumberFormatException e) {
/* 320 */         return false;
/*     */       } 
/* 322 */       if ((count & 0x1 ^ oddoeven) == 0) {
/* 323 */         digit *= 2;
/* 324 */         if (digit > 9) {
/* 325 */           digit -= 9;
/*     */         }
/*     */       } 
/* 328 */       sum += digit;
/*     */     } 
/* 330 */     if (sum == 0L) {
/* 331 */       return false;
/*     */     }
/*     */     
/* 334 */     if (sum % 10L == 0L) {
/* 335 */       return true;
/*     */     }
/*     */     
/* 338 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static boolean validateCreditCardPrefixCheck(String cardNumber) {
/* 349 */     String AX_PREFIX = "34,37,";
/* 350 */     String VS_PREFIX = "4";
/* 351 */     String MC_PREFIX = "51,52,53,54,55,";
/* 352 */     String DS_PREFIX = "6011";
/*     */     
/* 354 */     int length = cardNumber.length();
/* 355 */     if (length < 13) {
/* 356 */       return false;
/*     */     }
/*     */     
/* 359 */     boolean valid = false;
/* 360 */     int cardType = 0;
/*     */     
/* 362 */     String prefix2 = cardNumber.substring(0, 2) + ",";
/*     */     
/* 364 */     if ("34,37,".indexOf(prefix2) != -1) {
/* 365 */       cardType = 3;
/*     */     }
/* 367 */     if (cardNumber.substring(0, 1).equals("4")) {
/* 368 */       cardType = 4;
/*     */     }
/* 370 */     if ("51,52,53,54,55,".indexOf(prefix2) != -1) {
/* 371 */       cardType = 5;
/*     */     }
/* 373 */     if (cardNumber.substring(0, 4).equals("6011")) {
/* 374 */       cardType = 6;
/*     */     }
/*     */     
/* 377 */     if (cardType == 3 && length == 15) {
/* 378 */       valid = true;
/*     */     }
/* 380 */     if (cardType == 4 && (length == 13 || length == 16)) {
/* 381 */       valid = true;
/*     */     }
/* 383 */     if (cardType == 5 && length == 16) {
/* 384 */       valid = true;
/*     */     }
/* 386 */     if (cardType == 6 && length == 16) {
/* 387 */       valid = true;
/*     */     }
/*     */     
/* 390 */     return valid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmail(String value) {
/* 401 */     boolean bValid = true;
/*     */     
/*     */     try {
/* 404 */       String specialChars = "\\(\\)<>@,;:\\\\\\\"\\.\\[\\]";
/* 405 */       String validChars = "[^\\s" + specialChars + "]";
/* 406 */       String quotedUser = "(\"[^\"]*\")";
/* 407 */       String atom = validChars + '+';
/* 408 */       String word = "(" + atom + "|" + quotedUser + ")";
/*     */ 
/*     */       
/* 411 */       String legalAsciiPat = getDelimittedRegexp("^[\\000-\\177]+$");
/* 412 */       String emailPat = getDelimittedRegexp("^(.+)@(.+)$");
/* 413 */       String ipDomainPat = getDelimittedRegexp("^(\\d{1,3})[.](\\d{1,3})[.](\\d{1,3})[.](\\d{1,3})$");
/*     */       
/* 415 */       String userPat = getDelimittedRegexp("^" + word + "(\\." + word + ")*$");
/* 416 */       String domainPat = getDelimittedRegexp("^" + atom + "(\\." + atom + ")*$");
/*     */       
/* 418 */       String atomPat = getDelimittedRegexp("(" + atom + ")");
/*     */       
/* 420 */       Perl5Util matchEmailPat = new Perl5Util();
/* 421 */       Perl5Util matchUserPat = new Perl5Util();
/* 422 */       Perl5Util matchIPPat = new Perl5Util();
/* 423 */       Perl5Util matchDomainPat = new Perl5Util();
/* 424 */       Perl5Util matchAtomPat = new Perl5Util();
/* 425 */       Perl5Util matchAsciiPat = new Perl5Util();
/*     */       
/* 427 */       boolean ipAddress = false;
/* 428 */       boolean symbolic = false;
/*     */       
/* 430 */       if (!matchAsciiPat.match(legalAsciiPat, value)) {
/* 431 */         return false;
/*     */       }
/*     */ 
/*     */       
/* 435 */       bValid = matchEmailPat.match(emailPat, value);
/*     */       
/* 437 */       if (value.endsWith(".")) {
/* 438 */         bValid = false;
/*     */       }
/*     */ 
/*     */       
/* 442 */       if (bValid) {
/*     */         
/* 444 */         String user = matchEmailPat.group(1);
/*     */ 
/*     */         
/* 447 */         bValid = matchUserPat.match(userPat, user);
/*     */       } 
/*     */ 
/*     */       
/* 451 */       if (bValid) {
/* 452 */         String domain = matchEmailPat.group(2);
/*     */ 
/*     */         
/* 455 */         ipAddress = matchIPPat.match(ipDomainPat, domain);
/*     */         
/* 457 */         if (ipAddress) {
/*     */           
/* 459 */           for (int i = 1; i <= 4; i++) {
/* 460 */             String ipSegment = matchIPPat.group(i);
/* 461 */             if (ipSegment != null && ipSegment.length() > 0) {
/* 462 */               int iIpSegment = 0;
/*     */               try {
/* 464 */                 iIpSegment = Integer.parseInt(ipSegment);
/*     */               } catch (Exception e) {
/* 466 */                 bValid = false;
/*     */               } 
/*     */               
/* 469 */               if (iIpSegment > 255) {
/* 470 */                 bValid = false;
/*     */               }
/*     */             } else {
/* 473 */               bValid = false;
/*     */             } 
/*     */           } 
/*     */         } else {
/*     */           
/* 478 */           symbolic = matchDomainPat.match(domainPat, domain);
/*     */         } 
/*     */         
/* 481 */         if (symbolic) {
/*     */           
/* 483 */           String[] domainSegment = new String[10];
/* 484 */           boolean match = true;
/* 485 */           int i = 0;
/* 486 */           int l = 0;
/*     */           
/* 488 */           while (match) {
/* 489 */             match = matchAtomPat.match(atomPat, domain);
/* 490 */             if (match) {
/* 491 */               domainSegment[i] = matchAtomPat.group(1);
/* 492 */               l = domainSegment[i].length() + 1;
/* 493 */               domain = (l >= domain.length()) ? "" : domain.substring(l);
/*     */               
/* 495 */               i++;
/*     */             } 
/*     */           } 
/*     */           
/* 499 */           int len = i;
/* 500 */           if (domainSegment[len - 1].length() < 2 || domainSegment[len - 1].length() > 4)
/*     */           {
/* 502 */             bValid = false;
/*     */           }
/*     */ 
/*     */           
/* 506 */           if (len < 2) {
/* 507 */             bValid = false;
/*     */           }
/*     */         } else {
/*     */           
/* 511 */           bValid = false;
/*     */         } 
/*     */       } 
/*     */     } catch (Exception e) {
/* 515 */       bValid = false;
/*     */     } 
/*     */     
/* 518 */     return bValid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean maxLength(String value, int max) {
/* 528 */     return (value.length() <= max);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean minLength(String value, int min) {
/* 538 */     return (value.length() >= min);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static String getDelimittedRegexp(String regexp) {
/* 545 */     return "/" + regexp + "/";
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/GenericValidator.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */