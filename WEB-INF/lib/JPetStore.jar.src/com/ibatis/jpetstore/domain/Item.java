/*     */ package com.ibatis.jpetstore.domain;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Item
/*     */   implements Serializable
/*     */ {
/*     */   private String itemId;
/*     */   private String productId;
/*     */   private BigDecimal listPrice;
/*     */   private BigDecimal unitCost;
/*     */   private int supplierId;
/*     */   private String status;
/*     */   private String attribute1;
/*     */   private String attribute2;
/*     */   private String attribute3;
/*     */   private String attribute4;
/*     */   private String attribute5;
/*     */   private Product product;
/*     */   private int quantity;
/*     */   
/*     */   public String getItemId() {
/*  28 */     return this.itemId;
/*     */   }
/*     */   
/*     */   public void setItemId(String itemId) {
/*  32 */     this.itemId = itemId.trim();
/*     */   }
/*     */   
/*     */   public int getQuantity() {
/*  36 */     return this.quantity;
/*     */   }
/*     */   
/*     */   public void setQuantity(int quantity) {
/*  40 */     this.quantity = quantity;
/*     */   }
/*     */   
/*     */   public Product getProduct() {
/*  44 */     return this.product;
/*     */   }
/*     */   
/*     */   public void setProduct(Product product) {
/*  48 */     this.product = product;
/*     */   }
/*     */   
/*     */   public String getProductId() {
/*  52 */     return this.productId;
/*     */   }
/*     */   
/*     */   public void setProductId(String productId) {
/*  56 */     this.productId = productId;
/*     */   }
/*     */   
/*     */   public int getSupplierId() {
/*  60 */     return this.supplierId;
/*     */   }
/*     */   
/*     */   public void setSupplierId(int supplierId) {
/*  64 */     this.supplierId = supplierId;
/*     */   }
/*     */   
/*     */   public BigDecimal getListPrice() {
/*  68 */     return this.listPrice;
/*     */   }
/*     */   
/*     */   public void setListPrice(BigDecimal listPrice) {
/*  72 */     this.listPrice = listPrice;
/*     */   }
/*     */   
/*     */   public BigDecimal getUnitCost() {
/*  76 */     return this.unitCost;
/*     */   }
/*     */   
/*     */   public void setUnitCost(BigDecimal unitCost) {
/*  80 */     this.unitCost = unitCost;
/*     */   }
/*     */   
/*     */   public String getStatus() {
/*  84 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(String status) {
/*  88 */     this.status = status;
/*     */   }
/*     */   
/*     */   public String getAttribute1() {
/*  92 */     return this.attribute1;
/*     */   }
/*     */   
/*     */   public void setAttribute1(String attribute1) {
/*  96 */     this.attribute1 = attribute1;
/*     */   }
/*     */   
/*     */   public String getAttribute2() {
/* 100 */     return this.attribute2;
/*     */   }
/*     */   
/*     */   public void setAttribute2(String attribute2) {
/* 104 */     this.attribute2 = attribute2;
/*     */   }
/*     */   
/*     */   public String getAttribute3() {
/* 108 */     return this.attribute3;
/*     */   }
/*     */   
/*     */   public void setAttribute3(String attribute3) {
/* 112 */     this.attribute3 = attribute3;
/*     */   }
/*     */   
/*     */   public String getAttribute4() {
/* 116 */     return this.attribute4;
/*     */   }
/*     */   
/*     */   public void setAttribute4(String attribute4) {
/* 120 */     this.attribute4 = attribute4;
/*     */   }
/*     */   
/*     */   public String getAttribute5() {
/* 124 */     return this.attribute5;
/*     */   }
/*     */   
/*     */   public void setAttribute5(String attribute5) {
/* 128 */     this.attribute5 = attribute5;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 134 */     return "(" + getItemId().trim() + "-" + getProductId().trim() + ")";
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/Item.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */