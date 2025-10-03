/*    */ package com.ibatis.dao.engine.transaction.hibernate;
/*    */ 
/*    */ import com.ibatis.common.resources.Resources;
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import com.ibatis.dao.engine.transaction.DaoTransactionManager;
/*    */ import java.util.Iterator;
/*    */ import java.util.Properties;
/*    */ import net.sf.hibernate.SessionFactory;
/*    */ import net.sf.hibernate.cfg.Configuration;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HibernateDaoTransactionManager
/*    */   implements DaoTransactionManager
/*    */ {
/*    */   private SessionFactory factory;
/*    */   
/*    */   public void configure(Properties properties) {
/*    */     try {
/* 25 */       Configuration config = new Configuration();
/*    */       
/* 27 */       Iterator it = properties.keySet().iterator();
/* 28 */       while (it.hasNext()) {
/* 29 */         String key = it.next();
/* 30 */         String value = (String)properties.get(key);
/* 31 */         if (key.startsWith("class.")) {
/* 32 */           config.addClass(Resources.classForName(value));
/*    */         }
/*    */       } 
/*    */       
/* 36 */       Properties props = new Properties();
/* 37 */       props.putAll(properties);
/* 38 */       config.setProperties(props);
/*    */       
/* 40 */       this.factory = config.buildSessionFactory();
/*    */     }
/* 42 */     catch (Exception e) {
/* 43 */       throw new DaoException("Error configuring Hibernate.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public DaoTransaction startTransaction() {
/* 48 */     return new HibernateDaoTransaction(this.factory);
/*    */   }
/*    */   
/*    */   public void commitTransaction(DaoTransaction trans) {
/* 52 */     ((HibernateDaoTransaction)trans).commit();
/*    */   }
/*    */   
/*    */   public void rollbackTransaction(DaoTransaction trans) {
/* 56 */     ((HibernateDaoTransaction)trans).rollback();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/hibernate/HibernateDaoTransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */