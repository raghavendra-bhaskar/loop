/*    */ package com.ibatis.sqlmap.engine.accessplan;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import java.lang.reflect.Method;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PropertyAccessPlan
/*    */   extends BaseAccessPlan
/*    */ {
/* 18 */   protected static final Object[] NO_ARGUMENTS = new Object[0];
/*    */   
/*    */   protected Method[] setters;
/*    */   protected Method[] getters;
/*    */   
/*    */   PropertyAccessPlan(Class clazz, String[] propertyNames) {
/* 24 */     super(clazz, propertyNames);
/* 25 */     this.setters = getSetters(propertyNames);
/* 26 */     this.getters = getGetters(propertyNames);
/*    */   }
/*    */   
/*    */   public void setProperties(Object object, Object[] values) {
/*    */     try {
/* 31 */       Object[] arg = new Object[1];
/* 32 */       for (int i = 0; i < this.propertyNames.length; i++) {
/* 33 */         arg[0] = values[i];
/*    */         try {
/* 35 */           this.setters[i].invoke(object, arg);
/* 36 */         } catch (Throwable t) {
/* 37 */           throw ClassInfo.unwrapThrowable(t);
/*    */         } 
/*    */       } 
/* 40 */     } catch (Throwable t) {
/* 41 */       throw new NestedRuntimeException("Error setting properties of '" + object + "'.  Cause: " + t, t);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object[] getProperties(Object object) {
/* 46 */     Object[] values = new Object[this.propertyNames.length];
/*    */     
/*    */     try {
/* 49 */       for (int i = 0; i < this.propertyNames.length; i++) {
/*    */         try {
/* 51 */           values[i] = this.getters[i].invoke(object, NO_ARGUMENTS);
/* 52 */         } catch (Throwable t) {
/* 53 */           throw ClassInfo.unwrapThrowable(t);
/*    */         } 
/*    */       } 
/* 56 */     } catch (Throwable t) {
/* 57 */       throw new NestedRuntimeException("Error getting properties of '" + object + "'.  Cause: " + t, t);
/*    */     } 
/* 59 */     return values;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/accessplan/PropertyAccessPlan.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */