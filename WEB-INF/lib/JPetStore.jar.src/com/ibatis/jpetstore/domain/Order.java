/*     */ package com.ibatis.jpetstore.domain;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Order
/*     */   implements Serializable
/*     */ {
/*     */   private int orderId;
/*     */   private String username;
/*     */   private Date orderDate;
/*     */   private String shipAddress1;
/*     */   private String shipAddress2;
/*     */   private String shipCity;
/*     */   private String shipState;
/*     */   private String shipZip;
/*     */   private String shipCountry;
/*     */   private String billAddress1;
/*     */   private String billAddress2;
/*     */   private String billCity;
/*     */   private String billState;
/*     */   private String billZip;
/*     */   private String billCountry;
/*     */   private String courier;
/*     */   private BigDecimal totalPrice;
/*     */   private String billToFirstName;
/*     */   private String billToLastName;
/*     */   private String shipToFirstName;
/*     */   private String shipToLastName;
/*     */   private String creditCard;
/*     */   private String expiryDate;
/*     */   private String cardType;
/*     */   private String locale;
/*     */   private String status;
/*  41 */   private List lineItems = new ArrayList();
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOrderId() {
/*  46 */     return this.orderId;
/*     */   }
/*     */   
/*     */   public void setOrderId(int orderId) {
/*  50 */     this.orderId = orderId;
/*     */   }
/*     */   
/*     */   public String getUsername() {
/*  54 */     return this.username;
/*     */   }
/*     */   
/*     */   public void setUsername(String username) {
/*  58 */     this.username = username;
/*     */   }
/*     */   
/*     */   public Date getOrderDate() {
/*  62 */     return this.orderDate;
/*     */   }
/*     */   
/*     */   public void setOrderDate(Date orderDate) {
/*  66 */     this.orderDate = orderDate;
/*     */   }
/*     */   
/*     */   public String getShipAddress1() {
/*  70 */     return this.shipAddress1;
/*     */   }
/*     */   
/*     */   public void setShipAddress1(String shipAddress1) {
/*  74 */     this.shipAddress1 = shipAddress1;
/*     */   }
/*     */   
/*     */   public String getShipAddress2() {
/*  78 */     return this.shipAddress2;
/*     */   }
/*     */   
/*     */   public void setShipAddress2(String shipAddress2) {
/*  82 */     this.shipAddress2 = shipAddress2;
/*     */   }
/*     */   
/*     */   public String getShipCity() {
/*  86 */     return this.shipCity;
/*     */   }
/*     */   
/*     */   public void setShipCity(String shipCity) {
/*  90 */     this.shipCity = shipCity;
/*     */   }
/*     */   
/*     */   public String getShipState() {
/*  94 */     return this.shipState;
/*     */   }
/*     */   
/*     */   public void setShipState(String shipState) {
/*  98 */     this.shipState = shipState;
/*     */   }
/*     */   
/*     */   public String getShipZip() {
/* 102 */     return this.shipZip;
/*     */   }
/*     */   
/*     */   public void setShipZip(String shipZip) {
/* 106 */     this.shipZip = shipZip;
/*     */   }
/*     */   
/*     */   public String getShipCountry() {
/* 110 */     return this.shipCountry;
/*     */   }
/*     */   
/*     */   public void setShipCountry(String shipCountry) {
/* 114 */     this.shipCountry = shipCountry;
/*     */   }
/*     */   
/*     */   public String getBillAddress1() {
/* 118 */     return this.billAddress1;
/*     */   }
/*     */   
/*     */   public void setBillAddress1(String billAddress1) {
/* 122 */     this.billAddress1 = billAddress1;
/*     */   }
/*     */   
/*     */   public String getBillAddress2() {
/* 126 */     return this.billAddress2;
/*     */   }
/*     */   
/*     */   public void setBillAddress2(String billAddress2) {
/* 130 */     this.billAddress2 = billAddress2;
/*     */   }
/*     */   
/*     */   public String getBillCity() {
/* 134 */     return this.billCity;
/*     */   }
/*     */   
/*     */   public void setBillCity(String billCity) {
/* 138 */     this.billCity = billCity;
/*     */   }
/*     */   
/*     */   public String getBillState() {
/* 142 */     return this.billState;
/*     */   }
/*     */   
/*     */   public void setBillState(String billState) {
/* 146 */     this.billState = billState;
/*     */   }
/*     */   
/*     */   public String getBillZip() {
/* 150 */     return this.billZip;
/*     */   }
/*     */   
/*     */   public void setBillZip(String billZip) {
/* 154 */     this.billZip = billZip;
/*     */   }
/*     */   
/*     */   public String getBillCountry() {
/* 158 */     return this.billCountry;
/*     */   }
/*     */   
/*     */   public void setBillCountry(String billCountry) {
/* 162 */     this.billCountry = billCountry;
/*     */   }
/*     */   
/*     */   public String getCourier() {
/* 166 */     return this.courier;
/*     */   }
/*     */   
/*     */   public void setCourier(String courier) {
/* 170 */     this.courier = courier;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalPrice() {
/* 174 */     return this.totalPrice;
/*     */   }
/*     */   
/*     */   public void setTotalPrice(BigDecimal totalPrice) {
/* 178 */     this.totalPrice = totalPrice;
/*     */   }
/*     */   
/*     */   public String getBillToFirstName() {
/* 182 */     return this.billToFirstName;
/*     */   }
/*     */   
/*     */   public void setBillToFirstName(String billToFirstName) {
/* 186 */     this.billToFirstName = billToFirstName;
/*     */   }
/*     */   
/*     */   public String getBillToLastName() {
/* 190 */     return this.billToLastName;
/*     */   }
/*     */   
/*     */   public void setBillToLastName(String billToLastName) {
/* 194 */     this.billToLastName = billToLastName;
/*     */   }
/*     */   
/*     */   public String getShipToFirstName() {
/* 198 */     return this.shipToFirstName;
/*     */   }
/*     */   
/*     */   public void setShipToFirstName(String shipFoFirstName) {
/* 202 */     this.shipToFirstName = shipFoFirstName;
/*     */   }
/*     */   
/*     */   public String getShipToLastName() {
/* 206 */     return this.shipToLastName;
/*     */   }
/*     */   
/*     */   public void setShipToLastName(String shipToLastName) {
/* 210 */     this.shipToLastName = shipToLastName;
/*     */   }
/*     */   
/*     */   public String getCreditCard() {
/* 214 */     return this.creditCard;
/*     */   }
/*     */   
/*     */   public void setCreditCard(String creditCard) {
/* 218 */     this.creditCard = creditCard;
/*     */   }
/*     */   
/*     */   public String getExpiryDate() {
/* 222 */     return this.expiryDate;
/*     */   }
/*     */   
/*     */   public void setExpiryDate(String expiryDate) {
/* 226 */     this.expiryDate = expiryDate;
/*     */   }
/*     */   
/*     */   public String getCardType() {
/* 230 */     return this.cardType;
/*     */   }
/*     */   
/*     */   public void setCardType(String cardType) {
/* 234 */     this.cardType = cardType;
/*     */   }
/*     */   
/*     */   public String getLocale() {
/* 238 */     return this.locale;
/*     */   }
/*     */   
/*     */   public void setLocale(String locale) {
/* 242 */     this.locale = locale;
/*     */   }
/*     */   
/*     */   public String getStatus() {
/* 246 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(String status) {
/* 250 */     this.status = status;
/*     */   }
/*     */   
/*     */   public void setLineItems(List lineItems) {
/* 254 */     this.lineItems = lineItems;
/*     */   }
/*     */   
/*     */   public List getLineItems() {
/* 258 */     return this.lineItems;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initOrder(Account account, Cart cart) {
/* 265 */     this.username = account.getUsername();
/* 266 */     this.orderDate = new Date();
/*     */     
/* 268 */     this.shipToFirstName = account.getFirstName();
/* 269 */     this.shipToLastName = account.getLastName();
/* 270 */     this.shipAddress1 = account.getAddress1();
/* 271 */     this.shipAddress2 = account.getAddress2();
/* 272 */     this.shipCity = account.getCity();
/* 273 */     this.shipState = account.getState();
/* 274 */     this.shipZip = account.getZip();
/* 275 */     this.shipCountry = account.getCountry();
/*     */     
/* 277 */     this.billToFirstName = account.getFirstName();
/* 278 */     this.billToLastName = account.getLastName();
/* 279 */     this.billAddress1 = account.getAddress1();
/* 280 */     this.billAddress2 = account.getAddress2();
/* 281 */     this.billCity = account.getCity();
/* 282 */     this.billState = account.getState();
/* 283 */     this.billZip = account.getZip();
/* 284 */     this.billCountry = account.getCountry();
/*     */     
/* 286 */     this.totalPrice = cart.getSubTotal();
/*     */     
/* 288 */     this.creditCard = "999 9999 9999 9999";
/* 289 */     this.expiryDate = "12/03";
/* 290 */     this.cardType = "Visa";
/* 291 */     this.courier = "UPS";
/* 292 */     this.locale = "CA";
/* 293 */     this.status = "P";
/*     */ 
/*     */     
/* 296 */     Iterator i = cart.getAllCartItems();
/* 297 */     while (i.hasNext()) {
/* 298 */       CartItem cartItem = i.next();
/* 299 */       addLineItem(cartItem);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void addLineItem(CartItem cartItem) {
/* 305 */     LineItem lineItem = new LineItem(this.lineItems.size() + 1, cartItem);
/* 306 */     addLineItem(lineItem);
/*     */   }
/*     */   
/*     */   public void addLineItem(LineItem lineItem) {
/* 310 */     this.lineItems.add(lineItem);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/Order.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */