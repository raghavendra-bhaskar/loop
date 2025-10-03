/*    */ package com.ibatis.sqlmap.engine.mapping.statement;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.event.RowHandler;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RowHandlerCallback
/*    */ {
/*    */   private RowHandler rowHandler;
/*    */   private ResultMap resultMap;
/*    */   private Object resultObject;
/*    */   
/*    */   public RowHandlerCallback(ResultMap resultMap, Object resultObject, RowHandler rowHandler) {
/* 21 */     this.rowHandler = rowHandler;
/* 22 */     this.resultMap = resultMap;
/* 23 */     this.resultObject = resultObject;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void handleResultObject(RequestScope request, Object[] results) throws SQLException {
/* 29 */     Object object = this.resultMap.setResultObjectValues(request, this.resultObject, results);
/* 30 */     this.rowHandler.handleRow(object);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/RowHandlerCallback.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */