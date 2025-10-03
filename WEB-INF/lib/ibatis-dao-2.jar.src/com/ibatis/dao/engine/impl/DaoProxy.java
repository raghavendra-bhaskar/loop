/*    */ package com.ibatis.dao.engine.impl;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import com.ibatis.dao.client.Dao;
/*    */ import java.lang.reflect.InvocationHandler;
/*    */ import java.lang.reflect.Method;
/*    */ import java.lang.reflect.Proxy;
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DaoProxy
/*    */   implements InvocationHandler
/*    */ {
/* 18 */   private static final Set PASSTHROUGH_METHODS = new HashSet();
/*    */   
/*    */   private DaoImpl daoImpl;
/*    */   
/*    */   static {
/* 23 */     PASSTHROUGH_METHODS.add("equals");
/* 24 */     PASSTHROUGH_METHODS.add("getClass");
/* 25 */     PASSTHROUGH_METHODS.add("hashCode");
/* 26 */     PASSTHROUGH_METHODS.add("notify");
/* 27 */     PASSTHROUGH_METHODS.add("notifyAll");
/* 28 */     PASSTHROUGH_METHODS.add("toString");
/* 29 */     PASSTHROUGH_METHODS.add("wait");
/*    */   }
/*    */   
/*    */   public DaoProxy(DaoImpl daoImpl) {
/* 33 */     this.daoImpl = daoImpl;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
/* 38 */     Object result = null;
/* 39 */     if (PASSTHROUGH_METHODS.contains(method.getName())) {
/*    */       try {
/* 41 */         result = method.invoke(this.daoImpl.getDaoInstance(), args);
/* 42 */       } catch (Throwable t) {
/* 43 */         throw ClassInfo.unwrapThrowable(t);
/*    */       } 
/*    */     } else {
/* 46 */       StandardDaoManager daoManager = this.daoImpl.getDaoManager();
/* 47 */       DaoContext context = this.daoImpl.getDaoContext();
/*    */       
/* 49 */       if (daoManager.isExplicitTransaction()) {
/*    */         
/*    */         try {
/* 52 */           context.startTransaction();
/* 53 */           result = method.invoke(this.daoImpl.getDaoInstance(), args);
/* 54 */         } catch (Throwable t) {
/* 55 */           throw ClassInfo.unwrapThrowable(t);
/*    */         } 
/*    */       } else {
/*    */         
/*    */         try {
/* 60 */           context.startTransaction();
/* 61 */           result = method.invoke(this.daoImpl.getDaoInstance(), args);
/* 62 */           context.commitTransaction();
/* 63 */         } catch (Throwable t) {
/* 64 */           throw ClassInfo.unwrapThrowable(t);
/*    */         } finally {
/* 66 */           context.endTransaction();
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 71 */     return result;
/*    */   }
/*    */   
/*    */   public static Dao newInstance(DaoImpl daoImpl) {
/* 75 */     return (Dao)Proxy.newProxyInstance(daoImpl.getDaoInterface().getClassLoader(), new Class[] { Dao.class, daoImpl.getDaoInterface() }, new DaoProxy(daoImpl));
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/impl/DaoProxy.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */