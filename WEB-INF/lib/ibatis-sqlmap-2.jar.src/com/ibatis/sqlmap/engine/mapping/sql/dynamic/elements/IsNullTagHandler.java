/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ import com.ibatis.common.beans.Probe;
/*    */ import com.ibatis.common.beans.ProbeFactory;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IsNullTagHandler
/*    */   extends ConditionalTagHandler
/*    */ {
/* 13 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*    */   public boolean isCondition(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/*    */     Object value;
/* 16 */     if (parameterObject == null) {
/* 17 */       return true;
/*    */     }
/* 19 */     String prop = tag.getPropertyAttr();
/*    */     
/* 21 */     if (prop != null) {
/* 22 */       value = PROBE.getObject(parameterObject, prop);
/*    */     } else {
/* 24 */       value = parameterObject;
/*    */     } 
/* 26 */     return (value == null);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/IsNullTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */