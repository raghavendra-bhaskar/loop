/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LongTypeHandler
/*    */   implements TypeHandler
/*    */ {
/*    */   public void setParameter(PreparedStatement ps, int i, Object parameter) throws SQLException {
/* 14 */     ps.setLong(i, ((Long)parameter).longValue());
/*    */   }
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, String columnName) throws SQLException {
/* 19 */     long l = rs.getLong(columnName);
/* 20 */     if (rs.wasNull()) {
/* 21 */       return null;
/*    */     }
/* 23 */     return new Long(l);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, int columnIndex) throws SQLException {
/* 29 */     long l = rs.getLong(columnIndex);
/* 30 */     if (rs.wasNull()) {
/* 31 */       return null;
/*    */     }
/* 33 */     return new Long(l);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(CallableStatement cs, int columnIndex) throws SQLException {
/* 39 */     long l = cs.getLong(columnIndex);
/* 40 */     if (cs.wasNull()) {
/* 41 */       return null;
/*    */     }
/* 43 */     return new Long(l);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object valueOf(String s) {
/* 48 */     return Long.valueOf(s);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/LongTypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */