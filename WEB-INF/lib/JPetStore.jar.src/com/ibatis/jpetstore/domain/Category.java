/*    */ package com.ibatis.jpetstore.domain;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Category
/*    */   implements Serializable
/*    */ {
/*    */   private String categoryId;
/*    */   private String name;
/*    */   private String description;
/*    */   
/*    */   public String getCategoryId() {
/* 17 */     return this.categoryId;
/*    */   }
/*    */   
/*    */   public void setCategoryId(String categoryId) {
/* 21 */     this.categoryId = categoryId.trim();
/*    */   }
/*    */   
/*    */   public String getName() {
/* 25 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 29 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getDescription() {
/* 33 */     return this.description;
/*    */   }
/*    */   
/*    */   public void setDescription(String description) {
/* 37 */     this.description = description;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 43 */     return getCategoryId();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/Category.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */