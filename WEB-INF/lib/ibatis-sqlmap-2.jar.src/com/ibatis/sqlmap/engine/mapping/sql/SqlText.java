/*    */ package com.ibatis.sqlmap.engine.mapping.sql;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SqlText
/*    */   implements SqlChild
/*    */ {
/*    */   private String text;
/*    */   private boolean isWhiteSpace;
/*    */   private ParameterMapping[] parameterMappings;
/*    */   
/*    */   public String getText() {
/* 18 */     return this.text;
/*    */   }
/*    */   
/*    */   public void setText(String text) {
/* 22 */     this.text = text.replace('\r', ' ').replace('\n', ' ');
/* 23 */     this.isWhiteSpace = (text.trim().length() == 0);
/*    */   }
/*    */   
/*    */   public boolean isWhiteSpace() {
/* 27 */     return this.isWhiteSpace;
/*    */   }
/*    */   
/*    */   public ParameterMapping[] getParameterMappings() {
/* 31 */     return this.parameterMappings;
/*    */   }
/*    */   
/*    */   public void setParameterMappings(ParameterMapping[] parameterMappings) {
/* 35 */     this.parameterMappings = parameterMappings;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/SqlText.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */