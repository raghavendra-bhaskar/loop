/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IsParameterPresentTagHandler
/*    */   extends ConditionalTagHandler
/*    */ {
/*    */   public boolean isCondition(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/* 11 */     return (parameterObject != null);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/IsParameterPresentTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */