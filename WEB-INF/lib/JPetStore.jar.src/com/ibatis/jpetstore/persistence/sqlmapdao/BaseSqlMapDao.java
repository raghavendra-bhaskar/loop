/*    */ package com.ibatis.jpetstore.persistence.sqlmapdao;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.dao.client.template.SqlMapDaoTemplate;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BaseSqlMapDao
/*    */   extends SqlMapDaoTemplate
/*    */ {
/*    */   protected static final int PAGE_SIZE = 4;
/*    */   
/*    */   public BaseSqlMapDao(DaoManager daoManager) {
/* 16 */     super(daoManager);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/sqlmapdao/BaseSqlMapDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */