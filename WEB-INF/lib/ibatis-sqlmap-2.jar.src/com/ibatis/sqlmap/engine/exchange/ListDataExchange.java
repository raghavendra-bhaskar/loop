/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMapping;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ListDataExchange
/*    */   extends BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/*    */   public void initialize(Map properties) {}
/*    */   
/*    */   public Object[] getData(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 22 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 23 */     Object[] data = new Object[mappings.length];
/* 24 */     for (int i = 0; i < mappings.length; i++) {
/* 25 */       String propName = mappings[i].getPropertyName();
/* 26 */       int index = Integer.parseInt(propName.substring(propName.indexOf('[') + 1, propName.length() - 1));
/* 27 */       data[i] = ((List)parameterObject).get(index);
/*    */     } 
/* 29 */     return data;
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ResultMap resultMap, Object resultObject, Object[] values) {
/* 33 */     ResultMapping[] mappings = resultMap.getResultMappings();
/* 34 */     List data = new ArrayList();
/* 35 */     for (int i = 0; i < mappings.length; i++) {
/* 36 */       String propName = mappings[i].getPropertyName();
/* 37 */       int index = Integer.parseInt(propName.substring(1, propName.length() - 1));
/* 38 */       data.set(index, values[i]);
/*    */     } 
/* 40 */     return data;
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ParameterMap parameterMap, Object parameterObject, Object[] values) {
/* 44 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 45 */     List data = new ArrayList();
/* 46 */     for (int i = 0; i < mappings.length; i++) {
/* 47 */       String propName = mappings[i].getPropertyName();
/* 48 */       int index = Integer.parseInt(propName.substring(1, propName.length() - 1));
/* 49 */       data.set(index, values[i]);
/*    */     } 
/* 51 */     return data;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/ListDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */