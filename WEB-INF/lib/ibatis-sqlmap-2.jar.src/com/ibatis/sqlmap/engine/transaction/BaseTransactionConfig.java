/*    */ package com.ibatis.sqlmap.engine.transaction;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BaseTransactionConfig
/*    */   implements TransactionConfig
/*    */ {
/*    */   private int maximumConcurrentTransactions;
/*    */   
/*    */   public int getMaximumConcurrentTransactions() {
/* 13 */     return this.maximumConcurrentTransactions;
/*    */   }
/*    */   
/*    */   public void setMaximumConcurrentTransactions(int maximumConcurrentTransactions) {
/* 17 */     this.maximumConcurrentTransactions = maximumConcurrentTransactions;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/BaseTransactionConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */