/*    */ package com.ibatis.sqlmap.engine.cache.fifo;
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
/*    */ public class FifoCacheController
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
/* 67 */       return this.cache.get(key);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object removeObject(CacheModel cacheModel, Object key) {
/* 72 */     synchronized (this) {
/* 73 */       return this.cache.remove(key);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void flush(CacheModel cacheModel) {
/* 82 */     synchronized (this) {
/* 83 */       this.cache.clear();
/* 84 */       this.keyList.clear();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/fifo/FifoCacheController.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */