/*    */ package com.ibatis.jpetstore.persistence;
/*    */ 
/*    */ import com.ibatis.common.resources.Resources;
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.dao.client.DaoManagerBuilder;
/*    */ import java.io.Reader;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DaoConfig
/*    */ {
/*    */   private static final DaoManager daoManager;
/*    */   
/*    */   static {
/*    */     try {
/* 22 */       String resource = "com/ibatis/jpetstore/persistence/dao.xml";
/* 23 */       Reader reader = Resources.getResourceAsReader(resource);
/* 24 */       daoManager = DaoManagerBuilder.buildDaoManager(reader);
/* 25 */     } catch (Exception e) {
/* 26 */       throw new RuntimeException("Could not initialize DaoConfig.  Cause: " + e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static DaoManager getDaomanager() {
/* 31 */     return daoManager;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/DaoConfig.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */