/*    */ package com.ibatis.common.jdbc.logging;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import java.lang.reflect.InvocationHandler;
/*    */ import java.lang.reflect.Method;
/*    */ import java.lang.reflect.Proxy;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.Statement;
/*    */ import org.apache.commons.logging.Log;
/*    */ import org.apache.commons.logging.LogFactory;
/*    */ 
/*    */ 
/*    */ public class StatementLogProxy
/*    */   extends BaseLogProxy
/*    */   implements InvocationHandler
/*    */ {
/* 17 */   private static final Log log = LogFactory.getLog(Statement.class);
/*    */   
/*    */   private Statement statement;
/*    */ 
/*    */   
/*    */   private StatementLogProxy(Statement stmt) {
/* 23 */     this.statement = stmt;
/*    */   }
/*    */   
/*    */   public Object invoke(Object proxy, Method method, Object[] params) throws Throwable {
/*    */     try {
/* 28 */       if (EXECUTE_METHODS.contains(method.getName())) {
/* 29 */         if (log.isDebugEnabled()) {
/* 30 */           log.debug("{stmt-" + this.id + "} Statement: " + removeBreakingWhitespace((String)params[0]));
/*    */         }
/* 32 */         if ("executeQuery".equals(method.getName())) {
/* 33 */           ResultSet rs = (ResultSet)method.invoke(this.statement, params);
/* 34 */           return ResultSetLogProxy.newInstance(rs);
/*    */         } 
/* 36 */         return method.invoke(this.statement, params);
/*    */       } 
/* 38 */       if ("getResultSet".equals(method.getName())) {
/* 39 */         ResultSet rs = (ResultSet)method.invoke(this.statement, params);
/* 40 */         return ResultSetLogProxy.newInstance(rs);
/*    */       } 
/* 42 */       return method.invoke(this.statement, params);
/*    */     }
/* 44 */     catch (Throwable t) {
/* 45 */       throw ClassInfo.unwrapThrowable(t);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static Statement newInstance(Statement stmt) {
/* 50 */     InvocationHandler handler = new StatementLogProxy(stmt);
/* 51 */     ClassLoader cl = Statement.class.getClassLoader();
/* 52 */     return (Statement)Proxy.newProxyInstance(cl, new Class[] { Statement.class }, handler);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/logging/StatementLogProxy.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */