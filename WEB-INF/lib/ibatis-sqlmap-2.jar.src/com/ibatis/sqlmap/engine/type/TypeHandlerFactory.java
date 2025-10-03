/*     */ package com.ibatis.sqlmap.engine.type;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Date;
/*     */ import java.sql.Time;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class TypeHandlerFactory
/*     */ {
/*  13 */   private static final Map TYPE_HANDLER_MAP = new HashMap();
/*  14 */   private static final TypeHandler UNKNOWN_TYPE_HANDLER = new UnknownTypeHandler();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Class array$B;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  26 */     TypeHandler handler = new BooleanTypeHandler();
/*  27 */     put(Boolean.class, handler);
/*  28 */     put(boolean.class, handler);
/*     */     
/*  30 */     handler = new ByteTypeHandler();
/*  31 */     put(Byte.class, handler);
/*  32 */     put(byte.class, handler);
/*     */     
/*  34 */     handler = new ShortTypeHandler();
/*  35 */     put(Short.class, handler);
/*  36 */     put(short.class, handler);
/*     */     
/*  38 */     handler = new IntegerTypeHandler();
/*  39 */     put(Integer.class, handler);
/*  40 */     put(int.class, handler);
/*     */     
/*  42 */     handler = new LongTypeHandler();
/*  43 */     put(Long.class, handler);
/*  44 */     put(long.class, handler);
/*     */     
/*  46 */     handler = new FloatTypeHandler();
/*  47 */     put(Float.class, handler);
/*  48 */     put(float.class, handler);
/*     */     
/*  50 */     handler = new DoubleTypeHandler();
/*  51 */     put(Double.class, handler);
/*  52 */     put(double.class, handler);
/*     */     
/*  54 */     put(String.class, new StringTypeHandler());
/*     */     
/*  56 */     put(BigDecimal.class, new BigDecimalTypeHandler());
/*     */     
/*  58 */     put((array$B == null) ? (array$B = class$("[B")) : array$B, new ByteArrayTypeHandler());
/*     */     
/*  60 */     put(Object.class, new ObjectTypeHandler());
/*     */     
/*  62 */     put(Date.class, new DateTypeHandler());
/*  63 */     put(Date.class, "DATE", new DateOnlyTypeHandler());
/*  64 */     put(Date.class, "TIME", new TimeOnlyTypeHandler());
/*     */ 
/*     */     
/*  67 */     put(Date.class, new SqlDateTypeHandler());
/*  68 */     put(Time.class, new SqlTimeTypeHandler());
/*  69 */     put(Timestamp.class, new SqlTimestampTypeHandler());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static TypeHandler getTypeHandler(Class type) {
/*  75 */     return getTypeHandler(type, null);
/*     */   }
/*     */   
/*     */   public static TypeHandler getTypeHandler(Class type, String jdbcType) {
/*  79 */     Map jdbcHandlerMap = (Map)TYPE_HANDLER_MAP.get(type);
/*  80 */     TypeHandler handler = null;
/*  81 */     if (jdbcHandlerMap != null) {
/*  82 */       handler = (TypeHandler)jdbcHandlerMap.get(jdbcType);
/*  83 */       if (handler == null) {
/*  84 */         handler = (TypeHandler)jdbcHandlerMap.get(null);
/*     */       }
/*     */     } 
/*  87 */     return handler;
/*     */   }
/*     */   
/*     */   public static TypeHandler getUnkownTypeHandler() {
/*  91 */     return UNKNOWN_TYPE_HANDLER;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean hasTypeHandler(Class type) {
/*  96 */     return (getTypeHandler(type) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void put(Class type, TypeHandler handler) {
/* 102 */     put(type, null, handler);
/*     */   }
/*     */   
/*     */   private static void put(Class type, String jdbcType, TypeHandler handler) {
/* 106 */     Map map = (Map)TYPE_HANDLER_MAP.get(type);
/* 107 */     if (map == null) {
/* 108 */       map = new HashMap();
/* 109 */       TYPE_HANDLER_MAP.put(type, map);
/*     */     } 
/* 111 */     map.put(jdbcType, handler);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/TypeHandlerFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */