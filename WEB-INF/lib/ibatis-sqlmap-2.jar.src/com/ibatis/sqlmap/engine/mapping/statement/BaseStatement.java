/*     */ package com.ibatis.sqlmap.engine.mapping.statement;
/*     */ 
/*     */ import com.ibatis.sqlmap.client.SqlMapClient;
/*     */ import com.ibatis.sqlmap.engine.cache.CacheKey;
/*     */ import com.ibatis.sqlmap.engine.execution.SqlExecutor;
/*     */ import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class BaseStatement
/*     */   implements MappedStatement
/*     */ {
/*     */   private String id;
/*     */   private ResultMap resultMap;
/*     */   private ParameterMap parameterMap;
/*     */   private Class parameterClass;
/*     */   private Sql sql;
/*     */   private int baseCacheKey;
/*     */   private ExtendedSqlMapClient sqlMapClient;
/*  30 */   private List executeListeners = new ArrayList();
/*     */   
/*     */   private String resource;
/*     */   
/*     */   public String getId() {
/*  35 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  39 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Sql getSql() {
/*  43 */     return this.sql;
/*     */   }
/*     */   
/*     */   public void setSql(Sql sql) {
/*  47 */     this.sql = sql;
/*     */   }
/*     */   
/*     */   public ResultMap getResultMap() {
/*  51 */     return this.resultMap;
/*     */   }
/*     */   
/*     */   public void setResultMap(ResultMap resultMap) {
/*  55 */     this.resultMap = resultMap;
/*     */   }
/*     */   
/*     */   public ParameterMap getParameterMap() {
/*  59 */     return this.parameterMap;
/*     */   }
/*     */   
/*     */   public void setParameterMap(ParameterMap parameterMap) {
/*  63 */     this.parameterMap = parameterMap;
/*     */   }
/*     */   
/*     */   public Class getParameterClass() {
/*  67 */     return this.parameterClass;
/*     */   }
/*     */   
/*     */   public void setParameterClass(Class parameterClass) {
/*  71 */     this.parameterClass = parameterClass;
/*     */   }
/*     */   
/*     */   public String getResource() {
/*  75 */     return this.resource;
/*     */   }
/*     */   
/*     */   public void setResource(String resource) {
/*  79 */     this.resource = resource;
/*     */   }
/*     */   
/*     */   public CacheKey getCacheKey(RequestScope request, Object parameterObject) {
/*  83 */     Sql sql = request.getSql();
/*  84 */     ParameterMap pmap = sql.getParameterMap(request, parameterObject);
/*  85 */     CacheKey cacheKey = pmap.getCacheKey(request, parameterObject);
/*  86 */     cacheKey.update(this.id);
/*  87 */     cacheKey.update(this.baseCacheKey);
/*  88 */     cacheKey.update(sql.getSql(request, parameterObject));
/*  89 */     return cacheKey;
/*     */   }
/*     */   
/*     */   public void setBaseCacheKey(int base) {
/*  93 */     this.baseCacheKey = base;
/*     */   }
/*     */   
/*     */   public void addExecuteListener(ExecuteListener listener) {
/*  97 */     this.executeListeners.add(listener);
/*     */   }
/*     */   
/*     */   public void notifyListeners() {
/* 101 */     for (int i = 0, n = this.executeListeners.size(); i < n; i++) {
/* 102 */       ((ExecuteListener)this.executeListeners.get(i)).onExecuteStatement(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public SqlExecutor getSqlExecutor() {
/* 107 */     return this.sqlMapClient.getSqlExecutor();
/*     */   }
/*     */   
/*     */   public SqlMapClient getSqlMapClient() {
/* 111 */     return (SqlMapClient)this.sqlMapClient;
/*     */   }
/*     */   
/*     */   public void setSqlMapClient(SqlMapClient sqlMapClient) {
/* 115 */     this.sqlMapClient = (ExtendedSqlMapClient)sqlMapClient;
/*     */   }
/*     */   
/*     */   public void initRequest(RequestScope request) {
/* 119 */     request.setStatement(this);
/* 120 */     request.setParameterMap(this.parameterMap);
/* 121 */     request.setResultMap(this.resultMap);
/* 122 */     request.setSql(this.sql);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/BaseStatement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */