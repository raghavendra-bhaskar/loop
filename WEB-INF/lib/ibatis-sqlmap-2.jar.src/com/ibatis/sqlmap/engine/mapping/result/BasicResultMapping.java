/*    */ package com.ibatis.sqlmap.engine.mapping.result;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.type.JdbcTypeRegistry;
/*    */ import com.ibatis.sqlmap.engine.type.TypeHandler;
/*    */ 
/*    */ public class BasicResultMapping
/*    */   implements ResultMapping {
/*    */   private String propertyName;
/*    */   private String columnName;
/*    */   private int columnIndex;
/*    */   private TypeHandler typeHandler;
/*    */   private int jdbcType;
/*    */   private String jdbcTypeName;
/*    */   private String nullValue;
/*    */   private String statementName;
/*    */   private Class javaType;
/*    */   private String errorString;
/*    */   
/*    */   public String getPropertyName() {
/* 20 */     return this.propertyName;
/*    */   }
/*    */   
/*    */   public void setPropertyName(String propertyName) {
/* 24 */     this.errorString = "Check the result mapping for the '" + propertyName + "' property.";
/* 25 */     this.propertyName = propertyName;
/*    */   }
/*    */   
/*    */   public String getErrorString() {
/* 29 */     return this.errorString;
/*    */   }
/*    */   
/*    */   public String getColumnName() {
/* 33 */     return this.columnName;
/*    */   }
/*    */   
/*    */   public void setColumnName(String columnName) {
/* 37 */     this.columnName = columnName;
/*    */   }
/*    */   
/*    */   public int getColumnIndex() {
/* 41 */     return this.columnIndex;
/*    */   }
/*    */   
/*    */   public void setColumnIndex(int columnIndex) {
/* 45 */     this.columnIndex = columnIndex;
/*    */   }
/*    */   
/*    */   public TypeHandler getTypeHandler() {
/* 49 */     return this.typeHandler;
/*    */   }
/*    */   
/*    */   public void setTypeHandler(TypeHandler typeHandler) {
/* 53 */     this.typeHandler = typeHandler;
/*    */   }
/*    */   
/*    */   public Class getJavaType() {
/* 57 */     return this.javaType;
/*    */   }
/*    */   
/*    */   public void setJavaType(Class javaType) {
/* 61 */     this.javaType = javaType;
/*    */   }
/*    */   
/*    */   public int getJdbcType() {
/* 65 */     return this.jdbcType;
/*    */   }
/*    */   
/*    */   public String getJdbcTypeName() {
/* 69 */     return this.jdbcTypeName;
/*    */   }
/*    */   
/*    */   public void setJdbcTypeName(String jdbcTypeName) {
/* 73 */     this.jdbcTypeName = jdbcTypeName;
/* 74 */     this.jdbcType = JdbcTypeRegistry.getType(jdbcTypeName);
/*    */   }
/*    */   
/*    */   public String getNullValue() {
/* 78 */     return this.nullValue;
/*    */   }
/*    */   
/*    */   public void setNullValue(String nullValue) {
/* 82 */     this.nullValue = nullValue;
/*    */   }
/*    */   
/*    */   public String getStatementName() {
/* 86 */     return this.statementName;
/*    */   }
/*    */   
/*    */   public void setStatementName(String statementName) {
/* 90 */     this.statementName = statementName;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/BasicResultMapping.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */