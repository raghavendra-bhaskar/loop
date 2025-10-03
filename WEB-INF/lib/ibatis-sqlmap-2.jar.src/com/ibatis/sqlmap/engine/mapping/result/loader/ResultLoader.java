/*    */ package com.ibatis.sqlmap.engine.mapping.result.loader;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
/*    */ import com.ibatis.sqlmap.engine.type.DomCollectionTypeMarker;
/*    */ import com.ibatis.sqlmap.engine.type.XmlCollectionTypeMarker;
/*    */ import java.lang.reflect.Array;
/*    */ import java.sql.SQLException;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ResultLoader
/*    */ {
/*    */   public static Object loadResult(ExtendedSqlMapClient client, String statementName, Object parameterObject, Class targetType) throws SQLException {
/* 31 */     Object value = null;
/*    */ 
/*    */     
/* 34 */     if (client.isLazyLoadingEnabled()) {
/* 35 */       if (client.isEnhancementEnabled()) {
/* 36 */         EnhancedLazyResultLoader lazy = new EnhancedLazyResultLoader(client, statementName, parameterObject, targetType);
/* 37 */         value = lazy.loadResult();
/*    */       } else {
/* 39 */         LazyResultLoader lazy = new LazyResultLoader(client, statementName, parameterObject, targetType);
/* 40 */         value = lazy.loadResult();
/*    */       } 
/*    */     } else {
/* 43 */       value = getResult(client, statementName, parameterObject, targetType);
/*    */     } 
/*    */     
/* 46 */     return value;
/*    */   }
/*    */   
/*    */   protected static Object getResult(ExtendedSqlMapClient client, String statementName, Object parameterObject, Class targetType) throws SQLException {
/* 50 */     Object value = null;
/* 51 */     if (XmlCollectionTypeMarker.class.isAssignableFrom(targetType)) {
/* 52 */       value = client.queryForList(statementName, parameterObject);
/* 53 */     } else if (DomCollectionTypeMarker.class.isAssignableFrom(targetType)) {
/* 54 */       value = client.queryForList(statementName, parameterObject);
/* 55 */     } else if (Collection.class.isAssignableFrom(targetType)) {
/* 56 */       value = client.queryForList(statementName, parameterObject);
/* 57 */     } else if (targetType.isArray()) {
/* 58 */       List list = client.queryForList(statementName, parameterObject);
/* 59 */       value = listToArray(list, targetType.getComponentType());
/*    */     } else {
/* 61 */       value = client.queryForObject(statementName, parameterObject);
/*    */     } 
/* 63 */     return value;
/*    */   }
/*    */ 
/*    */   
/*    */   private static Object[] listToArray(List list, Class type) {
/* 68 */     Object array = Array.newInstance(type, list.size());
/* 69 */     array = list.toArray((Object[])array);
/* 70 */     return (Object[])array;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/loader/ResultLoader.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */