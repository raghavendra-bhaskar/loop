/*    */ package com.ibatis.dao.client.template;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.dao.engine.transaction.jta.JtaDaoTransaction;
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
/*    */ public abstract class JtaDaoTemplate
/*    */   extends DaoTemplate
/*    */ {
/*    */   public JtaDaoTemplate(DaoManager daoManager) {
/* 27 */     super(daoManager);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected Connection getConnection() {
/* 39 */     JtaDaoTransaction trans = (JtaDaoTransaction)this.daoManager.getTransaction(this);
/* 40 */     return trans.getConnection();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/template/JtaDaoTemplate.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */