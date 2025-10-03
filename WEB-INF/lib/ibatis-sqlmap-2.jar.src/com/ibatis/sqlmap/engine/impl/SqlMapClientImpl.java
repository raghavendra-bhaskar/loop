/*     */ package com.ibatis.sqlmap.engine.impl;
/*     */ 
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.sqlmap.client.SqlMapSession;
/*     */ import com.ibatis.sqlmap.client.event.RowHandler;
/*     */ import com.ibatis.sqlmap.engine.execution.SqlExecutor;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.sql.DataSource;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SqlMapClientImpl
/*     */   implements ExtendedSqlMapClient
/*     */ {
/*  24 */   private static final Log log = LogFactory.getLog(SqlMapClientImpl.class);
/*     */   
/*     */   public SqlMapExecutorDelegate delegate;
/*  27 */   private ThreadLocal localSqlMapSession = new ThreadLocal();
/*     */   
/*     */   public SqlMapClientImpl(SqlMapExecutorDelegate delegate) {
/*  30 */     this.delegate = delegate;
/*     */   }
/*     */   
/*     */   public Object insert(String id, Object param) throws SQLException {
/*  34 */     return getLocalSqlMapSession().insert(id, param);
/*     */   }
/*     */   
/*     */   public int update(String id, Object param) throws SQLException {
/*  38 */     return getLocalSqlMapSession().update(id, param);
/*     */   }
/*     */   
/*     */   public int delete(String id, Object param) throws SQLException {
/*  42 */     return getLocalSqlMapSession().delete(id, param);
/*     */   }
/*     */   
/*     */   public Object queryForObject(String id, Object paramObject) throws SQLException {
/*  46 */     return getLocalSqlMapSession().queryForObject(id, paramObject);
/*     */   }
/*     */   
/*     */   public Object queryForObject(String id, Object paramObject, Object resultObject) throws SQLException {
/*  50 */     return getLocalSqlMapSession().queryForObject(id, paramObject, resultObject);
/*     */   }
/*     */   
/*     */   public List queryForList(String id, Object paramObject) throws SQLException {
/*  54 */     return getLocalSqlMapSession().queryForList(id, paramObject);
/*     */   }
/*     */   
/*     */   public List queryForList(String id, Object paramObject, int skip, int max) throws SQLException {
/*  58 */     return getLocalSqlMapSession().queryForList(id, paramObject, skip, max);
/*     */   }
/*     */   
/*     */   public PaginatedList queryForPaginatedList(String id, Object paramObject, int pageSize) throws SQLException {
/*  62 */     return getLocalSqlMapSession().queryForPaginatedList(id, paramObject, pageSize);
/*     */   }
/*     */   
/*     */   public Map queryForMap(String id, Object paramObject, String keyProp) throws SQLException {
/*  66 */     return getLocalSqlMapSession().queryForMap(id, paramObject, keyProp);
/*     */   }
/*     */   
/*     */   public Map queryForMap(String id, Object paramObject, String keyProp, String valueProp) throws SQLException {
/*  70 */     return getLocalSqlMapSession().queryForMap(id, paramObject, keyProp, valueProp);
/*     */   }
/*     */   
/*     */   public void queryWithRowHandler(String id, Object paramObject, RowHandler rowHandler) throws SQLException {
/*  74 */     getLocalSqlMapSession().queryWithRowHandler(id, paramObject, rowHandler);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List queryForList(String id, Object parameterObject, RowHandler rowHandler) throws SQLException {
/*  83 */     return getLocalSqlMapSession().queryForList(id, parameterObject, rowHandler);
/*     */   }
/*     */   
/*     */   public void startTransaction() throws SQLException {
/*  87 */     getLocalSqlMapSession().startTransaction();
/*     */   }
/*     */   
/*     */   public void commitTransaction() throws SQLException {
/*  91 */     getLocalSqlMapSession().commitTransaction();
/*     */   }
/*     */   
/*     */   public void endTransaction() throws SQLException {
/*     */     try {
/*  96 */       getLocalSqlMapSession().endTransaction();
/*     */     } finally {
/*  98 */       getLocalSqlMapSession().close();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void startBatch() throws SQLException {
/* 103 */     getLocalSqlMapSession().startBatch();
/*     */   }
/*     */   
/*     */   public int executeBatch() throws SQLException {
/* 107 */     return getLocalSqlMapSession().executeBatch();
/*     */   }
/*     */   
/*     */   public void setUserConnection(Connection connection) throws SQLException {
/* 111 */     getLocalSqlMapSession().setUserConnection(connection);
/*     */   }
/*     */   
/*     */   public Connection getUserConnection() throws SQLException {
/* 115 */     return getLocalSqlMapSession().getUserConnection();
/*     */   }
/*     */   
/*     */   public DataSource getDataSource() {
/* 119 */     return getLocalSqlMapSession().getDataSource();
/*     */   }
/*     */   
/*     */   public MappedStatement getMappedStatement(String id) {
/* 123 */     return this.delegate.getMappedStatement(id);
/*     */   }
/*     */   
/*     */   public boolean isLazyLoadingEnabled() {
/* 127 */     return this.delegate.isLazyLoadingEnabled();
/*     */   }
/*     */   
/*     */   public boolean isEnhancementEnabled() {
/* 131 */     return this.delegate.isEnhancementEnabled();
/*     */   }
/*     */   
/*     */   public SqlExecutor getSqlExecutor() {
/* 135 */     return this.delegate.getSqlExecutor();
/*     */   }
/*     */   
/*     */   public SqlMapExecutorDelegate getDelegate() {
/* 139 */     return this.delegate;
/*     */   }
/*     */   
/*     */   public SqlMapSession openSession() {
/* 143 */     SqlMapSessionImpl sqlMapSession = getLocalSqlMapSession();
/* 144 */     sqlMapSession.open();
/* 145 */     return sqlMapSession;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SqlMapSession getSession() {
/* 154 */     log.warn("Use of a deprecated API detected.  SqlMapClient.getSession() is deprecated.  Use SqlMapClient.openSession() instead.");
/* 155 */     return openSession();
/*     */   }
/*     */   
/*     */   public void flushDataCache() {
/* 159 */     this.delegate.flushDataCache();
/*     */   }
/*     */   
/*     */   public void flushDataCache(String cacheId) {
/* 163 */     this.delegate.flushDataCache(cacheId);
/*     */   }
/*     */   
/*     */   private SqlMapSessionImpl getLocalSqlMapSession() {
/* 167 */     SqlMapSessionImpl sqlMapSession = this.localSqlMapSession.get();
/* 168 */     if (sqlMapSession == null || sqlMapSession.isClosed()) {
/* 169 */       sqlMapSession = new SqlMapSessionImpl(this);
/* 170 */       this.localSqlMapSession.set(sqlMapSession);
/*     */     } 
/* 172 */     return sqlMapSession;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/impl/SqlMapClientImpl.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */