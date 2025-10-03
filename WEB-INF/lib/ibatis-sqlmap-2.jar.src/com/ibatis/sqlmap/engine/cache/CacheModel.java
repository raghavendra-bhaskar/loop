/*     */ package com.ibatis.sqlmap.engine.cache;
/*     */ 
/*     */ import com.ibatis.common.exception.NestedRuntimeException;
/*     */ import com.ibatis.common.resources.Resources;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.ExecuteListener;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.ObjectInputStream;
/*     */ import java.io.ObjectOutputStream;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.Properties;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ public class CacheModel
/*     */   implements ExecuteListener
/*     */ {
/*  21 */   private Object STATS_LOCK = new Object();
/*  22 */   private int requests = 0;
/*  23 */   private int hits = 0;
/*     */ 
/*     */   
/*     */   private static final long NO_FLUSH_INTERVAL = -99999L;
/*     */   
/*     */   private String id;
/*     */   
/*     */   private boolean readOnly;
/*     */   
/*     */   private boolean serialize;
/*     */   
/*     */   private long lastFlush;
/*     */   
/*     */   private long flushInterval;
/*     */   
/*     */   private long flushIntervalSeconds;
/*     */   
/*     */   private Set flushTriggerStatements;
/*     */   
/*     */   private CacheController controller;
/*     */   
/*     */   private String resource;
/*     */ 
/*     */   
/*     */   public CacheModel() {
/*  48 */     this.flushInterval = -99999L;
/*  49 */     this.flushIntervalSeconds = -99999L;
/*  50 */     this.lastFlush = System.currentTimeMillis();
/*  51 */     this.flushTriggerStatements = new HashSet();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/*  59 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setId(String id) {
/*  67 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isReadOnly() {
/*  75 */     return this.readOnly;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setReadOnly(boolean readOnly) {
/*  83 */     this.readOnly = readOnly;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isSerialize() {
/*  91 */     return this.serialize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSerialize(boolean serialize) {
/*  99 */     this.serialize = serialize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getResource() {
/* 107 */     return this.resource;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setResource(String resource) {
/* 115 */     this.resource = resource;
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
/*     */   public void setControllerClassName(String implementation) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
/* 127 */     Class clazz = Resources.classForName(implementation);
/* 128 */     this.controller = (CacheController)Resources.instantiate(clazz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getFlushInterval() {
/* 137 */     return this.flushInterval;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getFlushIntervalSeconds() {
/* 146 */     return this.flushIntervalSeconds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFlushInterval(long flushInterval) {
/* 155 */     this.flushInterval = flushInterval;
/* 156 */     this.flushIntervalSeconds = flushInterval / 1000L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addFlushTriggerStatement(String statementName) {
/* 166 */     this.flushTriggerStatements.add(statementName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator getFlushTriggerStatementNames() {
/* 175 */     return this.flushTriggerStatements.iterator();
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
/*     */   public void onExecuteStatement(MappedStatement statement) {
/* 189 */     flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getHitRatio() {
/* 198 */     return this.hits / this.requests;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void configure(Properties props) {
/* 207 */     this.controller.configure(props);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flush() {
/* 214 */     this.lastFlush = System.currentTimeMillis();
/* 215 */     this.controller.flush(this);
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
/*     */   public Object getObject(CacheKey key) {
/* 227 */     synchronized (this) {
/* 228 */       if (this.flushInterval != -99999L && System.currentTimeMillis() - this.lastFlush > this.flushInterval)
/*     */       {
/* 230 */         flush();
/*     */       }
/*     */     } 
/*     */     
/* 234 */     Object value = this.controller.getObject(this, key);
/*     */     
/* 236 */     if (this.serialize && !this.readOnly && value != null) {
/*     */       try {
/* 238 */         ByteArrayInputStream bis = new ByteArrayInputStream((byte[])value);
/* 239 */         ObjectInputStream ois = new ObjectInputStream(bis);
/* 240 */         value = ois.readObject();
/* 241 */         ois.close();
/* 242 */       } catch (Exception e) {
/* 243 */         throw new NestedRuntimeException("Error caching serializable object.  Be sure you're not attempting to use a serialized cache for an object that may be taking advantage of lazy loading.  Cause: " + e, e);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 249 */     synchronized (this.STATS_LOCK) {
/* 250 */       this.requests++;
/* 251 */       if (value != null) {
/* 252 */         this.hits++;
/*     */       }
/*     */     } 
/*     */     
/* 256 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putObject(CacheKey key, Object value) {
/* 266 */     if (this.serialize && !this.readOnly && value != null) {
/*     */       try {
/* 268 */         ByteArrayOutputStream bos = new ByteArrayOutputStream();
/* 269 */         ObjectOutputStream oos = new ObjectOutputStream(bos);
/* 270 */         oos.writeObject(value);
/* 271 */         oos.flush();
/* 272 */         oos.close();
/* 273 */         value = bos.toByteArray();
/* 274 */       } catch (IOException e) {
/* 275 */         throw new NestedRuntimeException("Error caching serializable object.  Cause: " + e, e);
/*     */       } 
/*     */     }
/* 278 */     this.controller.putObject(this, key, value);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/cache/CacheModel.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */