package com.ibatis.jpetstore.persistence.iface;

import com.ibatis.common.util.PaginatedList;
import com.ibatis.jpetstore.domain.Order;

public interface OrderDao {
  PaginatedList getOrdersByUsername(String paramString);
  
  Order getOrder(int paramInt);
  
  void insertOrder(Order paramOrder);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/iface/OrderDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */