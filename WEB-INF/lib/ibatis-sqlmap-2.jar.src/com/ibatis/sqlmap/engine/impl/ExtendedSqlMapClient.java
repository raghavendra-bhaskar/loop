package com.ibatis.sqlmap.engine.impl;

import com.ibatis.sqlmap.client.SqlMapClient;
import com.ibatis.sqlmap.engine.execution.SqlExecutor;
import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;

public interface ExtendedSqlMapClient extends SqlMapClient {
  SqlMapExecutorDelegate getDelegate();
  
  MappedStatement getMappedStatement(String paramString);
  
  SqlExecutor getSqlExecutor();
  
  boolean isLazyLoadingEnabled();
  
  boolean isEnhancementEnabled();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/impl/ExtendedSqlMapClient.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */