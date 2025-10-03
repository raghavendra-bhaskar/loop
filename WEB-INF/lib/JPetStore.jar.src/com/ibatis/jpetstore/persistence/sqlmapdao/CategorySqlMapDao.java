/*    */ package com.ibatis.jpetstore.persistence.sqlmapdao;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.Category;
/*    */ import com.ibatis.jpetstore.persistence.iface.CategoryDao;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CategorySqlMapDao
/*    */   extends BaseSqlMapDao
/*    */   implements CategoryDao
/*    */ {
/*    */   public CategorySqlMapDao(DaoManager daoManager) {
/* 17 */     super(daoManager);
/*    */   }
/*    */   
/*    */   public List getCategoryList() {
/* 21 */     return queryForList("getCategoryList", null);
/*    */   }
/*    */   
/*    */   public Category getCategory(String categoryId) {
/* 25 */     return (Category)queryForObject("getCategory", categoryId);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/sqlmapdao/CategorySqlMapDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */