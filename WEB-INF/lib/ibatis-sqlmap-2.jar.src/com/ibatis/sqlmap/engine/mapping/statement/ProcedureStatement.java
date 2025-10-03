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
/*    */ public class ProcedureStatement
/*    */   extends GeneralStatement
/*    */ {
/*    */   protected void postProcessParameterObject(RequestScope request, Object parameterObject, Object[] parameters) {
/* 15 */     request.getParameterMap().refreshParameterObjectValues(request, parameterObject, parameters);
/*    */   }
/*    */   
/*    */   protected int sqlExecuteUpdate(RequestScope request, Connection conn, String sqlString, Object[] parameters) throws SQLException {
/* 19 */     return getSqlExecutor().executeUpdateProcedure(request, conn, sqlString.trim(), parameters);
/*    */   }
/*    */   
/*    */   protected void sqlExecuteQuery(RequestScope request, Connection conn, String sqlString, Object[] parameters, int skipResults, int maxResults, RowHandlerCallback callback) throws SQLException {
/* 23 */     getSqlExecutor().executeQueryProcedure(request, conn, sqlString.trim(), parameters, skipResults, maxResults, callback);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/ProcedureStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */