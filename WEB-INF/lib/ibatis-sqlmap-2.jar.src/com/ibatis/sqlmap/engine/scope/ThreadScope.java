/*    */ package com.ibatis.sqlmap.engine.scope;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ThreadScope
/*    */   extends BaseScope
/*    */ {
/* 10 */   private static final ThreadLocal LOCAL_CONTEXT = new ThreadLocal();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ThreadScope getInstance() {
/* 16 */     ThreadScope ctx = LOCAL_CONTEXT.get();
/* 17 */     if (ctx == null) {
/* 18 */       ctx = new ThreadScope();
/* 19 */       LOCAL_CONTEXT.set(ctx);
/*    */     } 
/* 21 */     return ctx;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/scope/ThreadScope.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */