/*    */ package com.ibatis.sqlmap.engine.mapping.result.loader;
/*    */ 
/*    */ import com.ibatis.common.beans.ClassInfo;
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
/*    */ import java.lang.reflect.Method;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import net.sf.cglib.proxy.Callback;
/*    */ import net.sf.cglib.proxy.Enhancer;
/*    */ import net.sf.cglib.proxy.InvocationHandler;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EnhancedLazyResultLoader
/*    */ {
/* 24 */   private static final Class[] INTERFACES = new Class[] { List.class };
/*    */   private Object loader;
/*    */   static Class class$com$ibatis$sqlmap$engine$type$DomTypeMarker;
/*    */   
/*    */   public EnhancedLazyResultLoader(ExtendedSqlMapClient client, String statementName, Object parameterObject, Class targetType) {
/* 29 */     this.loader = new EnhancedLazyResultLoaderImpl(client, statementName, parameterObject, targetType);
/*    */   }
/*    */   static Class class$com$ibatis$sqlmap$engine$type$XmlTypeMarker; static Class class$java$util$Collection; static Class class$java$lang$Object;
/*    */   public Object loadResult() throws SQLException {
/* 33 */     return ((EnhancedLazyResultLoaderImpl)this.loader).loadResult();
/*    */   }
/*    */ 
/*    */   
/*    */   private static class EnhancedLazyResultLoaderImpl
/*    */     implements InvocationHandler
/*    */   {
/*    */     protected ExtendedSqlMapClient client;
/*    */     
/*    */     protected String statementName;
/*    */     protected Object parameterObject;
/*    */     protected Class targetType;
/*    */     protected boolean loaded;
/*    */     protected Object resultObject;
/*    */     
/*    */     public EnhancedLazyResultLoaderImpl(ExtendedSqlMapClient client, String statementName, Object parameterObject, Class targetType) {
/* 49 */       this.client = client;
/* 50 */       this.statementName = statementName;
/* 51 */       this.parameterObject = parameterObject;
/* 52 */       this.targetType = targetType;
/*    */     }
/*    */     
/*    */     public Object loadResult() throws SQLException {
/* 56 */       if (((EnhancedLazyResultLoader.class$com$ibatis$sqlmap$engine$type$DomTypeMarker == null) ? (EnhancedLazyResultLoader.class$com$ibatis$sqlmap$engine$type$DomTypeMarker = EnhancedLazyResultLoader.class$("com.ibatis.sqlmap.engine.type.DomTypeMarker")) : EnhancedLazyResultLoader.class$com$ibatis$sqlmap$engine$type$DomTypeMarker).isAssignableFrom(this.targetType))
/* 57 */         return ResultLoader.getResult(this.client, this.statementName, this.parameterObject, this.targetType); 
/* 58 */       if (((EnhancedLazyResultLoader.class$com$ibatis$sqlmap$engine$type$XmlTypeMarker == null) ? (EnhancedLazyResultLoader.class$com$ibatis$sqlmap$engine$type$XmlTypeMarker = EnhancedLazyResultLoader.class$("com.ibatis.sqlmap.engine.type.XmlTypeMarker")) : EnhancedLazyResultLoader.class$com$ibatis$sqlmap$engine$type$XmlTypeMarker).isAssignableFrom(this.targetType))
/* 59 */         return ResultLoader.getResult(this.client, this.statementName, this.parameterObject, this.targetType); 
/* 60 */       if (((EnhancedLazyResultLoader.class$java$util$Collection == null) ? (EnhancedLazyResultLoader.class$java$util$Collection = EnhancedLazyResultLoader.class$("java.util.Collection")) : EnhancedLazyResultLoader.class$java$util$Collection).isAssignableFrom(this.targetType))
/* 61 */         return Enhancer.create((EnhancedLazyResultLoader.class$java$lang$Object == null) ? (EnhancedLazyResultLoader.class$java$lang$Object = EnhancedLazyResultLoader.class$("java.lang.Object")) : EnhancedLazyResultLoader.class$java$lang$Object, EnhancedLazyResultLoader.INTERFACES, (Callback)this); 
/* 62 */       if (this.targetType.isArray() || ClassInfo.isKnownType(this.targetType)) {
/* 63 */         return ResultLoader.getResult(this.client, this.statementName, this.parameterObject, this.targetType);
/*    */       }
/* 65 */       return Enhancer.create(this.targetType, (Callback)this);
/*    */     }
/*    */ 
/*    */     
/*    */     public Object invoke(Object o, Method method, Object[] objects) throws Throwable {
/* 70 */       if ("finalize".hashCode() == method.getName().hashCode() && "finalize".equals(method.getName()))
/*    */       {
/* 72 */         return null;
/*    */       }
/* 74 */       loadObject();
/* 75 */       if (this.resultObject != null) {
/*    */         try {
/* 77 */           return method.invoke(this.resultObject, objects);
/* 78 */         } catch (Throwable t) {
/* 79 */           throw ClassInfo.unwrapThrowable(t);
/*    */         } 
/*    */       }
/* 82 */       return null;
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     private synchronized void loadObject() {
/* 88 */       if (!this.loaded)
/*    */         try {
/* 90 */           this.loaded = true;
/* 91 */           this.resultObject = ResultLoader.getResult(this.client, this.statementName, this.parameterObject, this.targetType);
/* 92 */         } catch (SQLException e) {
/* 93 */           throw new NestedRuntimeException("Error lazy loading result. Cause: " + e, e);
/*    */         }  
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/loader/EnhancedLazyResultLoader.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */