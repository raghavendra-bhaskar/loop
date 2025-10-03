/*    */ package com.ibatis.sqlmap.engine.mapping.statement;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.event.RowHandler;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UpdateStatement
/*    */   extends GeneralStatement
/*    */ {
/*    */   public Object executeQueryForObject(RequestScope request, Connection conn, Object parameterObject, Object resultObject) throws SQLException {
/* 19 */     throw new SQLException("Update statements cannot be executed as a query.");
/*    */   }
/*    */ 
/*    */   
/*    */   public List executeQueryForList(RequestScope request, Connection conn, Object parameterObject, int skipResults, int maxResults) throws SQLException {
/* 24 */     throw new SQLException("Update statements cannot be executed as a query.");
/*    */   }
/*    */ 
/*    */   
/*    */   public void executeQueryWithRowHandler(RequestScope request, Connection conn, Object parameterObject, RowHandler rowHandler) throws SQLException {
/* 29 */     throw new SQLException("Update statements cannot be executed as a query.");
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/UpdateStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */