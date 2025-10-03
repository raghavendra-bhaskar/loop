/*    */ package com.ibatis.dao.client.template;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.dao.engine.transaction.jdbc.JdbcDaoTransaction;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class JdbcDaoTemplate
/*    */   extends DaoTemplate
/*    */ {
/*    */   public JdbcDaoTemplate(DaoManager daoManager) {
/* 27 */     super(daoManager);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected Connection getConnection() {
/* 37 */     JdbcDaoTransaction trans = (JdbcDaoTransaction)this.daoManager.getTransaction(this);
/* 38 */     return trans.getConnection();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/template/JdbcDaoTemplate.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */