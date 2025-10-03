/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.common.beans.Probe;
/*    */ import com.ibatis.common.beans.ProbeFactory;
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import com.ibatis.common.resources.Resources;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMapping;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import com.ibatis.sqlmap.engine.type.TypeHandlerFactory;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ComplexDataExchange
/*    */   extends BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/* 23 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*    */ 
/*    */   
/*    */   public void initialize(Map properties) {}
/*    */   
/*    */   public Object[] getData(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 29 */     if (parameterObject == null) {
/* 30 */       return new Object[0];
/*    */     }
/* 32 */     if (TypeHandlerFactory.hasTypeHandler(parameterObject.getClass())) {
/* 33 */       Object[] arrayOfObject = new Object[1];
/* 34 */       arrayOfObject[0] = parameterObject;
/* 35 */       return arrayOfObject;
/*    */     } 
/* 37 */     Object[] data = new Object[(parameterMap.getParameterMappings()).length];
/* 38 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 39 */     for (int i = 0; i < mappings.length; i++) {
/* 40 */       data[i] = PROBE.getObject(parameterObject, mappings[i].getPropertyName());
/*    */     }
/* 42 */     return data;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object setData(RequestScope request, ResultMap resultMap, Object resultObject, Object[] values) {
/* 48 */     if (TypeHandlerFactory.hasTypeHandler(resultMap.getResultClass())) {
/* 49 */       return values[0];
/*    */     }
/* 51 */     Object object = resultObject;
/* 52 */     if (object == null) {
/*    */       try {
/* 54 */         object = Resources.instantiate(resultMap.getResultClass());
/* 55 */       } catch (Exception e) {
/* 56 */         throw new NestedRuntimeException("JavaBeansDataExchange could not instantiate result class.  Cause: " + e, e);
/*    */       } 
/*    */     }
/* 59 */     ResultMapping[] mappings = resultMap.getResultMappings();
/* 60 */     for (int i = 0; i < mappings.length; i++) {
/* 61 */       PROBE.setObject(object, mappings[i].getPropertyName(), values[i]);
/*    */     }
/* 63 */     return object;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object setData(RequestScope request, ParameterMap parameterMap, Object parameterObject, Object[] values) {
/* 68 */     if (TypeHandlerFactory.hasTypeHandler(parameterMap.getParameterClass())) {
/* 69 */       return values[0];
/*    */     }
/* 71 */     Object object = parameterObject;
/* 72 */     if (object == null) {
/*    */       try {
/* 74 */         object = Resources.instantiate(parameterMap.getParameterClass());
/* 75 */       } catch (Exception e) {
/* 76 */         throw new NestedRuntimeException("JavaBeansDataExchange could not instantiate result class.  Cause: " + e, e);
/*    */       } 
/*    */     }
/* 79 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 80 */     for (int i = 0; i < mappings.length; i++) {
/* 81 */       PROBE.setObject(object, mappings[i].getPropertyName(), values[i]);
/*    */     }
/* 83 */     return object;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/ComplexDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */