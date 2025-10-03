/*    */ package com.ibatis.jpetstore.service;
/*    */ 
/*    */ import com.ibatis.common.util.PaginatedList;
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.Category;
/*    */ import com.ibatis.jpetstore.domain.Item;
/*    */ import com.ibatis.jpetstore.domain.Product;
/*    */ import com.ibatis.jpetstore.persistence.DaoConfig;
/*    */ import com.ibatis.jpetstore.persistence.iface.CategoryDao;
/*    */ import com.ibatis.jpetstore.persistence.iface.ItemDao;
/*    */ import com.ibatis.jpetstore.persistence.iface.ProductDao;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CatalogService
/*    */ {
/* 19 */   private static final CatalogService instance = new CatalogService();
/*    */ 
/*    */ 
/*    */   
/* 23 */   private DaoManager daoManager = DaoConfig.getDaomanager();
/*    */   
/*    */   private CategoryDao categoryDao;
/*    */   
/*    */   private ItemDao itemDao;
/*    */   
/*    */   private ProductDao productDao;
/*    */   
/*    */   private CatalogService() {
/* 32 */     this.categoryDao = (CategoryDao)this.daoManager.getDao(CategoryDao.class);
/* 33 */     this.productDao = (ProductDao)this.daoManager.getDao(ProductDao.class);
/* 34 */     this.itemDao = (ItemDao)this.daoManager.getDao(ItemDao.class);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static CatalogService getInstance() {
/* 40 */     return instance;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List getCategoryList() {
/* 46 */     return this.categoryDao.getCategoryList();
/*    */   }
/*    */   
/*    */   public Category getCategory(String categoryId) {
/* 50 */     return this.categoryDao.getCategory(categoryId);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Product getProduct(String productId) {
/* 56 */     return this.productDao.getProduct(productId);
/*    */   }
/*    */   
/*    */   public PaginatedList getProductListByCategory(String categoryId) {
/* 60 */     return this.productDao.getProductListByCategory(categoryId);
/*    */   }
/*    */   
/*    */   public PaginatedList searchProductList(String keywords) {
/* 64 */     return this.productDao.searchProductList(keywords);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public PaginatedList getItemListByProduct(String productId) {
/* 70 */     return this.itemDao.getItemListByProduct(productId);
/*    */   }
/*    */   
/*    */   public Item getItem(String itemId) {
/* 74 */     return this.itemDao.getItem(itemId);
/*    */   }
/*    */   
/*    */   public boolean isItemInStock(String itemId) {
/* 78 */     return this.itemDao.isItemInStock(itemId);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/service/CatalogService.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */