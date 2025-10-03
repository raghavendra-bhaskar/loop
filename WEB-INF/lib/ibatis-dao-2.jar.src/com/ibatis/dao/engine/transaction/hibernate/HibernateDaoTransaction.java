/*    */ package com.ibatis.dao.engine.transaction.hibernate;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import net.sf.hibernate.HibernateException;
/*    */ import net.sf.hibernate.Session;
/*    */ import net.sf.hibernate.SessionFactory;
/*    */ import net.sf.hibernate.Transaction;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HibernateDaoTransaction
/*    */   implements DaoTransaction
/*    */ {
/*    */   private Session session;
/*    */   private Transaction transaction;
/*    */   
/*    */   public HibernateDaoTransaction(SessionFactory factory) {
/*    */     try {
/* 24 */       this.session = factory.openSession();
/* 25 */       this.transaction = this.session.beginTransaction();
/* 26 */     } catch (HibernateException e) {
/* 27 */       throw new DaoException("Error starting Hibernate transaction.  Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void commit() {
/*    */     try {
/* 33 */       this.transaction.commit();
/* 34 */       this.session.close();
/* 35 */     } catch (HibernateException e) {
/* 36 */       throw new DaoException("Error committing Hibernate transaction.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void rollback() {
/*    */     try {
/* 42 */       this.transaction.rollback();
/* 43 */       this.session.close();
/* 44 */     } catch (HibernateException e) {
/* 45 */       throw new DaoException("Error ending Hibernate transaction.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Session getSession() {
/* 50 */     return this.session;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/hibernate/HibernateDaoTransaction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */