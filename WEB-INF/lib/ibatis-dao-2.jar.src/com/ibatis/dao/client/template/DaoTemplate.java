/*    */ package com.ibatis.dao.client.template;
/*    */ 
/*    */ import com.ibatis.dao.client.Dao;
/*    */ import com.ibatis.dao.client.DaoManager;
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
/*    */ public abstract class DaoTemplate
/*    */   implements Dao
/*    */ {
/*    */   protected DaoManager daoManager;
/*    */   
/*    */   public DaoTemplate(DaoManager daoManager) {
/* 26 */     this.daoManager = daoManager;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/template/DaoTemplate.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */