/*    */ package com.ibatis.sqlmap.engine.transaction.jta;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.SqlMapException;
/*    */ import com.ibatis.sqlmap.engine.transaction.BaseTransactionConfig;
/*    */ import com.ibatis.sqlmap.engine.transaction.Transaction;
/*    */ import com.ibatis.sqlmap.engine.transaction.TransactionException;
/*    */ import java.sql.SQLException;
/*    */ import java.util.Properties;
/*    */ import javax.naming.InitialContext;
/*    */ import javax.naming.NamingException;
/*    */ import javax.sql.DataSource;
/*    */ import javax.transaction.UserTransaction;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JtaTransactionConfig
/*    */   extends BaseTransactionConfig
/*    */ {
/*    */   private DataSource dataSource;
/*    */   private UserTransaction userTransaction;
/*    */   
/*    */   public DataSource getDataSource() {
/* 26 */     return this.dataSource;
/*    */   }
/*    */   
/*    */   public void setDataSource(DataSource ds) {
/* 30 */     this.dataSource = ds;
/*    */   }
/*    */   
/*    */   public void initialize(Properties props) throws SQLException, TransactionException {
/* 34 */     String utxName = null;
/*    */     try {
/* 36 */       utxName = (String)props.get("UserTransaction");
/* 37 */       InitialContext initCtx = new InitialContext();
/* 38 */       this.userTransaction = (UserTransaction)initCtx.lookup(utxName);
/* 39 */     } catch (NamingException e) {
/* 40 */       throw new SqlMapException("Error initializing JtaTransactionConfig while looking up UserTransaction (" + utxName + ").  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Transaction newTransaction() throws SQLException, TransactionException {
/* 45 */     return new JtaTransaction(this.userTransaction, this.dataSource);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/jta/JtaTransactionConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */