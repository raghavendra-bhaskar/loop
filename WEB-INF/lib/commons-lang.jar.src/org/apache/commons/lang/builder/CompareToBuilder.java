/*     */ package org.apache.commons.lang.builder;
/*     */ 
/*     */ import java.lang.reflect.AccessibleObject;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Modifier;
/*     */ import org.apache.commons.lang.NumberUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CompareToBuilder
/*     */ {
/* 117 */   private int comparison = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int reflectionCompare(Object lhs, Object rhs) {
/* 141 */     return reflectionCompare(lhs, rhs, false);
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
/*     */   public static int reflectionCompare(Object lhs, Object rhs, boolean testTransients) {
/* 167 */     if (lhs == rhs) {
/* 168 */       return 0;
/*     */     }
/* 170 */     if (lhs == null || rhs == null) {
/* 171 */       throw new NullPointerException();
/*     */     }
/* 173 */     Class c1 = lhs.getClass();
/* 174 */     if (!c1.isInstance(rhs)) {
/* 175 */       throw new ClassCastException();
/*     */     }
/* 177 */     Field[] fields = c1.getDeclaredFields();
/* 178 */     AccessibleObject.setAccessible((AccessibleObject[])fields, true);
/* 179 */     CompareToBuilder compareToBuilder = new CompareToBuilder();
/* 180 */     for (int i = 0; i < fields.length && compareToBuilder.comparison == 0; i++) {
/* 181 */       Field f = fields[i];
/* 182 */       if ((testTransients || !Modifier.isTransient(f.getModifiers())) && 
/* 183 */         !Modifier.isStatic(f.getModifiers())) {
/*     */         try {
/* 185 */           compareToBuilder.append(f.get(lhs), f.get(rhs));
/*     */         }
/*     */         catch (IllegalAccessException e) {
/*     */           
/* 189 */           throw new InternalError("Unexpected IllegalAccessException");
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 194 */     return compareToBuilder.toComparison();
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
/*     */   public CompareToBuilder append(Object lhs, Object rhs) {
/* 213 */     if (this.comparison != 0) {
/* 214 */       return this;
/*     */     }
/* 216 */     if (lhs == rhs) {
/* 217 */       return this;
/*     */     }
/* 219 */     if (lhs == null || rhs == null) {
/* 220 */       throw new NullPointerException();
/*     */     }
/* 222 */     Class lhsClass = lhs.getClass();
/* 223 */     if (!lhsClass.isArray()) {
/*     */       
/* 225 */       this.comparison = ((Comparable)lhs).compareTo(rhs);
/*     */ 
/*     */     
/*     */     }
/* 229 */     else if (lhs instanceof long[]) {
/* 230 */       append((long[])lhs, (long[])rhs);
/* 231 */     } else if (lhs instanceof int[]) {
/* 232 */       append((int[])lhs, (int[])rhs);
/* 233 */     } else if (lhs instanceof short[]) {
/* 234 */       append((short[])lhs, (short[])rhs);
/* 235 */     } else if (lhs instanceof char[]) {
/* 236 */       append((char[])lhs, (char[])rhs);
/* 237 */     } else if (lhs instanceof byte[]) {
/* 238 */       append((byte[])lhs, (byte[])rhs);
/* 239 */     } else if (lhs instanceof double[]) {
/* 240 */       append((double[])lhs, (double[])rhs);
/* 241 */     } else if (lhs instanceof float[]) {
/* 242 */       append((float[])lhs, (float[])rhs);
/* 243 */     } else if (lhs instanceof boolean[]) {
/* 244 */       append((boolean[])lhs, (boolean[])rhs);
/*     */     } else {
/*     */       
/* 247 */       append((Object[])lhs, (Object[])rhs);
/*     */     } 
/*     */     
/* 250 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompareToBuilder append(long lhs, long rhs) {
/* 260 */     if (this.comparison != 0) {
/* 261 */       return this;
/*     */     }
/* 263 */     this.comparison = (lhs < rhs) ? -1 : ((lhs > rhs) ? 1 : 0);
/* 264 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompareToBuilder append(int lhs, int rhs) {
/* 274 */     if (this.comparison != 0) {
/* 275 */       return this;
/*     */     }
/* 277 */     this.comparison = (lhs < rhs) ? -1 : ((lhs > rhs) ? 1 : 0);
/* 278 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompareToBuilder append(short lhs, short rhs) {
/* 288 */     if (this.comparison != 0) {
/* 289 */       return this;
/*     */     }
/* 291 */     this.comparison = (lhs < rhs) ? -1 : ((lhs > rhs) ? 1 : 0);
/* 292 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompareToBuilder append(char lhs, char rhs) {
/* 302 */     if (this.comparison != 0) {
/* 303 */       return this;
/*     */     }
/* 305 */     this.comparison = (lhs < rhs) ? -1 : ((lhs > rhs) ? 1 : 0);
/* 306 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompareToBuilder append(byte lhs, byte rhs) {
/* 316 */     if (this.comparison != 0) {
/* 317 */       return this;
/*     */     }
/* 319 */     this.comparison = (lhs < rhs) ? -1 : ((lhs > rhs) ? 1 : 0);
/* 320 */     return this;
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
/*     */   public CompareToBuilder append(double lhs, double rhs) {
/* 332 */     if (this.comparison != 0) {
/* 333 */       return this;
/*     */     }
/* 335 */     this.comparison = NumberUtils.compare(lhs, rhs);
/* 336 */     return this;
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
/*     */   public CompareToBuilder append(float lhs, float rhs) {
/* 348 */     if (this.comparison != 0) {
/* 349 */       return this;
/*     */     }
/* 351 */     this.comparison = NumberUtils.compare(lhs, rhs);
/* 352 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompareToBuilder append(boolean lhs, boolean rhs) {
/* 362 */     if (this.comparison != 0) {
/* 363 */       return this;
/*     */     }
/* 365 */     if (lhs == rhs) {
/* 366 */       return this;
/*     */     }
/* 368 */     if (!lhs) {
/* 369 */       this.comparison = -1;
/*     */     } else {
/* 371 */       this.comparison = 1;
/*     */     } 
/* 373 */     return this;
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
/*     */   public CompareToBuilder append(Object[] lhs, Object[] rhs) {
/* 390 */     if (this.comparison != 0) {
/* 391 */       return this;
/*     */     }
/* 393 */     if (lhs == rhs) {
/* 394 */       return this;
/*     */     }
/* 396 */     if (lhs == null || rhs == null) {
/* 397 */       throw new NullPointerException();
/*     */     }
/*     */     
/* 400 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 401 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 402 */       Class lhsClass = lhs[i].getClass();
/* 403 */       if (!lhsClass.isInstance(rhs[i])) {
/* 404 */         throw new ClassCastException();
/*     */       }
/* 406 */       append(lhs[i], rhs[i]);
/*     */     } 
/* 408 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 409 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 411 */     return this;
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
/*     */   public CompareToBuilder append(long[] lhs, long[] rhs) {
/* 423 */     if (this.comparison != 0) {
/* 424 */       return this;
/*     */     }
/* 426 */     if (lhs == rhs) {
/* 427 */       return this;
/*     */     }
/* 429 */     if (lhs == null || rhs == null) {
/* 430 */       throw new NullPointerException();
/*     */     }
/* 432 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 433 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 434 */       append(lhs[i], rhs[i]);
/*     */     }
/* 436 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 437 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 439 */     return this;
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
/*     */   public CompareToBuilder append(int[] lhs, int[] rhs) {
/* 451 */     if (this.comparison != 0) {
/* 452 */       return this;
/*     */     }
/* 454 */     if (lhs == rhs) {
/* 455 */       return this;
/*     */     }
/* 457 */     if (lhs == null || rhs == null) {
/* 458 */       throw new NullPointerException();
/*     */     }
/* 460 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 461 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 462 */       append(lhs[i], rhs[i]);
/*     */     }
/* 464 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 465 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 467 */     return this;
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
/*     */   public CompareToBuilder append(short[] lhs, short[] rhs) {
/* 479 */     if (this.comparison != 0) {
/* 480 */       return this;
/*     */     }
/* 482 */     if (lhs == rhs) {
/* 483 */       return this;
/*     */     }
/* 485 */     if (lhs == null || rhs == null) {
/* 486 */       throw new NullPointerException();
/*     */     }
/* 488 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 489 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 490 */       append(lhs[i], rhs[i]);
/*     */     }
/* 492 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 493 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 495 */     return this;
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
/*     */   public CompareToBuilder append(char[] lhs, char[] rhs) {
/* 507 */     if (this.comparison != 0) {
/* 508 */       return this;
/*     */     }
/* 510 */     if (lhs == rhs) {
/* 511 */       return this;
/*     */     }
/* 513 */     if (lhs == null || rhs == null) {
/* 514 */       throw new NullPointerException();
/*     */     }
/* 516 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 517 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 518 */       append(lhs[i], rhs[i]);
/*     */     }
/* 520 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 521 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 523 */     return this;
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
/*     */   public CompareToBuilder append(byte[] lhs, byte[] rhs) {
/* 535 */     if (this.comparison != 0) {
/* 536 */       return this;
/*     */     }
/* 538 */     if (lhs == rhs) {
/* 539 */       return this;
/*     */     }
/* 541 */     if (lhs == null || rhs == null) {
/* 542 */       throw new NullPointerException();
/*     */     }
/* 544 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 545 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 546 */       append(lhs[i], rhs[i]);
/*     */     }
/* 548 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 549 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 551 */     return this;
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
/*     */   public CompareToBuilder append(double[] lhs, double[] rhs) {
/* 563 */     if (this.comparison != 0) {
/* 564 */       return this;
/*     */     }
/* 566 */     if (lhs == rhs) {
/* 567 */       return this;
/*     */     }
/* 569 */     if (lhs == null || rhs == null) {
/* 570 */       throw new NullPointerException();
/*     */     }
/* 572 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 573 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 574 */       append(lhs[i], rhs[i]);
/*     */     }
/* 576 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 577 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 579 */     return this;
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
/*     */   public CompareToBuilder append(float[] lhs, float[] rhs) {
/* 591 */     if (this.comparison != 0) {
/* 592 */       return this;
/*     */     }
/* 594 */     if (lhs == rhs) {
/* 595 */       return this;
/*     */     }
/* 597 */     if (lhs == null || rhs == null) {
/* 598 */       throw new NullPointerException();
/*     */     }
/* 600 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 601 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 602 */       append(lhs[i], rhs[i]);
/*     */     }
/* 604 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 605 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 607 */     return this;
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
/*     */   public CompareToBuilder append(boolean[] lhs, boolean[] rhs) {
/* 619 */     if (this.comparison != 0) {
/* 620 */       return this;
/*     */     }
/* 622 */     if (lhs == rhs) {
/* 623 */       return this;
/*     */     }
/* 625 */     if (lhs == null || rhs == null) {
/* 626 */       throw new NullPointerException();
/*     */     }
/* 628 */     int length = (lhs.length < rhs.length) ? lhs.length : rhs.length;
/* 629 */     for (int i = 0; i < length && this.comparison == 0; i++) {
/* 630 */       append(lhs[i], rhs[i]);
/*     */     }
/* 632 */     if (this.comparison == 0 && lhs.length != rhs.length) {
/* 633 */       this.comparison = (lhs.length < rhs.length) ? -1 : 1;
/*     */     }
/* 635 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int toComparison() {
/* 646 */     return this.comparison;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/builder/CompareToBuilder.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */