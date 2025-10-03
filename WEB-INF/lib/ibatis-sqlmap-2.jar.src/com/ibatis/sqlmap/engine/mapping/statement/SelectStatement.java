/*    */ package com.ibatis.sqlmap.engine.mapping.statement;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SelectStatement
/*    */   extends GeneralStatement
/*    */ {
/*    */   public int executeUpdate(RequestScope request, Connection conn, Object parameterObject) throws SQLException {
/* 16 */     throw new SQLException("Select statements cannot be executed as an update.");
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/SelectStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */