package com.ibatis.sqlmap.engine.mapping.statement;

import com.ibatis.sqlmap.client.event.RowHandler;
import com.ibatis.sqlmap.engine.cache.CacheKey;
import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
import com.ibatis.sqlmap.engine.mapping.sql.Sql;
import com.ibatis.sqlmap.engine.scope.RequestScope;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface MappedStatement {
  String getId();
  
  int executeUpdate(RequestScope paramRequestScope, Connection paramConnection, Object paramObject) throws SQLException;
  
  Object executeQueryForObject(RequestScope paramRequestScope, Connection paramConnection, Object paramObject1, Object paramObject2) throws SQLException;
  
  List executeQueryForList(RequestScope paramRequestScope, Connection paramConnection, Object paramObject, int paramInt1, int paramInt2) throws SQLException;
  
  void executeQueryWithRowHandler(RequestScope paramRequestScope, Connection paramConnection, Object paramObject, RowHandler paramRowHandler) throws SQLException;
  
  CacheKey getCacheKey(RequestScope paramRequestScope, Object paramObject);
  
  ParameterMap getParameterMap();
  
  ResultMap getResultMap();
  
  void setBaseCacheKey(int paramInt);
  
  void addExecuteListener(ExecuteListener paramExecuteListener);
  
  void notifyListeners();
  
  void initRequest(RequestScope paramRequestScope);
  
  Sql getSql();
  
  Class getParameterClass();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/MappedStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */