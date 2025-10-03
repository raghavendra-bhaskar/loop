package com.ibatis.jpetstore.persistence.iface;

import com.ibatis.jpetstore.domain.Category;
import java.util.List;

public interface CategoryDao {
  List getCategoryList();
  
  Category getCategory(String paramString);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/iface/CategoryDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */