/*    */ package com.ibatis.sqlmap.engine.cache;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CacheKey
/*    */ {
/*    */   private static final int DEFAULT_MULTIPLYER = 37;
/*    */   private static final int DEFAULT_HASHCODE = 17;
/*    */   private int multiplier;
/*    */   private int hashcode;
/*    */   private long checksum;
/*    */   private int count;
/*    */   
/*    */   public CacheKey() {
/* 20 */     this.hashcode = 17;
/* 21 */     this.multiplier = 37;
/* 22 */     this.count = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CacheKey(int initialNonZeroOddNumber) {
/* 30 */     this.hashcode = initialNonZeroOddNumber;
/* 31 */     this.multiplier = 37;
/* 32 */     this.count = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CacheKey(int initialNonZeroOddNumber, int multiplierNonZeroOddNumber) {
/* 41 */     this.hashcode = initialNonZeroOddNumber;
/* 42 */     this.multiplier = multiplierNonZeroOddNumber;
/* 43 */     this.count = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CacheKey update(int x) {
/* 52 */     this.count++;
/* 53 */     x *= this.count;
/* 54 */     this.hashcode = this.multiplier * this.hashcode + (x ^ x >>> 32);
/* 55 */     this.checksum += x;
/* 56 */     return this;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CacheKey update(Object object) {
/* 65 */     update(object.hashCode());
/* 66 */     return this;
/*    */   }
/*    */   
/*    */   public boolean equals(Object object) {
/* 70 */     if (this == object) return true; 
/* 71 */     if (!(object instanceof CacheKey)) return false;
/*    */     
/* 73 */     CacheKey cacheKey = (CacheKey)object;
/*    */     
/* 75 */     if (this.hashcode != cacheKey.hashcode) return false; 
/* 76 */     if (this.checksum != cacheKey.checksum) return false;
/*    */     
/* 78 */     return true;
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 82 */     return this.hashcode;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 86 */     return this.hashcode + '|' + this.checksum;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/CacheKey.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */