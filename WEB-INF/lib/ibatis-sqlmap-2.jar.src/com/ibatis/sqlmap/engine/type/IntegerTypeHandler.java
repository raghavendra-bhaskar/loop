/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IntegerTypeHandler
/*    */   implements TypeHandler
/*    */ {
/*    */   public void setParameter(PreparedStatement ps, int i, Object parameter) throws SQLException {
/* 14 */     ps.setInt(i, ((Integer)parameter).intValue());
/*    */   }
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, String columnName) throws SQLException {
/* 19 */     int i = rs.getInt(columnName);
/* 20 */     if (rs.wasNull()) {
/* 21 */       return null;
/*    */     }
/* 23 */     return new Integer(i);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, int columnIndex) throws SQLException {
/* 29 */     int i = rs.getInt(columnIndex);
/* 30 */     if (rs.wasNull()) {
/* 31 */       return null;
/*    */     }
/* 33 */     return new Integer(i);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(CallableStatement cs, int columnIndex) throws SQLException {
/* 39 */     int i = cs.getInt(columnIndex);
/* 40 */     if (cs.wasNull()) {
/* 41 */       return null;
/*    */     }
/* 43 */     return new Integer(i);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object valueOf(String s) {
/* 48 */     return Integer.valueOf(s);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/IntegerTypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */