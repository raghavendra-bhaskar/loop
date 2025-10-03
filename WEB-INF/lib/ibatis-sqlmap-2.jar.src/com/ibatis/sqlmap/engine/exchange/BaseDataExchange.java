/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.cache.CacheKey;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/*    */   public CacheKey getCacheKey(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 16 */     CacheKey key = new CacheKey();
/* 17 */     Object[] data = getData(request, parameterMap, parameterObject);
/* 18 */     for (int i = 0; i < data.length; i++) {
/* 19 */       if (data[i] != null) {
/* 20 */         key.update(data[i]);
/*    */       }
/*    */     } 
/* 23 */     return key;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/BaseDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */