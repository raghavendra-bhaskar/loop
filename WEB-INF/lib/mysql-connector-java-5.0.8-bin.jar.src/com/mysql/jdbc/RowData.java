package com.mysql.jdbc;

import java.sql.SQLException;

public interface RowData {
  public static final int RESULT_SET_SIZE_UNKNOWN = -1;
  
  void addRow(byte[][] paramArrayOfbyte) throws SQLException;
  
  void afterLast() throws SQLException;
  
  void beforeFirst() throws SQLException;
  
  void beforeLast() throws SQLException;
  
  void close() throws SQLException;
  
  Object[] getAt(int paramInt) throws SQLException;
  
  int getCurrentRowNumber() throws SQLException;
  
  ResultSet getOwner();
  
  boolean hasNext() throws SQLException;
  
  boolean isAfterLast() throws SQLException;
  
  boolean isBeforeFirst() throws SQLException;
  
  boolean isDynamic() throws SQLException;
  
  boolean isEmpty() throws SQLException;
  
  boolean isFirst() throws SQLException;
  
  boolean isLast() throws SQLException;
  
  void moveRowRelative(int paramInt) throws SQLException;
  
  Object[] next() throws SQLException;
  
  void removeRow(int paramInt) throws SQLException;
  
  void setCurrentRow(int paramInt) throws SQLException;
  
  void setOwner(ResultSet paramResultSet);
  
  int size() throws SQLException;
  
  boolean wasEmpty();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/mysql-connector-java-5.0.8-bin.jar!/com/mysql/jdbc/RowData.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */