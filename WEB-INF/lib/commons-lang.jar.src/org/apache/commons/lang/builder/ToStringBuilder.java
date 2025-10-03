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
/*     */ public class ToStringBuilder
/*     */ {
/* 117 */   private static ToStringStyle defaultStyle = ToStringStyle.DEFAULT_STYLE;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final StringBuffer buffer;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final ToStringStyle style;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Object object;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder(Object object) {
/* 140 */     this(object, getDefaultStyle(), null);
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
/*     */   public ToStringBuilder(Object object, ToStringStyle style) {
/* 153 */     this(object, style, null);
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
/*     */   public ToStringBuilder(Object object, ToStringStyle style, StringBuffer buffer) {
/* 169 */     if (object == null) {
/* 170 */       throw new IllegalArgumentException("The object to create a toString for must not be null");
/*     */     }
/* 172 */     if (style == null) {
/* 173 */       style = getDefaultStyle();
/*     */     }
/* 175 */     if (buffer == null) {
/* 176 */       buffer = new StringBuffer(512);
/*     */     }
/* 178 */     this.buffer = buffer;
/* 179 */     this.style = style;
/* 180 */     this.object = object;
/*     */     
/* 182 */     style.appendStart(buffer, object);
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
/*     */   public static ToStringStyle getDefaultStyle() {
/* 197 */     return defaultStyle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setDefaultStyle(ToStringStyle style) {
/* 207 */     if (style == null) {
/* 208 */       throw new IllegalArgumentException("The style must not be null");
/*     */     }
/* 210 */     defaultStyle = style;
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
/*     */   public static String reflectionToString(Object object) {
/* 231 */     return reflectionToString(object, null, false);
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
/*     */   public static String reflectionToString(Object object, ToStringStyle style) {
/* 253 */     return reflectionToString(object, style, false);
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
/*     */   public static String reflectionToString(Object object, ToStringStyle style, boolean outputTransients) {
/* 278 */     if (object == null) {
/* 279 */       throw new IllegalArgumentException("The object must not be null");
/*     */     }
/* 281 */     if (style == null) {
/* 282 */       style = getDefaultStyle();
/*     */     }
/* 284 */     Field[] fields = object.getClass().getDeclaredFields();
/* 285 */     AccessibleObject.setAccessible((AccessibleObject[])fields, true);
/* 286 */     ToStringBuilder builder = new ToStringBuilder(object, style);
/* 287 */     for (int i = 0; i < fields.length; i++) {
/* 288 */       Field f = fields[i];
/* 289 */       if ((outputTransients || !Modifier.isTransient(f.getModifiers())) && 
/* 290 */         !Modifier.isStatic(f.getModifiers())) {
/*     */         try {
/* 292 */           builder.append(f.getName(), f.get(object));
/*     */         
/*     */         }
/*     */         catch (IllegalAccessException ex) {
/*     */           
/* 297 */           throw new InternalError("Unexpected IllegalAccessException");
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 302 */     return builder.toString();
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
/*     */   public ToStringBuilder append(Object object) {
/* 314 */     this.style.append(this.buffer, (String)null, object, (Boolean)null);
/* 315 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, Object object) {
/* 326 */     this.style.append(this.buffer, fieldName, object, (Boolean)null);
/* 327 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, Object object, boolean fullDetail) {
/* 339 */     this.style.append(this.buffer, fieldName, object, new Boolean(fullDetail));
/* 340 */     return this;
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
/*     */   public ToStringBuilder append(long value) {
/* 352 */     this.style.append(this.buffer, (String)null, value);
/* 353 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, long value) {
/* 364 */     this.style.append(this.buffer, fieldName, value);
/* 365 */     return this;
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
/*     */   public ToStringBuilder append(int value) {
/* 377 */     this.style.append(this.buffer, (String)null, value);
/* 378 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, int value) {
/* 389 */     this.style.append(this.buffer, fieldName, value);
/* 390 */     return this;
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
/*     */   public ToStringBuilder append(short value) {
/* 402 */     this.style.append(this.buffer, (String)null, value);
/* 403 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, short value) {
/* 414 */     this.style.append(this.buffer, fieldName, value);
/* 415 */     return this;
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
/*     */   public ToStringBuilder append(char value) {
/* 427 */     this.style.append(this.buffer, (String)null, value);
/* 428 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, char value) {
/* 439 */     this.style.append(this.buffer, fieldName, value);
/* 440 */     return this;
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
/*     */   public ToStringBuilder append(byte value) {
/* 452 */     this.style.append(this.buffer, (String)null, value);
/* 453 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, byte value) {
/* 464 */     this.style.append(this.buffer, fieldName, value);
/* 465 */     return this;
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
/*     */   public ToStringBuilder append(double value) {
/* 477 */     this.style.append(this.buffer, (String)null, value);
/* 478 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, double value) {
/* 489 */     this.style.append(this.buffer, fieldName, value);
/* 490 */     return this;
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
/*     */   public ToStringBuilder append(float value) {
/* 502 */     this.style.append(this.buffer, (String)null, value);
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
/*     */   public ToStringBuilder append(String fieldName, float value) {
/* 514 */     this.style.append(this.buffer, fieldName, value);
/* 515 */     return this;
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
/*     */   public ToStringBuilder append(boolean value) {
/* 527 */     this.style.append(this.buffer, (String)null, value);
/* 528 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, boolean value) {
/* 539 */     this.style.append(this.buffer, fieldName, value);
/* 540 */     return this;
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
/*     */   public ToStringBuilder append(Object[] array) {
/* 552 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 553 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, Object[] array) {
/* 564 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 565 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, Object[] array, boolean fullDetail) {
/* 581 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 582 */     return this;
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
/*     */   public ToStringBuilder append(long[] array) {
/* 594 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 595 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, long[] array) {
/* 606 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, long[] array, boolean fullDetail) {
/* 623 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 624 */     return this;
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
/*     */   public ToStringBuilder append(int[] array) {
/* 636 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 637 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, int[] array) {
/* 648 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 649 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, int[] array, boolean fullDetail) {
/* 665 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 666 */     return this;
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
/*     */   public ToStringBuilder append(short[] array) {
/* 678 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 679 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, short[] array) {
/* 690 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 691 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, short[] array, boolean fullDetail) {
/* 707 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 708 */     return this;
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
/*     */   public ToStringBuilder append(char[] array) {
/* 720 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 721 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, char[] array) {
/* 732 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 733 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, char[] array, boolean fullDetail) {
/* 749 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 750 */     return this;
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
/*     */   public ToStringBuilder append(byte[] array) {
/* 762 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 763 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, byte[] array) {
/* 774 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 775 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, byte[] array, boolean fullDetail) {
/* 791 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 792 */     return this;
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
/*     */   public ToStringBuilder append(double[] array) {
/* 804 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 805 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, double[] array) {
/* 816 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 817 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, double[] array, boolean fullDetail) {
/* 833 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 834 */     return this;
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
/*     */   public ToStringBuilder append(float[] array) {
/* 846 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 847 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, float[] array) {
/* 858 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 859 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, float[] array, boolean fullDetail) {
/* 875 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 876 */     return this;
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
/*     */   public ToStringBuilder append(boolean[] array) {
/* 888 */     this.style.append(this.buffer, (String)null, array, (Boolean)null);
/* 889 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ToStringBuilder append(String fieldName, boolean[] array) {
/* 900 */     this.style.append(this.buffer, fieldName, array, (Boolean)null);
/* 901 */     return this;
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
/*     */   public ToStringBuilder append(String fieldName, boolean[] array, boolean fullDetail) {
/* 917 */     this.style.append(this.buffer, fieldName, array, new Boolean(fullDetail));
/* 918 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StringBuffer getStringBuffer() {
/* 929 */     return this.buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 938 */     this.style.appendEnd(this.buffer, this.object);
/* 939 */     return this.buffer.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/builder/ToStringBuilder.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */