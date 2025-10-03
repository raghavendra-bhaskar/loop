package com.ibatis.sqlmap.client;

public interface SqlMapSession extends SqlMapExecutor, SqlMapTransactionManager {
  void close();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/client/SqlMapSession.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */