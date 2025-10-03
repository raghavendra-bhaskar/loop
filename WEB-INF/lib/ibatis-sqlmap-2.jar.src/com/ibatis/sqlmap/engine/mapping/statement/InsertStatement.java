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
/*    */ public class InsertStatement
/*    */   extends GeneralStatement
/*    */ {
/*    */   private SelectKeyStatement selectKeyStatement;
/*    */   
/*    */   public Object executeQueryForObject(RequestScope request, Connection conn, Object parameterObject, Object resultObject) throws SQLException {
/* 21 */     throw new SQLException("Insert statements cannot be executed as a query.");
/*    */   }
/*    */ 
/*    */   
/*    */   public List executeQueryForList(RequestScope request, Connection conn, Object parameterObject, int skipResults, int maxResults) throws SQLException {
/* 26 */     throw new SQLException("Insert statements cannot be executed as a query.");
/*    */   }
/*    */ 
/*    */   
/*    */   public void executeQueryWithRowHandler(RequestScope request, Connection conn, Object parameterObject, RowHandler rowHandler) throws SQLException {
/* 31 */     throw new SQLException("Update statements cannot be executed as a query.");
/*    */   }
/*    */   
/*    */   public SelectKeyStatement getSelectKeyStatement() {
/* 35 */     return this.selectKeyStatement;
/*    */   }
/*    */   
/*    */   public void setSelectKeyStatement(SelectKeyStatement selectKeyStatement) {
/* 39 */     this.selectKeyStatement = selectKeyStatement;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/InsertStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */