/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.SqlMapException;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.sql.Time;
/*    */ import java.text.DateFormat;
/*    */ import java.text.ParseException;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ 
/*    */ public class SqlTimeTypeHandler
/*    */   implements TypeHandler
/*    */ {
/*    */   private static final String DATE_FORMAT = "hh:mm:ss";
/* 18 */   private static final DateFormat format = new SimpleDateFormat("hh:mm:ss");
/*    */ 
/*    */   
/*    */   public void setParameter(PreparedStatement ps, int i, Object parameter) throws SQLException {
/* 22 */     ps.setTime(i, (Time)parameter);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, String columnName) throws SQLException {
/* 27 */     Object sqlTime = rs.getTime(columnName);
/* 28 */     if (rs.wasNull()) {
/* 29 */       return null;
/*    */     }
/* 31 */     return sqlTime;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, int columnIndex) throws SQLException {
/* 37 */     Object sqlTime = rs.getTime(columnIndex);
/* 38 */     if (rs.wasNull()) {
/* 39 */       return null;
/*    */     }
/* 41 */     return sqlTime;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(CallableStatement cs, int columnIndex) throws SQLException {
/* 47 */     Object sqlTime = cs.getTime(columnIndex);
/* 48 */     if (cs.wasNull()) {
/* 49 */       return null;
/*    */     }
/* 51 */     return sqlTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object valueOf(String s) {
/*    */     try {
/* 57 */       Date date = format.parse(s);
/* 58 */       return new Time(date.getTime());
/* 59 */     } catch (ParseException e) {
/* 60 */       throw new SqlMapException("Error parsing default null value date.  Format must be 'hh:mm:ss'. Cause: " + e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/SqlTimeTypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */