/*     */ package com.ibatis.sqlmap.engine.mapping.result;
/*     */ import com.ibatis.common.beans.Probe;
/*     */ import com.ibatis.common.beans.ProbeFactory;
/*     */ import com.ibatis.common.jdbc.exception.NestedSQLException;
/*     */ import com.ibatis.common.minixml.MiniDom;
/*     */ import com.ibatis.sqlmap.client.SqlMapException;
/*     */ import com.ibatis.sqlmap.engine.exchange.DataExchange;
/*     */ import com.ibatis.sqlmap.engine.exchange.DataExchangeFactory;
/*     */ import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.loader.ResultLoader;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;
/*     */ import com.ibatis.sqlmap.engine.scope.ErrorContext;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import com.ibatis.sqlmap.engine.type.DomCollectionTypeMarker;
/*     */ import com.ibatis.sqlmap.engine.type.DomTypeMarker;
/*     */ import com.ibatis.sqlmap.engine.type.TypeHandler;
/*     */ import com.ibatis.sqlmap.engine.type.TypeHandlerFactory;
/*     */ import com.ibatis.sqlmap.engine.type.XmlCollectionTypeMarker;
/*     */ import com.ibatis.sqlmap.engine.type.XmlTypeMarker;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import javax.xml.parsers.ParserConfigurationException;
/*     */ import org.w3c.dom.Document;
/*     */ 
/*     */ public class BasicResultMap implements ResultMap {
/*  32 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*     */   
/*     */   protected String id;
/*     */   
/*     */   protected Class resultClass;
/*     */   
/*     */   protected ResultMapping[] resultMappings;
/*     */   
/*     */   protected DataExchange dataExchange;
/*     */   private String xmlName;
/*     */   private String resource;
/*     */   
/*     */   public String getId() {
/*  45 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  49 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Class getResultClass() {
/*  53 */     return this.resultClass;
/*     */   }
/*     */   
/*     */   public void setResultClass(Class resultClass) {
/*  57 */     this.resultClass = resultClass;
/*     */   }
/*     */   
/*     */   public DataExchange getDataExchange() {
/*  61 */     return this.dataExchange;
/*     */   }
/*     */   
/*     */   public void setDataExchange(DataExchange dataExchange) {
/*  65 */     this.dataExchange = dataExchange;
/*     */   }
/*     */   
/*     */   public String getXmlName() {
/*  69 */     return this.xmlName;
/*     */   }
/*     */   
/*     */   public void setXmlName(String xmlName) {
/*  73 */     this.xmlName = xmlName;
/*     */   }
/*     */   
/*     */   public String getResource() {
/*  77 */     return this.resource;
/*     */   }
/*     */   
/*     */   public void setResource(String resource) {
/*  81 */     this.resource = resource;
/*     */   }
/*     */   
/*     */   public ResultMapping[] getResultMappings() {
/*  85 */     return this.resultMappings;
/*     */   }
/*     */   
/*     */   public void setResultMappingList(List resultMappingList) {
/*  89 */     this.resultMappings = (ResultMapping[])resultMappingList.toArray((Object[])new BasicResultMapping[resultMappingList.size()]);
/*  90 */     Map props = new HashMap();
/*  91 */     props.put("map", this);
/*  92 */     this.dataExchange = DataExchangeFactory.getDataExchangeForClass(this.resultClass);
/*  93 */     this.dataExchange.initialize(props);
/*     */   }
/*     */   
/*     */   public int getResultCount() {
/*  97 */     return this.resultMappings.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object[] getResults(RequestScope request, ResultSet rs) throws SQLException {
/* 107 */     ErrorContext errorContext = request.getErrorContext();
/* 108 */     errorContext.setActivity("applying a result map");
/* 109 */     errorContext.setObjectId(getId());
/* 110 */     errorContext.setResource(getResource());
/* 111 */     errorContext.setMoreInfo("Check the result map.");
/*     */     
/* 113 */     Object[] columnValues = new Object[this.resultMappings.length];
/* 114 */     for (int i = 0; i < this.resultMappings.length; i++) {
/* 115 */       BasicResultMapping mapping = (BasicResultMapping)this.resultMappings[i];
/* 116 */       errorContext.setMoreInfo(mapping.getErrorString());
/* 117 */       if (mapping.getStatementName() == null) {
/* 118 */         columnValues[i] = getPrimitiveResultMappingValue(rs, mapping);
/*     */       } else {
/* 120 */         if (this.resultClass == null)
/* 121 */           throw new SqlMapException("The result class was null when trying to get results for ResultMap named " + getId() + "."); 
/* 122 */         if (Map.class.isAssignableFrom(this.resultClass)) {
/* 123 */           columnValues[i] = getNestedResultMappingValue(request, rs, mapping, Object.class);
/* 124 */         } else if (XmlTypeMarker.class.isAssignableFrom(this.resultClass)) {
/* 125 */           Class javaType = mapping.getJavaType();
/* 126 */           if (javaType == null) {
/* 127 */             javaType = XmlTypeMarker.class;
/*     */           }
/* 129 */           columnValues[i] = getNestedResultMappingValue(request, rs, mapping, javaType);
/* 130 */         } else if (DomTypeMarker.class.isAssignableFrom(this.resultClass)) {
/* 131 */           Class javaType = mapping.getJavaType();
/* 132 */           if (javaType == null) {
/* 133 */             javaType = DomTypeMarker.class;
/*     */           }
/* 135 */           columnValues[i] = getNestedResultMappingValue(request, rs, mapping, javaType);
/*     */         } else {
/* 137 */           Probe p = ProbeFactory.getProbe(this.resultClass);
/* 138 */           Class type = p.getPropertyTypeForSetter(this.resultClass, mapping.getPropertyName());
/* 139 */           columnValues[i] = getNestedResultMappingValue(request, rs, mapping, type);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 144 */     return columnValues;
/*     */   }
/*     */   
/*     */   public Object setResultObjectValues(RequestScope request, Object resultObject, Object[] values) {
/* 148 */     return this.dataExchange.setData(request, this, resultObject, values);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Object getNestedResultMappingValue(RequestScope request, ResultSet rs, BasicResultMapping mapping, Class targetType) throws SQLException {
/*     */     try {
/* 155 */       String statementName = mapping.getStatementName();
/* 156 */       ExtendedSqlMapClient client = (ExtendedSqlMapClient)request.getSession().getSqlMapClient();
/*     */       
/* 158 */       MappedStatement mappedStatement = client.getMappedStatement(statementName);
/* 159 */       Class parameterType = mappedStatement.getParameterClass();
/* 160 */       Object parameterObject = null;
/*     */       
/* 162 */       if (parameterType == null) {
/* 163 */         parameterObject = prepareBeanParameterObject(rs, mapping, parameterType);
/* 164 */       } else if (TypeHandlerFactory.hasTypeHandler(parameterType)) {
/* 165 */         parameterObject = preparePrimitiveParameterObject(rs, mapping, parameterType);
/* 166 */       } else if (DomTypeMarker.class.isAssignableFrom(parameterType)) {
/* 167 */         parameterObject = prepareDomParameterObject(rs, mapping);
/* 168 */       } else if (XmlTypeMarker.class.isAssignableFrom(parameterType)) {
/* 169 */         parameterObject = prepareXmlParameterObject(rs, mapping);
/*     */       } else {
/* 171 */         parameterObject = prepareBeanParameterObject(rs, mapping, parameterType);
/*     */       } 
/*     */       
/* 174 */       Sql sql = mappedStatement.getSql();
/* 175 */       ResultMap resultMap = sql.getResultMap(request, parameterObject);
/* 176 */       Class resultClass = resultMap.getResultClass();
/* 177 */       if (resultClass != null && !XmlTypeMarker.class.isAssignableFrom(targetType)) {
/* 178 */         if (XmlCollectionTypeMarker.class.isAssignableFrom(resultClass)) {
/* 179 */           targetType = XmlCollectionTypeMarker.class;
/* 180 */         } else if (XmlTypeMarker.class.isAssignableFrom(resultClass)) {
/* 181 */           targetType = XmlTypeMarker.class;
/*     */         } 
/* 183 */       } else if (resultClass != null && !DomTypeMarker.class.isAssignableFrom(targetType)) {
/* 184 */         if (DomCollectionTypeMarker.class.isAssignableFrom(resultClass)) {
/* 185 */           targetType = DomCollectionTypeMarker.class;
/* 186 */         } else if (DomTypeMarker.class.isAssignableFrom(resultClass)) {
/* 187 */           targetType = DomTypeMarker.class;
/*     */         } 
/*     */       } 
/*     */       
/* 191 */       boolean setIgnoreDomRoot = false;
/* 192 */       if (XmlTypeMarker.class == targetType && 
/* 193 */         !request.getSession().isIgnoreDomRoot()) {
/* 194 */         request.getSession().setIgnoreDomRoot(true);
/* 195 */         setIgnoreDomRoot = true;
/*     */       } 
/*     */ 
/*     */       
/* 199 */       Object result = ResultLoader.loadResult(client, statementName, parameterObject, targetType);
/*     */       
/* 201 */       if (setIgnoreDomRoot) {
/* 202 */         request.getSession().setIgnoreDomRoot(false);
/*     */       }
/*     */       
/* 205 */       if (XmlTypeMarker.class.isAssignableFrom(targetType) && 
/* 206 */         result instanceof List) {
/* 207 */         result = new XmlList((List)result);
/*     */       }
/*     */ 
/*     */       
/* 211 */       String nullValue = mapping.getNullValue();
/* 212 */       if (result == null && nullValue != null) {
/* 213 */         TypeHandler typeHandler = TypeHandlerFactory.getTypeHandler(targetType);
/* 214 */         if (typeHandler != null) {
/* 215 */           result = typeHandler.valueOf(nullValue);
/*     */         }
/*     */       } 
/*     */       
/* 219 */       return result;
/*     */     }
/* 221 */     catch (InstantiationException e) {
/* 222 */       throw new NestedSQLException("Error setting nested bean property.  Cause: " + e, e);
/* 223 */     } catch (IllegalAccessException e) {
/* 224 */       throw new NestedSQLException("Error setting nested bean property.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Object preparePrimitiveParameterObject(ResultSet rs, BasicResultMapping mapping, Class parameterType) throws SQLException {
/* 231 */     TypeHandler th = TypeHandlerFactory.getTypeHandler(parameterType);
/* 232 */     Object parameterObject = th.getResult(rs, mapping.getColumnName());
/* 233 */     return parameterObject;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Object prepareXmlParameterObject(ResultSet rs, BasicResultMapping mapping) throws SQLException {
/* 240 */     MiniDom dom = new MiniDom("parameter");
/*     */     
/* 242 */     String complexName = mapping.getColumnName();
/*     */     
/* 244 */     TypeHandler stringTypeHandler = TypeHandlerFactory.getTypeHandler(String.class);
/* 245 */     if (complexName.indexOf('=') > -1) {
/*     */       
/* 247 */       StringTokenizer parser = new StringTokenizer(complexName, "{}=, ", false);
/* 248 */       while (parser.hasMoreTokens()) {
/* 249 */         String propName = parser.nextToken();
/* 250 */         String colName = parser.nextToken();
/* 251 */         Object propValue = stringTypeHandler.getResult(rs, colName);
/* 252 */         dom.setValue(propName, propValue.toString());
/*     */       } 
/*     */     } else {
/*     */       
/* 256 */       Object propValue = stringTypeHandler.getResult(rs, complexName);
/* 257 */       dom.setValue("value", propValue.toString());
/*     */     } 
/*     */     
/* 260 */     Object parameterObject = dom.toString();
/* 261 */     return parameterObject;
/*     */   }
/*     */   
/*     */   private Document newDocument(String root) {
/*     */     try {
/* 266 */       Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
/* 267 */       doc.appendChild(doc.createElement(root));
/* 268 */       return doc;
/* 269 */     } catch (ParserConfigurationException e) {
/* 270 */       throw new RuntimeException("Error creating XML document.  Cause: " + e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private Object prepareDomParameterObject(ResultSet rs, BasicResultMapping mapping) throws SQLException {
/* 276 */     Document doc = newDocument("parameter");
/* 277 */     Probe probe = ProbeFactory.getProbe(doc);
/*     */     
/* 279 */     String complexName = mapping.getColumnName();
/*     */     
/* 281 */     TypeHandler stringTypeHandler = TypeHandlerFactory.getTypeHandler(String.class);
/* 282 */     if (complexName.indexOf('=') > -1) {
/*     */       
/* 284 */       StringTokenizer parser = new StringTokenizer(complexName, "{}=, ", false);
/* 285 */       while (parser.hasMoreTokens()) {
/* 286 */         String propName = parser.nextToken();
/* 287 */         String colName = parser.nextToken();
/* 288 */         Object propValue = stringTypeHandler.getResult(rs, colName);
/* 289 */         probe.setObject(doc, propName, propValue.toString());
/*     */       } 
/*     */     } else {
/*     */       
/* 293 */       Object propValue = stringTypeHandler.getResult(rs, complexName);
/* 294 */       probe.setObject(doc, "value", propValue.toString());
/*     */     } 
/*     */     
/* 297 */     return doc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Object prepareBeanParameterObject(ResultSet rs, BasicResultMapping mapping, Class parameterType) throws InstantiationException, IllegalAccessException, SQLException {
/*     */     Object parameterObject;
/* 305 */     if (parameterType == null) {
/* 306 */       parameterObject = new HashMap();
/*     */     } else {
/* 308 */       parameterObject = Resources.instantiate(parameterType);
/*     */     } 
/* 310 */     String complexName = mapping.getColumnName();
/*     */     
/* 312 */     if (complexName.indexOf('=') > -1 || complexName.indexOf(',') > -1) {
/*     */       
/* 314 */       StringTokenizer parser = new StringTokenizer(complexName, "{}=, ", false);
/* 315 */       while (parser.hasMoreTokens()) {
/* 316 */         String propName = parser.nextToken();
/* 317 */         String colName = parser.nextToken();
/* 318 */         Class propType = PROBE.getPropertyTypeForSetter(parameterObject, propName);
/* 319 */         TypeHandler propTypeHandler = TypeHandlerFactory.getTypeHandler(propType);
/* 320 */         Object propValue = propTypeHandler.getResult(rs, colName);
/* 321 */         PROBE.setObject(parameterObject, propName, propValue);
/*     */       } 
/*     */     } else {
/*     */       
/* 325 */       TypeHandler propTypeHandler = TypeHandlerFactory.getTypeHandler(parameterType);
/* 326 */       if (propTypeHandler == null) {
/* 327 */         propTypeHandler = TypeHandlerFactory.getUnkownTypeHandler();
/*     */       }
/* 329 */       parameterObject = propTypeHandler.getResult(rs, complexName);
/*     */     } 
/*     */     
/* 332 */     return parameterObject;
/*     */   }
/*     */   
/*     */   protected Object getPrimitiveResultMappingValue(ResultSet rs, BasicResultMapping mapping) throws SQLException {
/* 336 */     Object value = null;
/* 337 */     TypeHandler typeHandler = mapping.getTypeHandler();
/* 338 */     if (typeHandler != null) {
/* 339 */       String columnName = mapping.getColumnName();
/* 340 */       int columnIndex = mapping.getColumnIndex();
/* 341 */       String nullValue = mapping.getNullValue();
/* 342 */       if (columnName == null) {
/* 343 */         value = typeHandler.getResult(rs, columnIndex);
/*     */       } else {
/* 345 */         value = typeHandler.getResult(rs, columnName);
/*     */       } 
/* 347 */       if (value == null && nullValue != null) {
/* 348 */         value = typeHandler.valueOf(nullValue);
/*     */       }
/*     */     } else {
/* 351 */       throw new SqlMapException("No type handler could be found to map the property '" + mapping.getPropertyName() + "' to the column '" + mapping.getColumnName() + "'.  One or both of the types, or the combination of types is not supported.");
/*     */     } 
/* 353 */     return value;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/BasicResultMap.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */