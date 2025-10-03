/*    */ package com.ibatis.sqlmap.engine.mapping.result.loader;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
/*    */ import java.lang.reflect.InvocationHandler;
/*    */ import java.lang.reflect.Method;
/*    */ import java.lang.reflect.Proxy;
/*    */ import java.sql.SQLException;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LazyResultLoader
/*    */   implements InvocationHandler
/*    */ {
/* 21 */   private static final Class[] LIST_INTERFACES = new Class[] { List.class };
/*    */ 
/*    */   
/*    */   protected ExtendedSqlMapClient client;
/*    */ 
/*    */   
/*    */   protected String statementName;
/*    */   
/*    */   protected Object parameterObject;
/*    */   
/*    */   protected Class targetType;
/*    */   
/*    */   protected boolean loaded;
/*    */   
/*    */   protected Object resultObject;
/*    */ 
/*    */   
/*    */   public LazyResultLoader(ExtendedSqlMapClient client, String statementName, Object parameterObject, Class targetType) {
/* 39 */     this.client = client;
/* 40 */     this.statementName = statementName;
/* 41 */     this.parameterObject = parameterObject;
/* 42 */     this.targetType = targetType;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object loadResult() throws SQLException {
/* 51 */     if (Collection.class.isAssignableFrom(this.targetType)) {
/* 52 */       InvocationHandler handler = new LazyResultLoader(this.client, this.statementName, this.parameterObject, this.targetType);
/* 53 */       ClassLoader cl = this.targetType.getClassLoader();
/* 54 */       return Proxy.newProxyInstance(cl, LIST_INTERFACES, handler);
/*    */     } 
/* 56 */     return ResultLoader.getResult(this.client, this.statementName, this.parameterObject, this.targetType);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object invoke(Object o, Method method, Object[] objects) throws Throwable {
/* 61 */     if ("finalize".hashCode() == method.getName().hashCode() && "finalize".equals(method.getName()))
/*    */     {
/* 63 */       return null;
/*    */     }
/* 65 */     loadObject();
/* 66 */     if (this.resultObject != null) {
/*    */       try {
/* 68 */         return method.invoke(this.resultObject, objects);
/* 69 */       } catch (Throwable t) {
/* 70 */         throw ClassInfo.unwrapThrowable(t);
/*    */       } 
/*    */     }
/* 73 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private synchronized void loadObject() {
/* 79 */     if (!this.loaded)
/*    */       try {
/* 81 */         this.loaded = true;
/* 82 */         this.resultObject = ResultLoader.getResult(this.client, this.statementName, this.parameterObject, this.targetType);
/* 83 */       } catch (SQLException e) {
/* 84 */         throw new NestedRuntimeException("Error lazy loading result. Cause: " + e, e);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/loader/LazyResultLoader.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */