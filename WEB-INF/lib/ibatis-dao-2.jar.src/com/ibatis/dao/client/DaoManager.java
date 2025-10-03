package com.ibatis.dao.client;

public interface DaoManager {
  Dao getDao(Class paramClass);
  
  Dao getDao(Class paramClass, String paramString);
  
  DaoTransaction getTransaction(Dao paramDao);
  
  void startTransaction();
  
  void commitTransaction();
  
  void endTransaction();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/DaoManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */