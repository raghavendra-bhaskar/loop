/*     */ package com.ibatis.jpetstore.presentation;
/*     */ 
/*     */ import com.ibatis.jpetstore.domain.Cart;
/*     */ import com.ibatis.jpetstore.domain.CartItem;
/*     */ import com.ibatis.jpetstore.domain.Item;
/*     */ import com.ibatis.jpetstore.service.CatalogService;
/*     */ import com.ibatis.struts.ActionContext;
/*     */ import com.ibatis.struts.BaseBean;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CartBean
/*     */   extends BaseBean
/*     */ {
/*  17 */   private static final CatalogService catalogService = CatalogService.getInstance();
/*     */ 
/*     */ 
/*     */   
/*  21 */   private Cart cart = new Cart();
/*     */   
/*     */   private String workingItemId;
/*     */   
/*     */   private String pageDirection;
/*     */   
/*     */   public Cart getCart() {
/*  28 */     return this.cart;
/*     */   }
/*     */   
/*     */   public void setCart(Cart cart) {
/*  32 */     this.cart = cart;
/*     */   }
/*     */   
/*     */   public String getWorkingItemId() {
/*  36 */     return this.workingItemId;
/*     */   }
/*     */   
/*     */   public void setWorkingItemId(String workingItemId) {
/*  40 */     this.workingItemId = workingItemId;
/*     */   }
/*     */   
/*     */   public String getPageDirection() {
/*  44 */     return this.pageDirection;
/*     */   }
/*     */   
/*     */   public void setPageDirection(String pageDirection) {
/*  48 */     this.pageDirection = pageDirection;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String addItemToCart() {
/*  54 */     if (this.cart.containsItemId(this.workingItemId)) {
/*  55 */       this.cart.incrementQuantityByItemId(this.workingItemId);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  60 */       boolean isInStock = catalogService.isItemInStock(this.workingItemId);
/*  61 */       Item item = catalogService.getItem(this.workingItemId);
/*  62 */       this.cart.addItem(item, isInStock);
/*     */     } 
/*     */     
/*  65 */     return "success";
/*     */   }
/*     */ 
/*     */   
/*     */   public String removeItemFromCart() {
/*  70 */     Item item = this.cart.removeItemById(this.workingItemId);
/*     */     
/*  72 */     if (item == null) {
/*  73 */       ActionContext.getActionContext().setSimpleMessage("Attempted to remove null CartItem from Cart.");
/*  74 */       return "failure";
/*     */     } 
/*  76 */     return "success";
/*     */   }
/*     */ 
/*     */   
/*     */   public String updateCartQuantities() {
/*  81 */     Map parameterMap = ActionContext.getActionContext().getParameterMap();
/*     */     
/*  83 */     Iterator cartItems = getCart().getAllCartItems();
/*  84 */     while (cartItems.hasNext()) {
/*  85 */       CartItem cartItem = cartItems.next();
/*  86 */       String itemId = cartItem.getItem().getItemId();
/*     */       try {
/*  88 */         int quantity = Integer.parseInt((String)parameterMap.get(itemId));
/*  89 */         getCart().setQuantityByItemId(itemId, quantity);
/*  90 */         if (quantity < 1) {
/*  91 */           cartItems.remove();
/*     */         }
/*  93 */       } catch (Exception e) {}
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  98 */     return "success";
/*     */   }
/*     */   
/*     */   public String switchCartPage() {
/* 102 */     if ("next".equals(this.pageDirection)) {
/* 103 */       this.cart.getCartItemList().nextPage();
/* 104 */     } else if ("previous".equals(this.pageDirection)) {
/* 105 */       this.cart.getCartItemList().previousPage();
/*     */     } 
/* 107 */     return "success";
/*     */   }
/*     */   
/*     */   public String viewCart() {
/* 111 */     return "success";
/*     */   }
/*     */   
/*     */   public void clear() {
/* 115 */     this.cart = new Cart();
/* 116 */     this.workingItemId = null;
/* 117 */     this.pageDirection = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/presentation/CartBean.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */