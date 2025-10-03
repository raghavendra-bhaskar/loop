package com.ibatis.sqlmap.engine.datasource;

import java.util.Map;
import javax.sql.DataSource;

public interface DataSourceFactory {
  void initialize(Map paramMap);
  
  DataSource getDataSource();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/datasource/DataSourceFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */