/*     */ package com.ibatis.jpetstore.presentation;
/*     */ 
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.jpetstore.domain.Account;
/*     */ import com.ibatis.jpetstore.domain.Order;
/*     */ import com.ibatis.jpetstore.service.AccountService;
/*     */ import com.ibatis.jpetstore.service.OrderService;
/*     */ import com.ibatis.struts.ActionContext;
/*     */ import com.ibatis.struts.BaseBean;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrderBean
/*     */   extends BaseBean
/*     */ {
/*  20 */   private static final AccountService accountService = AccountService.getInstance();
/*  21 */   private static final OrderService orderService = OrderService.getInstance();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final List CARD_TYPE_LIST;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  37 */     List cardList = new ArrayList();
/*  38 */     cardList.add("Visa");
/*  39 */     cardList.add("MasterCard");
/*  40 */     cardList.add("American Express");
/*  41 */     CARD_TYPE_LIST = Collections.unmodifiableList(cardList);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  47 */   private Order order = new Order();
/*     */   private int orderId;
/*     */   private boolean shippingAddressRequired = false;
/*     */   private boolean confirmed = false;
/*     */   private PaginatedList orderList;
/*     */   private String pageDirection;
/*     */   
/*     */   public int getOrderId() {
/*  55 */     return this.orderId;
/*     */   }
/*     */   
/*     */   public void setOrderId(int orderId) {
/*  59 */     this.orderId = orderId;
/*     */   }
/*     */   
/*     */   public Order getOrder() {
/*  63 */     return this.order;
/*     */   }
/*     */   
/*     */   public void setOrder(Order order) {
/*  67 */     this.order = order;
/*     */   }
/*     */   
/*     */   public boolean isShippingAddressRequired() {
/*  71 */     return this.shippingAddressRequired;
/*     */   }
/*     */   
/*     */   public void setShippingAddressRequired(boolean shippingAddressRequired) {
/*  75 */     this.shippingAddressRequired = shippingAddressRequired;
/*     */   }
/*     */   
/*     */   public boolean isConfirmed() {
/*  79 */     return this.confirmed;
/*     */   }
/*     */   
/*     */   public void setConfirmed(boolean confirmed) {
/*  83 */     this.confirmed = confirmed;
/*     */   }
/*     */   
/*     */   public List getCreditCardTypes() {
/*  87 */     return CARD_TYPE_LIST;
/*     */   }
/*     */   
/*     */   public List getOrderList() {
/*  91 */     return (List)this.orderList;
/*     */   }
/*     */   
/*     */   public String getPageDirection() {
/*  95 */     return this.pageDirection;
/*     */   }
/*     */   
/*     */   public void setPageDirection(String pageDirection) {
/*  99 */     this.pageDirection = pageDirection;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String newOrderForm() {
/* 105 */     Map sessionMap = ActionContext.getActionContext().getSessionMap();
/* 106 */     AccountBean accountBean = (AccountBean)sessionMap.get("accountBean");
/* 107 */     CartBean cartBean = (CartBean)sessionMap.get("cartBean");
/*     */     
/* 109 */     clear();
/* 110 */     if (accountBean == null || !accountBean.isAuthenticated()) {
/* 111 */       ActionContext.getActionContext().setSimpleMessage("You must sign on before attempting to check out.  Please sign on and try checking out again.");
/* 112 */       return "signon";
/* 113 */     }  if (cartBean != null) {
/*     */       
/* 115 */       Account account = accountService.getAccount(accountBean.getAccount().getUsername());
/* 116 */       this.order.initOrder(account, cartBean.getCart());
/* 117 */       return "success";
/*     */     } 
/* 119 */     ActionContext.getActionContext().setSimpleMessage("An order could not be created because a cart could not be found.");
/* 120 */     return "failure";
/*     */   }
/*     */ 
/*     */   
/*     */   public String newOrder() {
/* 125 */     Map sessionMap = ActionContext.getActionContext().getSessionMap();
/*     */     
/* 127 */     if (this.shippingAddressRequired) {
/* 128 */       this.shippingAddressRequired = false;
/* 129 */       return "shipping";
/* 130 */     }  if (!isConfirmed())
/* 131 */       return "confirm"; 
/* 132 */     if (getOrder() != null) {
/*     */       
/* 134 */       orderService.insertOrder(this.order);
/*     */       
/* 136 */       CartBean cartBean = (CartBean)sessionMap.get("cartBean");
/* 137 */       cartBean.clear();
/*     */       
/* 139 */       ActionContext.getActionContext().setSimpleMessage("Thank you, your order has been submitted.");
/*     */       
/* 141 */       return "success";
/*     */     } 
/* 143 */     ActionContext.getActionContext().setSimpleMessage("An error occurred processing your order (order was null).");
/* 144 */     return "failure";
/*     */   }
/*     */ 
/*     */   
/*     */   public String listOrders() {
/* 149 */     Map sessionMap = ActionContext.getActionContext().getSessionMap();
/* 150 */     AccountBean accountBean = (AccountBean)sessionMap.get("accountBean");
/* 151 */     this.orderList = orderService.getOrdersByUsername(accountBean.getAccount().getUsername());
/* 152 */     return "success";
/*     */   }
/*     */   
/*     */   public String switchOrderPage() {
/* 156 */     if ("next".equals(this.pageDirection)) {
/* 157 */       this.orderList.nextPage();
/* 158 */     } else if ("previous".equals(this.pageDirection)) {
/* 159 */       this.orderList.previousPage();
/*     */     } 
/* 161 */     return "success";
/*     */   }
/*     */ 
/*     */   
/*     */   public String viewOrder() {
/* 166 */     Map sessionMap = ActionContext.getActionContext().getSessionMap();
/* 167 */     AccountBean accountBean = (AccountBean)sessionMap.get("accountBean");
/*     */     
/* 169 */     this.order = orderService.getOrder(this.orderId);
/*     */     
/* 171 */     if (accountBean.getAccount().getUsername().equals(this.order.getUsername())) {
/* 172 */       return "success";
/*     */     }
/* 174 */     this.order = null;
/* 175 */     ActionContext.getActionContext().setSimpleMessage("You may only view your own orders.");
/* 176 */     return "failure";
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 181 */     this.shippingAddressRequired = false;
/*     */   }
/*     */   
/*     */   public void clear() {
/* 185 */     this.order = new Order();
/* 186 */     this.orderId = 0;
/* 187 */     this.shippingAddressRequired = false;
/* 188 */     this.confirmed = false;
/* 189 */     this.orderList = null;
/* 190 */     this.pageDirection = null;
/*     */   }
/*     */   
/*     */   public void validate() {
/* 194 */     ActionContext ctx = ActionContext.getActionContext();
/*     */     
/* 196 */     if (!isShippingAddressRequired()) {
/* 197 */       validateRequiredField(this.order.getCreditCard(), "FAKE (!) credit card number required.");
/* 198 */       validateRequiredField(this.order.getExpiryDate(), "Expiry date is required.");
/* 199 */       validateRequiredField(this.order.getCardType(), "Card type is required.");
/*     */       
/* 201 */       validateRequiredField(this.order.getShipToFirstName(), "Shipping Info: first name is required.");
/* 202 */       validateRequiredField(this.order.getShipToLastName(), "Shipping Info: last name is required.");
/* 203 */       validateRequiredField(this.order.getShipAddress1(), "Shipping Info: address is required.");
/* 204 */       validateRequiredField(this.order.getShipCity(), "Shipping Info: city is required.");
/* 205 */       validateRequiredField(this.order.getShipState(), "Shipping Info: state is required.");
/* 206 */       validateRequiredField(this.order.getShipZip(), "Shipping Info: zip/postal code is required.");
/* 207 */       validateRequiredField(this.order.getShipCountry(), "Shipping Info: country is required.");
/*     */       
/* 209 */       validateRequiredField(this.order.getBillToFirstName(), "Billing Info: first name is required.");
/* 210 */       validateRequiredField(this.order.getBillToLastName(), "Billing Info: last name is required.");
/* 211 */       validateRequiredField(this.order.getBillAddress1(), "Billing Info: address is required.");
/* 212 */       validateRequiredField(this.order.getBillCity(), "Billing Info: city is required.");
/* 213 */       validateRequiredField(this.order.getBillState(), "Billing Info: state is required.");
/* 214 */       validateRequiredField(this.order.getBillZip(), "Billing Info: zip/postal code is required.");
/* 215 */       validateRequiredField(this.order.getBillCountry(), "Billing Info: country is required.");
/*     */     } 
/*     */     
/* 218 */     if (ctx.isSimpleErrorsExist()) {
/* 219 */       this.order.setBillAddress1(this.order.getShipAddress1());
/* 220 */       this.order.setBillAddress2(this.order.getShipAddress2());
/* 221 */       this.order.setBillToFirstName(this.order.getShipToFirstName());
/* 222 */       this.order.setBillToLastName(this.order.getShipToLastName());
/* 223 */       this.order.setBillCity(this.order.getShipCity());
/* 224 */       this.order.setBillCountry(this.order.getShipCountry());
/* 225 */       this.order.setBillState(this.order.getShipState());
/* 226 */       this.order.setBillZip(this.order.getShipZip());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/presentation/OrderBean.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */