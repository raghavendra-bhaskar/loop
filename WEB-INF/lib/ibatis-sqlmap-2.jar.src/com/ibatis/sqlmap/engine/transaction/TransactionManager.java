/*    */ package com.ibatis.sqlmap.engine.transaction;
/*    */ 
/*    */ import com.ibatis.common.util.Throttle;
/*    */ import com.ibatis.sqlmap.engine.scope.SessionScope;
/*    */ import java.sql.SQLException;
/*    */ import javax.sql.DataSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TransactionManager
/*    */ {
/*    */   private TransactionConfig transactionConfig;
/*    */   private Throttle txThrottle;
/*    */   
/*    */   public TransactionManager(TransactionConfig transactionConfig) {
/* 21 */     this.transactionConfig = transactionConfig;
/* 22 */     this.txThrottle = new Throttle(transactionConfig.getMaximumConcurrentTransactions());
/*    */   }
/*    */   
/*    */   public void begin(SessionScope session) throws SQLException, TransactionException {
/* 26 */     Transaction trans = session.getTransaction();
/* 27 */     TransactionState state = session.getTransactionState();
/* 28 */     if (state == TransactionState.STATE_STARTED) {
/* 29 */       throw new TransactionException("TransactionManager could not start a new transaction.  A transaction is already started.");
/*    */     }
/*    */     
/* 32 */     this.txThrottle.increment();
/*    */     
/*    */     try {
/* 35 */       trans = this.transactionConfig.newTransaction();
/* 36 */       session.setCommitRequired(false);
/* 37 */     } catch (SQLException e) {
/* 38 */       this.txThrottle.decrement();
/* 39 */       throw e;
/* 40 */     } catch (TransactionException e) {
/* 41 */       this.txThrottle.decrement();
/* 42 */       throw e;
/*    */     } 
/*    */     
/* 45 */     session.setTransaction(trans);
/* 46 */     session.setTransactionState(TransactionState.STATE_STARTED);
/*    */   }
/*    */   
/*    */   public void commit(SessionScope session) throws SQLException, TransactionException {
/* 50 */     Transaction trans = session.getTransaction();
/* 51 */     TransactionState state = session.getTransactionState();
/* 52 */     if (state != TransactionState.STATE_STARTED) {
/* 53 */       throw new TransactionException("TransactionManager could not commit.  No transaction is started.");
/*    */     }
/* 55 */     if (session.isCommitRequired()) {
/* 56 */       trans.commit();
/* 57 */       session.setCommitRequired(false);
/*    */     } 
/* 59 */     session.setTransactionState(TransactionState.STATE_COMMITTED);
/*    */   }
/*    */   
/*    */   public void end(SessionScope session) throws SQLException, TransactionException {
/* 63 */     Transaction trans = session.getTransaction();
/* 64 */     TransactionState state = session.getTransactionState();
/*    */     try {
/* 66 */       if (trans != null) {
/* 67 */         if (state != TransactionState.STATE_COMMITTED && 
/* 68 */           session.isCommitRequired()) {
/* 69 */           trans.rollback();
/* 70 */           session.setCommitRequired(false);
/*    */         } 
/*    */         
/* 73 */         trans.close();
/*    */       } 
/*    */     } finally {
/*    */       
/* 77 */       if (state != TransactionState.STATE_ENDED) {
/* 78 */         this.txThrottle.decrement();
/*    */       }
/*    */       
/* 81 */       session.setTransaction(null);
/* 82 */       session.setTransactionState(TransactionState.STATE_ENDED);
/*    */     } 
/*    */   }
/*    */   
/*    */   public DataSource getDataSource() {
/* 87 */     return this.transactionConfig.getDataSource();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/TransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */