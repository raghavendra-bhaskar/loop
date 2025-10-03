/*     */ package com.ibatis.jpetstore.presentation;
/*     */ 
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.jpetstore.domain.Category;
/*     */ import com.ibatis.jpetstore.domain.Item;
/*     */ import com.ibatis.jpetstore.domain.Product;
/*     */ import com.ibatis.jpetstore.service.CatalogService;
/*     */ import com.ibatis.struts.ActionContext;
/*     */ import com.ibatis.struts.BaseBean;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CatalogBean
/*     */   extends BaseBean
/*     */ {
/*  21 */   private static final CatalogService catalogService = CatalogService.getInstance();
/*     */   
/*     */   private String keyword;
/*     */   
/*     */   private String pageDirection;
/*     */   
/*     */   private String categoryId;
/*     */   
/*     */   private Category category;
/*     */   
/*     */   private PaginatedList categoryList;
/*     */   
/*     */   private String productId;
/*     */   
/*     */   private Product product;
/*     */   
/*     */   private PaginatedList productList;
/*     */   private String itemId;
/*     */   private Item item;
/*     */   private PaginatedList itemList;
/*     */   
/*     */   public String getKeyword() {
/*  43 */     return this.keyword;
/*     */   }
/*     */   
/*     */   public void setKeyword(String keyword) {
/*  47 */     this.keyword = keyword;
/*     */   }
/*     */   
/*     */   public String getPageDirection() {
/*  51 */     return this.pageDirection;
/*     */   }
/*     */   
/*     */   public void setPageDirection(String pageDirection) {
/*  55 */     this.pageDirection = pageDirection;
/*     */   }
/*     */   
/*     */   public String getCategoryId() {
/*  59 */     return this.categoryId;
/*     */   }
/*     */   
/*     */   public void setCategoryId(String categoryId) {
/*  63 */     this.categoryId = categoryId;
/*     */   }
/*     */   
/*     */   public String getProductId() {
/*  67 */     return this.productId;
/*     */   }
/*     */   
/*     */   public void setProductId(String productId) {
/*  71 */     this.productId = productId;
/*     */   }
/*     */   
/*     */   public String getItemId() {
/*  75 */     return this.itemId;
/*     */   }
/*     */   
/*     */   public void setItemId(String itemId) {
/*  79 */     this.itemId = itemId;
/*     */   }
/*     */   
/*     */   public Category getCategory() {
/*  83 */     return this.category;
/*     */   }
/*     */   
/*     */   public void setCategory(Category category) {
/*  87 */     this.category = category;
/*     */   }
/*     */   
/*     */   public Product getProduct() {
/*  91 */     return this.product;
/*     */   }
/*     */   
/*     */   public void setProduct(Product product) {
/*  95 */     this.product = product;
/*     */   }
/*     */   
/*     */   public Item getItem() {
/*  99 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(Item item) {
/* 103 */     this.item = item;
/*     */   }
/*     */   
/*     */   public PaginatedList getCategoryList() {
/* 107 */     return this.categoryList;
/*     */   }
/*     */   
/*     */   public void setCategoryList(PaginatedList categoryList) {
/* 111 */     this.categoryList = categoryList;
/*     */   }
/*     */   
/*     */   public PaginatedList getProductList() {
/* 115 */     return this.productList;
/*     */   }
/*     */   
/*     */   public void setProductList(PaginatedList productList) {
/* 119 */     this.productList = productList;
/*     */   }
/*     */   
/*     */   public PaginatedList getItemList() {
/* 123 */     return this.itemList;
/*     */   }
/*     */   
/*     */   public void setItemList(PaginatedList itemList) {
/* 127 */     this.itemList = itemList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String viewCategory() {
/* 133 */     if (this.categoryId != null) {
/* 134 */       this.productList = catalogService.getProductListByCategory(this.categoryId);
/* 135 */       this.category = catalogService.getCategory(this.categoryId);
/*     */     } 
/* 137 */     return "success";
/*     */   }
/*     */   
/*     */   public String searchProducts() {
/* 141 */     if (this.keyword == null || this.keyword.length() < 1) {
/* 142 */       ActionContext.getActionContext().setSimpleMessage("Please enter a keyword to search for, then press the search button.");
/* 143 */       return "failure";
/*     */     } 
/* 145 */     this.productList = catalogService.searchProductList(this.keyword.toLowerCase());
/* 146 */     return "success";
/*     */   }
/*     */ 
/*     */   
/*     */   public String switchProductListPage() {
/* 151 */     if ("next".equals(this.pageDirection)) {
/* 152 */       this.productList.nextPage();
/* 153 */     } else if ("previous".equals(this.pageDirection)) {
/* 154 */       this.productList.previousPage();
/*     */     } 
/* 156 */     return "success";
/*     */   }
/*     */   
/*     */   public String viewProduct() {
/* 160 */     if (this.productId != null) {
/* 161 */       this.itemList = catalogService.getItemListByProduct(this.productId);
/* 162 */       this.product = catalogService.getProduct(this.productId);
/*     */     } 
/* 164 */     return "success";
/*     */   }
/*     */   
/*     */   public String switchItemListPage() {
/* 168 */     if ("next".equals(this.pageDirection)) {
/* 169 */       this.itemList.nextPage();
/* 170 */     } else if ("previous".equals(this.pageDirection)) {
/* 171 */       this.itemList.previousPage();
/*     */     } 
/* 173 */     return "success";
/*     */   }
/*     */   
/*     */   public String viewItem() {
/* 177 */     this.item = catalogService.getItem(this.itemId);
/* 178 */     this.product = this.item.getProduct();
/* 179 */     return "success";
/*     */   }
/*     */   
/*     */   public void clear() {
/* 183 */     this.keyword = null;
/* 184 */     this.pageDirection = null;
/*     */     
/* 186 */     this.categoryId = null;
/* 187 */     this.category = null;
/* 188 */     this.categoryList = null;
/*     */     
/* 190 */     this.productId = null;
/* 191 */     this.product = null;
/* 192 */     this.productList = null;
/*     */     
/* 194 */     this.itemId = null;
/* 195 */     this.item = null;
/* 196 */     this.itemList = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/presentation/CatalogBean.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */