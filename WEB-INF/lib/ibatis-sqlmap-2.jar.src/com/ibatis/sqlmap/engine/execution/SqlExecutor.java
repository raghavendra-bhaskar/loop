/*     */ package com.ibatis.sqlmap.engine.execution;
/*     */ 
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.BasicParameterMapping;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.RowHandlerCallback;
/*     */ import com.ibatis.sqlmap.engine.scope.ErrorContext;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import com.ibatis.sqlmap.engine.scope.SessionScope;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SqlExecutor
/*     */ {
/*     */   public static final int NO_SKIPPED_RESULTS = 0;
/*     */   public static final int NO_MAXIMUM_RESULTS = -999999;
/*     */   
/*     */   public int executeUpdate(RequestScope request, Connection conn, String sql, Object[] parameters) throws SQLException {
/*  43 */     ErrorContext errorContext = request.getErrorContext();
/*  44 */     errorContext.setActivity("executing update");
/*  45 */     errorContext.setObjectId(sql);
/*     */     
/*  47 */     PreparedStatement ps = null;
/*  48 */     int rows = 0;
/*     */     
/*     */     try {
/*  51 */       errorContext.setMoreInfo("Check the SQL Statement (preparation failed).");
/*  52 */       ps = conn.prepareStatement(sql);
/*     */       
/*  54 */       errorContext.setMoreInfo("Check the parameters (set parameters failed).");
/*  55 */       request.getParameterMap().setParameters(request, ps, parameters);
/*     */       
/*  57 */       errorContext.setMoreInfo("Check the statement (update failed).");
/*  58 */       rows = ps.executeUpdate();
/*     */     } finally {
/*  60 */       closeStatement(ps);
/*     */     } 
/*     */     
/*  63 */     return rows;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addBatch(RequestScope request, Connection conn, String sql, Object[] parameters) throws SQLException {
/*  75 */     Batch batch = (Batch)request.getSession().getBatch();
/*  76 */     if (batch == null) {
/*  77 */       batch = new Batch();
/*  78 */       request.getSession().setBatch(batch);
/*     */     } 
/*  80 */     batch.addBatch(request, conn, sql, parameters);
/*     */   }
/*     */ 
/*     */   
/*     */   public int executeBatch(SessionScope session) throws SQLException {
/*  85 */     int rows = 0;
/*  86 */     Batch batch = (Batch)session.getBatch();
/*  87 */     if (batch != null) {
/*     */       try {
/*  89 */         rows = batch.executeBatch();
/*     */       } finally {
/*  91 */         batch.cleanupBatch();
/*     */       } 
/*     */     }
/*  94 */     return rows;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void executeQuery(RequestScope request, Connection conn, String sql, Object[] parameters, int skipResults, int maxResults, RowHandlerCallback callback) throws SQLException {
/* 109 */     ErrorContext errorContext = request.getErrorContext();
/* 110 */     errorContext.setActivity("executing query");
/* 111 */     errorContext.setObjectId(sql);
/*     */     
/* 113 */     PreparedStatement ps = null;
/* 114 */     ResultSet rs = null;
/*     */     
/*     */     try {
/* 117 */       errorContext.setMoreInfo("Check the SQL Statement (preparation failed).");
/* 118 */       ps = conn.prepareStatement(sql);
/*     */       
/* 120 */       errorContext.setMoreInfo("Check the parameters (set parameters failed).");
/* 121 */       request.getParameterMap().setParameters(request, ps, parameters);
/*     */       
/* 123 */       errorContext.setMoreInfo("Check the statement (query failed).");
/* 124 */       rs = ps.executeQuery();
/*     */       
/* 126 */       errorContext.setMoreInfo("Check the results (failed to retrieve results).");
/* 127 */       handleResults(request, rs, skipResults, maxResults, callback);
/*     */     } finally {
/*     */       
/* 130 */       closeResultSet(rs);
/* 131 */       closeStatement(ps);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int executeUpdateProcedure(RequestScope request, Connection conn, String sql, Object[] parameters) throws SQLException {
/* 146 */     ErrorContext errorContext = request.getErrorContext();
/* 147 */     errorContext.setActivity("executing update procedure");
/* 148 */     errorContext.setObjectId(sql);
/*     */     
/* 150 */     CallableStatement cs = null;
/* 151 */     int rows = 0;
/*     */     
/*     */     try {
/* 154 */       errorContext.setMoreInfo("Check the SQL Statement (preparation failed).");
/* 155 */       cs = conn.prepareCall(sql);
/*     */       
/* 157 */       ParameterMap parameterMap = request.getParameterMap();
/*     */       
/* 159 */       ParameterMapping[] mappings = parameterMap.getParameterMappings();
/*     */       
/* 161 */       errorContext.setMoreInfo("Check the output parameters (register output parameters failed).");
/* 162 */       registerOutputParameters(cs, mappings);
/*     */       
/* 164 */       errorContext.setMoreInfo("Check the parameters (set parameters failed).");
/* 165 */       parameterMap.setParameters(request, cs, parameters);
/*     */       
/* 167 */       errorContext.setMoreInfo("Check the statement (update procedure failed).");
/* 168 */       rows = cs.executeUpdate();
/*     */       
/* 170 */       errorContext.setMoreInfo("Check the output parameters (retrieval of output parameters failed).");
/* 171 */       retrieveOutputParameters(cs, mappings, parameters);
/*     */     } finally {
/* 173 */       closeStatement(cs);
/*     */     } 
/*     */     
/* 176 */     return rows;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void executeQueryProcedure(RequestScope request, Connection conn, String sql, Object[] parameters, int skipResults, int maxResults, RowHandlerCallback callback) throws SQLException {
/* 191 */     ErrorContext errorContext = request.getErrorContext();
/* 192 */     errorContext.setActivity("executing query procedure");
/* 193 */     errorContext.setObjectId(sql);
/*     */     
/* 195 */     CallableStatement cs = null;
/* 196 */     ResultSet rs = null;
/*     */     
/*     */     try {
/* 199 */       errorContext.setMoreInfo("Check the SQL Statement (preparation failed).");
/* 200 */       cs = conn.prepareCall(sql);
/*     */       
/* 202 */       ParameterMap parameterMap = request.getParameterMap();
/*     */       
/* 204 */       ParameterMapping[] mappings = parameterMap.getParameterMappings();
/*     */       
/* 206 */       errorContext.setMoreInfo("Check the output parameters (register output parameters failed).");
/* 207 */       registerOutputParameters(cs, mappings);
/*     */       
/* 209 */       errorContext.setMoreInfo("Check the parameters (set parameters failed).");
/* 210 */       parameterMap.setParameters(request, cs, parameters);
/*     */       
/* 212 */       errorContext.setMoreInfo("Check the statement (update procedure failed).");
/* 213 */       rs = cs.executeQuery();
/*     */       
/* 215 */       errorContext.setMoreInfo("Check the results (failed to retrieve results).");
/* 216 */       handleResults(request, rs, skipResults, maxResults, callback);
/*     */       
/* 218 */       errorContext.setMoreInfo("Check the output parameters (retrieval of output parameters failed).");
/* 219 */       retrieveOutputParameters(cs, mappings, parameters);
/*     */     } finally {
/*     */       
/* 222 */       closeResultSet(rs);
/* 223 */       closeStatement(cs);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void cleanup(SessionScope session) {
/* 229 */     Batch batch = (Batch)session.getBatch();
/* 230 */     if (batch != null) {
/* 231 */       batch.cleanupBatch();
/* 232 */       session.setBatch(null);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void retrieveOutputParameters(CallableStatement cs, ParameterMapping[] mappings, Object[] parameters) throws SQLException {
/* 241 */     for (int i = 0; i < mappings.length; i++) {
/* 242 */       BasicParameterMapping mapping = (BasicParameterMapping)mappings[i];
/* 243 */       if (mapping.isOutputAllowed()) {
/* 244 */         Object o = mapping.getTypeHandler().getResult(cs, i + 1);
/* 245 */         parameters[i] = o;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void registerOutputParameters(CallableStatement cs, ParameterMapping[] mappings) throws SQLException {
/* 251 */     for (int i = 0; i < mappings.length; i++) {
/* 252 */       BasicParameterMapping mapping = (BasicParameterMapping)mappings[i];
/* 253 */       if (mapping.isOutputAllowed()) {
/* 254 */         cs.registerOutParameter(i + 1, mapping.getJdbcType());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void handleResults(RequestScope request, ResultSet rs, int skipResults, int maxResults, RowHandlerCallback callback) throws SQLException {
/* 260 */     ResultMap resultMap = request.getResultMap();
/* 261 */     if (resultMap != null) {
/*     */       
/* 263 */       if (rs.getType() != 1003) {
/* 264 */         if (skipResults > 0) {
/* 265 */           rs.absolute(skipResults);
/*     */         }
/*     */       } else {
/* 268 */         for (int i = 0; i < skipResults && 
/* 269 */           rs.next(); i++);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 276 */       int resultsFetched = 0;
/* 277 */       while ((maxResults == -999999 || resultsFetched < maxResults) && rs.next()) {
/* 278 */         Object[] columnValues = resultMap.getResults(request, rs);
/* 279 */         callback.handleResultObject(request, columnValues);
/* 280 */         resultsFetched++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void closeStatement(PreparedStatement ps) {
/* 290 */     if (ps != null) {
/*     */       try {
/* 292 */         ps.close();
/* 293 */       } catch (SQLException e) {}
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void closeResultSet(ResultSet rs) {
/* 304 */     if (rs != null) {
/*     */       try {
/* 306 */         rs.close();
/* 307 */       } catch (SQLException e) {}
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class Batch
/*     */   {
/*     */     private String currentSql;
/*     */ 
/*     */     
/* 319 */     private List statementList = new ArrayList();
/*     */     private int size;
/*     */     private static final int SUCCESS_NO_INFO = -2;
/*     */     private static final int EXECUTE_FAILED = -3;
/*     */     
/*     */     public Batch() {
/* 325 */       this.size = 0;
/*     */     }
/*     */     
/*     */     public int getSize() {
/* 329 */       return this.size;
/*     */     }
/*     */     
/*     */     public void addBatch(RequestScope request, Connection conn, String sql, Object[] parameters) throws SQLException {
/* 333 */       PreparedStatement ps = null;
/* 334 */       if (this.currentSql != null && sql.hashCode() == this.currentSql.hashCode() && sql.length() == this.currentSql.length()) {
/*     */ 
/*     */         
/* 337 */         int last = this.statementList.size() - 1;
/* 338 */         ps = this.statementList.get(last);
/*     */       } else {
/* 340 */         ps = conn.prepareStatement(sql);
/* 341 */         this.currentSql = sql;
/* 342 */         this.statementList.add(ps);
/*     */       } 
/* 344 */       request.getParameterMap().setParameters(request, ps, parameters);
/* 345 */       ps.addBatch();
/* 346 */       this.size++;
/*     */     }
/*     */     
/*     */     public int executeBatch() throws SQLException {
/* 350 */       int totalRowCount = 0;
/* 351 */       for (int i = 0, n = this.statementList.size(); i < n; i++) {
/* 352 */         PreparedStatement ps = this.statementList.get(i);
/* 353 */         int[] rowCounts = ps.executeBatch();
/* 354 */         for (int j = 0; j < rowCounts.length; j++) {
/* 355 */           if (rowCounts[j] != -2) {
/*     */             
/* 357 */             if (rowCounts[j] == -3) {
/* 358 */               throw new SQLException("The batched statement at index " + j + " failed to execute.");
/*     */             }
/* 360 */             totalRowCount += rowCounts[j];
/*     */           } 
/*     */         } 
/*     */       } 
/* 364 */       return totalRowCount;
/*     */     }
/*     */     
/*     */     public void cleanupBatch() {
/* 368 */       for (int i = 0, n = this.statementList.size(); i < n; i++) {
/* 369 */         PreparedStatement ps = this.statementList.get(i);
/* 370 */         SqlExecutor.closeStatement(ps);
/*     */       } 
/* 372 */       this.currentSql = null;
/* 373 */       this.statementList.clear();
/* 374 */       this.size = 0;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/execution/SqlExecutor.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */