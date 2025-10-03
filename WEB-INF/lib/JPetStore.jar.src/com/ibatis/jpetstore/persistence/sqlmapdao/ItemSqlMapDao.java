/*    */ package com.ibatis.jpetstore.persistence.sqlmapdao;
/*    */ 
/*    */ import com.ibatis.common.util.PaginatedList;
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.Item;
/*    */ import com.ibatis.jpetstore.domain.LineItem;
/*    */ import com.ibatis.jpetstore.domain.Order;
/*    */ import com.ibatis.jpetstore.persistence.iface.ItemDao;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ItemSqlMapDao
/*    */   extends BaseSqlMapDao
/*    */   implements ItemDao
/*    */ {
/*    */   public ItemSqlMapDao(DaoManager daoManager) {
/* 21 */     super(daoManager);
/*    */   }
/*    */   
/*    */   public void updateQuantity(Order order) {
/* 25 */     for (int i = 0; i < order.getLineItems().size(); i++) {
/* 26 */       LineItem lineItem = order.getLineItems().get(i);
/* 27 */       String itemId = lineItem.getItemId();
/* 28 */       Integer increment = new Integer(lineItem.getQuantity());
/* 29 */       Map param = new HashMap(2);
/* 30 */       param.put("itemId", itemId);
/* 31 */       param.put("increment", increment);
/* 32 */       update("updateInventoryQuantity", param);
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean isItemInStock(String itemId) {
/* 37 */     Integer i = (Integer)queryForObject("getInventoryQuantity", itemId);
/* 38 */     return (i != null && i.intValue() > 0);
/*    */   }
/*    */   
/*    */   public PaginatedList getItemListByProduct(String productId) {
/* 42 */     return queryForPaginatedList("getItemListByProduct", productId, 4);
/*    */   }
/*    */   
/*    */   public Item getItem(String itemId) {
/* 46 */     Integer i = (Integer)queryForObject("getInventoryQuantity", itemId);
/* 47 */     Item item = (Item)queryForObject("getItem", itemId);
/* 48 */     item.setQuantity(i.intValue());
/* 49 */     return item;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/sqlmapdao/ItemSqlMapDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */