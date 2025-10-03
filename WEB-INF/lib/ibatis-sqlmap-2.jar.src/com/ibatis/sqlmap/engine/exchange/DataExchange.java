package com.ibatis.sqlmap.engine.exchange;

import com.ibatis.sqlmap.engine.cache.CacheKey;
import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
import com.ibatis.sqlmap.engine.scope.RequestScope;
import java.util.Map;

public interface DataExchange {
  void initialize(Map paramMap);
  
  Object[] getData(RequestScope paramRequestScope, ParameterMap paramParameterMap, Object paramObject);
  
  Object setData(RequestScope paramRequestScope, ResultMap paramResultMap, Object paramObject, Object[] paramArrayOfObject);
  
  Object setData(RequestScope paramRequestScope, ParameterMap paramParameterMap, Object paramObject, Object[] paramArrayOfObject);
  
  CacheKey getCacheKey(RequestScope paramRequestScope, ParameterMap paramParameterMap, Object paramObject);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/DataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */