package com.ibatis.sqlmap.engine.transaction;

import java.sql.Connection;
import java.sql.SQLException;

public interface Transaction {
  void commit() throws SQLException, TransactionException;
  
  void rollback() throws SQLException, TransactionException;
  
  void close() throws SQLException, TransactionException;
  
  Connection getConnection() throws SQLException, TransactionException;
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/transaction/Transaction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */