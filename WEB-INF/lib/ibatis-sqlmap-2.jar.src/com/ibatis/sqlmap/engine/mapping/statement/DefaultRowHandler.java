/*    */ package com.ibatis.sqlmap.engine.mapping.statement;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.event.RowHandler;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DefaultRowHandler
/*    */   implements RowHandler
/*    */ {
/* 15 */   private List list = new ArrayList();
/*    */   
/*    */   public void handleRow(Object valueObject) {
/* 18 */     this.list.add(valueObject);
/*    */   }
/*    */   
/*    */   public List getList() {
/* 22 */     return this.list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void handleRow(Object valueObject, List list) {
/* 31 */     throw new UnsupportedOperationException("DEPRECATED: This should never be called internally.");
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/DefaultRowHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */