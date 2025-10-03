/*    */ package com.ibatis.jpetstore.persistence.sqlmapdao;
/*    */ 
/*    */ import com.ibatis.common.util.PaginatedList;
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.Product;
/*    */ import com.ibatis.jpetstore.persistence.iface.ProductDao;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.StringTokenizer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProductSqlMapDao
/*    */   extends BaseSqlMapDao
/*    */   implements ProductDao
/*    */ {
/*    */   public ProductSqlMapDao(DaoManager daoManager) {
/* 20 */     super(daoManager);
/*    */   }
/*    */   
/*    */   public PaginatedList getProductListByCategory(String categoryId) {
/* 24 */     return queryForPaginatedList("getProductListByCategory", categoryId, 4);
/*    */   }
/*    */   
/*    */   public Product getProduct(String productId) {
/* 28 */     return (Product)queryForObject("getProduct", productId);
/*    */   }
/*    */   
/*    */   public PaginatedList searchProductList(String keywords) {
/* 32 */     Object parameterObject = new ProductSearch(keywords);
/* 33 */     return queryForPaginatedList("searchProductList", parameterObject, 4);
/*    */   }
/*    */ 
/*    */   
/*    */   public static class ProductSearch
/*    */   {
/* 39 */     private List keywordList = new ArrayList();
/*    */     
/*    */     public ProductSearch(String keywords) {
/* 42 */       StringTokenizer splitter = new StringTokenizer(keywords, " ", false);
/* 43 */       while (splitter.hasMoreTokens()) {
/* 44 */         this.keywordList.add("%" + splitter.nextToken() + "%");
/*    */       }
/*    */     }
/*    */     
/*    */     public List getKeywordList() {
/* 49 */       return this.keywordList;
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/sqlmapdao/ProductSqlMapDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */