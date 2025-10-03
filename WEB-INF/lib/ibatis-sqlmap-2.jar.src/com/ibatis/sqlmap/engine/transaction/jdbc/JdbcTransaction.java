/*    */ package com.ibatis.sqlmap.engine.transaction.jdbc;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.transaction.Transaction;
/*    */ import com.ibatis.sqlmap.engine.transaction.TransactionException;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ import javax.sql.DataSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JdbcTransaction
/*    */   implements Transaction
/*    */ {
/*    */   private DataSource dataSource;
/*    */   private Connection connection;
/*    */   
/*    */   public JdbcTransaction(DataSource ds) throws SQLException, TransactionException {
/* 20 */     this.dataSource = ds;
/* 21 */     if (this.dataSource == null) {
/* 22 */       throw new TransactionException("JdbcTransaction initialization failed.  DataSource was null.");
/*    */     }
/*    */ 
/*    */     
/* 26 */     this.connection = this.dataSource.getConnection();
/* 27 */     if (this.connection == null) {
/* 28 */       throw new TransactionException("JdbcTransaction could not start transaction.  Cause: The DataSource returned a null connection.");
/*    */     }
/* 30 */     if (this.connection.getAutoCommit()) {
/* 31 */       this.connection.setAutoCommit(false);
/*    */     }
/*    */   }
/*    */   
/*    */   public void commit() throws SQLException, TransactionException {
/* 36 */     this.connection.commit();
/*    */   }
/*    */   
/*    */   public void rollback() throws SQLException, TransactionException {
/* 40 */     this.connection.rollback();
/*    */   }
/*    */   
/*    */   public void close() throws SQLException, TransactionException {
/* 44 */     if (this.connection != null) {
/* 45 */       this.connection.close();
/* 46 */       this.connection = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Connection getConnection() throws SQLException, TransactionException {
/* 51 */     return this.connection;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/jdbc/JdbcTransaction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */