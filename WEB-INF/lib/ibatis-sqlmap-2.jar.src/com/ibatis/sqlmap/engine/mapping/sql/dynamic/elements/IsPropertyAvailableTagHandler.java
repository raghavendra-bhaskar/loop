/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ import com.ibatis.common.beans.Probe;
/*    */ import com.ibatis.common.beans.ProbeFactory;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IsPropertyAvailableTagHandler
/*    */   extends ConditionalTagHandler
/*    */ {
/* 13 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*    */   
/*    */   public boolean isCondition(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/* 16 */     if (parameterObject == null) {
/* 17 */       return false;
/*    */     }
/* 19 */     return PROBE.hasReadableProperty(parameterObject, tag.getPropertyAttr());
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/IsPropertyAvailableTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */