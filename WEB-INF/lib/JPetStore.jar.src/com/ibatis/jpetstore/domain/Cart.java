/*    */ package com.ibatis.jpetstore.domain;
/*    */ import com.ibatis.common.util.PaginatedArrayList;
/*    */ import com.ibatis.common.util.PaginatedList;
/*    */ import java.io.Serializable;
/*    */ import java.math.BigDecimal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import java.util.Collections;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ 
/*    */ public class Cart implements Serializable {
/* 14 */   private final Map itemMap = Collections.synchronizedMap(new HashMap());
/* 15 */   private final PaginatedList itemList = (PaginatedList)new PaginatedArrayList(4);
/*    */ 
/*    */ 
/*    */   
/*    */   public Iterator getCartItems() {
/* 20 */     return this.itemList.iterator();
/*    */   }
/*    */   
/*    */   public PaginatedList getCartItemList() {
/* 24 */     return this.itemList;
/*    */   }
/*    */   
/*    */   public int getNumberOfItems() {
/* 28 */     return this.itemList.size();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Iterator getAllCartItems() {
/* 34 */     List allItems = new ArrayList();
/* 35 */     this.itemList.gotoPage(0);
/* 36 */     allItems.addAll((Collection)this.itemList);
/* 37 */     while (this.itemList.nextPage()) {
/* 38 */       allItems.addAll((Collection)this.itemList);
/*    */     }
/* 40 */     return allItems.iterator();
/*    */   }
/*    */   
/*    */   public boolean containsItemId(String itemId) {
/* 44 */     return this.itemMap.containsKey(itemId);
/*    */   }
/*    */   
/*    */   public void addItem(Item item, boolean isInStock) {
/* 48 */     CartItem cartItem = (CartItem)this.itemMap.get(item.getItemId());
/* 49 */     if (cartItem == null) {
/* 50 */       cartItem = new CartItem();
/* 51 */       cartItem.setItem(item);
/* 52 */       cartItem.setQuantity(0);
/* 53 */       cartItem.setInStock(isInStock);
/* 54 */       this.itemMap.put(item.getItemId(), cartItem);
/* 55 */       this.itemList.add(cartItem);
/*    */     } 
/* 57 */     cartItem.incrementQuantity();
/*    */   }
/*    */ 
/*    */   
/*    */   public Item removeItemById(String itemId) {
/* 62 */     CartItem cartItem = (CartItem)this.itemMap.remove(itemId);
/* 63 */     if (cartItem == null) {
/* 64 */       return null;
/*    */     }
/* 66 */     this.itemList.remove(cartItem);
/* 67 */     return cartItem.getItem();
/*    */   }
/*    */ 
/*    */   
/*    */   public void incrementQuantityByItemId(String itemId) {
/* 72 */     CartItem cartItem = (CartItem)this.itemMap.get(itemId);
/* 73 */     cartItem.incrementQuantity();
/*    */   }
/*    */   
/*    */   public void setQuantityByItemId(String itemId, int quantity) {
/* 77 */     CartItem cartItem = (CartItem)this.itemMap.get(itemId);
/* 78 */     cartItem.setQuantity(quantity);
/*    */   }
/*    */   
/*    */   public BigDecimal getSubTotal() {
/* 82 */     BigDecimal subTotal = new BigDecimal("0");
/* 83 */     Iterator items = getAllCartItems();
/* 84 */     while (items.hasNext()) {
/* 85 */       CartItem cartItem = items.next();
/* 86 */       Item item = cartItem.getItem();
/* 87 */       BigDecimal listPrice = item.getListPrice();
/* 88 */       BigDecimal quantity = new BigDecimal(String.valueOf(cartItem.getQuantity()));
/* 89 */       subTotal = subTotal.add(listPrice.multiply(quantity));
/*    */     } 
/* 91 */     return subTotal;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/Cart.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */