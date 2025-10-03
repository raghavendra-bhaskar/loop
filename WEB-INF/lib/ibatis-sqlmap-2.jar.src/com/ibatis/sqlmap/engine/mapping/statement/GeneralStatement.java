/*     */ package com.ibatis.sqlmap.engine.mapping.statement;
/*     */ 
/*     */ import com.ibatis.common.jdbc.exception.NestedSQLException;
/*     */ import com.ibatis.sqlmap.client.event.RowHandler;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*     */ import com.ibatis.sqlmap.engine.scope.ErrorContext;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import com.ibatis.sqlmap.engine.type.DomTypeMarker;
/*     */ import com.ibatis.sqlmap.engine.type.XmlTypeMarker;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.w3c.dom.Document;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GeneralStatement
/*     */   extends BaseStatement
/*     */ {
/*     */   public int executeUpdate(RequestScope request, Connection conn, Object parameterObject) throws SQLException {
/*  28 */     ErrorContext errorContext = request.getErrorContext();
/*  29 */     errorContext.setActivity("preparing the mapped statement for execution");
/*  30 */     errorContext.setObjectId(getId());
/*  31 */     errorContext.setResource(getResource());
/*     */     
/*  33 */     request.getSession().setCommitRequired(true);
/*     */     
/*     */     try {
/*  36 */       validateParameter(parameterObject);
/*     */       
/*  38 */       Sql sql = getSql();
/*     */       
/*  40 */       errorContext.setMoreInfo("Check the parameter map.");
/*  41 */       ParameterMap parameterMap = sql.getParameterMap(request, parameterObject);
/*     */       
/*  43 */       errorContext.setMoreInfo("Check the result map.");
/*  44 */       ResultMap resultMap = sql.getResultMap(request, parameterObject);
/*     */       
/*  46 */       request.setResultMap(resultMap);
/*  47 */       request.setParameterMap(parameterMap);
/*     */       
/*  49 */       int rows = 0;
/*     */       
/*  51 */       errorContext.setMoreInfo("Check the parameter map.");
/*  52 */       Object[] parameters = parameterMap.getParameterObjectValues(request, parameterObject);
/*     */       
/*  54 */       errorContext.setMoreInfo("Check the SQL statement.");
/*  55 */       String sqlString = sql.getSql(request, parameterObject);
/*     */       
/*  57 */       errorContext.setActivity("executing mapped statement");
/*  58 */       errorContext.setMoreInfo("Check the statement or the result map.");
/*  59 */       rows = sqlExecuteUpdate(request, conn, sqlString, parameters);
/*     */       
/*  61 */       errorContext.setMoreInfo("Check the output parameters.");
/*  62 */       if (parameterObject != null) {
/*  63 */         postProcessParameterObject(request, parameterObject, parameters);
/*     */       }
/*     */       
/*  66 */       errorContext.reset();
/*  67 */       sql.cleanup(request);
/*  68 */       notifyListeners();
/*  69 */       return rows;
/*  70 */     } catch (SQLException e) {
/*  71 */       errorContext.setCause(e);
/*  72 */       throw new NestedSQLException(errorContext.toString(), e.getSQLState(), e.getErrorCode(), e);
/*  73 */     } catch (Exception e) {
/*  74 */       errorContext.setCause(e);
/*  75 */       throw new NestedSQLException(errorContext.toString(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Object executeQueryForObject(RequestScope request, Connection conn, Object parameterObject, Object resultObject) throws SQLException {
/*  81 */     Object object = null;
/*     */     
/*  83 */     DefaultRowHandler rowHandler = new DefaultRowHandler();
/*  84 */     executeQueryWithCallback(request, conn, parameterObject, resultObject, rowHandler, 0, -999999);
/*  85 */     List list = rowHandler.getList();
/*     */     
/*  87 */     if (list.size() > 1)
/*  88 */       throw new SQLException("Error: executeQueryForObject returned too many results."); 
/*  89 */     if (list.size() > 0) {
/*  90 */       object = list.get(0);
/*     */     }
/*     */     
/*  93 */     return object;
/*     */   }
/*     */ 
/*     */   
/*     */   public List executeQueryForList(RequestScope request, Connection conn, Object parameterObject, int skipResults, int maxResults) throws SQLException {
/*  98 */     DefaultRowHandler rowHandler = new DefaultRowHandler();
/*  99 */     executeQueryWithCallback(request, conn, parameterObject, (Object)null, rowHandler, skipResults, maxResults);
/* 100 */     return rowHandler.getList();
/*     */   }
/*     */ 
/*     */   
/*     */   public void executeQueryWithRowHandler(RequestScope request, Connection conn, Object parameterObject, RowHandler rowHandler) throws SQLException {
/* 105 */     executeQueryWithCallback(request, conn, parameterObject, (Object)null, rowHandler, 0, -999999);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void executeQueryWithCallback(RequestScope request, Connection conn, Object parameterObject, Object resultObject, RowHandler rowHandler, int skipResults, int maxResults) throws SQLException {
/* 114 */     ErrorContext errorContext = request.getErrorContext();
/* 115 */     errorContext.setActivity("preparing the mapped statement for execution");
/* 116 */     errorContext.setObjectId(getId());
/* 117 */     errorContext.setResource(getResource());
/*     */     
/*     */     try {
/* 120 */       validateParameter(parameterObject);
/*     */       
/* 122 */       Sql sql = getSql();
/*     */       
/* 124 */       errorContext.setMoreInfo("Check the parameter map.");
/* 125 */       ParameterMap parameterMap = sql.getParameterMap(request, parameterObject);
/*     */       
/* 127 */       errorContext.setMoreInfo("Check the result map.");
/* 128 */       ResultMap resultMap = sql.getResultMap(request, parameterObject);
/*     */       
/* 130 */       request.setResultMap(resultMap);
/* 131 */       request.setParameterMap(parameterMap);
/*     */       
/* 133 */       errorContext.setMoreInfo("Check the parameter map.");
/* 134 */       Object[] parameters = parameterMap.getParameterObjectValues(request, parameterObject);
/*     */       
/* 136 */       errorContext.setMoreInfo("Check the SQL statement.");
/* 137 */       String sqlString = sql.getSql(request, parameterObject);
/*     */       
/* 139 */       errorContext.setActivity("executing mapped statement");
/* 140 */       errorContext.setMoreInfo("Check the SQL statement or the result map.");
/* 141 */       RowHandlerCallback callback = new RowHandlerCallback(resultMap, resultObject, rowHandler);
/* 142 */       sqlExecuteQuery(request, conn, sqlString, parameters, skipResults, maxResults, callback);
/*     */       
/* 144 */       errorContext.setMoreInfo("Check the output parameters.");
/* 145 */       if (parameterObject != null) {
/* 146 */         postProcessParameterObject(request, parameterObject, parameters);
/*     */       }
/*     */       
/* 149 */       errorContext.reset();
/* 150 */       sql.cleanup(request);
/* 151 */       notifyListeners();
/* 152 */     } catch (SQLException e) {
/* 153 */       errorContext.setCause(e);
/* 154 */       throw new NestedSQLException(errorContext.toString(), e.getSQLState(), e.getErrorCode(), e);
/* 155 */     } catch (Exception e) {
/* 156 */       errorContext.setCause(e);
/* 157 */       throw new NestedSQLException(errorContext.toString(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void postProcessParameterObject(RequestScope request, Object parameterObject, Object[] parameters) {}
/*     */   
/*     */   protected int sqlExecuteUpdate(RequestScope request, Connection conn, String sqlString, Object[] parameters) throws SQLException {
/* 165 */     if (request.getSession().isInBatch()) {
/* 166 */       getSqlExecutor().addBatch(request, conn, sqlString, parameters);
/* 167 */       return 0;
/*     */     } 
/* 169 */     return getSqlExecutor().executeUpdate(request, conn, sqlString, parameters);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sqlExecuteQuery(RequestScope request, Connection conn, String sqlString, Object[] parameters, int skipResults, int maxResults, RowHandlerCallback callback) throws SQLException {
/* 174 */     getSqlExecutor().executeQuery(request, conn, sqlString, parameters, skipResults, maxResults, callback);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void validateParameter(Object param) throws SQLException {
/* 179 */     Class parameterClass = getParameterClass();
/* 180 */     if (param != null && parameterClass != null)
/* 181 */       if (DomTypeMarker.class.isAssignableFrom(parameterClass)) {
/* 182 */         if (!Document.class.isAssignableFrom(param.getClass())) {
/* 183 */           throw new SQLException("Invalid parameter object type.  Expected '" + Document.class.getName() + "' but found '" + param.getClass().getName() + "'.");
/*     */         }
/* 185 */       } else if (XmlTypeMarker.class.isAssignableFrom(parameterClass)) {
/* 186 */         if (param.getClass() != String.class) {
/* 187 */           throw new SQLException("Invalid parameter object type.  Expected '" + String.class.getName() + "' but found '" + param.getClass().getName() + "'.");
/*     */         }
/*     */       }
/* 190 */       else if (!parameterClass.isAssignableFrom(param.getClass())) {
/* 191 */         throw new SQLException("Invalid parameter object type.  Expected '" + parameterClass.getName() + "' but found '" + param.getClass().getName() + "'.");
/*     */       }  
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/GeneralStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */