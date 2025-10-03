/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ import com.ibatis.common.beans.Probe;
/*    */ import com.ibatis.common.beans.ProbeFactory;
/*    */ import java.lang.reflect.Array;
/*    */ import java.util.Collection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IsEmptyTagHandler
/*    */   extends ConditionalTagHandler
/*    */ {
/* 16 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*    */   public boolean isCondition(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/*    */     Object value;
/* 19 */     if (parameterObject == null) {
/* 20 */       return true;
/*    */     }
/* 22 */     String prop = tag.getPropertyAttr();
/*    */     
/* 24 */     if (prop != null) {
/* 25 */       value = PROBE.getObject(parameterObject, prop);
/*    */     } else {
/* 27 */       value = parameterObject;
/*    */     } 
/* 29 */     if (value instanceof Collection)
/* 30 */       return (value == null || ((Collection)value).size() < 1); 
/* 31 */     if (value != null && value.getClass().isArray()) {
/* 32 */       return (Array.getLength(value) == 0);
/*    */     }
/* 34 */     return (value == null || String.valueOf(value).equals(""));
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/IsEmptyTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */