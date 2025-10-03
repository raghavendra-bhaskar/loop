/*    */ package com.ibatis.sqlmap.engine.cache.memory;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.SqlMapException;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class MemoryCacheLevel
/*    */ {
/* 19 */   private static Map cacheLevelMap = new HashMap();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 55 */   public static final MemoryCacheLevel WEAK = new MemoryCacheLevel("WEAK");
/* 56 */   public static final MemoryCacheLevel SOFT = new MemoryCacheLevel("SOFT");
/* 57 */   public static final MemoryCacheLevel STRONG = new MemoryCacheLevel("STRONG");
/*    */   static {
/* 59 */     cacheLevelMap.put(WEAK.referenceType, WEAK);
/* 60 */     cacheLevelMap.put(SOFT.referenceType, SOFT);
/* 61 */     cacheLevelMap.put(STRONG.referenceType, STRONG);
/*    */   }
/*    */   
/*    */   private String referenceType;
/*    */   
/*    */   private MemoryCacheLevel(String type) {
/* 67 */     this.referenceType = type;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getReferenceType() {
/* 75 */     return this.referenceType;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static MemoryCacheLevel getByReferenceType(String refType) {
/* 84 */     MemoryCacheLevel cacheLevel = (MemoryCacheLevel)cacheLevelMap.get(refType);
/* 85 */     if (cacheLevel == null) {
/* 86 */       throw new SqlMapException("Error getting CacheLevel (reference type) for name: '" + refType + "'.");
/*    */     }
/* 88 */     return cacheLevel;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/memory/MemoryCacheLevel.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */