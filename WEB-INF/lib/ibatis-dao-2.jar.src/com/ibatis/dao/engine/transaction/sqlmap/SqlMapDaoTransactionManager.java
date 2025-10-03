/*    */ package com.ibatis.dao.engine.transaction.sqlmap;
/*    */ 
/*    */ import com.ibatis.common.resources.Resources;
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import com.ibatis.dao.engine.transaction.DaoTransactionManager;
/*    */ import com.ibatis.sqlmap.client.SqlMapClient;
/*    */ import com.ibatis.sqlmap.client.SqlMapClientBuilder;
/*    */ import java.io.IOException;
/*    */ import java.io.Reader;
/*    */ import java.util.Properties;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SqlMapDaoTransactionManager
/*    */   implements DaoTransactionManager
/*    */ {
/*    */   private SqlMapClient client;
/*    */   
/*    */   public void configure(Properties properties) {
/*    */     try {
/* 28 */       Reader reader = null;
/* 29 */       if (properties.containsKey("SqlMapConfigURL")) {
/* 30 */         reader = Resources.getUrlAsReader((String)properties.get("SqlMapConfigURL"));
/* 31 */       } else if (properties.containsKey("SqlMapConfigResource")) {
/* 32 */         reader = Resources.getResourceAsReader((String)properties.get("SqlMapConfigResource"));
/*    */       } else {
/* 34 */         throw new DaoException("SQLMAP transaction manager requires either 'SqlMapConfigURL' or 'SqlMapConfigResource' to be specified as a property.");
/*    */       } 
/* 36 */       this.client = SqlMapClientBuilder.buildSqlMapClient(reader, properties);
/* 37 */     } catch (IOException e) {
/* 38 */       throw new DaoException("Error configuring SQL Map.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DaoTransaction startTransaction() {
/* 48 */     return new SqlMapDaoTransaction(this.client);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void commitTransaction(DaoTransaction trans) {
/* 57 */     ((SqlMapDaoTransaction)trans).commit();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollbackTransaction(DaoTransaction trans) {
/* 66 */     ((SqlMapDaoTransaction)trans).rollback();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/sqlmap/SqlMapDaoTransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */