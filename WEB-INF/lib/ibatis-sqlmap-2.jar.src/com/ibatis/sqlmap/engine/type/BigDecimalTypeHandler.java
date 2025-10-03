/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import java.math.BigDecimal;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BigDecimalTypeHandler
/*    */   implements TypeHandler
/*    */ {
/*    */   public void setParameter(PreparedStatement ps, int i, Object parameter) throws SQLException {
/* 15 */     ps.setBigDecimal(i, (BigDecimal)parameter);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, String columnName) throws SQLException {
/* 20 */     Object bigdec = rs.getBigDecimal(columnName);
/* 21 */     if (rs.wasNull()) {
/* 22 */       return null;
/*    */     }
/* 24 */     return bigdec;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, int columnIndex) throws SQLException {
/* 30 */     Object bigdec = rs.getBigDecimal(columnIndex);
/* 31 */     if (rs.wasNull()) {
/* 32 */       return null;
/*    */     }
/* 34 */     return bigdec;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(CallableStatement cs, int columnIndex) throws SQLException {
/* 40 */     Object bigdec = cs.getBigDecimal(columnIndex);
/* 41 */     if (cs.wasNull()) {
/* 42 */       return null;
/*    */     }
/* 44 */     return bigdec;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object valueOf(String s) {
/* 49 */     return BigDecimal.valueOf(Long.valueOf(s).longValue());
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/BigDecimalTypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */