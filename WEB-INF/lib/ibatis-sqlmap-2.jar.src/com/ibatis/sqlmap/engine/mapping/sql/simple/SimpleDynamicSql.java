/*    */ package com.ibatis.sqlmap.engine.mapping.sql.simple;
/*    */ 
/*    */ import com.ibatis.common.beans.Probe;
/*    */ import com.ibatis.common.beans.ProbeFactory;
/*    */ import com.ibatis.sqlmap.client.SqlMapException;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import com.ibatis.sqlmap.engine.type.TypeHandlerFactory;
/*    */ import java.util.StringTokenizer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SimpleDynamicSql
/*    */   implements Sql
/*    */ {
/* 21 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*    */   
/*    */   private static final String ELEMENT_TOKEN = "$";
/*    */   
/*    */   private String sqlStatement;
/*    */   
/*    */   public SimpleDynamicSql(String sqlStatement) {
/* 28 */     this.sqlStatement = sqlStatement.replace('\r', ' ').replace('\n', ' ');
/*    */   }
/*    */   
/*    */   public String getSql(RequestScope request, Object parameterObject) {
/* 32 */     return processDynamicElements(this.sqlStatement, parameterObject);
/*    */   }
/*    */   
/*    */   public ParameterMap getParameterMap(RequestScope request, Object parameterObject) {
/* 36 */     return request.getParameterMap();
/*    */   }
/*    */   
/*    */   public ResultMap getResultMap(RequestScope request, Object parameterObject) {
/* 40 */     return request.getResultMap();
/*    */   }
/*    */ 
/*    */   
/*    */   public void cleanup(RequestScope request) {}
/*    */   
/*    */   public static boolean isSimpleDynamicSql(String sql) {
/* 47 */     return (sql != null && sql.indexOf("$") > -1);
/*    */   }
/*    */   
/*    */   private String processDynamicElements(String sql, Object parameterObject) {
/* 51 */     StringTokenizer parser = new StringTokenizer(sql, "$", true);
/* 52 */     StringBuffer newSql = new StringBuffer();
/*    */     
/* 54 */     String token = null;
/* 55 */     String lastToken = null;
/* 56 */     while (parser.hasMoreTokens()) {
/* 57 */       token = parser.nextToken();
/*    */       
/* 59 */       if ("$".equals(lastToken)) {
/* 60 */         if ("$".equals(token)) {
/* 61 */           newSql.append("$");
/* 62 */           token = null;
/*    */         } else {
/*    */           
/* 65 */           Object value = null;
/* 66 */           if (parameterObject != null) {
/* 67 */             if (TypeHandlerFactory.hasTypeHandler(parameterObject.getClass())) {
/* 68 */               value = parameterObject;
/*    */             } else {
/* 70 */               value = PROBE.getObject(parameterObject, token);
/*    */             } 
/*    */           }
/* 73 */           if (value != null) {
/* 74 */             newSql.append(String.valueOf(value));
/*    */           }
/*    */           
/* 77 */           token = parser.nextToken();
/* 78 */           if (!"$".equals(token)) {
/* 79 */             throw new SqlMapException("Unterminated dynamic element in sql (" + sql + ").");
/*    */           }
/* 81 */           token = null;
/*    */         }
/*    */       
/* 84 */       } else if (!"$".equals(token)) {
/* 85 */         newSql.append(token);
/*    */       } 
/*    */ 
/*    */       
/* 89 */       lastToken = token;
/*    */     } 
/*    */     
/* 92 */     return newSql.toString();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/simple/SimpleDynamicSql.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */