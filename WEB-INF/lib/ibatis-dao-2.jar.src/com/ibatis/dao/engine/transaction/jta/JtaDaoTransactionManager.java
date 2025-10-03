/*    */ package com.ibatis.dao.engine.transaction.jta;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import com.ibatis.dao.engine.transaction.DaoTransactionManager;
/*    */ import java.util.Properties;
/*    */ import javax.naming.InitialContext;
/*    */ import javax.sql.DataSource;
/*    */ import javax.transaction.UserTransaction;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JtaDaoTransactionManager
/*    */   implements DaoTransactionManager
/*    */ {
/*    */   private DataSource dataSource;
/*    */   private UserTransaction userTransaction;
/*    */   
/*    */   public void configure(Properties properties) {
/* 24 */     String utxName = null;
/* 25 */     String dsName = null;
/*    */     try {
/* 27 */       utxName = (String)properties.get("UserTransaction");
/* 28 */       InitialContext initCtx = new InitialContext();
/* 29 */       this.userTransaction = (UserTransaction)initCtx.lookup(utxName);
/* 30 */       dsName = (String)properties.get("DBJndiContext");
/* 31 */       this.dataSource = (DataSource)initCtx.lookup(dsName);
/* 32 */     } catch (Exception e) {
/* 33 */       throw new DaoException("Error initializing JTA transaction while looking up UserTransaction (" + utxName + ") or DataSource (" + dsName + ").  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public DaoTransaction startTransaction() {
/* 38 */     return new JtaDaoTransaction(this.userTransaction, this.dataSource);
/*    */   }
/*    */   
/*    */   public void commitTransaction(DaoTransaction trans) {
/* 42 */     ((JtaDaoTransaction)trans).commit();
/*    */   }
/*    */   
/*    */   public void rollbackTransaction(DaoTransaction trans) {
/* 46 */     ((JtaDaoTransaction)trans).rollback();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/jta/JtaDaoTransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */