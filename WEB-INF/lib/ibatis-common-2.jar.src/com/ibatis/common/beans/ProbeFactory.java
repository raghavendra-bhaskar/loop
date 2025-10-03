/*    */ package com.ibatis.common.beans;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProbeFactory
/*    */ {
/* 11 */   private static final Probe DOM = new DomProbe();
/* 12 */   private static final Probe MAP = new MapProbe();
/* 13 */   private static final Probe BEAN = new JavaBeanProbe();
/* 14 */   private static final Probe GENERIC = new GenericProbe();
/* 15 */   private static final Probe LEGACY = new LegacyBeanProbe();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Probe getProbe() {
/* 23 */     return GENERIC;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Probe getProbe(Object object) {
/* 35 */     if (object instanceof java.util.Map)
/* 36 */       return MAP; 
/* 37 */     if (object instanceof org.w3c.dom.Document)
/* 38 */       return DOM; 
/* 39 */     if (object instanceof Class) {
/* 40 */       return LEGACY;
/*    */     }
/* 42 */     return BEAN;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/ProbeFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */