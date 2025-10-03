/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import com.ibatis.common.resources.Resources;
/*    */ import com.ibatis.sqlmap.engine.accessplan.AccessPlan;
/*    */ import com.ibatis.sqlmap.engine.accessplan.AccessPlanFactory;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMapping;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JavaBeanDataExchange
/*    */   extends BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/* 20 */   private static final Object[] NO_DATA = new Object[0];
/*    */ 
/*    */   
/*    */   private AccessPlan resultPlan;
/*    */ 
/*    */   
/*    */   private AccessPlan parameterPlan;
/*    */ 
/*    */ 
/*    */   
/*    */   public void initialize(Map properties) {
/* 31 */     Object map = properties.get("map");
/* 32 */     if (map instanceof ParameterMap) {
/* 33 */       ParameterMap parameterMap = (ParameterMap)map;
/* 34 */       if (parameterMap != null) {
/* 35 */         ParameterMapping[] parameterMappings = parameterMap.getParameterMappings();
/* 36 */         String[] parameterPropNames = new String[parameterMappings.length];
/* 37 */         for (int i = 0; i < parameterPropNames.length; i++) {
/* 38 */           parameterPropNames[i] = parameterMappings[i].getPropertyName();
/*    */         }
/* 40 */         this.parameterPlan = AccessPlanFactory.getAccessPlan(parameterMap.getParameterClass(), parameterPropNames);
/*    */       } 
/* 42 */     } else if (map instanceof ResultMap) {
/* 43 */       ResultMap resultMap = (ResultMap)map;
/* 44 */       if (resultMap != null) {
/* 45 */         ResultMapping[] resultMappings = resultMap.getResultMappings();
/* 46 */         String[] resultPropNames = new String[resultMappings.length];
/* 47 */         for (int i = 0; i < resultPropNames.length; i++) {
/* 48 */           resultPropNames[i] = resultMappings[i].getPropertyName();
/*    */         }
/* 50 */         this.resultPlan = AccessPlanFactory.getAccessPlan(resultMap.getResultClass(), resultPropNames);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object[] getData(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 56 */     if (this.parameterPlan != null) {
/* 57 */       return this.parameterPlan.getProperties(parameterObject);
/*    */     }
/* 59 */     return NO_DATA;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object setData(RequestScope request, ResultMap resultMap, Object resultObject, Object[] values) {
/* 64 */     if (this.resultPlan != null) {
/* 65 */       Object object = resultObject;
/* 66 */       if (object == null) {
/*    */         try {
/* 68 */           object = Resources.instantiate(resultMap.getResultClass());
/* 69 */         } catch (Exception e) {
/* 70 */           throw new NestedRuntimeException("JavaBeansDataExchange could not instantiate result class.  Cause: " + e, e);
/*    */         } 
/*    */       }
/* 73 */       this.resultPlan.setProperties(object, values);
/* 74 */       return object;
/*    */     } 
/* 76 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object setData(RequestScope request, ParameterMap parameterMap, Object parameterObject, Object[] values) {
/* 81 */     if (this.parameterPlan != null) {
/* 82 */       Object object = parameterObject;
/* 83 */       if (object == null) {
/*    */         try {
/* 85 */           object = Resources.instantiate(parameterMap.getParameterClass());
/* 86 */         } catch (Exception e) {
/* 87 */           throw new NestedRuntimeException("JavaBeansDataExchange could not instantiate parameter class.  Cause: " + e, e);
/*    */         } 
/*    */       }
/* 90 */       this.parameterPlan.setProperties(object, values);
/* 91 */       return object;
/*    */     } 
/* 93 */     return null;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/JavaBeanDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */