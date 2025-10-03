/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMapping;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MapDataExchange
/*    */   extends BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/*    */   public void initialize(Map properties) {}
/*    */   
/*    */   public Object[] getData(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 22 */     if (!(parameterObject instanceof Map)) {
/* 23 */       throw new NestedRuntimeException("Error.  Object passed into MapDataExchange was not an instance of Map.");
/*    */     }
/*    */     
/* 26 */     Object[] data = new Object[(parameterMap.getParameterMappings()).length];
/* 27 */     Map map = (Map)parameterObject;
/* 28 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 29 */     for (int i = 0; i < mappings.length; i++) {
/* 30 */       data[i] = map.get(mappings[i].getPropertyName());
/*    */     }
/* 32 */     return data;
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ResultMap resultMap, Object resultObject, Object[] values) {
/* 36 */     if (resultObject != null && !(resultObject instanceof Map)) {
/* 37 */       throw new NestedRuntimeException("Error.  Object passed into MapDataExchange was not an instance of Map.");
/*    */     }
/*    */     
/* 40 */     Map map = (Map)resultObject;
/* 41 */     if (map == null) {
/* 42 */       map = new HashMap();
/*    */     }
/*    */     
/* 45 */     ResultMapping[] mappings = resultMap.getResultMappings();
/* 46 */     for (int i = 0; i < mappings.length; i++) {
/* 47 */       map.put(mappings[i].getPropertyName(), values[i]);
/*    */     }
/*    */     
/* 50 */     return map;
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ParameterMap parameterMap, Object parameterObject, Object[] values) {
/* 54 */     if (parameterObject != null && !(parameterObject instanceof Map)) {
/* 55 */       throw new NestedRuntimeException("Error.  Object passed into MapDataExchange was not an instance of Map.");
/*    */     }
/*    */     
/* 58 */     Map map = (Map)parameterObject;
/* 59 */     if (map == null) {
/* 60 */       map = new HashMap();
/*    */     }
/*    */     
/* 63 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 64 */     for (int i = 0; i < mappings.length; i++) {
/* 65 */       map.put(mappings[i].getPropertyName(), values[i]);
/*    */     }
/*    */     
/* 68 */     return map;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/MapDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */