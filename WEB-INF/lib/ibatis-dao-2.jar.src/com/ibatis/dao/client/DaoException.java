/*    */ package com.ibatis.dao.client;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DaoException
/*    */   extends NestedRuntimeException
/*    */ {
/*    */   public DaoException() {}
/*    */   
/*    */   public DaoException(String msg) {
/* 18 */     super(msg);
/*    */   }
/*    */   
/*    */   public DaoException(Throwable cause) {
/* 22 */     super(cause);
/*    */   }
/*    */   
/*    */   public DaoException(String msg, Throwable cause) {
/* 26 */     super(msg, cause);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/DaoException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */