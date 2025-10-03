package com.ibatis.sqlmap.engine.mapping.sql;

import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
import com.ibatis.sqlmap.engine.scope.RequestScope;

public interface Sql {
  String getSql(RequestScope paramRequestScope, Object paramObject);
  
  ParameterMap getParameterMap(RequestScope paramRequestScope, Object paramObject);
  
  ResultMap getResultMap(RequestScope paramRequestScope, Object paramObject);
  
  void cleanup(RequestScope paramRequestScope);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/Sql.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */