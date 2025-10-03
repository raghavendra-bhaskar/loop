/*     */ package com.ibatis.dao.engine.transaction.jta;
/*     */ 
/*     */ import com.ibatis.dao.client.DaoException;
/*     */ import com.ibatis.dao.client.DaoTransaction;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import javax.sql.DataSource;
/*     */ import javax.transaction.UserTransaction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JtaDaoTransaction
/*     */   implements DaoTransaction
/*     */ {
/*     */   private UserTransaction userTransaction;
/*     */   private DataSource dataSource;
/*     */   private Connection connection;
/*     */   private boolean commmitted = false;
/*     */   private boolean newTransaction = false;
/*     */   
/*     */   public JtaDaoTransaction(UserTransaction utx, DataSource ds) {
/*  30 */     this.userTransaction = utx;
/*  31 */     this.dataSource = ds;
/*  32 */     if (this.userTransaction == null) {
/*  33 */       throw new DaoException("JtaTransaction initialization failed.  UserTransaction was null.");
/*     */     }
/*  35 */     if (this.dataSource == null) {
/*  36 */       throw new DaoException("JtaTransaction initialization failed.  DataSource was null.");
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/*  41 */       this.newTransaction = (this.userTransaction.getStatus() == 6);
/*  42 */       if (this.newTransaction) {
/*  43 */         this.userTransaction.begin();
/*     */       }
/*  45 */     } catch (Exception e) {
/*  46 */       throw new DaoException("JtaTransaction could not start transaction.  Cause: ", e);
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/*  51 */       this.connection = this.dataSource.getConnection();
/*  52 */       if (this.connection == null) {
/*  53 */         throw new DaoException("JtaTransaction could not start transaction.  Cause: The DataSource returned a null connection.");
/*     */       }
/*  55 */       if (this.connection.getAutoCommit()) {
/*  56 */         this.connection.setAutoCommit(false);
/*     */       }
/*  58 */     } catch (SQLException e) {
/*  59 */       throw new DaoException("Error opening JDBC connection.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void commit() {
/*  64 */     if (this.commmitted) {
/*  65 */       throw new DaoException("JtaTransaction could not commit because this transaction has already been committed.");
/*     */     }
/*     */     try {
/*  68 */       if (this.newTransaction) {
/*  69 */         this.userTransaction.commit();
/*     */       }
/*  71 */     } catch (Exception e) {
/*  72 */       throw new DaoException("JtaTransaction could not commit.  Cause: ", e);
/*     */     } 
/*  74 */     this.commmitted = true;
/*     */   }
/*     */   
/*     */   public void rollback() {
/*  78 */     if (!this.commmitted) {
/*     */       try {
/*  80 */         if (this.userTransaction != null) {
/*  81 */           if (this.newTransaction) {
/*  82 */             this.userTransaction.rollback();
/*     */           } else {
/*  84 */             this.userTransaction.setRollbackOnly();
/*     */           } 
/*     */         }
/*  87 */       } catch (Exception e) {
/*  88 */         throw new DaoException("JTA transaction could not rollback.  Cause: ", e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() throws SQLException {
/*  96 */     if (this.connection != null) {
/*  97 */       this.connection.close();
/*  98 */       this.connection = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Connection getConnection() {
/* 103 */     return this.connection;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/jta/JtaDaoTransaction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */