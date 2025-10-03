package com.ibatis.sqlmap.engine.scope;

public interface Scope {
  Object getAttribute(Object paramObject);
  
  void setAttribute(Object paramObject1, Object paramObject2);
  
  void reset();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/scope/Scope.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */