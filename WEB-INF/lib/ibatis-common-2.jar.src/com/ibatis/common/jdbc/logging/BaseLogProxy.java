/*     */ package com.ibatis.common.jdbc.logging;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ public class BaseLogProxy
/*     */ {
/*  12 */   private static int nextId = 100000;
/*  13 */   protected static final Set SET_METHODS = new HashSet();
/*  14 */   protected static final Set GET_METHODS = new HashSet();
/*  15 */   protected static final Set EXECUTE_METHODS = new HashSet();
/*     */   
/*  17 */   private Map columnMap = new HashMap();
/*     */   
/*  19 */   private List columnNames = new ArrayList();
/*  20 */   private List columnValues = new ArrayList();
/*     */   
/*     */   protected int id;
/*     */   
/*     */   public BaseLogProxy() {
/*  25 */     this.id = getNextId();
/*     */   }
/*     */   
/*     */   static {
/*  29 */     SET_METHODS.add("setString");
/*  30 */     SET_METHODS.add("setInt");
/*  31 */     SET_METHODS.add("setByte");
/*  32 */     SET_METHODS.add("setShort");
/*  33 */     SET_METHODS.add("setLong");
/*  34 */     SET_METHODS.add("setDouble");
/*  35 */     SET_METHODS.add("setFloat");
/*  36 */     SET_METHODS.add("setTimestamp");
/*  37 */     SET_METHODS.add("setDate");
/*  38 */     SET_METHODS.add("setTime");
/*  39 */     SET_METHODS.add("setArray");
/*  40 */     SET_METHODS.add("setBigDecimal");
/*  41 */     SET_METHODS.add("setAsciiStream");
/*  42 */     SET_METHODS.add("setBinaryStream");
/*  43 */     SET_METHODS.add("setBlob");
/*  44 */     SET_METHODS.add("setBoolean");
/*  45 */     SET_METHODS.add("setBytes");
/*  46 */     SET_METHODS.add("setCharacterStream");
/*  47 */     SET_METHODS.add("setClob");
/*  48 */     SET_METHODS.add("setObject");
/*  49 */     SET_METHODS.add("setNull");
/*     */     
/*  51 */     GET_METHODS.add("getString");
/*  52 */     GET_METHODS.add("getInt");
/*  53 */     GET_METHODS.add("getByte");
/*  54 */     GET_METHODS.add("getShort");
/*  55 */     GET_METHODS.add("getLong");
/*  56 */     GET_METHODS.add("getDouble");
/*  57 */     GET_METHODS.add("getFloat");
/*  58 */     GET_METHODS.add("getTimestamp");
/*  59 */     GET_METHODS.add("getDate");
/*  60 */     GET_METHODS.add("getTime");
/*  61 */     GET_METHODS.add("getArray");
/*  62 */     GET_METHODS.add("getBigDecimal");
/*  63 */     GET_METHODS.add("getAsciiStream");
/*  64 */     GET_METHODS.add("getBinaryStream");
/*  65 */     GET_METHODS.add("getBlob");
/*  66 */     GET_METHODS.add("getBoolean");
/*  67 */     GET_METHODS.add("getBytes");
/*  68 */     GET_METHODS.add("getCharacterStream");
/*  69 */     GET_METHODS.add("getClob");
/*  70 */     GET_METHODS.add("getObject");
/*  71 */     GET_METHODS.add("getNull");
/*     */     
/*  73 */     EXECUTE_METHODS.add("execute");
/*  74 */     EXECUTE_METHODS.add("executeUpdate");
/*  75 */     EXECUTE_METHODS.add("executeQuery");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setColumn(Object key, Object value) {
/*  80 */     this.columnMap.put(key, value);
/*  81 */     this.columnNames.add(key);
/*  82 */     this.columnValues.add(value);
/*     */   }
/*     */   
/*     */   protected Object getColumn(Object key) {
/*  86 */     return this.columnMap.get(key);
/*     */   }
/*     */   
/*     */   protected String getValueString() {
/*  90 */     return this.columnValues.toString();
/*     */   }
/*     */   
/*     */   protected String getTypeString() {
/*  94 */     List typeList = new ArrayList(this.columnValues.size());
/*  95 */     for (int i = 0; i < this.columnValues.size(); i++) {
/*  96 */       Object value = this.columnValues.get(i);
/*  97 */       if (value == null) {
/*  98 */         typeList.add("null");
/*     */       } else {
/* 100 */         typeList.add(value.getClass().getName());
/*     */       } 
/*     */     } 
/* 103 */     return typeList.toString();
/*     */   }
/*     */   
/*     */   protected String getColumnString() {
/* 107 */     return this.columnNames.toString();
/*     */   }
/*     */   
/*     */   protected void clearColumnInfo() {
/* 111 */     this.columnMap.clear();
/* 112 */     this.columnNames.clear();
/* 113 */     this.columnValues.clear();
/*     */   }
/*     */   
/*     */   protected String removeBreakingWhitespace(String original) {
/* 117 */     return original.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ');
/*     */   }
/*     */   
/*     */   protected static synchronized int getNextId() {
/* 121 */     return nextId++;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/logging/BaseLogProxy.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */