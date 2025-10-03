package com.ibatis.sqlmap.client;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;

public interface SqlMapTransactionManager {
  void startTransaction() throws SQLException;
  
  void commitTransaction() throws SQLException;
  
  void endTransaction() throws SQLException;
  
  void setUserConnection(Connection paramConnection) throws SQLException;
  
  Connection getUserConnection() throws SQLException;
  
  DataSource getDataSource();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/client/SqlMapTransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */