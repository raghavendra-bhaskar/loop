package com.ibatis.sqlmap.engine.mapping.result;

import com.ibatis.sqlmap.engine.scope.RequestScope;
import java.sql.ResultSet;
import java.sql.SQLException;

public interface ResultMap {
  String getId();
  
  Object[] getResults(RequestScope paramRequestScope, ResultSet paramResultSet) throws SQLException;
  
  Object setResultObjectValues(RequestScope paramRequestScope, Object paramObject, Object[] paramArrayOfObject);
  
  ResultMapping[] getResultMappings();
  
  Class getResultClass();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/ResultMap.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */