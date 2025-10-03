/*    */ package com.ibatis.jpetstore.domain;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Product
/*    */   implements Serializable
/*    */ {
/*    */   private String productId;
/*    */   private String categoryId;
/*    */   private String name;
/*    */   private String description;
/*    */   
/*    */   public String getProductId() {
/* 18 */     return this.productId;
/*    */   }
/*    */   
/*    */   public void setProductId(String productId) {
/* 22 */     this.productId = productId.trim();
/*    */   }
/*    */   
/*    */   public String getCategoryId() {
/* 26 */     return this.categoryId;
/*    */   }
/*    */   
/*    */   public void setCategoryId(String categoryId) {
/* 30 */     this.categoryId = categoryId;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 34 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 38 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getDescription() {
/* 42 */     return this.description;
/*    */   }
/*    */   
/*    */   public void setDescription(String description) {
/* 46 */     this.description = description;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 52 */     return getName();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/Product.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */