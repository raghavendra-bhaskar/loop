package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;

public interface SqlTagHandler {
  public static final int SKIP_BODY = 0;
  
  public static final int INCLUDE_BODY = 1;
  
  public static final int REPEAT_BODY = 2;
  
  int doStartFragment(SqlTagContext paramSqlTagContext, SqlTag paramSqlTag, Object paramObject);
  
  int doEndFragment(SqlTagContext paramSqlTagContext, SqlTag paramSqlTag, Object paramObject, StringBuffer paramStringBuffer);
  
  void doPrepend(SqlTagContext paramSqlTagContext, SqlTag paramSqlTag, Object paramObject, StringBuffer paramStringBuffer);
  
  boolean isPostParseRequired();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/SqlTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */