/*    */ package com.ibatis.common.jdbc.logging;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import java.lang.reflect.InvocationHandler;
/*    */ import java.lang.reflect.Method;
/*    */ import java.lang.reflect.Proxy;
/*    */ import java.sql.ResultSet;
/*    */ import org.apache.commons.logging.Log;
/*    */ import org.apache.commons.logging.LogFactory;
/*    */ 
/*    */ 
/*    */ public class ResultSetLogProxy
/*    */   extends BaseLogProxy
/*    */   implements InvocationHandler
/*    */ {
/* 16 */   private static final Log log = LogFactory.getLog(ResultSet.class);
/*    */   
/*    */   boolean first = true;
/*    */   
/*    */   private ResultSet rs;
/*    */   
/*    */   private ResultSetLogProxy(ResultSet rs) {
/* 23 */     this.rs = rs;
/* 24 */     if (log.isDebugEnabled()) {
/* 25 */       log.debug("{rset-" + this.id + "} ResultSet");
/*    */     }
/*    */   }
/*    */   
/*    */   public Object invoke(Object proxy, Method method, Object[] params) throws Throwable {
/*    */     try {
/* 31 */       Object o = method.invoke(this.rs, params);
/* 32 */       if (GET_METHODS.contains(method.getName())) {
/* 33 */         if (params[0] instanceof String) {
/* 34 */           setColumn(params[0], o);
/*    */         
/*    */         }
/*    */       
/*    */       }
/* 39 */       else if ("next".equals(method.getName())) {
/* 40 */         String s = getValueString();
/* 41 */         if (!"[]".equals(s)) {
/* 42 */           if (this.first) {
/* 43 */             this.first = false;
/* 44 */             if (log.isDebugEnabled()) {
/* 45 */               log.debug("{rset-" + this.id + "} Header: " + getColumnString());
/*    */             }
/*    */           } 
/* 48 */           if (log.isDebugEnabled()) {
/* 49 */             log.debug("{rset-" + this.id + "} Result: " + s);
/*    */           }
/*    */         } 
/* 52 */         clearColumnInfo();
/*    */       } 
/* 54 */       return o;
/* 55 */     } catch (Throwable t) {
/* 56 */       throw ClassInfo.unwrapThrowable(t);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static ResultSet newInstance(ResultSet rs) {
/* 61 */     InvocationHandler handler = new ResultSetLogProxy(rs);
/* 62 */     ClassLoader cl = ResultSet.class.getClassLoader();
/* 63 */     return (ResultSet)Proxy.newProxyInstance(cl, new Class[] { ResultSet.class }, handler);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/logging/ResultSetLogProxy.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */