/*    */ package com.ibatis.sqlmap.engine.mapping.sql.stat;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StaticSql
/*    */   implements Sql
/*    */ {
/*    */   private String sqlStatement;
/*    */   
/*    */   public StaticSql(String sqlStatement) {
/* 18 */     this.sqlStatement = sqlStatement.replace('\r', ' ').replace('\n', ' ');
/*    */   }
/*    */   
/*    */   public String getSql(RequestScope request, Object parameterObject) {
/* 22 */     return this.sqlStatement;
/*    */   }
/*    */   
/*    */   public ParameterMap getParameterMap(RequestScope request, Object parameterObject) {
/* 26 */     return request.getParameterMap();
/*    */   }
/*    */   
/*    */   public ResultMap getResultMap(RequestScope request, Object parameterObject) {
/* 30 */     return request.getResultMap();
/*    */   }
/*    */   
/*    */   public void cleanup(RequestScope request) {}
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/stat/StaticSql.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */