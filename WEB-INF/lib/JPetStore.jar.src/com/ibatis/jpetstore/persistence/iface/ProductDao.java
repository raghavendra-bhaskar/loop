package com.ibatis.jpetstore.persistence.iface;

import com.ibatis.common.util.PaginatedList;
import com.ibatis.jpetstore.domain.Product;

public interface ProductDao {
  PaginatedList getProductListByCategory(String paramString);
  
  Product getProduct(String paramString);
  
  PaginatedList searchProductList(String paramString);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/iface/ProductDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */