/*     */ package org.apache.commons.lang;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class NumberUtils
/*     */ {
/*     */   public static int stringToInt(String str) {
/*  88 */     return stringToInt(str, 0);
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
/*     */   public static int stringToInt(String str, int defaultValue) {
/*     */     try {
/* 101 */       return Integer.parseInt(str);
/*     */     } catch (NumberFormatException nfe) {
/* 103 */       return defaultValue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Number createNumber(String val) throws NumberFormatException {
/*     */     String str1;
/*     */     Object object;
/*     */     String str2;
/* 168 */     if (val == null) {
/* 169 */       return null;
/*     */     }
/* 171 */     if (val.length() == 0) {
/* 172 */       throw new NumberFormatException("\"\" is not a valid number.");
/*     */     }
/* 174 */     if (val.startsWith("--"))
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 179 */       return null;
/*     */     }
/* 181 */     if (val.startsWith("0x") || val.startsWith("-0x")) {
/* 182 */       return createInteger(val);
/*     */     }
/* 184 */     char lastChar = val.charAt(val.length() - 1);
/*     */ 
/*     */ 
/*     */     
/* 188 */     int decPos = val.indexOf('.');
/* 189 */     int expPos = val.indexOf('e') + val.indexOf('E') + 1;
/*     */     
/* 191 */     if (decPos > -1) {
/*     */       
/* 193 */       if (expPos > -1) {
/* 194 */         if (expPos < decPos) {
/* 195 */           throw new NumberFormatException(val + " is not a valid number.");
/*     */         }
/* 197 */         object = val.substring(decPos + 1, expPos);
/*     */       } else {
/* 199 */         object = val.substring(decPos + 1);
/*     */       } 
/* 201 */       str1 = val.substring(0, decPos);
/*     */     } else {
/* 203 */       if (expPos > -1) {
/* 204 */         str1 = val.substring(0, expPos);
/*     */       } else {
/* 206 */         str1 = val;
/*     */       } 
/* 208 */       object = null;
/*     */     } 
/* 210 */     if (!Character.isDigit(lastChar)) {
/* 211 */       if (expPos > -1 && expPos < val.length() - 1) {
/* 212 */         str2 = val.substring(expPos + 1, val.length() - 1);
/*     */       } else {
/* 214 */         str2 = null;
/*     */       } 
/*     */       
/* 217 */       String numeric = val.substring(0, val.length() - 1);
/* 218 */       boolean bool = (isAllZeros(str1) && isAllZeros(str2));
/* 219 */       switch (lastChar) {
/*     */         case 'L':
/*     */         case 'l':
/* 222 */           if (object == null && str2 == null && isDigits(numeric.substring(1)) && (numeric.charAt(0) == '-' || Character.isDigit(numeric.charAt(0)))) {
/*     */             
/*     */             try {
/*     */ 
/*     */               
/* 227 */               return createLong(numeric);
/* 228 */             } catch (NumberFormatException nfe) {
/*     */ 
/*     */               
/* 231 */               return createBigInteger(numeric);
/*     */             } 
/*     */           }
/* 234 */           throw new NumberFormatException(val + " is not a valid number.");
/*     */         case 'F':
/*     */         case 'f':
/*     */           try {
/* 238 */             Float f = createFloat(numeric);
/* 239 */             if (!f.isInfinite() && (f.floatValue() != 0.0F || bool))
/*     */             {
/*     */               
/* 242 */               return f;
/*     */             }
/*     */           }
/* 245 */           catch (NumberFormatException nfe) {}
/*     */ 
/*     */         
/*     */         case 'D':
/*     */         case 'd':
/*     */           try {
/* 251 */             Double d = createDouble(numeric);
/* 252 */             if (!d.isInfinite() && (d.floatValue() != 0.0D || bool)) {
/* 253 */               return d;
/*     */             }
/* 255 */           } catch (NumberFormatException nfe) {}
/*     */           
/*     */           try {
/* 258 */             return createBigDecimal(numeric);
/* 259 */           } catch (NumberFormatException e) {
/*     */             break;
/*     */           } 
/*     */       } 
/* 263 */       throw new NumberFormatException(val + " is not a valid number.");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 269 */     if (expPos > -1 && expPos < val.length() - 1) {
/* 270 */       str2 = val.substring(expPos + 1, val.length());
/*     */     } else {
/* 272 */       str2 = null;
/*     */     } 
/* 274 */     if (object == null && str2 == null) {
/*     */       
/*     */       try {
/* 277 */         return createInteger(val);
/* 278 */       } catch (NumberFormatException nfe) {
/*     */         
/*     */         try {
/* 281 */           return createLong(val);
/* 282 */         } catch (NumberFormatException numberFormatException) {
/*     */           
/* 284 */           return createBigInteger(val);
/*     */         } 
/*     */       } 
/*     */     }
/* 288 */     boolean allZeros = (isAllZeros(str1) && isAllZeros(str2));
/*     */     try {
/* 290 */       Float f = createFloat(val);
/* 291 */       if (!f.isInfinite() && (f.floatValue() != 0.0F || allZeros)) {
/* 292 */         return f;
/*     */       }
/* 294 */     } catch (NumberFormatException nfe) {}
/*     */     
/*     */     try {
/* 297 */       Double d = createDouble(val);
/* 298 */       if (!d.isInfinite() && (d.doubleValue() != 0.0D || allZeros)) {
/* 299 */         return d;
/*     */       }
/* 301 */     } catch (NumberFormatException nfe) {}
/*     */ 
/*     */     
/* 304 */     return createBigDecimal(val);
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
/*     */   private static boolean isAllZeros(String s) {
/* 318 */     if (s == null) {
/* 319 */       return true;
/*     */     }
/* 321 */     for (int i = s.length() - 1; i >= 0; i--) {
/* 322 */       if (s.charAt(i) != '0') {
/* 323 */         return false;
/*     */       }
/*     */     } 
/* 326 */     return (s.length() > 0);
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
/*     */   public static Float createFloat(String val) {
/* 339 */     return Float.valueOf(val);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Double createDouble(String val) {
/* 350 */     return Double.valueOf(val);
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
/*     */   public static Integer createInteger(String val) {
/* 363 */     return Integer.decode(val);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long createLong(String val) {
/* 374 */     return Long.valueOf(val);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BigInteger createBigInteger(String val) {
/* 385 */     BigInteger bi = new BigInteger(val);
/* 386 */     return bi;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BigDecimal createBigDecimal(String val) {
/* 397 */     BigDecimal bd = new BigDecimal(val);
/* 398 */     return bd;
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
/*     */   public static long minimum(long a, long b, long c) {
/* 412 */     if (b < a) {
/* 413 */       a = b;
/*     */     }
/* 415 */     if (c < a) {
/* 416 */       a = c;
/*     */     }
/* 418 */     return a;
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
/*     */   public static int minimum(int a, int b, int c) {
/* 430 */     if (b < a) {
/* 431 */       a = b;
/*     */     }
/* 433 */     if (c < a) {
/* 434 */       a = c;
/*     */     }
/* 436 */     return a;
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
/*     */   public static long maximum(long a, long b, long c) {
/* 448 */     if (b > a) {
/* 449 */       a = b;
/*     */     }
/* 451 */     if (c > a) {
/* 452 */       a = c;
/*     */     }
/* 454 */     return a;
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
/*     */   public static int maximum(int a, int b, int c) {
/* 466 */     if (b > a) {
/* 467 */       a = b;
/*     */     }
/* 469 */     if (c > a) {
/* 470 */       a = c;
/*     */     }
/* 472 */     return a;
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
/*     */   public static int compare(double lhs, double rhs) {
/* 505 */     if (lhs < rhs) {
/* 506 */       return -1;
/*     */     }
/* 508 */     if (lhs > rhs) {
/* 509 */       return 1;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 515 */     long lhsBits = Double.doubleToLongBits(lhs);
/* 516 */     long rhsBits = Double.doubleToLongBits(rhs);
/* 517 */     if (lhsBits == rhsBits) {
/* 518 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 526 */     if (lhsBits < rhsBits) {
/* 527 */       return -1;
/*     */     }
/* 529 */     return 1;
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
/*     */   public static int compare(float lhs, float rhs) {
/* 561 */     if (lhs < rhs) {
/* 562 */       return -1;
/*     */     }
/* 564 */     if (lhs > rhs) {
/* 565 */       return 1;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 571 */     int lhsBits = Float.floatToIntBits(lhs);
/* 572 */     int rhsBits = Float.floatToIntBits(rhs);
/* 573 */     if (lhsBits == rhsBits) {
/* 574 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 582 */     if (lhsBits < rhsBits) {
/* 583 */       return -1;
/*     */     }
/* 585 */     return 1;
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
/*     */   public static boolean isDigits(String str) {
/* 599 */     if (str == null || str.length() == 0) {
/* 600 */       return false;
/*     */     }
/* 602 */     for (int i = 0; i < str.length(); i++) {
/* 603 */       if (!Character.isDigit(str.charAt(i))) {
/* 604 */         return false;
/*     */       }
/*     */     } 
/* 607 */     return true;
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
/*     */   public static boolean isNumber(String str) {
/* 624 */     if (str == null || str.length() == 0) {
/* 625 */       return false;
/*     */     }
/* 627 */     char[] chars = str.toCharArray();
/* 628 */     int sz = chars.length;
/* 629 */     boolean hasExp = false;
/* 630 */     boolean hasDecPoint = false;
/* 631 */     boolean allowSigns = false;
/* 632 */     boolean foundDigit = false;
/*     */     
/* 634 */     int start = (chars[0] == '-') ? 1 : 0;
/* 635 */     if (sz > start + 1 && 
/* 636 */       chars[start] == '0' && chars[start + 1] == 'x') {
/* 637 */       int j = start + 2;
/* 638 */       if (j == sz) {
/* 639 */         return false;
/*     */       }
/*     */       
/* 642 */       for (; j < chars.length; j++) {
/* 643 */         if ((chars[j] < '0' || chars[j] > '9') && (chars[j] < 'a' || chars[j] > 'f') && (chars[j] < 'A' || chars[j] > 'F'))
/*     */         {
/*     */           
/* 646 */           return false;
/*     */         }
/*     */       } 
/* 649 */       return true;
/*     */     } 
/*     */     
/* 652 */     sz--;
/*     */     
/* 654 */     int i = start;
/*     */ 
/*     */     
/* 657 */     while (i < sz || (i < sz + 1 && allowSigns && !foundDigit)) {
/* 658 */       if (chars[i] >= '0' && chars[i] <= '9') {
/* 659 */         foundDigit = true;
/* 660 */         allowSigns = false;
/*     */       }
/* 662 */       else if (chars[i] == '.') {
/* 663 */         if (hasDecPoint || hasExp)
/*     */         {
/* 665 */           return false;
/*     */         }
/* 667 */         hasDecPoint = true;
/* 668 */       } else if (chars[i] == 'e' || chars[i] == 'E') {
/*     */         
/* 670 */         if (hasExp)
/*     */         {
/* 672 */           return false;
/*     */         }
/* 674 */         if (!foundDigit) {
/* 675 */           return false;
/*     */         }
/* 677 */         hasExp = true;
/* 678 */         allowSigns = true;
/* 679 */       } else if (chars[i] == '+' || chars[i] == '-') {
/* 680 */         if (!allowSigns) {
/* 681 */           return false;
/*     */         }
/* 683 */         allowSigns = false;
/* 684 */         foundDigit = false;
/*     */       } else {
/* 686 */         return false;
/*     */       } 
/* 688 */       i++;
/*     */     } 
/* 690 */     if (i < chars.length) {
/* 691 */       if (chars[i] >= '0' && chars[i] <= '9')
/*     */       {
/* 693 */         return true;
/*     */       }
/* 695 */       if (chars[i] == 'e' || chars[i] == 'E')
/*     */       {
/* 697 */         return false;
/*     */       }
/* 699 */       if (!allowSigns && (chars[i] == 'd' || chars[i] == 'D' || chars[i] == 'f' || chars[i] == 'F'))
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 704 */         return foundDigit;
/*     */       }
/* 706 */       if (chars[i] == 'l' || chars[i] == 'L')
/*     */       {
/*     */         
/* 709 */         return (foundDigit && !hasExp);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 714 */     return (!allowSigns && foundDigit);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/NumberUtils.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */