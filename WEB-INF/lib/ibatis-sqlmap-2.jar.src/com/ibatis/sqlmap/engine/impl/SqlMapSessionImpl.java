/*     */ package com.ibatis.sqlmap.engine.impl;
/*     */ 
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.sqlmap.client.SqlMapExecutor;
/*     */ import com.ibatis.sqlmap.client.SqlMapSession;
/*     */ import com.ibatis.sqlmap.client.SqlMapTransactionManager;
/*     */ import com.ibatis.sqlmap.client.event.RowHandler;
/*     */ import com.ibatis.sqlmap.engine.execution.SqlExecutor;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;
/*     */ import com.ibatis.sqlmap.engine.scope.SessionScope;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.sql.DataSource;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SqlMapSessionImpl
/*     */   implements SqlMapSession
/*     */ {
/*  26 */   private static final Log log = LogFactory.getLog(SqlMapSessionImpl.class);
/*     */   
/*     */   public SqlMapExecutorDelegate delegate;
/*     */   public SessionScope session;
/*     */   public boolean closed;
/*     */   
/*     */   public SqlMapSessionImpl(ExtendedSqlMapClient client) {
/*  33 */     this.delegate = client.getDelegate();
/*  34 */     this.session = this.delegate.popSession();
/*  35 */     this.session.setSqlMapClient(client);
/*  36 */     this.session.setSqlMapExecutor((SqlMapExecutor)client);
/*  37 */     this.session.setSqlMapTxMgr((SqlMapTransactionManager)client);
/*  38 */     this.closed = false;
/*     */   }
/*     */   
/*     */   public void open() {
/*  42 */     this.session.setSqlMapTxMgr((SqlMapTransactionManager)this);
/*     */   }
/*     */   
/*     */   public boolean isClosed() {
/*  46 */     return this.closed;
/*     */   }
/*     */   
/*     */   public void close() {
/*  50 */     if (this.delegate != null && this.session != null) this.delegate.pushSession(this.session); 
/*  51 */     if (this.session != null) this.session = null; 
/*  52 */     if (this.delegate != null) this.delegate = null; 
/*  53 */     if (!this.closed) this.closed = true; 
/*     */   }
/*     */   
/*     */   public Object insert(String id, Object param) throws SQLException {
/*  57 */     return this.delegate.insert(this.session, id, param);
/*     */   }
/*     */   
/*     */   public int update(String id, Object param) throws SQLException {
/*  61 */     return this.delegate.update(this.session, id, param);
/*     */   }
/*     */   
/*     */   public int delete(String id, Object param) throws SQLException {
/*  65 */     return this.delegate.delete(this.session, id, param);
/*     */   }
/*     */   
/*     */   public Object queryForObject(String id, Object paramObject) throws SQLException {
/*  69 */     return this.delegate.queryForObject(this.session, id, paramObject);
/*     */   }
/*     */   
/*     */   public Object queryForObject(String id, Object paramObject, Object resultObject) throws SQLException {
/*  73 */     return this.delegate.queryForObject(this.session, id, paramObject, resultObject);
/*     */   }
/*     */   
/*     */   public List queryForList(String id, Object paramObject) throws SQLException {
/*  77 */     return this.delegate.queryForList(this.session, id, paramObject);
/*     */   }
/*     */   
/*     */   public List queryForList(String id, Object paramObject, int skip, int max) throws SQLException {
/*  81 */     return this.delegate.queryForList(this.session, id, paramObject, skip, max);
/*     */   }
/*     */   
/*     */   public PaginatedList queryForPaginatedList(String id, Object paramObject, int pageSize) throws SQLException {
/*  85 */     return this.delegate.queryForPaginatedList(this.session, id, paramObject, pageSize);
/*     */   }
/*     */   
/*     */   public Map queryForMap(String id, Object paramObject, String keyProp) throws SQLException {
/*  89 */     return this.delegate.queryForMap(this.session, id, paramObject, keyProp);
/*     */   }
/*     */   
/*     */   public Map queryForMap(String id, Object paramObject, String keyProp, String valueProp) throws SQLException {
/*  93 */     return this.delegate.queryForMap(this.session, id, paramObject, keyProp, valueProp);
/*     */   }
/*     */   
/*     */   public void queryWithRowHandler(String id, Object paramObject, RowHandler rowHandler) throws SQLException {
/*  97 */     this.delegate.queryWithRowHandler(this.session, id, paramObject, rowHandler);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List queryForList(String id, Object parameterObject, RowHandler rowHandler) throws SQLException {
/* 106 */     log.warn("Use of a deprecated API detected.  The method SqlMapExecutor.queryForList(String,Object,RowHandler) is deprecated.  Use SqlMapExecutor.queryWithRowHandler(String,Object,RowHandler) instead.");
/* 107 */     DeprecatedRowHandlerAdapter adapter = new DeprecatedRowHandlerAdapter(rowHandler);
/* 108 */     this.delegate.queryWithRowHandler(this.session, id, parameterObject, adapter);
/* 109 */     return adapter.getList();
/*     */   }
/*     */   
/*     */   public void startTransaction() throws SQLException {
/* 113 */     this.delegate.startTransaction(this.session);
/*     */   }
/*     */   
/*     */   public void commitTransaction() throws SQLException {
/* 117 */     this.delegate.commitTransaction(this.session);
/*     */   }
/*     */   
/*     */   public void endTransaction() throws SQLException {
/* 121 */     this.delegate.endTransaction(this.session);
/*     */   }
/*     */   
/*     */   public void startBatch() throws SQLException {
/* 125 */     this.delegate.startBatch(this.session);
/*     */   }
/*     */   
/*     */   public int executeBatch() throws SQLException {
/* 129 */     return this.delegate.executeBatch(this.session);
/*     */   }
/*     */   
/*     */   public void setUserConnection(Connection connection) throws SQLException {
/* 133 */     this.delegate.setUserConnection(this.session, connection);
/*     */   }
/*     */   
/*     */   public Connection getUserConnection() throws SQLException {
/* 137 */     return this.delegate.getUserConnection(this.session);
/*     */   }
/*     */   
/*     */   public DataSource getDataSource() {
/* 141 */     return this.delegate.getDataSource();
/*     */   }
/*     */   
/*     */   public MappedStatement getMappedStatement(String id) {
/* 145 */     return this.delegate.getMappedStatement(id);
/*     */   }
/*     */   
/*     */   public boolean isLazyLoadingEnabled() {
/* 149 */     return this.delegate.isLazyLoadingEnabled();
/*     */   }
/*     */   
/*     */   public boolean isEnhancementEnabled() {
/* 153 */     return this.delegate.isEnhancementEnabled();
/*     */   }
/*     */   
/*     */   public SqlExecutor getSqlExecutor() {
/* 157 */     return this.delegate.getSqlExecutor();
/*     */   }
/*     */   
/*     */   public SqlMapExecutorDelegate getDelegate() {
/* 161 */     return this.delegate;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class DeprecatedRowHandlerAdapter
/*     */     implements RowHandler
/*     */   {
/*     */     private RowHandler rowHandler;
/*     */     
/*     */     private List list;
/*     */ 
/*     */     
/*     */     public DeprecatedRowHandlerAdapter(RowHandler rowHandler) {
/* 175 */       this.rowHandler = rowHandler;
/* 176 */       this.list = new ArrayList();
/*     */     }
/*     */     
/*     */     public void handleRow(Object valueObject) {
/* 180 */       handleRow(valueObject, this.list);
/*     */     }
/*     */     
/*     */     public void handleRow(Object valueObject, List list) {
/* 184 */       SqlMapSessionImpl.log.warn("Use of a deprecated API detected.  The method RowHandler.handleRow(Object, List) is deprecated.  Use RowHandler.handleRow(Object) instead.");
/* 185 */       this.rowHandler.handleRow(valueObject, list);
/*     */     }
/*     */     
/*     */     public List getList() {
/* 189 */       return this.list;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/impl/SqlMapSessionImpl.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */