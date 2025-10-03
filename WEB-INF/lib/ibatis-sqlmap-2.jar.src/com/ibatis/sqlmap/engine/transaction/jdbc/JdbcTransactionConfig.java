/*    */ package com.ibatis.sqlmap.engine.transaction.jdbc;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.transaction.BaseTransactionConfig;
/*    */ import com.ibatis.sqlmap.engine.transaction.Transaction;
/*    */ import com.ibatis.sqlmap.engine.transaction.TransactionException;
/*    */ import java.sql.SQLException;
/*    */ import java.util.Properties;
/*    */ import javax.sql.DataSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JdbcTransactionConfig
/*    */   extends BaseTransactionConfig
/*    */ {
/*    */   private DataSource dataSource;
/*    */   
/*    */   public DataSource getDataSource() {
/* 21 */     return this.dataSource;
/*    */   }
/*    */   
/*    */   public void setDataSource(DataSource ds) {
/* 25 */     this.dataSource = ds;
/*    */   }
/*    */ 
/*    */   
/*    */   public void initialize(Properties props) throws SQLException, TransactionException {}
/*    */   
/*    */   public Transaction newTransaction() throws SQLException, TransactionException {
/* 32 */     return new JdbcTransaction(this.dataSource);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/jdbc/JdbcTransactionConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */