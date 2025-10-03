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
/*    */ public class SelectKeyStatement
/*    */   extends SelectStatement
/*    */ {
/*    */   private String keyProperty;
/*    */   private boolean after;
/*    */   
/*    */   public String getKeyProperty() {
/* 21 */     return this.keyProperty;
/*    */   }
/*    */   
/*    */   public void setKeyProperty(String keyProperty) {
/* 25 */     this.keyProperty = keyProperty;
/*    */   }
/*    */   
/*    */   public boolean isAfter() {
/* 29 */     return this.after;
/*    */   }
/*    */   
/*    */   public void setAfter(boolean after) {
/* 33 */     this.after = after;
/*    */   }
/*    */ 
/*    */   
/*    */   public List executeQueryForList(RequestScope request, Connection conn, Object parameterObject, int skipResults, int maxResults) throws SQLException {
/* 38 */     throw new SQLException("Select statements cannot be executed for a list.");
/*    */   }
/*    */ 
/*    */   
/*    */   public void executeQueryWithRowHandler(RequestScope request, Connection conn, Object parameterObject, RowHandler rowHandler) throws SQLException {
/* 43 */     throw new SQLException("Select Key statements cannot be executed with a row handler.");
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/SelectKeyStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */