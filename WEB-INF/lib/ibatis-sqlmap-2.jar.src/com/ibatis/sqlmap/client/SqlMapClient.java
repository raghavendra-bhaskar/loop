package com.ibatis.sqlmap.client;

public interface SqlMapClient extends SqlMapExecutor, SqlMapTransactionManager {
  SqlMapSession openSession();
  
  SqlMapSession getSession();
  
  void flushDataCache();
  
  void flushDataCache(String paramString);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/client/SqlMapClient.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */