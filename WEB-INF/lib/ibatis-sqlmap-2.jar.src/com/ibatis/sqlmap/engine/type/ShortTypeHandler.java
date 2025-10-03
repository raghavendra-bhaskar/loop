/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ShortTypeHandler
/*    */   implements TypeHandler
/*    */ {
/*    */   public void setParameter(PreparedStatement ps, int i, Object parameter) throws SQLException {
/* 14 */     ps.setShort(i, ((Short)parameter).shortValue());
/*    */   }
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, String columnName) throws SQLException {
/* 19 */     short s = rs.getShort(columnName);
/* 20 */     if (rs.wasNull()) {
/* 21 */       return null;
/*    */     }
/* 23 */     return new Short(s);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, int columnIndex) throws SQLException {
/* 29 */     short s = rs.getShort(columnIndex);
/* 30 */     if (rs.wasNull()) {
/* 31 */       return null;
/*    */     }
/* 33 */     return new Short(s);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(CallableStatement cs, int columnIndex) throws SQLException {
/* 39 */     short s = cs.getShort(columnIndex);
/* 40 */     if (cs.wasNull()) {
/* 41 */       return null;
/*    */     }
/* 43 */     return new Short(s);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object valueOf(String s) {
/* 48 */     return Short.valueOf(s);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/ShortTypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */