/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IsEqualTagHandler
/*    */   extends ConditionalTagHandler
/*    */ {
/*    */   public boolean isCondition(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/* 11 */     return (compare(ctx, tag, parameterObject) == 0L);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/IsEqualTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */