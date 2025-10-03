package com.ibatis.dao.engine.transaction;

import com.ibatis.dao.client.DaoTransaction;
import java.util.Properties;

public interface DaoTransactionManager {
  void configure(Properties paramProperties);
  
  DaoTransaction startTransaction();
  
  void commitTransaction(DaoTransaction paramDaoTransaction);
  
  void rollbackTransaction(DaoTransaction paramDaoTransaction);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/DaoTransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */