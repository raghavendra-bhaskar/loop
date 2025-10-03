/*     */ package com.ibatis.dao.engine.impl;
/*     */ 
/*     */ import com.ibatis.dao.client.Dao;
/*     */ import com.ibatis.dao.client.DaoException;
/*     */ import com.ibatis.dao.client.DaoManager;
/*     */ import com.ibatis.dao.client.DaoTransaction;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StandardDaoManager
/*     */   implements DaoManager
/*     */ {
/*     */   private static final String DAO_EXPLICIT_TX = "__DAO_EXPLICIT_TX";
/*  20 */   private ThreadLocal transactionMode = new ThreadLocal();
/*  21 */   private ThreadLocal contextInTransactionList = new ThreadLocal();
/*     */   
/*  23 */   private Map idContextMap = new HashMap();
/*  24 */   private Map typeContextMap = new HashMap();
/*  25 */   private Map daoImplMap = new HashMap();
/*     */ 
/*     */   
/*     */   public void addContext(DaoContext context) {
/*  29 */     if (context.getId() != null && context.getId().length() > 0) {
/*  30 */       if (this.idContextMap.containsKey(context.getId())) {
/*  31 */         throw new DaoException("There is already a DAO Context with the ID '" + context.getId() + "'.");
/*     */       }
/*  33 */       this.idContextMap.put(context.getId(), context);
/*     */     } 
/*     */     
/*  36 */     Iterator i = context.getDaoImpls();
/*  37 */     while (i.hasNext()) {
/*  38 */       DaoImpl daoImpl = i.next();
/*     */ 
/*     */       
/*  41 */       if (this.typeContextMap.containsKey(daoImpl.getDaoInterface())) {
/*  42 */         this.typeContextMap.put(daoImpl.getDaoInterface(), null);
/*     */       } else {
/*  44 */         this.typeContextMap.put(daoImpl.getDaoInterface(), context);
/*     */       } 
/*     */       
/*  47 */       this.daoImplMap.put(daoImpl.getProxy(), daoImpl);
/*  48 */       this.daoImplMap.put(daoImpl.getDaoInstance(), daoImpl);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Dao getDao(Class iface) {
/*  53 */     DaoContext context = (DaoContext)this.typeContextMap.get(iface);
/*  54 */     if (context == null) {
/*  55 */       throw new DaoException("There is no DAO implementation found for " + iface + " in any context. If you've " + "registered multiple implementations of this DAO, you must specify the Context ID for the DAO implementation" + "you're looking for using the getDao(Class iface, String contextId) method.");
/*     */     }
/*     */ 
/*     */     
/*  59 */     return context.getDao(iface);
/*     */   }
/*     */   
/*     */   public Dao getDao(Class iface, String contextId) {
/*  63 */     DaoContext context = (DaoContext)this.idContextMap.get(contextId);
/*  64 */     if (context == null) {
/*  65 */       throw new DaoException("There is no Context found with the ID " + contextId + ".");
/*     */     }
/*  67 */     return context.getDao(iface);
/*     */   }
/*     */   
/*     */   public void startTransaction() {
/*  71 */     this.transactionMode.set("__DAO_EXPLICIT_TX");
/*     */   }
/*     */   
/*     */   public void commitTransaction() {
/*  75 */     List ctxList = getContextInTransactionList();
/*  76 */     Iterator i = ctxList.iterator();
/*  77 */     while (i.hasNext()) {
/*  78 */       DaoContext context = i.next();
/*  79 */       context.commitTransaction();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void endTransaction() {
/*  84 */     List ctxList = getContextInTransactionList();
/*     */     try {
/*  86 */       Iterator i = ctxList.iterator();
/*  87 */       while (i.hasNext()) {
/*  88 */         DaoContext context = i.next();
/*  89 */         context.endTransaction();
/*     */       } 
/*     */     } finally {
/*  92 */       this.transactionMode.set(null);
/*  93 */       ctxList.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public DaoTransaction getTransaction(Dao dao) {
/*  98 */     DaoImpl impl = (DaoImpl)this.daoImplMap.get(dao);
/*  99 */     return impl.getDaoContext().getTransaction();
/*     */   }
/*     */   
/*     */   public boolean isExplicitTransaction() {
/* 103 */     return "__DAO_EXPLICIT_TX".equals(this.transactionMode.get());
/*     */   }
/*     */   
/*     */   public void addContextInTransaction(DaoContext ctx) {
/* 107 */     List ctxList = getContextInTransactionList();
/* 108 */     if (!ctxList.contains(ctx)) {
/* 109 */       ctxList.add(ctx);
/*     */     }
/*     */   }
/*     */   
/*     */   private List getContextInTransactionList() {
/* 114 */     List list = this.contextInTransactionList.get();
/* 115 */     if (list == null) {
/* 116 */       list = new ArrayList();
/* 117 */       this.contextInTransactionList.set(list);
/*     */     } 
/* 119 */     return list;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/impl/StandardDaoManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */