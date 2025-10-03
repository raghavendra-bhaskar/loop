/*    */ package com.ibatis.sqlmap.engine.cache.lru;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.cache.CacheController;
/*    */ import com.ibatis.sqlmap.engine.cache.CacheModel;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LruCacheController
/*    */   implements CacheController
/*    */ {
/* 25 */   private int cacheSize = 100;
/* 26 */   private Map cache = new HashMap();
/* 27 */   private List keyList = new ArrayList();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void configure(Properties props) {
/* 35 */     String size = props.getProperty("cache-size");
/* 36 */     if (size == null) {
/* 37 */       size = props.getProperty("size");
/*    */     }
/* 39 */     if (size != null) {
/* 40 */       this.cacheSize = Integer.parseInt(size);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void putObject(CacheModel cacheModel, Object key, Object value) {
/* 50 */     synchronized (this) {
/* 51 */       this.cache.put(key, value);
/* 52 */       this.keyList.add(key);
/* 53 */       if (this.keyList.size() > this.cacheSize) {
/* 54 */         Object oldestKey = this.keyList.remove(0);
/* 55 */         this.cache.remove(oldestKey);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getObject(CacheModel cacheModel, Object key) {
/* 66 */     synchronized (this) {
/* 67 */       this.keyList.remove(key);
/* 68 */       this.keyList.add(key);
/* 69 */       return this.cache.get(key);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object removeObject(CacheModel cacheModel, Object key) {
/* 74 */     synchronized (this) {
/* 75 */       this.keyList.remove(key);
/* 76 */       this.keyList.add(key);
/* 77 */       return this.cache.remove(key);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void flush(CacheModel cacheModel) {
/* 86 */     synchronized (this) {
/* 87 */       this.cache.clear();
/* 88 */       this.keyList.clear();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/lru/LruCacheController.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */