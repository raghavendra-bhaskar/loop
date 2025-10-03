/*    */ package com.ibatis.sqlmap.engine.mapping.parameter;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NoParameterMap
/*    */   extends BasicParameterMap
/*    */ {
/* 13 */   private static final ParameterMapping[] NO_PARAMETERS = new ParameterMapping[0];
/* 14 */   private static final Object[] NO_DATA = new Object[0];
/*    */   
/*    */   public ParameterMapping[] getParameterMappings() {
/* 17 */     return NO_PARAMETERS;
/*    */   }
/*    */   
/*    */   public Object[] getParameterObjectValues(RequestScope request, Object parameterObject) {
/* 21 */     return NO_DATA;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/parameter/NoParameterMap.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */