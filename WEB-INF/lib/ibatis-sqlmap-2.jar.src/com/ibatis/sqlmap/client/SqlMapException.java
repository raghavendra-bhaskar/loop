/*    */ package com.ibatis.sqlmap.client;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SqlMapException
/*    */   extends NestedRuntimeException
/*    */ {
/*    */   public SqlMapException() {}
/*    */   
/*    */   public SqlMapException(String msg) {
/* 29 */     super(msg);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SqlMapException(Throwable cause) {
/* 37 */     super(cause);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SqlMapException(String msg, Throwable cause) {
/* 46 */     super(msg, cause);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/client/SqlMapException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */