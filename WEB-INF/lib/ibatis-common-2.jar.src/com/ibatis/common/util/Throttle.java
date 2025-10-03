/*    */ package com.ibatis.common.util;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Throttle
/*    */ {
/* 12 */   private final Object LOCK = new Object();
/*    */   
/*    */   private int count;
/*    */   private int limit;
/*    */   private long maxWait;
/*    */   
/*    */   public Throttle(int limit) {
/* 19 */     this.limit = limit;
/* 20 */     this.maxWait = 0L;
/*    */   }
/*    */   
/*    */   public Throttle(int limit, long maxWait) {
/* 24 */     this.limit = limit;
/* 25 */     this.maxWait = maxWait;
/*    */   }
/*    */   
/*    */   public void increment() {
/* 29 */     synchronized (this.LOCK) {
/* 30 */       if (this.count >= this.limit) {
/* 31 */         if (this.maxWait > 0L) {
/* 32 */           long waitTime = System.currentTimeMillis();
/*    */           try {
/* 34 */             this.LOCK.wait(this.maxWait);
/* 35 */           } catch (InterruptedException e) {}
/*    */ 
/*    */           
/* 38 */           waitTime = System.currentTimeMillis() - waitTime;
/* 39 */           if (waitTime > this.maxWait) {
/* 40 */             throw new NestedRuntimeException("Throttle waited too long (" + waitTime + ") for lock.");
/*    */           }
/*    */         } else {
/*    */           try {
/* 44 */             this.LOCK.wait();
/* 45 */           } catch (InterruptedException e) {}
/*    */         } 
/*    */       }
/*    */ 
/*    */       
/* 50 */       this.count++;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void decrement() {
/* 55 */     synchronized (this.LOCK) {
/* 56 */       this.count--;
/* 57 */       this.LOCK.notify();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/util/Throttle.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */