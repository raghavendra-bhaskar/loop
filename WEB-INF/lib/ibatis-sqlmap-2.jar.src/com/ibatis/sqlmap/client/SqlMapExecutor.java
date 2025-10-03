package com.ibatis.sqlmap.client;

import com.ibatis.common.util.PaginatedList;
import com.ibatis.sqlmap.client.event.RowHandler;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface SqlMapExecutor {
  Object insert(String paramString, Object paramObject) throws SQLException;
  
  int update(String paramString, Object paramObject) throws SQLException;
  
  int delete(String paramString, Object paramObject) throws SQLException;
  
  Object queryForObject(String paramString, Object paramObject) throws SQLException;
  
  Object queryForObject(String paramString, Object paramObject1, Object paramObject2) throws SQLException;
  
  List queryForList(String paramString, Object paramObject) throws SQLException;
  
  List queryForList(String paramString, Object paramObject, int paramInt1, int paramInt2) throws SQLException;
  
  void queryWithRowHandler(String paramString, Object paramObject, RowHandler paramRowHandler) throws SQLException;
  
  List queryForList(String paramString, Object paramObject, RowHandler paramRowHandler) throws SQLException;
  
  PaginatedList queryForPaginatedList(String paramString, Object paramObject, int paramInt) throws SQLException;
  
  Map queryForMap(String paramString1, Object paramObject, String paramString2) throws SQLException;
  
  Map queryForMap(String paramString1, Object paramObject, String paramString2, String paramString3) throws SQLException;
  
  void startBatch() throws SQLException;
  
  int executeBatch() throws SQLException;
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/client/SqlMapExecutor.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */