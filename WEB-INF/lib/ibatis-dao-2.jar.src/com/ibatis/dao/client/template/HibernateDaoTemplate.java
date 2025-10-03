/*    */ package com.ibatis.dao.client.template;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.dao.engine.transaction.hibernate.HibernateDaoTransaction;
/*    */ import net.sf.hibernate.Session;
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
/*    */ public abstract class HibernateDaoTemplate
/*    */   extends DaoTemplate
/*    */ {
/*    */   public HibernateDaoTemplate(DaoManager daoManager) {
/* 26 */     super(daoManager);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected Session getSession() {
/* 36 */     HibernateDaoTransaction trans = (HibernateDaoTransaction)this.daoManager.getTransaction(this);
/* 37 */     return trans.getSession();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/template/HibernateDaoTemplate.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */