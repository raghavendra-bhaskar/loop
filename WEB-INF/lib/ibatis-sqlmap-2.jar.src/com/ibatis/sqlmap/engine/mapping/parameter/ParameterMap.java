package com.ibatis.sqlmap.engine.mapping.parameter;

import com.ibatis.sqlmap.engine.cache.CacheKey;
import com.ibatis.sqlmap.engine.scope.RequestScope;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public interface ParameterMap {
  String getId();
  
  void setParameters(RequestScope paramRequestScope, PreparedStatement paramPreparedStatement, Object[] paramArrayOfObject) throws SQLException;
  
  Object[] getParameterObjectValues(RequestScope paramRequestScope, Object paramObject);
  
  CacheKey getCacheKey(RequestScope paramRequestScope, Object paramObject);
  
  void refreshParameterObjectValues(RequestScope paramRequestScope, Object paramObject, Object[] paramArrayOfObject);
  
  ParameterMapping[] getParameterMappings();
  
  Class getParameterClass();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/parameter/ParameterMap.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */