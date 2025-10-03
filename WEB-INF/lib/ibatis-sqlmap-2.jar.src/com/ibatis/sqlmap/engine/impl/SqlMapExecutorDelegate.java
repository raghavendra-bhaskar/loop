/*     */ package com.ibatis.sqlmap.engine.impl;
/*     */ 
/*     */ import com.ibatis.common.beans.Probe;
/*     */ import com.ibatis.common.beans.ProbeFactory;
/*     */ import com.ibatis.common.jdbc.exception.NestedSQLException;
/*     */ import com.ibatis.common.jdbc.logging.ConnectionLogProxy;
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.common.util.ThrottledPool;
/*     */ import com.ibatis.sqlmap.client.SqlMapException;
/*     */ import com.ibatis.sqlmap.client.event.RowHandler;
/*     */ import com.ibatis.sqlmap.engine.cache.CacheKey;
/*     */ import com.ibatis.sqlmap.engine.cache.CacheModel;
/*     */ import com.ibatis.sqlmap.engine.execution.SqlExecutor;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.InsertStatement;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.PaginatedDataList;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.SelectKeyStatement;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import com.ibatis.sqlmap.engine.scope.SessionScope;
/*     */ import com.ibatis.sqlmap.engine.transaction.Transaction;
/*     */ import com.ibatis.sqlmap.engine.transaction.TransactionException;
/*     */ import com.ibatis.sqlmap.engine.transaction.TransactionManager;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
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
/*     */ 
/*     */ public class SqlMapExecutorDelegate
/*     */ {
/*  43 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*     */   
/*     */   public static final int DEFAULT_MAX_REQUESTS = 512;
/*     */   
/*     */   public static final int DEFAULT_MAX_SESSIONS = 128;
/*     */   public static final int DEFAULT_MAX_TRANSACTIONS = 32;
/*  49 */   private static final Log log = LogFactory.getLog(SqlMapExecutorDelegate.class);
/*     */   
/*     */   private boolean lazyLoadingEnabled;
/*     */   
/*     */   private boolean cacheModelsEnabled;
/*     */   private boolean enhancementEnabled;
/*  55 */   private int maxRequests = 512;
/*  56 */   private int maxSessions = 128;
/*  57 */   private int maxTransactions = 32;
/*     */   
/*     */   private TransactionManager txManager;
/*     */   
/*  61 */   private HashMap mappedStatements = new HashMap();
/*  62 */   private HashMap cacheModels = new HashMap();
/*  63 */   private HashMap resultMaps = new HashMap();
/*  64 */   private HashMap parameterMaps = new HashMap();
/*     */   
/*  66 */   private ThrottledPool requestPool = new ThrottledPool(RequestScope.class, 512);
/*  67 */   private ThrottledPool sessionPool = new ThrottledPool(SessionScope.class, 128);
/*     */   
/*  69 */   private SqlExecutor sqlExecutor = new SqlExecutor();
/*     */   
/*     */   public boolean isLazyLoadingEnabled() {
/*  72 */     return this.lazyLoadingEnabled;
/*     */   }
/*     */   
/*     */   public void setLazyLoadingEnabled(boolean lazyLoadingEnabled) {
/*  76 */     this.lazyLoadingEnabled = lazyLoadingEnabled;
/*     */   }
/*     */   
/*     */   public boolean isCacheModelsEnabled() {
/*  80 */     return this.cacheModelsEnabled;
/*     */   }
/*     */   
/*     */   public void setCacheModelsEnabled(boolean cacheModelsEnabled) {
/*  84 */     this.cacheModelsEnabled = cacheModelsEnabled;
/*     */   }
/*     */   
/*     */   public boolean isEnhancementEnabled() {
/*  88 */     return this.enhancementEnabled;
/*     */   }
/*     */   
/*     */   public void setEnhancementEnabled(boolean enhancementEnabled) {
/*  92 */     this.enhancementEnabled = enhancementEnabled;
/*     */   }
/*     */   
/*     */   public int getMaxRequests() {
/*  96 */     return this.maxRequests;
/*     */   }
/*     */   
/*     */   public void setMaxRequests(int maxRequests) {
/* 100 */     this.maxRequests = maxRequests;
/* 101 */     this.requestPool = new ThrottledPool(RequestScope.class, maxRequests);
/*     */   }
/*     */   
/*     */   public int getMaxSessions() {
/* 105 */     return this.maxSessions;
/*     */   }
/*     */   
/*     */   public void setMaxSessions(int maxSessions) {
/* 109 */     this.maxSessions = maxSessions;
/* 110 */     this.sessionPool = new ThrottledPool(SessionScope.class, maxSessions);
/*     */   }
/*     */   
/*     */   public int getMaxTransactions() {
/* 114 */     return this.maxTransactions;
/*     */   }
/*     */   
/*     */   public void setMaxTransactions(int maxTransactions) {
/* 118 */     this.maxTransactions = maxTransactions;
/*     */   }
/*     */   
/*     */   public TransactionManager getTxManager() {
/* 122 */     return this.txManager;
/*     */   }
/*     */   
/*     */   public void setTxManager(TransactionManager txManager) {
/* 126 */     this.txManager = txManager;
/*     */   }
/*     */   
/*     */   public void addMappedStatement(MappedStatement ms) {
/* 130 */     ms.setBaseCacheKey(hashCode());
/* 131 */     this.mappedStatements.put(ms.getId(), ms);
/*     */   }
/*     */   
/*     */   public Iterator getMappedStatementNames() {
/* 135 */     return this.mappedStatements.keySet().iterator();
/*     */   }
/*     */   
/*     */   public MappedStatement getMappedStatement(String id) {
/* 139 */     MappedStatement ms = (MappedStatement)this.mappedStatements.get(id);
/* 140 */     if (ms == null) {
/* 141 */       throw new SqlMapException("There is no statement named " + id + " in this SqlMap.");
/*     */     }
/* 143 */     return ms;
/*     */   }
/*     */   
/*     */   public void addCacheModel(CacheModel model) {
/* 147 */     this.cacheModels.put(model.getId(), model);
/*     */   }
/*     */   
/*     */   public Iterator getCacheModelNames() {
/* 151 */     return this.cacheModels.keySet().iterator();
/*     */   }
/*     */   
/*     */   public CacheModel getCacheModel(String id) {
/* 155 */     CacheModel model = (CacheModel)this.cacheModels.get(id);
/* 156 */     if (model == null) {
/* 157 */       throw new SqlMapException("There is no cache model named " + id + " in this SqlMap.");
/*     */     }
/* 159 */     return model;
/*     */   }
/*     */   
/*     */   public void addResultMap(ResultMap map) {
/* 163 */     this.resultMaps.put(map.getId(), map);
/*     */   }
/*     */   
/*     */   public Iterator getResultMapNames() {
/* 167 */     return this.resultMaps.keySet().iterator();
/*     */   }
/*     */   
/*     */   public ResultMap getResultMap(String id) {
/* 171 */     ResultMap map = (ResultMap)this.resultMaps.get(id);
/* 172 */     if (map == null) {
/* 173 */       throw new SqlMapException("There is no result map named " + id + " in this SqlMap.");
/*     */     }
/* 175 */     return map;
/*     */   }
/*     */   
/*     */   public void addParameterMap(ParameterMap map) {
/* 179 */     this.parameterMaps.put(map.getId(), map);
/*     */   }
/*     */   
/*     */   public Iterator getParameterMapNames() {
/* 183 */     return this.parameterMaps.keySet().iterator();
/*     */   }
/*     */   
/*     */   public ParameterMap getParameterMap(String id) {
/* 187 */     ParameterMap map = (ParameterMap)this.parameterMaps.get(id);
/* 188 */     if (map == null) {
/* 189 */       throw new SqlMapException("There is no parameter map named " + id + " in this SqlMap.");
/*     */     }
/* 191 */     return map;
/*     */   }
/*     */   
/*     */   public void flushDataCache() {
/* 195 */     Iterator models = this.cacheModels.values().iterator();
/* 196 */     while (models.hasNext()) {
/* 197 */       ((CacheModel)models.next()).flush();
/*     */     }
/*     */   }
/*     */   
/*     */   public void flushDataCache(String id) {
/* 202 */     CacheModel model = getCacheModel(id);
/* 203 */     if (model != null) {
/* 204 */       model.flush();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Object insert(SessionScope session, String id, Object param) throws SQLException {
/* 210 */     Object generatedKey = null;
/*     */     
/* 212 */     MappedStatement ms = getMappedStatement(id);
/* 213 */     Connection conn = getConnection(session);
/* 214 */     boolean autoStart = (conn == null);
/*     */     
/*     */     try {
/* 217 */       conn = autoStartTransaction(session, autoStart, conn);
/*     */       
/* 219 */       SelectKeyStatement selectKeyStatement = null;
/* 220 */       if (ms instanceof InsertStatement) {
/* 221 */         selectKeyStatement = ((InsertStatement)ms).getSelectKeyStatement();
/*     */       }
/*     */       
/* 224 */       if (selectKeyStatement != null && !selectKeyStatement.isAfter()) {
/* 225 */         generatedKey = executeSelectKey(session, conn, ms, param);
/*     */       }
/*     */       
/* 228 */       RequestScope request = popRequest(session, ms);
/*     */       try {
/* 230 */         ms.executeUpdate(request, conn, param);
/*     */       } finally {
/* 232 */         pushRequest(request);
/*     */       } 
/*     */       
/* 235 */       if (selectKeyStatement != null && selectKeyStatement.isAfter()) {
/* 236 */         generatedKey = executeSelectKey(session, conn, ms, param);
/*     */       }
/*     */       
/* 239 */       autoCommitTransaction(session, autoStart);
/*     */     } finally {
/* 241 */       autoStopTransaction(session, autoStart);
/*     */     } 
/*     */     
/* 244 */     return generatedKey;
/*     */   }
/*     */   
/*     */   private Object executeSelectKey(SessionScope session, Connection conn, MappedStatement ms, Object param) throws SQLException {
/* 248 */     Object generatedKey = null;
/*     */     
/* 250 */     InsertStatement insert = (InsertStatement)ms;
/* 251 */     SelectKeyStatement selectKeyStatement = insert.getSelectKeyStatement();
/* 252 */     if (selectKeyStatement != null) {
/* 253 */       RequestScope request = popRequest(session, (MappedStatement)selectKeyStatement);
/*     */       try {
/* 255 */         generatedKey = selectKeyStatement.executeQueryForObject(request, conn, param, null);
/* 256 */         String keyProp = selectKeyStatement.getKeyProperty();
/* 257 */         if (keyProp != null) {
/* 258 */           PROBE.setObject(param, keyProp, generatedKey);
/*     */         }
/*     */       } finally {
/* 261 */         pushRequest(request);
/*     */       } 
/*     */     } 
/* 264 */     return generatedKey;
/*     */   }
/*     */   
/*     */   public int update(SessionScope session, String id, Object param) throws SQLException {
/* 268 */     int rows = 0;
/*     */     
/* 270 */     MappedStatement ms = getMappedStatement(id);
/* 271 */     Connection conn = getConnection(session);
/* 272 */     boolean autoStart = (conn == null);
/*     */     
/*     */     try {
/* 275 */       conn = autoStartTransaction(session, autoStart, conn);
/*     */       
/* 277 */       RequestScope request = popRequest(session, ms);
/*     */       try {
/* 279 */         rows = ms.executeUpdate(request, conn, param);
/*     */       } finally {
/* 281 */         pushRequest(request);
/*     */       } 
/*     */       
/* 284 */       autoCommitTransaction(session, autoStart);
/*     */     } finally {
/* 286 */       autoStopTransaction(session, autoStart);
/*     */     } 
/*     */     
/* 289 */     return rows;
/*     */   }
/*     */   
/*     */   public int delete(SessionScope session, String id, Object param) throws SQLException {
/* 293 */     return update(session, id, param);
/*     */   }
/*     */   
/*     */   public Object queryForObject(SessionScope session, String id, Object paramObject) throws SQLException {
/* 297 */     return queryForObject(session, id, paramObject, null);
/*     */   }
/*     */   
/*     */   public Object queryForObject(SessionScope session, String id, Object paramObject, Object resultObject) throws SQLException {
/* 301 */     Object object = null;
/*     */     
/* 303 */     MappedStatement ms = getMappedStatement(id);
/* 304 */     Connection conn = getConnection(session);
/* 305 */     boolean autoStart = (conn == null);
/*     */     
/*     */     try {
/* 308 */       conn = autoStartTransaction(session, autoStart, conn);
/*     */       
/* 310 */       RequestScope request = popRequest(session, ms);
/*     */       try {
/* 312 */         object = ms.executeQueryForObject(request, conn, paramObject, resultObject);
/*     */       } finally {
/* 314 */         pushRequest(request);
/*     */       } 
/*     */       
/* 317 */       autoCommitTransaction(session, autoStart);
/*     */     } finally {
/* 319 */       autoStopTransaction(session, autoStart);
/*     */     } 
/*     */     
/* 322 */     return object;
/*     */   }
/*     */   
/*     */   public List queryForList(SessionScope session, String id, Object paramObject) throws SQLException {
/* 326 */     return queryForList(session, id, paramObject, 0, -999999);
/*     */   }
/*     */   
/*     */   public List queryForList(SessionScope session, String id, Object paramObject, int skip, int max) throws SQLException {
/* 330 */     List list = null;
/*     */     
/* 332 */     MappedStatement ms = getMappedStatement(id);
/* 333 */     Connection conn = getConnection(session);
/* 334 */     boolean autoStart = (conn == null);
/*     */     
/*     */     try {
/* 337 */       conn = autoStartTransaction(session, autoStart, conn);
/*     */       
/* 339 */       RequestScope request = popRequest(session, ms);
/*     */       try {
/* 341 */         list = ms.executeQueryForList(request, conn, paramObject, skip, max);
/*     */       } finally {
/* 343 */         pushRequest(request);
/*     */       } 
/*     */       
/* 346 */       autoCommitTransaction(session, autoStart);
/*     */     } finally {
/* 348 */       autoStopTransaction(session, autoStart);
/*     */     } 
/*     */     
/* 351 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void queryWithRowHandler(SessionScope session, String id, Object paramObject, RowHandler rowHandler) throws SQLException {
/* 356 */     MappedStatement ms = getMappedStatement(id);
/* 357 */     Connection conn = getConnection(session);
/* 358 */     boolean autoStart = (conn == null);
/*     */     
/*     */     try {
/* 361 */       conn = autoStartTransaction(session, autoStart, conn);
/*     */       
/* 363 */       RequestScope request = popRequest(session, ms);
/*     */       try {
/* 365 */         ms.executeQueryWithRowHandler(request, conn, paramObject, rowHandler);
/*     */       } finally {
/* 367 */         pushRequest(request);
/*     */       } 
/*     */       
/* 370 */       autoCommitTransaction(session, autoStart);
/*     */     } finally {
/* 372 */       autoStopTransaction(session, autoStart);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public PaginatedList queryForPaginatedList(SessionScope session, String id, Object paramObject, int pageSize) throws SQLException {
/* 378 */     return (PaginatedList)new PaginatedDataList(session.getSqlMapExecutor(), id, paramObject, pageSize);
/*     */   }
/*     */   
/*     */   public Map queryForMap(SessionScope session, String id, Object paramObject, String keyProp) throws SQLException {
/* 382 */     return queryForMap(session, id, paramObject, keyProp, null);
/*     */   }
/*     */   
/*     */   public Map queryForMap(SessionScope session, String id, Object paramObject, String keyProp, String valueProp) throws SQLException {
/* 386 */     Map map = new HashMap();
/*     */     
/* 388 */     List list = queryForList(session, id, paramObject);
/*     */     
/* 390 */     for (int i = 0, n = list.size(); i < n; i++) {
/* 391 */       Object object = list.get(i);
/* 392 */       Object key = PROBE.getObject(object, keyProp);
/* 393 */       Object value = null;
/* 394 */       if (valueProp == null) {
/* 395 */         value = object;
/*     */       } else {
/* 397 */         value = PROBE.getObject(object, valueProp);
/*     */       } 
/* 399 */       map.put(key, value);
/*     */     } 
/*     */     
/* 402 */     return map;
/*     */   }
/*     */ 
/*     */   
/*     */   public void startTransaction(SessionScope session) throws SQLException {
/*     */     try {
/* 408 */       this.txManager.begin(session);
/* 409 */     } catch (TransactionException e) {
/* 410 */       throw new NestedSQLException("Could not start transaction.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void commitTransaction(SessionScope session) throws SQLException {
/*     */     try {
/* 417 */       if (session.isInBatch()) {
/* 418 */         executeBatch(session);
/*     */       }
/* 420 */       this.sqlExecutor.cleanup(session);
/* 421 */       this.txManager.commit(session);
/* 422 */     } catch (TransactionException e) {
/* 423 */       throw new NestedSQLException("Could not commit transaction.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void endTransaction(SessionScope session) throws SQLException {
/*     */     try {
/*     */       try {
/* 430 */         this.sqlExecutor.cleanup(session);
/*     */       } finally {
/* 432 */         this.txManager.end(session);
/*     */       } 
/* 434 */     } catch (TransactionException e) {
/* 435 */       throw new NestedSQLException("Error while ending transaction.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void startBatch(SessionScope session) throws SQLException {
/* 440 */     session.setInBatch(true);
/*     */   }
/*     */   
/*     */   public int executeBatch(SessionScope session) throws SQLException {
/* 444 */     session.setInBatch(false);
/* 445 */     return this.sqlExecutor.executeBatch(session);
/*     */   }
/*     */   
/*     */   public Connection getUserConnection(SessionScope session) {
/* 449 */     return session.getUserConnection();
/*     */   }
/*     */   
/*     */   public void setUserConnection(SessionScope session, Connection userConnection) {
/* 453 */     session.setUserConnection(userConnection);
/*     */   }
/*     */   
/*     */   public DataSource getDataSource() {
/* 457 */     DataSource ds = null;
/* 458 */     if (this.txManager != null) {
/* 459 */       ds = this.txManager.getDataSource();
/*     */     }
/* 461 */     return ds;
/*     */   }
/*     */   
/*     */   public SqlExecutor getSqlExecutor() {
/* 465 */     return this.sqlExecutor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Connection getConnection(SessionScope session) throws SQLException {
/* 471 */     Connection connection = session.getUserConnection();
/* 472 */     if (connection == null) {
/*     */       try {
/* 474 */         Transaction trans = session.getTransaction();
/* 475 */         if (trans != null) {
/* 476 */           connection = trans.getConnection();
/*     */         }
/* 478 */       } catch (TransactionException e) {
/* 479 */         throw new NestedSQLException("Could not get connection.  Cause: " + e, e);
/*     */       } 
/*     */     }
/*     */     
/* 483 */     return connection;
/*     */   }
/*     */   
/*     */   private void autoStopTransaction(SessionScope session, boolean autoStart) throws SQLException {
/* 487 */     if (autoStart) {
/* 488 */       session.getSqlMapTxMgr().endTransaction();
/*     */     }
/*     */   }
/*     */   
/*     */   private void autoCommitTransaction(SessionScope session, boolean autoStart) throws SQLException {
/* 493 */     if (autoStart) {
/* 494 */       session.getSqlMapTxMgr().commitTransaction();
/*     */     }
/*     */   }
/*     */   
/*     */   private Connection autoStartTransaction(SessionScope session, boolean autoStart, Connection conn) throws SQLException {
/* 499 */     Connection connection = conn;
/* 500 */     if (autoStart) {
/* 501 */       session.getSqlMapTxMgr().startTransaction();
/* 502 */       connection = getConnection(session);
/*     */     } 
/* 504 */     if (connection != null && log.isDebugEnabled()) {
/* 505 */       connection = ConnectionLogProxy.newInstance(connection);
/*     */     }
/* 507 */     return connection;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 511 */     return (this == obj);
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 515 */     CacheKey key = new CacheKey();
/* 516 */     if (this.txManager != null) {
/* 517 */       key.update(this.txManager);
/* 518 */       if (this.txManager.getDataSource() != null) {
/* 519 */         key.update(this.txManager.getDataSource());
/*     */       }
/*     */     } 
/* 522 */     key.update(System.identityHashCode(this));
/* 523 */     return key.hashCode();
/*     */   }
/*     */   
/*     */   protected RequestScope popRequest(SessionScope session, MappedStatement mappedStatement) {
/* 527 */     RequestScope request = (RequestScope)this.requestPool.pop();
/* 528 */     request.setSession(session);
/* 529 */     mappedStatement.initRequest(request);
/* 530 */     return request;
/*     */   }
/*     */   
/*     */   protected void pushRequest(RequestScope request) {
/* 534 */     request.reset();
/* 535 */     this.requestPool.push(request);
/*     */   }
/*     */   
/*     */   protected SessionScope popSession() {
/* 539 */     return (SessionScope)this.sessionPool.pop();
/*     */   }
/*     */   
/*     */   protected void pushSession(SessionScope session) {
/* 543 */     session.reset();
/* 544 */     this.sessionPool.push(session);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/impl/SqlMapExecutorDelegate.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */