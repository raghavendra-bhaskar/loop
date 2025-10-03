package com.ibatis.jpetstore.persistence.iface;

import com.ibatis.common.util.PaginatedList;
import com.ibatis.jpetstore.domain.Item;
import com.ibatis.jpetstore.domain.Order;

public interface ItemDao {
  void updateQuantity(Order paramOrder);
  
  boolean isItemInStock(String paramString);
  
  PaginatedList getItemListByProduct(String paramString);
  
  Item getItem(String paramString);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/iface/ItemDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */