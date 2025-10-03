/*     */ package com.ibatis.sqlmap.engine.mapping.result;
/*     */ 
/*     */ import com.ibatis.common.beans.ClassInfo;
/*     */ import com.ibatis.common.exception.NestedRuntimeException;
/*     */ import com.ibatis.sqlmap.client.SqlMapException;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import com.ibatis.sqlmap.engine.type.DomTypeMarker;
/*     */ import com.ibatis.sqlmap.engine.type.TypeHandlerFactory;
/*     */ import com.ibatis.sqlmap.engine.type.XmlTypeMarker;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.ResultSetMetaData;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AutoResultMap
/*     */   extends BasicResultMap
/*     */ {
/*     */   public synchronized Object[] getResults(RequestScope request, ResultSet rs) throws SQLException {
/*  28 */     if (this.resultMappings == null) {
/*  29 */       initialize(rs);
/*     */     }
/*  31 */     return super.getResults(request, rs);
/*     */   }
/*     */   
/*     */   private void initialize(ResultSet rs) {
/*  35 */     if (this.resultClass == null)
/*  36 */       throw new SqlMapException("The automatic ResultMap named " + getId() + " had a null result class (not allowed)."); 
/*  37 */     if (Map.class.isAssignableFrom(this.resultClass)) {
/*  38 */       initializeMapResults(rs);
/*  39 */     } else if (TypeHandlerFactory.getTypeHandler(this.resultClass) != null) {
/*  40 */       initializePrimitiveResults(rs);
/*  41 */     } else if (DomTypeMarker.class.isAssignableFrom(this.resultClass) || XmlTypeMarker.class.isAssignableFrom(this.resultClass)) {
/*     */       
/*  43 */       initializeXmlResults(rs);
/*     */     } else {
/*  45 */       initializeBeanResults(rs);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void initializeBeanResults(ResultSet rs) {
/*     */     try {
/*  51 */       ClassInfo classInfo = ClassInfo.getInstance(this.resultClass);
/*  52 */       String[] propertyNames = classInfo.getWriteablePropertyNames();
/*     */       
/*  54 */       Map propertyMap = new HashMap();
/*  55 */       for (int i = 0; i < propertyNames.length; i++) {
/*  56 */         propertyMap.put(propertyNames[i].toUpperCase(), propertyNames[i]);
/*     */       }
/*     */       
/*  59 */       List resultMappingList = new ArrayList();
/*  60 */       ResultSetMetaData rsmd = rs.getMetaData();
/*  61 */       for (int j = 0, n = rsmd.getColumnCount(); j < n; j++) {
/*  62 */         String columnName = rsmd.getColumnLabel(j + 1);
/*  63 */         String upperColumnName = columnName.toUpperCase();
/*  64 */         String matchedProp = (String)propertyMap.get(upperColumnName);
/*  65 */         if (matchedProp != null) {
/*  66 */           BasicResultMapping resultMapping = new BasicResultMapping();
/*  67 */           resultMapping.setPropertyName(matchedProp);
/*  68 */           resultMapping.setColumnName(columnName);
/*  69 */           resultMapping.setColumnIndex(j + 1);
/*  70 */           Class type = classInfo.getSetterType(matchedProp);
/*  71 */           resultMapping.setTypeHandler(TypeHandlerFactory.getTypeHandler(type));
/*  72 */           resultMappingList.add(resultMapping);
/*     */         } 
/*     */       } 
/*     */       
/*  76 */       setResultMappingList(resultMappingList);
/*     */     }
/*  78 */     catch (SQLException e) {
/*  79 */       throw new NestedRuntimeException("Error automapping columns. Cause: " + e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void initializeXmlResults(ResultSet rs) {
/*     */     try {
/*  86 */       List resultMappingList = new ArrayList();
/*  87 */       ResultSetMetaData rsmd = rs.getMetaData();
/*  88 */       for (int i = 0, n = rsmd.getColumnCount(); i < n; i++) {
/*  89 */         String columnName = rsmd.getColumnLabel(i + 1);
/*  90 */         BasicResultMapping resultMapping = new BasicResultMapping();
/*  91 */         resultMapping.setPropertyName(columnName);
/*  92 */         resultMapping.setColumnName(columnName);
/*  93 */         resultMapping.setColumnIndex(i + 1);
/*  94 */         resultMapping.setTypeHandler(TypeHandlerFactory.getTypeHandler(String.class));
/*  95 */         resultMappingList.add(resultMapping);
/*     */       } 
/*  97 */       setResultMappingList(resultMappingList);
/*  98 */     } catch (SQLException e) {
/*  99 */       throw new NestedRuntimeException("Error automapping columns. Cause: " + e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void initializeMapResults(ResultSet rs) {
/*     */     try {
/* 105 */       List resultMappingList = new ArrayList();
/* 106 */       ResultSetMetaData rsmd = rs.getMetaData();
/* 107 */       for (int i = 0, n = rsmd.getColumnCount(); i < n; i++) {
/* 108 */         String columnName = rsmd.getColumnLabel(i + 1);
/* 109 */         BasicResultMapping resultMapping = new BasicResultMapping();
/* 110 */         resultMapping.setPropertyName(columnName);
/* 111 */         resultMapping.setColumnName(columnName);
/* 112 */         resultMapping.setColumnIndex(i + 1);
/* 113 */         resultMapping.setTypeHandler(TypeHandlerFactory.getTypeHandler(Object.class));
/* 114 */         resultMappingList.add(resultMapping);
/*     */       } 
/*     */       
/* 117 */       setResultMappingList(resultMappingList);
/*     */     }
/* 119 */     catch (SQLException e) {
/* 120 */       throw new NestedRuntimeException("Error automapping columns. Cause: " + e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void initializePrimitiveResults(ResultSet rs) {
/*     */     try {
/* 126 */       ResultSetMetaData rsmd = rs.getMetaData();
/* 127 */       String columnName = rsmd.getColumnLabel(1);
/* 128 */       BasicResultMapping resultMapping = new BasicResultMapping();
/* 129 */       resultMapping.setPropertyName(columnName);
/* 130 */       resultMapping.setColumnName(columnName);
/* 131 */       resultMapping.setColumnIndex(1);
/* 132 */       resultMapping.setTypeHandler(TypeHandlerFactory.getTypeHandler(this.resultClass));
/*     */       
/* 134 */       List resultMappingList = new ArrayList();
/* 135 */       resultMappingList.add(resultMapping);
/*     */       
/* 137 */       setResultMappingList(resultMappingList);
/*     */     }
/* 139 */     catch (SQLException e) {
/* 140 */       throw new NestedRuntimeException("Error automapping columns. Cause: " + e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/AutoResultMap.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */