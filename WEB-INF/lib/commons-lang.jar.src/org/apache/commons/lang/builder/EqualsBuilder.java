/*     */ package org.apache.commons.lang.builder;
/*     */ 
/*     */ import java.lang.reflect.AccessibleObject;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Modifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EqualsBuilder
/*     */ {
/*     */   private boolean isEquals = true;
/*     */   
/*     */   public static boolean reflectionEquals(Object lhs, Object rhs) {
/* 141 */     return reflectionEquals(lhs, rhs, false);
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
/*     */   public static boolean reflectionEquals(Object lhs, Object rhs, boolean testTransients) {
/* 163 */     if (lhs == rhs) {
/* 164 */       return true;
/*     */     }
/* 166 */     if (lhs == null || rhs == null) {
/* 167 */       return false;
/*     */     }
/* 169 */     Class c1 = lhs.getClass();
/* 170 */     if (!c1.isInstance(rhs)) {
/* 171 */       return false;
/*     */     }
/* 173 */     Field[] fields = c1.getDeclaredFields();
/* 174 */     AccessibleObject.setAccessible((AccessibleObject[])fields, true);
/* 175 */     EqualsBuilder equalsBuilder = new EqualsBuilder();
/* 176 */     for (int i = 0; i < fields.length && equalsBuilder.isEquals; i++) {
/* 177 */       Field f = fields[i];
/* 178 */       if ((testTransients || !Modifier.isTransient(f.getModifiers())) && 
/* 179 */         !Modifier.isStatic(f.getModifiers())) {
/*     */         try {
/* 181 */           equalsBuilder.append(f.get(lhs), f.get(rhs));
/*     */         }
/*     */         catch (IllegalAccessException e) {
/*     */           
/* 185 */           throw new InternalError("Unexpected IllegalAccessException");
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 190 */     return equalsBuilder.isEquals();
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
/*     */   public EqualsBuilder append(Object lhs, Object rhs) {
/* 203 */     if (!this.isEquals) {
/* 204 */       return this;
/*     */     }
/* 206 */     if (lhs == rhs) {
/* 207 */       return this;
/*     */     }
/* 209 */     if (lhs == null || rhs == null) {
/* 210 */       this.isEquals = false;
/* 211 */       return this;
/*     */     } 
/* 213 */     Class lhsClass = lhs.getClass();
/* 214 */     if (!lhsClass.isArray()) {
/*     */       
/* 216 */       this.isEquals = lhs.equals(rhs);
/*     */ 
/*     */     
/*     */     }
/* 220 */     else if (lhs instanceof long[]) {
/* 221 */       append((long[])lhs, (long[])rhs);
/* 222 */     } else if (lhs instanceof int[]) {
/* 223 */       append((int[])lhs, (int[])rhs);
/* 224 */     } else if (lhs instanceof short[]) {
/* 225 */       append((short[])lhs, (short[])rhs);
/* 226 */     } else if (lhs instanceof char[]) {
/* 227 */       append((char[])lhs, (char[])rhs);
/* 228 */     } else if (lhs instanceof byte[]) {
/* 229 */       append((byte[])lhs, (byte[])rhs);
/* 230 */     } else if (lhs instanceof double[]) {
/* 231 */       append((double[])lhs, (double[])rhs);
/* 232 */     } else if (lhs instanceof float[]) {
/* 233 */       append((float[])lhs, (float[])rhs);
/* 234 */     } else if (lhs instanceof boolean[]) {
/* 235 */       append((boolean[])lhs, (boolean[])rhs);
/*     */     } else {
/*     */       
/* 238 */       append((Object[])lhs, (Object[])rhs);
/*     */     } 
/*     */     
/* 241 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(long lhs, long rhs) {
/* 251 */     if (!this.isEquals) {
/* 252 */       return this;
/*     */     }
/* 254 */     this.isEquals = (lhs == rhs);
/* 255 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(int lhs, int rhs) {
/* 265 */     if (!this.isEquals) {
/* 266 */       return this;
/*     */     }
/* 268 */     this.isEquals = (lhs == rhs);
/* 269 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(short lhs, short rhs) {
/* 279 */     if (!this.isEquals) {
/* 280 */       return this;
/*     */     }
/* 282 */     this.isEquals = (lhs == rhs);
/* 283 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(char lhs, char rhs) {
/* 293 */     if (!this.isEquals) {
/* 294 */       return this;
/*     */     }
/* 296 */     this.isEquals = (lhs == rhs);
/* 297 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(byte lhs, byte rhs) {
/* 307 */     if (!this.isEquals) {
/* 308 */       return this;
/*     */     }
/* 310 */     this.isEquals = (lhs == rhs);
/* 311 */     return this;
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
/*     */   public EqualsBuilder append(double lhs, double rhs) {
/* 324 */     if (!this.isEquals) {
/* 325 */       return this;
/*     */     }
/* 327 */     return append(Double.doubleToLongBits(lhs), Double.doubleToLongBits(rhs));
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
/*     */   public EqualsBuilder append(float lhs, float rhs) {
/* 340 */     if (!this.isEquals) {
/* 341 */       return this;
/*     */     }
/* 343 */     return append(Float.floatToIntBits(lhs), Float.floatToIntBits(rhs));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(boolean lhs, boolean rhs) {
/* 353 */     if (!this.isEquals) {
/* 354 */       return this;
/*     */     }
/* 356 */     this.isEquals = (lhs == rhs);
/* 357 */     return this;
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
/*     */   public EqualsBuilder append(Object[] lhs, Object[] rhs) {
/* 369 */     if (!this.isEquals) {
/* 370 */       return this;
/*     */     }
/* 372 */     if (lhs == rhs) {
/* 373 */       return this;
/*     */     }
/* 375 */     if (lhs == null || rhs == null) {
/* 376 */       this.isEquals = false;
/* 377 */       return this;
/*     */     } 
/* 379 */     if (lhs.length != rhs.length) {
/* 380 */       this.isEquals = false;
/* 381 */       return this;
/*     */     } 
/* 383 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 384 */       Class lhsClass = lhs[i].getClass();
/* 385 */       if (!lhsClass.isInstance(rhs[i])) {
/* 386 */         this.isEquals = false;
/*     */         break;
/*     */       } 
/* 389 */       append(lhs[i], rhs[i]);
/*     */     } 
/* 391 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(long[] lhs, long[] rhs) {
/* 402 */     if (!this.isEquals) {
/* 403 */       return this;
/*     */     }
/* 405 */     if (lhs == rhs) {
/* 406 */       return this;
/*     */     }
/* 408 */     if (lhs == null || rhs == null) {
/* 409 */       this.isEquals = false;
/* 410 */       return this;
/*     */     } 
/* 412 */     if (lhs.length != rhs.length) {
/* 413 */       this.isEquals = false;
/* 414 */       return this;
/*     */     } 
/* 416 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 417 */       append(lhs[i], rhs[i]);
/*     */     }
/* 419 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(int[] lhs, int[] rhs) {
/* 430 */     if (!this.isEquals) {
/* 431 */       return this;
/*     */     }
/* 433 */     if (lhs == rhs) {
/* 434 */       return this;
/*     */     }
/* 436 */     if (lhs == null || rhs == null) {
/* 437 */       this.isEquals = false;
/* 438 */       return this;
/*     */     } 
/* 440 */     if (lhs.length != rhs.length) {
/* 441 */       this.isEquals = false;
/* 442 */       return this;
/*     */     } 
/* 444 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 445 */       append(lhs[i], rhs[i]);
/*     */     }
/* 447 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(short[] lhs, short[] rhs) {
/* 458 */     if (!this.isEquals) {
/* 459 */       return this;
/*     */     }
/* 461 */     if (lhs == rhs) {
/* 462 */       return this;
/*     */     }
/* 464 */     if (lhs == null || rhs == null) {
/* 465 */       this.isEquals = false;
/* 466 */       return this;
/*     */     } 
/* 468 */     if (lhs.length != rhs.length) {
/* 469 */       this.isEquals = false;
/* 470 */       return this;
/*     */     } 
/* 472 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 473 */       append(lhs[i], rhs[i]);
/*     */     }
/* 475 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(char[] lhs, char[] rhs) {
/* 486 */     if (!this.isEquals) {
/* 487 */       return this;
/*     */     }
/* 489 */     if (lhs == rhs) {
/* 490 */       return this;
/*     */     }
/* 492 */     if (lhs == null || rhs == null) {
/* 493 */       this.isEquals = false;
/* 494 */       return this;
/*     */     } 
/* 496 */     if (lhs.length != rhs.length) {
/* 497 */       this.isEquals = false;
/* 498 */       return this;
/*     */     } 
/* 500 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 501 */       append(lhs[i], rhs[i]);
/*     */     }
/* 503 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(byte[] lhs, byte[] rhs) {
/* 514 */     if (!this.isEquals) {
/* 515 */       return this;
/*     */     }
/* 517 */     if (lhs == rhs) {
/* 518 */       return this;
/*     */     }
/* 520 */     if (lhs == null || rhs == null) {
/* 521 */       this.isEquals = false;
/* 522 */       return this;
/*     */     } 
/* 524 */     if (lhs.length != rhs.length) {
/* 525 */       this.isEquals = false;
/* 526 */       return this;
/*     */     } 
/* 528 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 529 */       append(lhs[i], rhs[i]);
/*     */     }
/* 531 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(double[] lhs, double[] rhs) {
/* 542 */     if (!this.isEquals) {
/* 543 */       return this;
/*     */     }
/* 545 */     if (lhs == rhs) {
/* 546 */       return this;
/*     */     }
/* 548 */     if (lhs == null || rhs == null) {
/* 549 */       this.isEquals = false;
/* 550 */       return this;
/*     */     } 
/* 552 */     if (lhs.length != rhs.length) {
/* 553 */       this.isEquals = false;
/* 554 */       return this;
/*     */     } 
/* 556 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 557 */       append(lhs[i], rhs[i]);
/*     */     }
/* 559 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(float[] lhs, float[] rhs) {
/* 570 */     if (!this.isEquals) {
/* 571 */       return this;
/*     */     }
/* 573 */     if (lhs == rhs) {
/* 574 */       return this;
/*     */     }
/* 576 */     if (lhs == null || rhs == null) {
/* 577 */       this.isEquals = false;
/* 578 */       return this;
/*     */     } 
/* 580 */     if (lhs.length != rhs.length) {
/* 581 */       this.isEquals = false;
/* 582 */       return this;
/*     */     } 
/* 584 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 585 */       append(lhs[i], rhs[i]);
/*     */     }
/* 587 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EqualsBuilder append(boolean[] lhs, boolean[] rhs) {
/* 598 */     if (!this.isEquals) {
/* 599 */       return this;
/*     */     }
/* 601 */     if (lhs == rhs) {
/* 602 */       return this;
/*     */     }
/* 604 */     if (lhs == null || rhs == null) {
/* 605 */       this.isEquals = false;
/* 606 */       return this;
/*     */     } 
/* 608 */     if (lhs.length != rhs.length) {
/* 609 */       this.isEquals = false;
/* 610 */       return this;
/*     */     } 
/* 612 */     for (int i = 0; i < lhs.length && this.isEquals; i++) {
/* 613 */       append(lhs[i], rhs[i]);
/*     */     }
/* 615 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEquals() {
/* 623 */     return this.isEquals;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/builder/EqualsBuilder.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */