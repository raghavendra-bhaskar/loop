package com.ibatis.sqlmap.engine.transaction;

import java.sql.SQLException;
import java.util.Properties;
import javax.sql.DataSource;

public interface TransactionConfig {
  DataSource getDataSource();
  
  void setDataSource(DataSource paramDataSource);
  
  void initialize(Properties paramProperties) throws SQLException, TransactionException;
  
  Transaction newTransaction() throws SQLException, TransactionException;
  
  int getMaximumConcurrentTransactions();
  
  void setMaximumConcurrentTransactions(int paramInt);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/TransactionConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */