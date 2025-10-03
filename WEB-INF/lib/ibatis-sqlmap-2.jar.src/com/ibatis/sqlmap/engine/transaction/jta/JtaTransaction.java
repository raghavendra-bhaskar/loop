/*    */ package com.ibatis.sqlmap.engine.transaction.jta;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.transaction.Transaction;
/*    */ import com.ibatis.sqlmap.engine.transaction.TransactionException;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ import javax.sql.DataSource;
/*    */ import javax.transaction.UserTransaction;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JtaTransaction
/*    */   implements Transaction
/*    */ {
/*    */   private UserTransaction userTransaction;
/*    */   private DataSource dataSource;
/*    */   private Connection connection;
/*    */   private boolean commmitted = false;
/*    */   private boolean newTransaction = false;
/*    */   
/*    */   public JtaTransaction(UserTransaction utx, DataSource ds) throws SQLException, TransactionException {
/* 27 */     this.userTransaction = utx;
/* 28 */     this.dataSource = ds;
/* 29 */     if (this.userTransaction == null) {
/* 30 */       throw new TransactionException("JtaTransaction initialization failed.  UserTransaction was null.");
/*    */     }
/* 32 */     if (this.dataSource == null) {
/* 33 */       throw new TransactionException("JtaTransaction initialization failed.  DataSource was null.");
/*    */     }
/*    */ 
/*    */     
/*    */     try {
/* 38 */       this.newTransaction = (this.userTransaction.getStatus() == 6);
/* 39 */       if (this.newTransaction) {
/* 40 */         this.userTransaction.begin();
/*    */       }
/* 42 */     } catch (Exception e) {
/* 43 */       throw new TransactionException("JtaTransaction could not start transaction.  Cause: ", e);
/*    */     } 
/*    */ 
/*    */     
/* 47 */     this.connection = this.dataSource.getConnection();
/* 48 */     if (this.connection == null) {
/* 49 */       throw new TransactionException("JtaTransaction could not start transaction.  Cause: The DataSource returned a null connection.");
/*    */     }
/* 51 */     if (this.connection.getAutoCommit()) {
/* 52 */       this.connection.setAutoCommit(false);
/*    */     }
/*    */   }
/*    */   
/*    */   public void commit() throws SQLException, TransactionException {
/* 57 */     if (this.commmitted) {
/* 58 */       throw new TransactionException("JtaTransaction could not commit because this transaction has already been committed.");
/*    */     }
/*    */     try {
/* 61 */       if (this.newTransaction) {
/* 62 */         this.userTransaction.commit();
/*    */       }
/* 64 */     } catch (Exception e) {
/* 65 */       throw new TransactionException("JtaTransaction could not commit.  Cause: ", e);
/*    */     } 
/* 67 */     this.commmitted = true;
/*    */   }
/*    */   
/*    */   public void rollback() throws SQLException, TransactionException {
/* 71 */     if (!this.commmitted) {
/*    */       try {
/* 73 */         if (this.userTransaction != null) {
/* 74 */           if (this.newTransaction) {
/* 75 */             this.userTransaction.rollback();
/*    */           } else {
/* 77 */             this.userTransaction.setRollbackOnly();
/*    */           } 
/*    */         }
/* 80 */       } catch (Exception e) {
/* 81 */         throw new TransactionException("JtaTransaction could not rollback.  Cause: ", e);
/*    */       } 
/*    */     }
/*    */   }
/*    */   
/*    */   public void close() throws SQLException, TransactionException {
/* 87 */     if (this.connection != null) {
/* 88 */       this.connection.close();
/* 89 */       this.connection = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Connection getConnection() throws SQLException, TransactionException {
/* 94 */     return this.connection;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/jta/JtaTransaction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */