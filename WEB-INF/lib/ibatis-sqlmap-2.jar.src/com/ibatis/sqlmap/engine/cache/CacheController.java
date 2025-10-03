package com.ibatis.sqlmap.engine.cache;

import java.util.Properties;

public interface CacheController {
  void flush(CacheModel paramCacheModel);
  
  Object getObject(CacheModel paramCacheModel, Object paramObject);
  
  Object removeObject(CacheModel paramCacheModel, Object paramObject);
  
  void putObject(CacheModel paramCacheModel, Object paramObject1, Object paramObject2);
  
  void configure(Properties paramProperties);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/CacheController.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */