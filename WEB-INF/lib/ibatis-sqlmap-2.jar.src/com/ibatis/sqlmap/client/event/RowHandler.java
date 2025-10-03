package com.ibatis.sqlmap.client.event;

import java.util.List;

public interface RowHandler {
  void handleRow(Object paramObject);
  
  void handleRow(Object paramObject, List paramList);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/client/event/RowHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */