/*     */ package com.ibatis.sqlmap.engine.mapping.parameter;
/*     */ 
/*     */ import com.ibatis.sqlmap.engine.cache.CacheKey;
/*     */ import com.ibatis.sqlmap.engine.exchange.DataExchange;
/*     */ import com.ibatis.sqlmap.engine.exchange.DataExchangeFactory;
/*     */ import com.ibatis.sqlmap.engine.scope.ErrorContext;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import com.ibatis.sqlmap.engine.type.TypeHandler;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class BasicParameterMap
/*     */   implements ParameterMap {
/*     */   private String id;
/*     */   private Class parameterClass;
/*     */   private ParameterMapping[] parameterMappings;
/*     */   private DataExchange dataExchange;
/*     */   private String resource;
/*  22 */   private Map parameterMappingIndex = new HashMap();
/*     */   
/*     */   public String getId() {
/*  25 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  29 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Class getParameterClass() {
/*  33 */     return this.parameterClass;
/*     */   }
/*     */   
/*     */   public void setParameterClass(Class parameterClass) {
/*  37 */     this.parameterClass = parameterClass;
/*     */   }
/*     */   
/*     */   public DataExchange getDataExchange() {
/*  41 */     return this.dataExchange;
/*     */   }
/*     */   
/*     */   public void setDataExchange(DataExchange dataExchange) {
/*  45 */     this.dataExchange = dataExchange;
/*     */   }
/*     */   
/*     */   public ParameterMapping[] getParameterMappings() {
/*  49 */     return this.parameterMappings;
/*     */   }
/*     */   
/*     */   public void setParameterMappingList(List parameterMappingList) {
/*  53 */     this.parameterMappings = (ParameterMapping[])parameterMappingList.toArray((Object[])new BasicParameterMapping[parameterMappingList.size()]);
/*  54 */     for (int i = 0; i < this.parameterMappings.length; i++) {
/*  55 */       this.parameterMappingIndex.put(this.parameterMappings[i].getPropertyName(), new Integer(i));
/*     */     }
/*  57 */     Map props = new HashMap();
/*  58 */     props.put("map", this);
/*  59 */     this.dataExchange = DataExchangeFactory.getDataExchangeForClass(this.parameterClass);
/*  60 */     this.dataExchange.initialize(props);
/*     */   }
/*     */   
/*     */   public int getParameterIndex(String propertyName) {
/*  64 */     Integer idx = null;
/*  65 */     idx = (Integer)this.parameterMappingIndex.get(propertyName);
/*  66 */     return (idx == null) ? -1 : idx.intValue();
/*     */   }
/*     */   
/*     */   public int getParameterCount() {
/*  70 */     return this.parameterMappings.length;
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
/*     */   public void setParameters(RequestScope request, PreparedStatement ps, Object[] parameters) throws SQLException {
/*  82 */     ErrorContext errorContext = request.getErrorContext();
/*  83 */     errorContext.setActivity("applying a parameter map");
/*  84 */     errorContext.setObjectId(getId());
/*  85 */     errorContext.setResource(getResource());
/*  86 */     errorContext.setMoreInfo("Check the parameter map.");
/*     */     
/*  88 */     if (this.parameterMappings != null) {
/*  89 */       for (int i = 0; i < this.parameterMappings.length; i++) {
/*  90 */         BasicParameterMapping mapping = (BasicParameterMapping)this.parameterMappings[i];
/*  91 */         errorContext.setMoreInfo(mapping.getErrorString());
/*  92 */         if (mapping.isInputAllowed()) {
/*  93 */           setParameter(ps, mapping, parameters, i);
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public Object[] getParameterObjectValues(RequestScope request, Object parameterObject) {
/* 100 */     return this.dataExchange.getData(request, this, parameterObject);
/*     */   }
/*     */   
/*     */   public CacheKey getCacheKey(RequestScope request, Object parameterObject) {
/* 104 */     return this.dataExchange.getCacheKey(request, this, parameterObject);
/*     */   }
/*     */   
/*     */   public void refreshParameterObjectValues(RequestScope request, Object parameterObject, Object[] values) {
/* 108 */     this.dataExchange.setData(request, this, parameterObject, values);
/*     */   }
/*     */   
/*     */   public String getResource() {
/* 112 */     return this.resource;
/*     */   }
/*     */   
/*     */   public void setResource(String resource) {
/* 116 */     this.resource = resource;
/*     */   }
/*     */   
/*     */   protected void setParameter(PreparedStatement ps, BasicParameterMapping mapping, Object[] parameters, int i) throws SQLException {
/* 120 */     Object value = parameters[i];
/*     */     
/* 122 */     String nullValueString = mapping.getNullValue();
/* 123 */     if (nullValueString != null) {
/* 124 */       TypeHandler handler = mapping.getTypeHandler();
/* 125 */       Object nullValue = handler.valueOf(nullValueString);
/* 126 */       if (nullValue.equals(value)) {
/* 127 */         value = null;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 132 */     if (value != null) {
/* 133 */       TypeHandler typeHandler = mapping.getTypeHandler();
/* 134 */       typeHandler.setParameter(ps, i + 1, value);
/*     */     } else {
/* 136 */       int jdbcType = mapping.getJdbcType();
/* 137 */       if (jdbcType != -99999999) {
/* 138 */         ps.setNull(i + 1, jdbcType);
/*     */       } else {
/* 140 */         ps.setNull(i + 1, 1111);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/parameter/BasicParameterMap.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */