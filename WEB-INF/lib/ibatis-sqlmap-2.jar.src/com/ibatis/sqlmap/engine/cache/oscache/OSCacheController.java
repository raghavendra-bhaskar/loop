/*    */ package com.ibatis.sqlmap.engine.cache.oscache;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.cache.CacheController;
/*    */ import com.ibatis.sqlmap.engine.cache.CacheModel;
/*    */ import com.opensymphony.oscache.base.NeedsRefreshException;
/*    */ import com.opensymphony.oscache.general.GeneralCacheAdministrator;
/*    */ import java.util.Properties;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OSCacheController
/*    */   implements CacheController
/*    */ {
/* 20 */   private static final GeneralCacheAdministrator CACHE = new GeneralCacheAdministrator();
/*    */   
/*    */   public void flush(CacheModel cacheModel) {
/* 23 */     synchronized (cacheModel) {
/* 24 */       CACHE.flushGroup(cacheModel.getId());
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object getObject(CacheModel cacheModel, Object key) {
/* 29 */     String keyString = key.toString();
/*    */     try {
/* 31 */       synchronized (cacheModel) {
/* 32 */         int refreshPeriod = (int)cacheModel.getFlushIntervalSeconds();
/* 33 */         return CACHE.getFromCache(keyString, refreshPeriod);
/*    */       } 
/* 35 */     } catch (NeedsRefreshException e) {
/* 36 */       CACHE.cancelUpdate(keyString);
/* 37 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public synchronized Object removeObject(CacheModel cacheModel, Object key) {
/*    */     Object result;
/* 43 */     String keyString = key.toString();
/*    */     try {
/* 45 */       synchronized (cacheModel) {
/* 46 */         int refreshPeriod = (int)cacheModel.getFlushIntervalSeconds();
/* 47 */         Object value = CACHE.getFromCache(keyString, refreshPeriod);
/* 48 */         if (value != null) {
/* 49 */           CACHE.flushEntry(keyString);
/*    */         }
/* 51 */         result = value;
/*    */       } 
/* 53 */     } catch (NeedsRefreshException e) {
/*    */       try {
/* 55 */         CACHE.flushEntry(keyString);
/*    */       } finally {
/* 57 */         CACHE.cancelUpdate(keyString);
/* 58 */         result = null;
/*    */       } 
/*    */     } 
/* 61 */     return result;
/*    */   }
/*    */   
/*    */   public void putObject(CacheModel cacheModel, Object key, Object object) {
/* 65 */     String keyString = key.toString();
/* 66 */     synchronized (cacheModel) {
/* 67 */       CACHE.putInCache(keyString, object, new String[] { cacheModel.getId() });
/*    */     } 
/*    */   }
/*    */   
/*    */   public void configure(Properties props) {}
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/oscache/OSCacheController.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */