/*     */ package com.ibatis.dao.engine.impl;
/*     */ 
/*     */ import com.ibatis.dao.client.Dao;
/*     */ import com.ibatis.dao.client.DaoException;
/*     */ import com.ibatis.dao.client.DaoTransaction;
/*     */ import com.ibatis.dao.engine.transaction.DaoTransactionManager;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DaoContext
/*     */ {
/*     */   private String id;
/*     */   private StandardDaoManager daoManager;
/*     */   private DaoTransactionManager transactionManager;
/*  23 */   private ThreadLocal transaction = new ThreadLocal();
/*  24 */   private ThreadLocal state = new ThreadLocal();
/*     */   
/*  26 */   private Map typeDaoImplMap = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/*  32 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  36 */     this.id = id;
/*     */   }
/*     */   
/*     */   public StandardDaoManager getDaoManager() {
/*  40 */     return this.daoManager;
/*     */   }
/*     */   
/*     */   public void setDaoManager(StandardDaoManager daoManager) {
/*  44 */     this.daoManager = daoManager;
/*     */   }
/*     */   
/*     */   public DaoTransactionManager getTransactionManager() {
/*  48 */     return this.transactionManager;
/*     */   }
/*     */   
/*     */   public void setTransactionManager(DaoTransactionManager transactionManager) {
/*  52 */     this.transactionManager = transactionManager;
/*     */   }
/*     */   
/*     */   public void addDao(DaoImpl daoImpl) {
/*  56 */     if (this.typeDaoImplMap.containsKey(daoImpl.getDaoInterface())) {
/*  57 */       throw new DaoException("More than one implementation for '" + daoImpl.getDaoInterface() + "' was configured.  " + "Only one implementation per context is allowed.");
/*     */     }
/*     */     
/*  60 */     this.typeDaoImplMap.put(daoImpl.getDaoInterface(), daoImpl);
/*     */   }
/*     */   
/*     */   public Dao getDao(Class iface) {
/*  64 */     DaoImpl impl = (DaoImpl)this.typeDaoImplMap.get(iface);
/*  65 */     if (impl == null) {
/*  66 */       throw new DaoException("There is no DAO implementation found for " + iface + " in this context.");
/*     */     }
/*  68 */     return impl.getProxy();
/*     */   }
/*     */   
/*     */   public Iterator getDaoImpls() {
/*  72 */     return this.typeDaoImplMap.values().iterator();
/*     */   }
/*     */   
/*     */   public DaoTransaction getTransaction() {
/*  76 */     startTransaction();
/*  77 */     return this.transaction.get();
/*     */   }
/*     */   
/*     */   public void startTransaction() {
/*  81 */     if (this.state.get() != DaoTransactionState.ACTIVE) {
/*  82 */       DaoTransaction trans = this.transactionManager.startTransaction();
/*  83 */       this.transaction.set(trans);
/*  84 */       this.state.set(DaoTransactionState.ACTIVE);
/*  85 */       this.daoManager.addContextInTransaction(this);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void commitTransaction() {
/*  90 */     DaoTransaction trans = this.transaction.get();
/*  91 */     if (this.state.get() == DaoTransactionState.ACTIVE) {
/*  92 */       this.transactionManager.commitTransaction(trans);
/*  93 */       this.state.set(DaoTransactionState.COMMITTED);
/*     */     } else {
/*  95 */       this.state.set(DaoTransactionState.INACTIVE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void endTransaction() {
/* 100 */     DaoTransaction trans = this.transaction.get();
/* 101 */     if (this.state.get() == DaoTransactionState.ACTIVE) {
/*     */       try {
/* 103 */         this.transactionManager.rollbackTransaction(trans);
/*     */       } finally {
/* 105 */         this.state.set(DaoTransactionState.ROLLEDBACK);
/* 106 */         this.transaction.set(null);
/*     */       } 
/*     */     } else {
/* 109 */       this.state.set(DaoTransactionState.INACTIVE);
/* 110 */       this.transaction.set(null);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/impl/DaoContext.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */