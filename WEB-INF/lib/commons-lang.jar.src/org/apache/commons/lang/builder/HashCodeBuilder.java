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
/*     */ public class HashCodeBuilder
/*     */ {
/*     */   private final int iConstant;
/* 116 */   private int iTotal = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder() {
/* 125 */     this.iConstant = 37;
/* 126 */     this.iTotal = 17;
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
/*     */   public HashCodeBuilder(int initialNonZeroOddNumber, int multiplierNonZeroOddNumber) {
/* 141 */     if (initialNonZeroOddNumber == 0) {
/* 142 */       throw new IllegalArgumentException("HashCodeBuilder requires a non zero initial value");
/*     */     }
/* 144 */     if (initialNonZeroOddNumber % 2 == 0) {
/* 145 */       throw new IllegalArgumentException("HashCodeBuilder requires an odd initial value");
/*     */     }
/* 147 */     if (multiplierNonZeroOddNumber == 0) {
/* 148 */       throw new IllegalArgumentException("HashCodeBuilder requires a non zero multiplier");
/*     */     }
/* 150 */     if (multiplierNonZeroOddNumber % 2 == 0) {
/* 151 */       throw new IllegalArgumentException("HashCodeBuilder requires an odd multiplier");
/*     */     }
/* 153 */     this.iConstant = multiplierNonZeroOddNumber;
/* 154 */     this.iTotal = initialNonZeroOddNumber;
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
/*     */   public static int reflectionHashCode(Object object) {
/* 177 */     return reflectionHashCode(object, false);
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
/*     */   public static int reflectionHashCode(Object object, boolean testTransients) {
/* 200 */     return reflectionHashCode(17, 37, object, testTransients);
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
/*     */   public static int reflectionHashCode(int initialNonZeroOddNumber, int multiplierNonZeroOddNumber, Object object) {
/* 228 */     return reflectionHashCode(initialNonZeroOddNumber, multiplierNonZeroOddNumber, object, false);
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
/*     */   public static int reflectionHashCode(int initialNonZeroOddNumber, int multiplierNonZeroOddNumber, Object object, boolean testTransients) {
/* 259 */     if (object == null) {
/* 260 */       throw new IllegalArgumentException("The object to build a hash code for must not be null");
/*     */     }
/* 262 */     HashCodeBuilder hashCodeBuilder = new HashCodeBuilder(initialNonZeroOddNumber, multiplierNonZeroOddNumber);
/* 263 */     Field[] fields = object.getClass().getDeclaredFields();
/* 264 */     AccessibleObject.setAccessible((AccessibleObject[])fields, true);
/* 265 */     for (int i = 0; i < fields.length; i++) {
/* 266 */       Field f = fields[i];
/* 267 */       if ((testTransients || !Modifier.isTransient(f.getModifiers())) && 
/* 268 */         !Modifier.isStatic(f.getModifiers())) {
/*     */         try {
/* 270 */           hashCodeBuilder.append(f.get(object));
/*     */         }
/*     */         catch (IllegalAccessException e) {
/*     */           
/* 274 */           throw new InternalError("Unexpected IllegalAccessException");
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 279 */     return hashCodeBuilder.toHashCode();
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
/*     */   public HashCodeBuilder append(Object object) {
/* 291 */     if (object == null) {
/* 292 */       this.iTotal *= this.iConstant;
/*     */     
/*     */     }
/* 295 */     else if (!object.getClass().isArray()) {
/*     */       
/* 297 */       this.iTotal = this.iTotal * this.iConstant + object.hashCode();
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 302 */     else if (object instanceof long[]) {
/* 303 */       append((long[])object);
/* 304 */     } else if (object instanceof int[]) {
/* 305 */       append((int[])object);
/* 306 */     } else if (object instanceof short[]) {
/* 307 */       append((short[])object);
/* 308 */     } else if (object instanceof char[]) {
/* 309 */       append((char[])object);
/* 310 */     } else if (object instanceof byte[]) {
/* 311 */       append((byte[])object);
/* 312 */     } else if (object instanceof double[]) {
/* 313 */       append((double[])object);
/* 314 */     } else if (object instanceof float[]) {
/* 315 */       append((float[])object);
/* 316 */     } else if (object instanceof boolean[]) {
/* 317 */       append((boolean[])object);
/*     */     } else {
/*     */       
/* 320 */       append((Object[])object);
/*     */     } 
/*     */ 
/*     */     
/* 324 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(long value) {
/* 334 */     this.iTotal = this.iTotal * this.iConstant + (int)(value ^ value >> 32L);
/* 335 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(int value) {
/* 345 */     this.iTotal = this.iTotal * this.iConstant + value;
/* 346 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(short value) {
/* 356 */     this.iTotal = this.iTotal * this.iConstant + value;
/* 357 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(char value) {
/* 367 */     this.iTotal = this.iTotal * this.iConstant + value;
/* 368 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(byte value) {
/* 378 */     this.iTotal = this.iTotal * this.iConstant + value;
/* 379 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(double value) {
/* 389 */     return append(Double.doubleToLongBits(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(float value) {
/* 399 */     this.iTotal = this.iTotal * this.iConstant + Float.floatToIntBits(value);
/* 400 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(boolean value) {
/* 410 */     this.iTotal = this.iTotal * this.iConstant + (value ? 0 : 1);
/* 411 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(Object[] array) {
/* 421 */     if (array == null) {
/* 422 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 424 */       for (int i = 0; i < array.length; i++) {
/* 425 */         append(array[i]);
/*     */       }
/*     */     } 
/* 428 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(long[] array) {
/* 438 */     if (array == null) {
/* 439 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 441 */       for (int i = 0; i < array.length; i++) {
/* 442 */         append(array[i]);
/*     */       }
/*     */     } 
/* 445 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(int[] array) {
/* 455 */     if (array == null) {
/* 456 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 458 */       for (int i = 0; i < array.length; i++) {
/* 459 */         append(array[i]);
/*     */       }
/*     */     } 
/* 462 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(short[] array) {
/* 472 */     if (array == null) {
/* 473 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 475 */       for (int i = 0; i < array.length; i++) {
/* 476 */         append(array[i]);
/*     */       }
/*     */     } 
/* 479 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(char[] array) {
/* 489 */     if (array == null) {
/* 490 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 492 */       for (int i = 0; i < array.length; i++) {
/* 493 */         append(array[i]);
/*     */       }
/*     */     } 
/* 496 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(byte[] array) {
/* 506 */     if (array == null) {
/* 507 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 509 */       for (int i = 0; i < array.length; i++) {
/* 510 */         append(array[i]);
/*     */       }
/*     */     } 
/* 513 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(double[] array) {
/* 523 */     if (array == null) {
/* 524 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 526 */       for (int i = 0; i < array.length; i++) {
/* 527 */         append(array[i]);
/*     */       }
/*     */     } 
/* 530 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(float[] array) {
/* 540 */     if (array == null) {
/* 541 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 543 */       for (int i = 0; i < array.length; i++) {
/* 544 */         append(array[i]);
/*     */       }
/*     */     } 
/* 547 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCodeBuilder append(boolean[] array) {
/* 557 */     if (array == null) {
/* 558 */       this.iTotal *= this.iConstant;
/*     */     } else {
/* 560 */       for (int i = 0; i < array.length; i++) {
/* 561 */         append(array[i]);
/*     */       }
/*     */     } 
/* 564 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int toHashCode() {
/* 573 */     return this.iTotal;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/builder/HashCodeBuilder.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */