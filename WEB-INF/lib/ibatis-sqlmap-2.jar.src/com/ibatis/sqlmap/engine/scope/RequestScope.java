/*     */ package com.ibatis.sqlmap.engine.scope;
/*     */ 
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RequestScope
/*     */   extends BaseScope
/*     */ {
/*     */   private SessionScope session;
/*  30 */   private ErrorContext errorContext = new ErrorContext(); private MappedStatement statement; private ParameterMap parameterMap;
/*     */   private ResultMap resultMap;
/*     */   
/*     */   public ErrorContext getErrorContext() {
/*  34 */     return this.errorContext;
/*     */   }
/*     */   private Sql sql; private ParameterMap dynamicParameterMap; private String dynamicSql;
/*     */   public SessionScope getSession() {
/*  38 */     return this.session;
/*     */   }
/*     */   
/*     */   public void setSession(SessionScope session) {
/*  42 */     this.session = session;
/*     */   }
/*     */   
/*     */   public MappedStatement getStatement() {
/*  46 */     return this.statement;
/*     */   }
/*     */   
/*     */   public void setStatement(MappedStatement statement) {
/*  50 */     this.statement = statement;
/*     */   }
/*     */   
/*     */   public ParameterMap getParameterMap() {
/*  54 */     return this.parameterMap;
/*     */   }
/*     */   
/*     */   public void setParameterMap(ParameterMap parameterMap) {
/*  58 */     this.parameterMap = parameterMap;
/*     */   }
/*     */   
/*     */   public ResultMap getResultMap() {
/*  62 */     return this.resultMap;
/*     */   }
/*     */   
/*     */   public void setResultMap(ResultMap resultMap) {
/*  66 */     this.resultMap = resultMap;
/*     */   }
/*     */   
/*     */   public Sql getSql() {
/*  70 */     return this.sql;
/*     */   }
/*     */   
/*     */   public void setSql(Sql sql) {
/*  74 */     this.sql = sql;
/*     */   }
/*     */   
/*     */   public ParameterMap getDynamicParameterMap() {
/*  78 */     return this.dynamicParameterMap;
/*     */   }
/*     */   
/*     */   public void setDynamicParameterMap(ParameterMap dynamicParameterMap) {
/*  82 */     this.dynamicParameterMap = dynamicParameterMap;
/*     */   }
/*     */   
/*     */   public String getDynamicSql() {
/*  86 */     return this.dynamicSql;
/*     */   }
/*     */   
/*     */   public void setDynamicSql(String dynamicSql) {
/*  90 */     this.dynamicSql = dynamicSql;
/*     */   }
/*     */   
/*     */   public void reset() {
/*  94 */     super.reset();
/*  95 */     this.errorContext.reset();
/*  96 */     this.session = null;
/*  97 */     this.statement = null;
/*  98 */     this.parameterMap = null;
/*  99 */     this.resultMap = null;
/* 100 */     this.sql = null;
/* 101 */     this.dynamicParameterMap = null;
/* 102 */     this.dynamicSql = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/scope/RequestScope.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */