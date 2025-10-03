/*    */ package com.ibatis.common.util;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import java.util.LinkedList;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ThrottledPool
/*    */ {
/*    */   private Throttle throttle;
/*    */   private Class type;
/* 16 */   private LinkedList pool = new LinkedList();
/*    */   
/*    */   public ThrottledPool(Class type, int size) {
/* 19 */     this.type = type;
/* 20 */     this.throttle = new Throttle(size);
/*    */   }
/*    */   public Object pop() {
/*    */     Object object;
/* 24 */     this.throttle.increment();
/*    */     
/* 26 */     synchronized (this.pool) {
/* 27 */       if (this.pool.size() > 0) {
/* 28 */         object = this.pool.removeFirst();
/*    */       } else {
/*    */         try {
/* 31 */           object = this.type.newInstance();
/* 32 */         } catch (Exception e) {
/* 33 */           throw new NestedRuntimeException("Error instantiating class.  Cause: " + e, e);
/*    */         } 
/*    */       } 
/*    */     } 
/* 37 */     return object;
/*    */   }
/*    */   
/*    */   public void push(Object o) {
/* 41 */     synchronized (this.pool) {
/* 42 */       if (o != null) this.pool.addLast(o); 
/*    */     } 
/* 44 */     this.throttle.decrement();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/util/ThrottledPool.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */