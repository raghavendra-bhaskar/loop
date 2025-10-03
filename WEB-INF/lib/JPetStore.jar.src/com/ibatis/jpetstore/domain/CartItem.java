/*    */ package com.ibatis.jpetstore.domain;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.math.BigDecimal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CartItem
/*    */   implements Serializable
/*    */ {
/*    */   private Item item;
/*    */   private int quantity;
/*    */   private boolean inStock;
/*    */   private BigDecimal total;
/*    */   
/*    */   public boolean isInStock() {
/* 19 */     return this.inStock;
/*    */   }
/*    */   
/*    */   public void setInStock(boolean inStock) {
/* 23 */     this.inStock = inStock;
/*    */   }
/*    */   
/*    */   public BigDecimal getTotal() {
/* 27 */     return this.total;
/*    */   }
/*    */   
/*    */   public Item getItem() {
/* 31 */     return this.item;
/*    */   }
/*    */   
/*    */   public void setItem(Item item) {
/* 35 */     this.item = item;
/* 36 */     calculateTotal();
/*    */   }
/*    */   
/*    */   public int getQuantity() {
/* 40 */     return this.quantity;
/*    */   }
/*    */   
/*    */   public void setQuantity(int quantity) {
/* 44 */     this.quantity = quantity;
/* 45 */     calculateTotal();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void incrementQuantity() {
/* 51 */     this.quantity++;
/* 52 */     calculateTotal();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void calculateTotal() {
/* 58 */     if (this.item != null && this.item.getListPrice() != null) {
/* 59 */       this.total = this.item.getListPrice().multiply(new BigDecimal(this.quantity));
/*    */     } else {
/* 61 */       this.total = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/CartItem.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */