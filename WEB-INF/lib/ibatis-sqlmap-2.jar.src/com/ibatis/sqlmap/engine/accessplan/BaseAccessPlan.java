/*    */ package com.ibatis.sqlmap.engine.accessplan;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import java.lang.reflect.Method;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BaseAccessPlan
/*    */   implements AccessPlan
/*    */ {
/*    */   protected Class clazz;
/*    */   protected String[] propertyNames;
/*    */   protected ClassInfo info;
/*    */   
/*    */   BaseAccessPlan(Class clazz, String[] propertyNames) {
/* 19 */     this.clazz = clazz;
/* 20 */     this.propertyNames = propertyNames;
/* 21 */     this.info = ClassInfo.getInstance(clazz);
/*    */   }
/*    */   
/*    */   protected Class[] getTypes(String[] propertyNames) {
/* 25 */     Class[] types = new Class[propertyNames.length];
/* 26 */     for (int i = 0; i < propertyNames.length; i++) {
/* 27 */       types[i] = this.info.getGetterType(propertyNames[i]);
/*    */     }
/* 29 */     return types;
/*    */   }
/*    */   
/*    */   protected Method[] getGetters(String[] propertyNames) {
/* 33 */     Method[] methods = new Method[propertyNames.length];
/* 34 */     for (int i = 0; i < propertyNames.length; i++) {
/* 35 */       methods[i] = this.info.getGetter(propertyNames[i]);
/*    */     }
/* 37 */     return methods;
/*    */   }
/*    */   
/*    */   protected Method[] getSetters(String[] propertyNames) {
/* 41 */     Method[] methods = new Method[propertyNames.length];
/* 42 */     for (int i = 0; i < propertyNames.length; i++) {
/* 43 */       methods[i] = this.info.getSetter(propertyNames[i]);
/*    */     }
/* 45 */     return methods;
/*    */   }
/*    */   
/*    */   protected String[] getGetterNames(String[] propertyNames) {
/* 49 */     String[] names = new String[propertyNames.length];
/* 50 */     for (int i = 0; i < propertyNames.length; i++) {
/* 51 */       names[i] = this.info.getGetter(propertyNames[i]).getName();
/*    */     }
/* 53 */     return names;
/*    */   }
/*    */   
/*    */   protected String[] getSetterNames(String[] propertyNames) {
/* 57 */     String[] names = new String[propertyNames.length];
/* 58 */     for (int i = 0; i < propertyNames.length; i++) {
/* 59 */       names[i] = this.info.getSetter(propertyNames[i]).getName();
/*    */     }
/* 61 */     return names;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/accessplan/BaseAccessPlan.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */