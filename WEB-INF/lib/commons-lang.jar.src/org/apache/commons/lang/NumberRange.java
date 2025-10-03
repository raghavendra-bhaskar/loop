/*     */ package org.apache.commons.lang;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class NumberRange
/*     */ {
/*     */   private final Number min;
/*     */   private final Number max;
/*     */   
/*     */   public NumberRange(Number num) {
/*  82 */     if (num == null) {
/*  83 */       throw new NullPointerException("num cannot be null");
/*     */     }
/*     */     
/*  86 */     this.min = num;
/*  87 */     this.max = num;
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
/*     */   public NumberRange(Number min, Number max) {
/* 100 */     if (min == null)
/* 101 */       throw new NullPointerException("min cannot be null"); 
/* 102 */     if (max == null) {
/* 103 */       throw new NullPointerException("max cannot be null");
/*     */     }
/*     */     
/* 106 */     if (max.doubleValue() < min.doubleValue()) {
/* 107 */       this.min = this.max = min;
/*     */     } else {
/* 109 */       this.min = min;
/* 110 */       this.max = max;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Number getMinimum() {
/* 120 */     return this.min;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Number getMaximum() {
/* 129 */     return this.max;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean includesNumber(Number number) {
/* 140 */     if (number == null) {
/* 141 */       return false;
/*     */     }
/* 143 */     return (this.min.doubleValue() <= number.doubleValue() && this.max.doubleValue() >= number.doubleValue());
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
/*     */   public boolean includesRange(NumberRange range) {
/* 156 */     if (range == null) {
/* 157 */       return false;
/*     */     }
/* 159 */     return (includesNumber(range.min) && includesNumber(range.max));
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
/*     */   public boolean overlaps(NumberRange range) {
/* 171 */     if (range == null) {
/* 172 */       return false;
/*     */     }
/* 174 */     return (range.includesNumber(this.min) || range.includesNumber(this.max) || includesRange(range));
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
/*     */   public boolean equals(Object obj) {
/* 187 */     if (obj == this)
/* 188 */       return true; 
/* 189 */     if (!(obj instanceof NumberRange)) {
/* 190 */       return false;
/*     */     }
/* 192 */     NumberRange range = (NumberRange)obj;
/* 193 */     return (this.min.equals(range.min) && this.max.equals(range.max));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 203 */     int result = 17;
/* 204 */     result = 37 * result + this.min.hashCode();
/* 205 */     result = 37 * result + this.max.hashCode();
/* 206 */     return result;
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
/*     */   public String toString() {
/* 218 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 220 */     if (this.min.intValue() < 0) {
/* 221 */       sb.append('(').append(this.min).append(')');
/*     */     }
/*     */     else {
/*     */       
/* 225 */       sb.append(this.min);
/*     */     } 
/*     */     
/* 228 */     sb.append('-');
/*     */     
/* 230 */     if (this.max.intValue() < 0) {
/* 231 */       sb.append('(').append(this.max).append(')');
/*     */     }
/*     */     else {
/*     */       
/* 235 */       sb.append(this.max);
/*     */     } 
/*     */     
/* 238 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/NumberRange.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */