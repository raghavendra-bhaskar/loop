/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DynamicTagHandler
/*    */   extends BaseTagHandler
/*    */ {
/*    */   public int doStartFragment(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/* 11 */     ctx.setFirstNonDynamicTagWithPrepend(null);
/* 12 */     if (tag.isPrependAvailable()) {
/* 13 */       ctx.setOverridePrepend(true);
/*    */     }
/* 15 */     return 1;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/DynamicTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */