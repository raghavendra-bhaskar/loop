/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BaseTagHandler
/*    */   implements SqlTagHandler
/*    */ {
/*    */   public int doStartFragment(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/* 11 */     return 1;
/*    */   }
/*    */   
/*    */   public int doEndFragment(SqlTagContext ctx, SqlTag tag, Object parameterObject, StringBuffer bodyContent) {
/* 15 */     return 1;
/*    */   }
/*    */   
/*    */   public void doPrepend(SqlTagContext ctx, SqlTag tag, Object parameterObject, StringBuffer bodyContent) {
/* 19 */     if (tag.isPrependAvailable()) {
/* 20 */       if (bodyContent.toString().trim().length() > 0) {
/* 21 */         if (ctx.isOverridePrepend() && tag == ctx.getFirstNonDynamicTagWithPrepend()) {
/*    */           
/* 23 */           ctx.setOverridePrepend(false);
/*    */         } else {
/* 25 */           bodyContent.insert(0, tag.getPrependAttr());
/*    */         }
/*    */       
/* 28 */       } else if (ctx.getFirstNonDynamicTagWithPrepend() != null) {
/* 29 */         ctx.setFirstNonDynamicTagWithPrepend(null);
/* 30 */         ctx.setOverridePrepend(true);
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isPostParseRequired() {
/* 38 */     return false;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/BaseTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */