/*    */ package com.ibatis.sqlmap.engine.accessplan;
/*    */ 
/*    */ import com.ibatis.common.beans.Probe;
/*    */ import com.ibatis.common.beans.ProbeFactory;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ComplexAccessPlan
/*    */   extends BaseAccessPlan
/*    */ {
/* 13 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*    */   
/*    */   ComplexAccessPlan(Class clazz, String[] propertyNames) {
/* 16 */     super(clazz, propertyNames);
/*    */   }
/*    */   
/*    */   public void setProperties(Object object, Object[] values) {
/* 20 */     for (int i = 0; i < this.propertyNames.length; i++) {
/* 21 */       PROBE.setObject(object, this.propertyNames[i], values[i]);
/*    */     }
/*    */   }
/*    */   
/*    */   public Object[] getProperties(Object object) {
/* 26 */     Object[] values = new Object[this.propertyNames.length];
/* 27 */     for (int i = 0; i < this.propertyNames.length; i++) {
/* 28 */       values[i] = PROBE.getObject(object, this.propertyNames[i]);
/*    */     }
/* 30 */     return values;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/accessplan/ComplexAccessPlan.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */