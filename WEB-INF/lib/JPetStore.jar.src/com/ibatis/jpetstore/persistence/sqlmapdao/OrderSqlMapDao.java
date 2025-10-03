/*    */ package com.ibatis.jpetstore.persistence.sqlmapdao;
/*    */ 
/*    */ import com.ibatis.common.util.PaginatedList;
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.LineItem;
/*    */ import com.ibatis.jpetstore.domain.Order;
/*    */ import com.ibatis.jpetstore.persistence.iface.OrderDao;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrderSqlMapDao
/*    */   extends BaseSqlMapDao
/*    */   implements OrderDao
/*    */ {
/*    */   public OrderSqlMapDao(DaoManager daoManager) {
/* 17 */     super(daoManager);
/*    */   }
/*    */   
/*    */   public PaginatedList getOrdersByUsername(String username) {
/* 21 */     return queryForPaginatedList("getOrdersByUsername", username, 10);
/*    */   }
/*    */   
/*    */   public Order getOrder(int orderId) {
/* 25 */     Order order = null;
/* 26 */     Object parameterObject = new Integer(orderId);
/* 27 */     order = (Order)queryForObject("getOrder", parameterObject);
/* 28 */     order.setLineItems(queryForList("getLineItemsByOrderId", new Integer(order.getOrderId())));
/* 29 */     return order;
/*    */   }
/*    */   
/*    */   public void insertOrder(Order order) {
/* 33 */     update("insertOrder", order);
/* 34 */     update("insertOrderStatus", order);
/* 35 */     for (int i = 0; i < order.getLineItems().size(); i++) {
/* 36 */       LineItem lineItem = order.getLineItems().get(i);
/* 37 */       lineItem.setOrderId(order.getOrderId());
/* 38 */       update("insertLineItem", lineItem);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/sqlmapdao/OrderSqlMapDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */