/*    */ package com.ibatis.sqlmap.engine.scope;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BaseScope
/*    */   implements Scope
/*    */ {
/* 12 */   private HashMap map = new HashMap(0);
/*    */   
/*    */   public Object getAttribute(Object key) {
/* 15 */     return this.map.get(key);
/*    */   }
/*    */   
/*    */   public void setAttribute(Object key, Object value) {
/* 19 */     this.map.put(key, value);
/*    */   }
/*    */   
/*    */   public void reset() {
/* 23 */     this.map.clear();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/scope/BaseScope.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */