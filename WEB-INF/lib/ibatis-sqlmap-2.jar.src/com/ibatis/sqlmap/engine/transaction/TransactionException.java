/*    */ package com.ibatis.sqlmap.engine.transaction;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TransactionException
/*    */   extends NestedException
/*    */ {
/*    */   public TransactionException() {}
/*    */   
/*    */   public TransactionException(String msg) {
/* 16 */     super(msg);
/*    */   }
/*    */   
/*    */   public TransactionException(Throwable cause) {
/* 20 */     super(cause);
/*    */   }
/*    */   
/*    */   public TransactionException(String msg, Throwable cause) {
/* 24 */     super(msg, cause);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/TransactionException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */