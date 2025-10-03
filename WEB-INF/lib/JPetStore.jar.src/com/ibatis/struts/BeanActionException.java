/*    */ package com.ibatis.struts;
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
/*    */ public class BeanActionException
/*    */   extends NestedRuntimeException
/*    */ {
/*    */   public BeanActionException() {}
/*    */   
/*    */   public BeanActionException(String s) {
/* 21 */     super(s);
/*    */   }
/*    */   
/*    */   public BeanActionException(Throwable throwable) {
/* 25 */     super(throwable);
/*    */   }
/*    */   
/*    */   public BeanActionException(String s, Throwable throwable) {
/* 29 */     super(s, throwable);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/BeanActionException.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */