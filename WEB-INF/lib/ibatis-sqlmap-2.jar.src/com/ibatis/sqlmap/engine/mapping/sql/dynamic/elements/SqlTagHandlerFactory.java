/*    */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SqlTagHandlerFactory
/*    */ {
/* 12 */   private static final Map HANDLER_MAP = new HashMap();
/*    */   
/*    */   static {
/* 15 */     HANDLER_MAP.put("isEmpty", new IsEmptyTagHandler());
/* 16 */     HANDLER_MAP.put("isEqual", new IsEqualTagHandler());
/* 17 */     HANDLER_MAP.put("isGreaterEqual", new IsGreaterEqualTagHandler());
/* 18 */     HANDLER_MAP.put("isGreaterThan", new IsGreaterThanTagHandler());
/* 19 */     HANDLER_MAP.put("isLessEqual", new IsLessEqualTagHandler());
/* 20 */     HANDLER_MAP.put("isLessThan", new IsLessThanTagHandler());
/* 21 */     HANDLER_MAP.put("isNotEmpty", new IsNotEmptyTagHandler());
/* 22 */     HANDLER_MAP.put("isNotEqual", new IsNotEqualTagHandler());
/* 23 */     HANDLER_MAP.put("isNotNull", new IsNotNullTagHandler());
/* 24 */     HANDLER_MAP.put("isNotParameterPresent", new IsNotParameterPresentTagHandler());
/* 25 */     HANDLER_MAP.put("isNotPropertyAvailable", new IsNotPropertyAvailableTagHandler());
/* 26 */     HANDLER_MAP.put("isNull", new IsNullTagHandler());
/* 27 */     HANDLER_MAP.put("isParameterPresent", new IsParameterPresentTagHandler());
/* 28 */     HANDLER_MAP.put("isPropertyAvailable", new IsPropertyAvailableTagHandler());
/* 29 */     HANDLER_MAP.put("iterate", new IterateTagHandler());
/* 30 */     HANDLER_MAP.put("dynamic", new DynamicTagHandler());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static SqlTagHandler getSqlTagHandler(String name) {
/* 37 */     return (SqlTagHandler)HANDLER_MAP.get(name);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/SqlTagHandlerFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */