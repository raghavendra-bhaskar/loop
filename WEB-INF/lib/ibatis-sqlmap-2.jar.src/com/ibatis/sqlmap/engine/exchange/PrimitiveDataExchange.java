/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PrimitiveDataExchange
/*    */   extends BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/*    */   public void initialize(Map properties) {}
/*    */   
/*    */   public Object[] getData(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 21 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 22 */     Object[] data = new Object[mappings.length];
/* 23 */     for (int i = 0; i < mappings.length; i++) {
/* 24 */       data[i] = parameterObject;
/*    */     }
/* 26 */     return data;
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ResultMap resultMap, Object resultObject, Object[] values) {
/* 30 */     return values[0];
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ParameterMap parameterMap, Object parameterObject, Object[] values) {
/* 34 */     return values[0];
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/PrimitiveDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */