/*     */ package com.ibatis.sqlmap.engine.mapping.statement;
/*     */ 
/*     */ import com.ibatis.sqlmap.client.event.RowHandler;
/*     */ import com.ibatis.sqlmap.engine.cache.CacheKey;
/*     */ import com.ibatis.sqlmap.engine.cache.CacheModel;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CachingStatement
/*     */   implements MappedStatement
/*     */ {
/*     */   private MappedStatement statement;
/*     */   private CacheModel cacheModel;
/*     */   
/*     */   public CachingStatement(MappedStatement statement, CacheModel cacheModel) {
/*  26 */     this.statement = statement;
/*  27 */     this.cacheModel = cacheModel;
/*     */   }
/*     */   
/*     */   public String getId() {
/*  31 */     return this.statement.getId();
/*     */   }
/*     */   
/*     */   public ParameterMap getParameterMap() {
/*  35 */     return this.statement.getParameterMap();
/*     */   }
/*     */   
/*     */   public ResultMap getResultMap() {
/*  39 */     return this.statement.getResultMap();
/*     */   }
/*     */ 
/*     */   
/*     */   public int executeUpdate(RequestScope request, Connection conn, Object parameterObject) throws SQLException {
/*  44 */     int n = this.statement.executeUpdate(request, conn, parameterObject);
/*  45 */     return n;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object executeQueryForObject(RequestScope request, Connection conn, Object parameterObject, Object resultObject) throws SQLException {
/*  50 */     CacheKey cacheKey = getCacheKey(request, parameterObject);
/*  51 */     cacheKey.update("executeQueryForObject");
/*  52 */     Object object = this.cacheModel.getObject(cacheKey);
/*  53 */     if (object == null) {
/*  54 */       synchronized (this.cacheModel) {
/*  55 */         object = this.statement.executeQueryForObject(request, conn, parameterObject, resultObject);
/*  56 */         this.cacheModel.putObject(cacheKey, object);
/*     */       } 
/*     */     }
/*  59 */     return object;
/*     */   }
/*     */ 
/*     */   
/*     */   public List executeQueryForList(RequestScope request, Connection conn, Object parameterObject, int skipResults, int maxResults) throws SQLException {
/*  64 */     CacheKey cacheKey = getCacheKey(request, parameterObject);
/*  65 */     cacheKey.update("executeQueryForList");
/*  66 */     cacheKey.update(skipResults);
/*  67 */     cacheKey.update(maxResults);
/*  68 */     List list = (List)this.cacheModel.getObject(cacheKey);
/*  69 */     if (list == null) {
/*  70 */       synchronized (this.cacheModel) {
/*  71 */         list = this.statement.executeQueryForList(request, conn, parameterObject, skipResults, maxResults);
/*  72 */         this.cacheModel.putObject(cacheKey, list);
/*     */       } 
/*     */     }
/*  75 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void executeQueryWithRowHandler(RequestScope request, Connection conn, Object parameterObject, RowHandler rowHandler) throws SQLException {
/*  80 */     this.statement.executeQueryWithRowHandler(request, conn, parameterObject, rowHandler);
/*     */   }
/*     */   
/*     */   public CacheKey getCacheKey(RequestScope request, Object parameterObject) {
/*  84 */     CacheKey key = this.statement.getCacheKey(request, parameterObject);
/*  85 */     if (!this.cacheModel.isReadOnly() && !this.cacheModel.isSerialize()) {
/*  86 */       key.update(request.getSession());
/*     */     }
/*  88 */     return key;
/*     */   }
/*     */   
/*     */   public void setBaseCacheKey(int base) {
/*  92 */     this.statement.setBaseCacheKey(base);
/*     */   }
/*     */   
/*     */   public void addExecuteListener(ExecuteListener listener) {
/*  96 */     this.statement.addExecuteListener(listener);
/*     */   }
/*     */   
/*     */   public void notifyListeners() {
/* 100 */     this.statement.notifyListeners();
/*     */   }
/*     */   
/*     */   public void initRequest(RequestScope request) {
/* 104 */     this.statement.initRequest(request);
/*     */   }
/*     */   
/*     */   public Sql getSql() {
/* 108 */     return this.statement.getSql();
/*     */   }
/*     */   
/*     */   public Class getParameterClass() {
/* 112 */     return this.statement.getParameterClass();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/CachingStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */