/*     */ package com.ibatis.sqlmap.engine.scope;
/*     */ 
/*     */ import com.ibatis.sqlmap.client.SqlMapClient;
/*     */ import com.ibatis.sqlmap.client.SqlMapExecutor;
/*     */ import com.ibatis.sqlmap.client.SqlMapTransactionManager;
/*     */ import com.ibatis.sqlmap.engine.transaction.Transaction;
/*     */ import com.ibatis.sqlmap.engine.transaction.TransactionState;
/*     */ import java.sql.Connection;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SessionScope
/*     */   extends BaseScope
/*     */ {
/*     */   private static long nextId;
/*     */   private long id;
/*     */   private SqlMapClient sqlMapClient;
/*     */   private SqlMapExecutor sqlMapExecutor;
/*     */   private SqlMapTransactionManager sqlMapTxMgr;
/*     */   private Connection userConnection;
/*     */   private Transaction transaction;
/*     */   private TransactionState transactionState;
/*     */   private boolean inBatch;
/*     */   private Object batch;
/*     */   private boolean ignoreDomRoot;
/*     */   private boolean commitRequired;
/*     */   
/*     */   public SessionScope() {
/*  42 */     reset();
/*     */   }
/*     */   
/*     */   public SqlMapClient getSqlMapClient() {
/*  46 */     return this.sqlMapClient;
/*     */   }
/*     */   
/*     */   public void setSqlMapClient(SqlMapClient sqlMapClient) {
/*  50 */     this.sqlMapClient = sqlMapClient;
/*     */   }
/*     */   
/*     */   public SqlMapExecutor getSqlMapExecutor() {
/*  54 */     return this.sqlMapExecutor;
/*     */   }
/*     */   
/*     */   public void setSqlMapExecutor(SqlMapExecutor sqlMapExecutor) {
/*  58 */     this.sqlMapExecutor = sqlMapExecutor;
/*     */   }
/*     */   
/*     */   public SqlMapTransactionManager getSqlMapTxMgr() {
/*  62 */     return this.sqlMapTxMgr;
/*     */   }
/*     */   
/*     */   public void setSqlMapTxMgr(SqlMapTransactionManager sqlMapTxMgr) {
/*  66 */     this.sqlMapTxMgr = sqlMapTxMgr;
/*     */   }
/*     */   
/*     */   public Connection getUserConnection() {
/*  70 */     return this.userConnection;
/*     */   }
/*     */   
/*     */   public void setUserConnection(Connection userConnection) {
/*  74 */     this.userConnection = userConnection;
/*     */   }
/*     */   
/*     */   public boolean isInBatch() {
/*  78 */     return this.inBatch;
/*     */   }
/*     */   
/*     */   public void setInBatch(boolean inBatch) {
/*  82 */     this.inBatch = inBatch;
/*     */   }
/*     */   
/*     */   public Transaction getTransaction() {
/*  86 */     return this.transaction;
/*     */   }
/*     */   
/*     */   public void setTransaction(Transaction transaction) {
/*  90 */     this.transaction = transaction;
/*     */   }
/*     */   
/*     */   public TransactionState getTransactionState() {
/*  94 */     return this.transactionState;
/*     */   }
/*     */   
/*     */   public void setTransactionState(TransactionState transactionState) {
/*  98 */     this.transactionState = transactionState;
/*     */   }
/*     */   
/*     */   public Object getBatch() {
/* 102 */     return this.batch;
/*     */   }
/*     */   
/*     */   public void setBatch(Object batch) {
/* 106 */     this.batch = batch;
/*     */   }
/*     */   
/*     */   public boolean isIgnoreDomRoot() {
/* 110 */     return this.ignoreDomRoot;
/*     */   }
/*     */   
/*     */   public void setIgnoreDomRoot(boolean ignoreDomRoot) {
/* 114 */     this.ignoreDomRoot = ignoreDomRoot;
/*     */   }
/*     */   
/*     */   public boolean isCommitRequired() {
/* 118 */     return this.commitRequired;
/*     */   }
/*     */   
/*     */   public void setCommitRequired(boolean commitRequired) {
/* 122 */     this.commitRequired = commitRequired;
/*     */   }
/*     */   
/*     */   public void reset() {
/* 126 */     super.reset();
/* 127 */     this.batch = null;
/* 128 */     this.sqlMapExecutor = null;
/* 129 */     this.sqlMapTxMgr = null;
/* 130 */     this.userConnection = null;
/* 131 */     this.inBatch = false;
/* 132 */     this.transaction = null;
/* 133 */     this.transactionState = null;
/* 134 */     this.batch = null;
/* 135 */     this.ignoreDomRoot = false;
/* 136 */     this.id = getNextId();
/*     */   }
/*     */   
/*     */   public boolean equals(Object parameterObject) {
/* 140 */     if (this == parameterObject) return true; 
/* 141 */     if (!(parameterObject instanceof SessionScope)) return false;
/*     */     
/* 143 */     SessionScope sessionScope = (SessionScope)parameterObject;
/*     */     
/* 145 */     if (this.id != sessionScope.id) return false;
/*     */     
/* 147 */     return true;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 151 */     return (int)(this.id ^ this.id >>> 32L);
/*     */   }
/*     */   
/*     */   public static synchronized long getNextId() {
/* 155 */     return nextId++;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/scope/SessionScope.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */