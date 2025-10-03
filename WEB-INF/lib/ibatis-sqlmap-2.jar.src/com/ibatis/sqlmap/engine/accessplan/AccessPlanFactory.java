/*    */ package com.ibatis.sqlmap.engine.accessplan;
/*    */ 
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AccessPlanFactory
/*    */ {
/*    */   private static boolean bytecodeEnhancementEnabled = false;
/*    */   
/*    */   public static AccessPlan getAccessPlan(Class clazz, String[] propertyNames) {
/*    */     AccessPlan plan;
/* 26 */     boolean complex = false;
/*    */     
/* 28 */     if (clazz == null || propertyNames == null) {
/* 29 */       complex = true;
/*    */     } else {
/* 31 */       for (int i = 0; i < propertyNames.length; i++) {
/* 32 */         if (propertyNames[i].indexOf('[') > -1 || propertyNames[i].indexOf('.') > -1) {
/*    */           
/* 34 */           complex = true;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/* 40 */     if (complex) {
/* 41 */       plan = new ComplexAccessPlan(clazz, propertyNames);
/* 42 */     } else if (Map.class.isAssignableFrom(clazz)) {
/* 43 */       plan = new MapAccessPlan(clazz, propertyNames);
/*    */     
/*    */     }
/* 46 */     else if (bytecodeEnhancementEnabled) {
/*    */       try {
/* 48 */         plan = new EnhancedPropertyAccessPlan(clazz, propertyNames);
/* 49 */       } catch (Throwable t) {
/*    */         try {
/* 51 */           plan = new PropertyAccessPlan(clazz, propertyNames);
/* 52 */         } catch (Throwable t2) {
/* 53 */           plan = new ComplexAccessPlan(clazz, propertyNames);
/*    */         } 
/*    */       } 
/*    */     } else {
/*    */       try {
/* 58 */         plan = new PropertyAccessPlan(clazz, propertyNames);
/* 59 */       } catch (Throwable t) {
/* 60 */         plan = new ComplexAccessPlan(clazz, propertyNames);
/*    */       } 
/*    */     } 
/*    */     
/* 64 */     return plan;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isBytecodeEnhancementEnabled() {
/* 72 */     return bytecodeEnhancementEnabled;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setBytecodeEnhancementEnabled(boolean bytecodeEnhancementEnabled) {
/* 80 */     AccessPlanFactory.bytecodeEnhancementEnabled = bytecodeEnhancementEnabled;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/accessplan/AccessPlanFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */