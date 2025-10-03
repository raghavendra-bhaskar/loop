/*    */ package com.ibatis.dao.engine.transaction.jdbc;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import java.sql.Connection;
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
/*    */ public class JdbcDaoTransaction
/*    */   implements DaoTransaction
/*    */ {
/*    */   private Connection connection;
/*    */   
/*    */   public JdbcDaoTransaction(DataSource dataSource) {
/*    */     try {
/* 23 */       this.connection = dataSource.getConnection();
/* 24 */     } catch (SQLException e) {
/* 25 */       throw new DaoException("Error starting JDBC transaction.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void commit() {
/*    */     try {
/*    */       try {
/* 33 */         this.connection.commit();
/*    */       } finally {
/* 35 */         this.connection.close();
/*    */       } 
/* 37 */     } catch (SQLException e) {
/* 38 */       throw new DaoException("Error committing JDBC transaction.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void rollback() {
/*    */     try {
/*    */       try {
/* 45 */         this.connection.rollback();
/*    */       } finally {
/* 47 */         this.connection.close();
/*    */       } 
/* 49 */     } catch (SQLException e) {
/* 50 */       throw new DaoException("Error ending JDBC transaction.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Connection getConnection() {
/* 55 */     return this.connection;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/jdbc/JdbcDaoTransaction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */