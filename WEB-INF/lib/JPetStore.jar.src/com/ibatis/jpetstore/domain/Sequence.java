/*    */ package com.ibatis.jpetstore.domain;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Sequence
/*    */   implements Serializable
/*    */ {
/*    */   private String name;
/*    */   private int nextId;
/*    */   
/*    */   public Sequence() {}
/*    */   
/*    */   public Sequence(String name, int nextId) {
/* 18 */     this.name = name;
/* 19 */     this.nextId = nextId;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getName() {
/* 25 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 29 */     this.name = name;
/*    */   }
/*    */   
/*    */   public int getNextId() {
/* 33 */     return this.nextId;
/*    */   }
/*    */   
/*    */   public void setNextId(int nextId) {
/* 37 */     this.nextId = nextId;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/domain/Sequence.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */