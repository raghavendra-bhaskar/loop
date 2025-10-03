package com.ibatis.sqlmap.engine.type;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public interface TypeHandler {
  void setParameter(PreparedStatement paramPreparedStatement, int paramInt, Object paramObject) throws SQLException;
  
  Object getResult(ResultSet paramResultSet, String paramString) throws SQLException;
  
  Object getResult(ResultSet paramResultSet, int paramInt) throws SQLException;
  
  Object getResult(CallableStatement paramCallableStatement, int paramInt) throws SQLException;
  
  Object valueOf(String paramString);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/TypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */