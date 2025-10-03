/*    */ package com.ibatis.jpetstore.service;
/*    */ 
/*    */ import com.ibatis.common.util.PaginatedList;
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.LineItem;
/*    */ import com.ibatis.jpetstore.domain.Order;
/*    */ import com.ibatis.jpetstore.persistence.DaoConfig;
/*    */ import com.ibatis.jpetstore.persistence.iface.ItemDao;
/*    */ import com.ibatis.jpetstore.persistence.iface.OrderDao;
/*    */ import com.ibatis.jpetstore.persistence.iface.SequenceDao;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrderService
/*    */ {
/* 24 */   private static final OrderService instance = new OrderService();
/*    */ 
/*    */ 
/*    */   
/* 28 */   private DaoManager daoManager = DaoConfig.getDaomanager();
/*    */   
/*    */   private ItemDao itemDao;
/*    */   
/*    */   private OrderDao orderDao;
/*    */   
/*    */   private SequenceDao sequenceDao;
/*    */   
/*    */   public OrderService() {
/* 37 */     this.itemDao = (ItemDao)this.daoManager.getDao(ItemDao.class);
/* 38 */     this.sequenceDao = (SequenceDao)this.daoManager.getDao(SequenceDao.class);
/* 39 */     this.orderDao = (OrderDao)this.daoManager.getDao(OrderDao.class);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static OrderService getInstance() {
/* 45 */     return instance;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void insertOrder(Order order) {
/*    */     try {
/* 53 */       order.setOrderId(getNextId("ordernum"));
/*    */       
/* 55 */       this.daoManager.startTransaction();
/*    */       
/* 57 */       this.itemDao.updateQuantity(order);
/* 58 */       this.orderDao.insertOrder(order);
/*    */       
/* 60 */       this.daoManager.commitTransaction();
/*    */     } finally {
/* 62 */       this.daoManager.endTransaction();
/*    */     } 
/*    */   }
/*    */   
/*    */   public Order getOrder(int orderId) {
/* 67 */     Order order = null;
/*    */     
/*    */     try {
/* 70 */       this.daoManager.startTransaction();
/*    */       
/* 72 */       order = this.orderDao.getOrder(orderId);
/*    */       
/* 74 */       for (int i = 0; i < order.getLineItems().size(); i++) {
/* 75 */         LineItem lineItem = order.getLineItems().get(i);
/* 76 */         lineItem.setItem(this.itemDao.getItem(lineItem.getItemId()));
/*    */       } 
/*    */       
/* 79 */       this.daoManager.commitTransaction();
/*    */     } finally {
/* 81 */       this.daoManager.endTransaction();
/*    */     } 
/*    */     
/* 84 */     return order;
/*    */   }
/*    */   
/*    */   public PaginatedList getOrdersByUsername(String username) {
/* 88 */     return this.orderDao.getOrdersByUsername(username);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public synchronized int getNextId(String key) {
/* 94 */     return this.sequenceDao.getNextId(key);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/service/OrderService.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */