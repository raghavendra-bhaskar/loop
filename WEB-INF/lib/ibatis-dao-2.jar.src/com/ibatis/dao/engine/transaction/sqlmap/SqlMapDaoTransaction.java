/*    */ package com.ibatis.dao.engine.transaction.sqlmap;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import com.ibatis.sqlmap.client.SqlMapClient;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SqlMapDaoTransaction
/*    */   implements DaoTransaction
/*    */ {
/*    */   private SqlMapClient client;
/*    */   
/*    */   public SqlMapDaoTransaction(SqlMapClient client) {
/*    */     try {
/* 22 */       client.startTransaction();
/* 23 */       this.client = client;
/* 24 */     } catch (SQLException e) {
/* 25 */       throw new DaoException("Error starting SQL Map transaction.  Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void commit() {
/*    */     try {
/* 31 */       this.client.commitTransaction();
/* 32 */       this.client.endTransaction();
/* 33 */     } catch (SQLException e) {
/* 34 */       throw new DaoException("Error committing SQL Map transaction.  Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void rollback() {
/*    */     try {
/* 40 */       this.client.endTransaction();
/* 41 */     } catch (SQLException e) {
/* 42 */       throw new DaoException("Error ending SQL Map transaction.  Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public SqlMapClient getSqlMap() {
/* 47 */     return this.client;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/sqlmap/SqlMapDaoTransaction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */