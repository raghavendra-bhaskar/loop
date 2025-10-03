/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnknownTypeHandler
/*    */   implements TypeHandler
/*    */ {
/*    */   public void setParameter(PreparedStatement ps, int i, Object parameter) throws SQLException {
/* 15 */     TypeHandler handler = TypeHandlerFactory.getTypeHandler(parameter.getClass());
/* 16 */     handler.setParameter(ps, i, parameter);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, String columnName) throws SQLException {
/* 22 */     Object object = rs.getObject(columnName);
/* 23 */     if (rs.wasNull()) {
/* 24 */       return null;
/*    */     }
/* 26 */     return object;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(ResultSet rs, int columnIndex) throws SQLException {
/* 32 */     Object object = rs.getObject(columnIndex);
/* 33 */     if (rs.wasNull()) {
/* 34 */       return null;
/*    */     }
/* 36 */     return object;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getResult(CallableStatement cs, int columnIndex) throws SQLException {
/* 42 */     Object object = cs.getObject(columnIndex);
/* 43 */     if (cs.wasNull()) {
/* 44 */       return null;
/*    */     }
/* 46 */     return object;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object valueOf(String s) {
/* 51 */     return s;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/UnknownTypeHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */