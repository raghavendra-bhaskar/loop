/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.SqlMapException;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.sql.Timestamp;
/*    */ import java.text.DateFormat;
/*    */ import java.text.ParseException;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ public class DateTypeHandler
/*    */   implements TypeHandler
/*    */ {
/*    */   private static final String DATE_FORMAT = "yyyy/MM/dd hh:mm:ss";
/* 19 */   private static final DateFormat format = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
/*    */ 
/*    */   
/*    */   public void setParameter(PreparedStatement ps, int i, Object parameter) throws SQLException {
/* 23 */     ps.setTimestamp(i, new Timestamp(((Date)parameter).getTime()));
/*    */   }
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, String columnName) throws SQLException {
/* 28 */     Timestamp sqlTimestamp = rs.getTimestamp(columnName);
/* 29 */     if (rs.wasNull()) {
/* 30 */       return null;
/*    */     }
/* 32 */     return new Date(sqlTimestamp.getTime());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, int columnIndex) throws SQLException {
/* 38 */     Timestamp sqlTimestamp = rs.getTimestamp(columnIndex);
/* 39 */     if (rs.wasNull()) {
/* 40 */       return null;
/*    */     }
/* 42 */     return new Date(sqlTimestamp.getTime());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(CallableStatement cs, int columnIndex) throws SQLException {
/* 48 */     Timestamp sqlTimestamp = cs.getTimestamp(columnIndex);
/* 49 */     if (cs.wasNull()) {
/* 50 */       return null;
/*    */     }
/* 52 */     return new Date(sqlTimestamp.getTime());
/*    */   }
/*    */ 
/*    */   
/*    */   public Object valueOf(String s) {
/*    */     try {
/* 58 */       return format.parse(s);
/* 59 */     } catch (ParseException e) {
/* 60 */       throw new SqlMapException("Error parsing default null value date.  Format must be 'yyyy/MM/dd hh:mm:ss'. Cause: " + e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/DateTypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */