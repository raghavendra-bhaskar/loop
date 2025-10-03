/*    */ package com.ibatis.dao.engine.transaction.external;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import com.ibatis.dao.engine.transaction.DaoTransactionManager;
/*    */ import java.util.Properties;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExternalDaoTransactionManager
/*    */   implements DaoTransactionManager
/*    */ {
/*    */   public void configure(Properties properties) {}
/*    */   
/*    */   public DaoTransaction startTransaction() {
/* 21 */     return new ExternalDaoTransaction();
/*    */   }
/*    */   
/*    */   public void commitTransaction(DaoTransaction trans) {
/* 25 */     ((ExternalDaoTransaction)trans).commit();
/*    */   }
/*    */   
/*    */   public void rollbackTransaction(DaoTransaction trans) {
/* 29 */     ((ExternalDaoTransaction)trans).rollback();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/external/ExternalDaoTransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */