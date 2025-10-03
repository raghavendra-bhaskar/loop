/*    */ package com.ibatis.common.jdbc.logging;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import java.lang.reflect.InvocationHandler;
/*    */ import java.lang.reflect.Method;
/*    */ import java.lang.reflect.Proxy;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.ResultSet;
/*    */ import org.apache.commons.logging.Log;
/*    */ import org.apache.commons.logging.LogFactory;
/*    */ 
/*    */ public class PreparedStatementLogProxy
/*    */   extends BaseLogProxy
/*    */   implements InvocationHandler {
/* 16 */   private static final Log log = LogFactory.getLog(PreparedStatement.class);
/*    */   
/*    */   private PreparedStatement statement;
/*    */   private String sql;
/*    */   
/*    */   private PreparedStatementLogProxy(PreparedStatement stmt, String sql) {
/* 22 */     this.statement = stmt;
/* 23 */     this.sql = sql;
/*    */   }
/*    */   
/*    */   public Object invoke(Object proxy, Method method, Object[] params) throws Throwable {
/*    */     try {
/* 28 */       if (EXECUTE_METHODS.contains(method.getName())) {
/* 29 */         if (log.isDebugEnabled()) {
/* 30 */           log.debug("{pstm-" + this.id + "} PreparedStatement: " + removeBreakingWhitespace(this.sql));
/* 31 */           log.debug("{pstm-" + this.id + "} Parameters: " + getValueString());
/* 32 */           log.debug("{pstm-" + this.id + "} Types: " + getTypeString());
/*    */         } 
/* 34 */         clearColumnInfo();
/* 35 */         if ("executeQuery".equals(method.getName())) {
/* 36 */           ResultSet rs = (ResultSet)method.invoke(this.statement, params);
/* 37 */           return ResultSetLogProxy.newInstance(rs);
/*    */         } 
/* 39 */         return method.invoke(this.statement, params);
/*    */       } 
/* 41 */       if (SET_METHODS.contains(method.getName())) {
/* 42 */         if ("setNull".equals(method.getName())) {
/* 43 */           setColumn(params[0], null);
/*    */         } else {
/* 45 */           setColumn(params[0], params[1]);
/*    */         } 
/* 47 */         return method.invoke(this.statement, params);
/* 48 */       }  if ("getResultSet".equals(method.getName())) {
/* 49 */         ResultSet rs = (ResultSet)method.invoke(this.statement, params);
/* 50 */         return ResultSetLogProxy.newInstance(rs);
/*    */       } 
/* 52 */       return method.invoke(this.statement, params);
/*    */     }
/* 54 */     catch (Throwable t) {
/* 55 */       throw ClassInfo.unwrapThrowable(t);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static PreparedStatement newInstance(PreparedStatement stmt, String sql) {
/* 60 */     InvocationHandler handler = new PreparedStatementLogProxy(stmt, sql);
/* 61 */     ClassLoader cl = PreparedStatement.class.getClassLoader();
/* 62 */     return (PreparedStatement)Proxy.newProxyInstance(cl, new Class[] { PreparedStatement.class, CallableStatement.class }, handler);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/logging/PreparedStatementLogProxy.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */