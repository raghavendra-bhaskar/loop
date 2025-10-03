/*     */ package com.ibatis.sqlmap.engine.cache.memory;
/*     */ 
/*     */ import com.ibatis.sqlmap.engine.cache.CacheController;
/*     */ import com.ibatis.sqlmap.engine.cache.CacheModel;
/*     */ import java.lang.ref.SoftReference;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Properties;
/*     */ 
/*     */ 
/*     */ public class MemoryCacheController
/*     */   implements CacheController
/*     */ {
/*  15 */   private MemoryCacheLevel cacheLevel = MemoryCacheLevel.WEAK;
/*  16 */   private Map cache = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void configure(Properties props) {
/*  23 */     String refType = props.getProperty("reference-type");
/*  24 */     if (refType == null) {
/*  25 */       refType = props.getProperty("referenceType");
/*     */     }
/*  27 */     if (refType != null) {
/*  28 */       this.cacheLevel = MemoryCacheLevel.getByReferenceType(refType);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putObject(CacheModel cacheModel, Object key, Object value) {
/*  38 */     synchronized (this) {
/*  39 */       Object reference = null;
/*  40 */       if (this.cacheLevel.equals(MemoryCacheLevel.WEAK)) {
/*  41 */         reference = new WeakReference(value);
/*  42 */       } else if (this.cacheLevel.equals(MemoryCacheLevel.SOFT)) {
/*  43 */         reference = new SoftReference(value);
/*  44 */       } else if (this.cacheLevel.equals(MemoryCacheLevel.STRONG)) {
/*  45 */         reference = new StrongReference(value);
/*     */       } 
/*  47 */       this.cache.put(key, reference);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObject(CacheModel cacheModel, Object key) {
/*  57 */     synchronized (this) {
/*  58 */       Object value = null;
/*  59 */       Object ref = this.cache.get(key);
/*  60 */       if (ref != null) {
/*  61 */         if (ref instanceof StrongReference) {
/*  62 */           value = ((StrongReference)ref).get();
/*  63 */         } else if (ref instanceof SoftReference) {
/*  64 */           value = ((SoftReference)ref).get();
/*  65 */         } else if (ref instanceof WeakReference) {
/*  66 */           value = ((WeakReference)ref).get();
/*     */         } 
/*     */       }
/*  69 */       return value;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object removeObject(CacheModel cacheModel, Object key) {
/*  74 */     synchronized (this) {
/*  75 */       Object value = null;
/*  76 */       Object ref = this.cache.remove(key);
/*  77 */       if (ref != null) {
/*  78 */         if (ref instanceof StrongReference) {
/*  79 */           value = ((StrongReference)ref).get();
/*  80 */         } else if (ref instanceof SoftReference) {
/*  81 */           value = ((SoftReference)ref).get();
/*  82 */         } else if (ref instanceof WeakReference) {
/*  83 */           value = ((WeakReference)ref).get();
/*     */         } 
/*     */       }
/*  86 */       return value;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flush(CacheModel cacheModel) {
/*  95 */     synchronized (this) {
/*  96 */       this.cache.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static class StrongReference
/*     */   {
/*     */     private Object object;
/*     */ 
/*     */     
/*     */     public StrongReference(Object object) {
/* 107 */       this.object = object;
/*     */     }
/*     */     
/*     */     public Object get() {
/* 111 */       return this.object;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/memory/MemoryCacheController.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */