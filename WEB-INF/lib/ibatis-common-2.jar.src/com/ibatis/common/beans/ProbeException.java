/*    */ package com.ibatis.common.beans;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProbeException
/*    */   extends NestedRuntimeException
/*    */ {
/*    */   public ProbeException() {}
/*    */   
/*    */   public ProbeException(String msg) {
/* 24 */     super(msg);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ProbeException(Throwable cause) {
/* 32 */     super(cause);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ProbeException(String msg, Throwable cause) {
/* 41 */     super(msg, cause);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/ProbeException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */