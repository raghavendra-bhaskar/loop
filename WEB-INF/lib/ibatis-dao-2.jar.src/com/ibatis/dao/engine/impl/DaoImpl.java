/*    */ package com.ibatis.dao.engine.impl;
/*    */ 
/*    */ import com.ibatis.dao.client.Dao;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DaoImpl
/*    */ {
/*    */   private StandardDaoManager daoManager;
/*    */   private DaoContext daoContext;
/*    */   private Class daoInterface;
/*    */   private Class daoImplementation;
/*    */   private Dao daoInstance;
/*    */   private Dao proxy;
/*    */   
/*    */   public StandardDaoManager getDaoManager() {
/* 22 */     return this.daoManager;
/*    */   }
/*    */   
/*    */   public void setDaoManager(StandardDaoManager daoManager) {
/* 26 */     this.daoManager = daoManager;
/*    */   }
/*    */   
/*    */   public DaoContext getDaoContext() {
/* 30 */     return this.daoContext;
/*    */   }
/*    */   
/*    */   public void setDaoContext(DaoContext daoContext) {
/* 34 */     this.daoContext = daoContext;
/*    */   }
/*    */   
/*    */   public Class getDaoInterface() {
/* 38 */     return this.daoInterface;
/*    */   }
/*    */   
/*    */   public void setDaoInterface(Class daoInterface) {
/* 42 */     this.daoInterface = daoInterface;
/*    */   }
/*    */   
/*    */   public Class getDaoImplementation() {
/* 46 */     return this.daoImplementation;
/*    */   }
/*    */   
/*    */   public void setDaoImplementation(Class daoImplementation) {
/* 50 */     this.daoImplementation = daoImplementation;
/*    */   }
/*    */   
/*    */   public Dao getDaoInstance() {
/* 54 */     return this.daoInstance;
/*    */   }
/*    */   
/*    */   public void setDaoInstance(Dao daoInstance) {
/* 58 */     this.daoInstance = daoInstance;
/*    */   }
/*    */   
/*    */   public Dao getProxy() {
/* 62 */     return this.proxy;
/*    */   }
/*    */   
/*    */   public void initProxy() {
/* 66 */     this.proxy = DaoProxy.newInstance(this);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/impl/DaoImpl.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */