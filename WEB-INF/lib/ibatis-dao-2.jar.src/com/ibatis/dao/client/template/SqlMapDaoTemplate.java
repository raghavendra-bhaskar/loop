/*     */ package com.ibatis.dao.client.template;
/*     */ 
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.dao.client.DaoException;
/*     */ import com.ibatis.dao.client.DaoManager;
/*     */ import com.ibatis.dao.engine.transaction.sqlmap.SqlMapDaoTransaction;
/*     */ import com.ibatis.sqlmap.client.SqlMapExecutor;
/*     */ import com.ibatis.sqlmap.client.SqlMapTransactionManager;
/*     */ import com.ibatis.sqlmap.client.event.RowHandler;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public abstract class SqlMapDaoTemplate
/*     */   extends DaoTemplate
/*     */   implements SqlMapExecutor
/*     */ {
/*     */   public SqlMapDaoTemplate(DaoManager daoManager) {
/*  36 */     super(daoManager);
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
/*     */   protected SqlMapExecutor getSqlMapExecutor() {
/*  48 */     SqlMapDaoTransaction trans = (SqlMapDaoTransaction)this.daoManager.getTransaction(this);
/*  49 */     return (SqlMapExecutor)trans.getSqlMap();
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected SqlMapTransactionManager getSqlMapTransactionManager() {
/*  67 */     SqlMapDaoTransaction trans = (SqlMapDaoTransaction)this.daoManager.getTransaction(this);
/*  68 */     return (SqlMapTransactionManager)trans.getSqlMap();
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object insert(String id, Object parameterObject) {
/*     */     try {
/*  88 */       return getSqlMapExecutor().insert(id, parameterObject);
/*  89 */     } catch (SQLException e) {
/*  90 */       throw new DaoException("Failed to insert - id [" + id + "], parameterObject [" + parameterObject + "]. Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int update(String id, Object parameterObject) {
/*     */     try {
/* 110 */       return getSqlMapExecutor().update(id, parameterObject);
/* 111 */     } catch (SQLException e) {
/* 112 */       throw new DaoException("Failed to update - id [" + id + "] - parameterObject [" + parameterObject + "].  Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public int delete(String id, Object parameterObject) throws SQLException {
/*     */     try {
/* 131 */       return getSqlMapExecutor().delete(id, parameterObject);
/* 132 */     } catch (SQLException e) {
/* 133 */       throw new DaoException("Failed to delete - id [" + id + "] - parameterObject [" + parameterObject + "].  Cause: " + e, e);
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
/*     */ 
/*     */   
/*     */   public Object queryForObject(String id, Object parameterObject) {
/*     */     try {
/* 151 */       return getSqlMapExecutor().queryForObject(id, parameterObject);
/* 152 */     } catch (SQLException e) {
/* 153 */       throw new DaoException("Failed to execute queryForObject - id [" + id + "], parameterObject [" + parameterObject + "].  Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public Object queryForObject(String id, Object parameterObject, Object resultObject) {
/*     */     try {
/* 172 */       return getSqlMapExecutor().queryForObject(id, parameterObject, resultObject);
/* 173 */     } catch (SQLException e) {
/* 174 */       throw new DaoException("Failed to queryForObject - id [" + id + "], parameterObject [" + parameterObject + "].  Cause: " + e, e);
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
/*     */ 
/*     */   
/*     */   public List queryForList(String id, Object parameterObject) {
/*     */     try {
/* 192 */       return getSqlMapExecutor().queryForList(id, parameterObject);
/* 193 */     } catch (SQLException e) {
/* 194 */       throw new DaoException("Failed to queryForList - id [" + id + "], parameterObject [" + parameterObject + "].  Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List queryForList(String id, Object parameterObject, int skip, int max) {
/*     */     try {
/* 214 */       return getSqlMapExecutor().queryForList(id, parameterObject, skip, max);
/* 215 */     } catch (SQLException e) {
/* 216 */       throw new DaoException("Failed to queryForList - id [" + id + "], parameterObject [" + parameterObject + "], skip [" + skip + "], max [" + max + "].  Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void queryWithRowHandler(String id, Object parameterObject, RowHandler rowHandler) {
/*     */     try {
/* 240 */       getSqlMapExecutor().queryWithRowHandler(id, parameterObject, rowHandler);
/* 241 */     } catch (SQLException e) {
/* 242 */       throw new DaoException("Failed to queryForList - id [" + id + "], parameterObject [" + parameterObject + "], rowHandler [ " + rowHandler + "].  Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public PaginatedList queryForPaginatedList(String id, Object parameterObject, int pageSize) {
/*     */     try {
/* 261 */       return getSqlMapExecutor().queryForPaginatedList(id, parameterObject, pageSize);
/* 262 */     } catch (SQLException e) {
/* 263 */       throw new DaoException("Failed to queryForPaginatedList - id [" + id + "], parameterObject [" + parameterObject + "], pageSize [" + pageSize + "].  Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public Map queryForMap(String id, Object parameterObject, String keyProp) {
/*     */     try {
/* 282 */       return getSqlMapExecutor().queryForMap(id, parameterObject, keyProp);
/* 283 */     } catch (SQLException e) {
/* 284 */       throw new DaoException("Failed to queryForMap - id [" + id + "], parameterObject [" + parameterObject + "], keyProp [" + keyProp + "].  Cause: " + e, e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map queryForMap(String id, Object parameterObject, String keyProp, String valueProp) {
/*     */     try {
/* 304 */       return getSqlMapExecutor().queryForMap(id, parameterObject, keyProp, valueProp);
/* 305 */     } catch (SQLException e) {
/* 306 */       throw new DaoException("Failed to queryForMap - id [" + id + "], parameterObject [" + parameterObject + "], keyProp [" + keyProp + "], valueProp [" + valueProp + "].  Cause: " + e, e);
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
/*     */   public void startBatch() throws SQLException {
/*     */     try {
/* 321 */       getSqlMapExecutor().startBatch();
/* 322 */     } catch (SQLException e) {
/* 323 */       throw new DaoException("Failed to startBatch.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int executeBatch() throws SQLException {
/*     */     try {
/* 335 */       return getSqlMapExecutor().executeBatch();
/* 336 */     } catch (SQLException e) {
/* 337 */       throw new DaoException("Failed to executeBatch.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List queryForList(String id, Object parameterObject, RowHandler rowHandler) throws SQLException {
/* 345 */     throw new UnsupportedOperationException("This method is deprecated in the SQL Maps API.");
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/template/SqlMapDaoTemplate.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */