/*    */ package com.ibatis.sqlmap.engine.accessplan;
/*    */ 
/*    */ import net.sf.cglib.beans.BulkBean;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EnhancedPropertyAccessPlan
/*    */   extends BaseAccessPlan
/*    */ {
/*    */   private BulkBean bulkBean;
/*    */   
/*    */   EnhancedPropertyAccessPlan(Class clazz, String[] propertyNames) {
/* 13 */     super(clazz, propertyNames);
/* 14 */     this.bulkBean = BulkBean.create(clazz, getGetterNames(propertyNames), getSetterNames(propertyNames), getTypes(propertyNames));
/*    */   }
/*    */   
/*    */   public void setProperties(Object object, Object[] values) {
/* 18 */     this.bulkBean.setPropertyValues(object, values);
/*    */   }
/*    */   
/*    */   public Object[] getProperties(Object object) {
/* 22 */     return this.bulkBean.getPropertyValues(object);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/accessplan/EnhancedPropertyAccessPlan.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */