/*    */ package com.ibatis.sqlmap.engine.accessplan;
/*    */ 
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MapAccessPlan
/*    */   extends BaseAccessPlan
/*    */ {
/*    */   MapAccessPlan(Class clazz, String[] propertyNames) {
/* 13 */     super(clazz, propertyNames);
/*    */   }
/*    */   
/*    */   public void setProperties(Object object, Object[] values) {
/* 17 */     Map map = (Map)object;
/* 18 */     for (int i = 0; i < this.propertyNames.length; i++) {
/* 19 */       map.put(this.propertyNames[i], values[i]);
/*    */     }
/*    */   }
/*    */   
/*    */   public Object[] getProperties(Object object) {
/* 24 */     Object[] values = new Object[this.propertyNames.length];
/* 25 */     Map map = (Map)object;
/* 26 */     for (int i = 0; i < this.propertyNames.length; i++) {
/* 27 */       values[i] = map.get(this.propertyNames[i]);
/*    */     }
/* 29 */     return values;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/accessplan/MapAccessPlan.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */