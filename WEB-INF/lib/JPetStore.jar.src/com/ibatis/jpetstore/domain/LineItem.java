/*    */ package com.ibatis.jpetstore.domain;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.math.BigDecimal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LineItem
/*    */   implements Serializable
/*    */ {
/*    */   private int orderId;
/*    */   private int lineNumber;
/*    */   private int quantity;
/*    */   private String itemId;
/*    */   private BigDecimal unitPrice;
/*    */   private Item item;
/*    */   private BigDecimal total;
/*    */   
/*    */   public LineItem() {}
/*    */   
/*    */   public LineItem(int lineNumber, CartItem cartItem) {
/* 25 */     this.lineNumber = lineNumber;
/* 26 */     this.quantity = cartItem.getQuantity();
/* 27 */     this.itemId = cartItem.getItem().getItemId();
/* 28 */     this.unitPrice = cartItem.getItem().getListPrice();
/* 29 */     this.item = cartItem.getItem();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getOrderId() {
/* 35 */     return this.orderId;
/*    */   }
/*    */   
/*    */   public void setOrderId(int orderId) {
/* 39 */     this.orderId = orderId;
/*    */   }
/*    */   
/*    */   public int getLineNumber() {
/* 43 */     return this.lineNumber;
/*    */   }
/*    */   
/*    */   public void setLineNumber(int lineNumber) {
/* 47 */     this.lineNumber = lineNumber;
/*    */   }
/*    */   
/*    */   public String getItemId() {
/* 51 */     return this.itemId;
/*    */   }
/*    */   
/*    */   public void setItemId(String itemId) {
/* 55 */     this.itemId = itemId;
/*    */   }
/*    */   
/*    */   public BigDecimal getUnitPrice() {
/* 59 */     return this.unitPrice;
/*    */   }
/*    */   
/*    */   public void setUnitPrice(BigDecimal unitprice) {
/* 63 */     this.unitPrice = unitprice;
/*    */   }
/*    */   
/*    */   public BigDecimal getTotal() {
/* 67 */     return this.total;
/*    */   }
/*    */   
/*    */   public Item getItem() {
/* 71 */     return this.item;
/*    */   }
/*    */   
/*    */   public void setItem(Item item) {
/* 75 */     this.item = item;
/* 76 */     calculateTotal();
/*    */   }
/*    */   
/*    */   public int getQuantity() {
/* 80 */     return this.quantity;
/*    */   }
/*    */   
/*    */   public void setQuantity(int quantity) {
/* 84 */     this.quantity = quantity;
/* 85 */     calculateTotal();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void calculateTotal() {
/* 91 */     if (this.item != null && this.item.getListPrice() != null) {
/* 92 */       this.total = this.item.getListPrice().multiply(new BigDecimal(this.quantity));
/*    */     } else {
/* 94 */       this.total = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/LineItem.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */