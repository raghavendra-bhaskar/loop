/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import java.io.PrintWriter;
/*    */ import java.io.StringWriter;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SqlTagContext
/*    */ {
/*    */   private StringWriter sw;
/*    */   private PrintWriter out;
/*    */   private HashMap attributes;
/*    */   private boolean overridePrepend;
/*    */   private SqlTag firstNonDynamicTagWithPrepend;
/* 23 */   private ArrayList parameterMappings = new ArrayList();
/*    */ 
/*    */   
/*    */   public SqlTagContext() {
/* 27 */     this.sw = new StringWriter();
/* 28 */     this.out = new PrintWriter(this.sw);
/* 29 */     this.attributes = new HashMap();
/* 30 */     this.overridePrepend = false;
/*    */   }
/*    */   
/*    */   public PrintWriter getWriter() {
/* 34 */     return this.out;
/*    */   }
/*    */   
/*    */   public String getBodyText() {
/* 38 */     this.out.flush();
/* 39 */     return this.sw.getBuffer().toString();
/*    */   }
/*    */   
/*    */   public boolean isOverridePrepend() {
/* 43 */     return this.overridePrepend;
/*    */   }
/*    */   
/*    */   public void setOverridePrepend(boolean overridePrepend) {
/* 47 */     this.overridePrepend = overridePrepend;
/*    */   }
/*    */   
/*    */   public SqlTag getFirstNonDynamicTagWithPrepend() {
/* 51 */     return this.firstNonDynamicTagWithPrepend;
/*    */   }
/*    */   
/*    */   public void setFirstNonDynamicTagWithPrepend(SqlTag firstNonDynamicTagWithPrepend) {
/* 55 */     this.firstNonDynamicTagWithPrepend = firstNonDynamicTagWithPrepend;
/*    */   }
/*    */   
/*    */   public void setAttribute(Object key, Object value) {
/* 59 */     this.attributes.put(key, value);
/*    */   }
/*    */   
/*    */   public Object getAttribute(Object key) {
/* 63 */     return this.attributes.get(key);
/*    */   }
/*    */   
/*    */   public void addParameterMapping(ParameterMapping mapping) {
/* 67 */     this.parameterMappings.add(mapping);
/*    */   }
/*    */   
/*    */   public List getParameterMappings() {
/* 71 */     return this.parameterMappings;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/SqlTagContext.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */