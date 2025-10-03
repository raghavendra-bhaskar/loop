/*    */ package com.ibatis.sqlmap.engine.mapping.parameter;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.type.JdbcTypeRegistry;
/*    */ import com.ibatis.sqlmap.engine.type.TypeHandler;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BasicParameterMapping
/*    */   implements ParameterMapping
/*    */ {
/*    */   private static final String MODE_INOUT = "INOUT";
/*    */   private static final String MODE_OUT = "OUT";
/*    */   private static final String MODE_IN = "IN";
/*    */   private String propertyName;
/*    */   private TypeHandler typeHandler;
/*    */   private int jdbcType;
/*    */   private String jdbcTypeName;
/*    */   private String nullValue;
/* 24 */   private String mode = "IN";
/*    */   
/*    */   private boolean inputAllowed = true;
/*    */   private boolean outputAllowed = false;
/*    */   
/*    */   public String getNullValue() {
/* 30 */     return this.nullValue;
/*    */   }
/*    */   private Class javaType; private String errorString;
/*    */   public void setNullValue(String nullValue) {
/* 34 */     this.nullValue = nullValue;
/*    */   }
/*    */   
/*    */   public String getPropertyName() {
/* 38 */     return this.propertyName;
/*    */   }
/*    */   
/*    */   public void setPropertyName(String propertyName) {
/* 42 */     this.errorString = "Check the parameter mapping for the '" + propertyName + "' property.";
/* 43 */     this.propertyName = propertyName;
/*    */   }
/*    */   
/*    */   public String getErrorString() {
/* 47 */     return this.errorString;
/*    */   }
/*    */   
/*    */   public TypeHandler getTypeHandler() {
/* 51 */     return this.typeHandler;
/*    */   }
/*    */   
/*    */   public void setTypeHandler(TypeHandler typeHandler) {
/* 55 */     this.typeHandler = typeHandler;
/*    */   }
/*    */   
/*    */   public Class getJavaType() {
/* 59 */     return this.javaType;
/*    */   }
/*    */   
/*    */   public void setJavaType(Class javaType) {
/* 63 */     this.javaType = javaType;
/*    */   }
/*    */   
/*    */   public int getJdbcType() {
/* 67 */     return this.jdbcType;
/*    */   }
/*    */   
/*    */   public String getJdbcTypeName() {
/* 71 */     return this.jdbcTypeName;
/*    */   }
/*    */   
/*    */   public void setJdbcTypeName(String jdbcTypeName) {
/* 75 */     this.jdbcTypeName = jdbcTypeName;
/* 76 */     this.jdbcType = JdbcTypeRegistry.getType(jdbcTypeName);
/*    */   }
/*    */   
/*    */   public String getMode() {
/* 80 */     return this.mode;
/*    */   }
/*    */   
/*    */   public void setMode(String mode) {
/* 84 */     this.mode = mode;
/* 85 */     this.inputAllowed = ("IN".equals(mode) || "INOUT".equals(mode));
/* 86 */     this.outputAllowed = ("OUT".equals(mode) || "INOUT".equals(mode));
/*    */   }
/*    */   
/*    */   public boolean isInputAllowed() {
/* 90 */     return this.inputAllowed;
/*    */   }
/*    */   
/*    */   public boolean isOutputAllowed() {
/* 94 */     return this.outputAllowed;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/parameter/BasicParameterMapping.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */