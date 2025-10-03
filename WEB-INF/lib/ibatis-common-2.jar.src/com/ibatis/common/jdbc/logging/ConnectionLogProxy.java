/*    */ package com.ibatis.common.jdbc.logging;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import java.lang.reflect.InvocationHandler;
/*    */ import java.lang.reflect.Method;
/*    */ import java.lang.reflect.Proxy;
/*    */ import java.sql.Connection;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.Statement;
/*    */ import org.apache.commons.logging.Log;
/*    */ import org.apache.commons.logging.LogFactory;
/*    */ 
/*    */ public class ConnectionLogProxy
/*    */   extends BaseLogProxy
/*    */   implements InvocationHandler {
/* 16 */   private static final Log log = LogFactory.getLog(Connection.class);
/*    */   
/*    */   private Connection connection;
/*    */ 
/*    */   
/*    */   private ConnectionLogProxy(Connection conn) {
/* 22 */     this.connection = conn;
/* 23 */     if (log.isDebugEnabled()) {
/* 24 */       log.debug("{conn-" + this.id + "} Connection");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public Object invoke(Object proxy, Method method, Object[] params) throws Throwable {
/*    */     try {
/* 31 */       if ("prepareStatement".equals(method.getName())) {
/* 32 */         PreparedStatement stmt = (PreparedStatement)method.invoke(this.connection, params);
/* 33 */         stmt = PreparedStatementLogProxy.newInstance(stmt, (String)params[0]);
/* 34 */         return stmt;
/* 35 */       }  if ("prepareCall".equals(method.getName())) {
/* 36 */         PreparedStatement stmt = (PreparedStatement)method.invoke(this.connection, params);
/* 37 */         stmt = PreparedStatementLogProxy.newInstance(stmt, (String)params[0]);
/* 38 */         return stmt;
/* 39 */       }  if ("createStatement".equals(method.getName())) {
/* 40 */         Statement stmt = (Statement)method.invoke(this.connection, params);
/* 41 */         stmt = StatementLogProxy.newInstance(stmt);
/* 42 */         return stmt;
/*    */       } 
/* 44 */       return method.invoke(this.connection, params);
/*    */     }
/* 46 */     catch (Throwable t) {
/* 47 */       throw ClassInfo.unwrapThrowable(t);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static Connection newInstance(Connection conn) {
/* 53 */     InvocationHandler handler = new ConnectionLogProxy(conn);
/* 54 */     ClassLoader cl = Connection.class.getClassLoader();
/* 55 */     return (Connection)Proxy.newProxyInstance(cl, new Class[] { Connection.class }, handler);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/logging/ConnectionLogProxy.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */