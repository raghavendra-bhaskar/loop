/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.type.DomTypeMarker;
/*    */ import com.ibatis.sqlmap.engine.type.TypeHandlerFactory;
/*    */ import com.ibatis.sqlmap.engine.type.XmlTypeMarker;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DataExchangeFactory
/*    */ {
/* 17 */   private static final DataExchange DOM_DATA_EXCHANGE = new DomDataExchange();
/* 18 */   private static final DataExchange XML_DATA_EXCHANGE = new XmlDataExchange();
/* 19 */   private static final DataExchange LIST_DATA_EXCHANGE = new ListDataExchange();
/* 20 */   private static final DataExchange MAP_DATA_EXCHANGE = new ComplexDataExchange();
/* 21 */   private static final DataExchange PRIMITIVE_DATA_EXCHANGE = new PrimitiveDataExchange();
/* 22 */   private static final DataExchange COMPLEX_DATA_EXCHANGE = new ComplexDataExchange();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static DataExchange getDataExchangeForClass(Class clazz) {
/* 28 */     DataExchange dataExchange = null;
/* 29 */     if (clazz == null) {
/* 30 */       dataExchange = COMPLEX_DATA_EXCHANGE;
/* 31 */     } else if (DomTypeMarker.class.isAssignableFrom(clazz)) {
/* 32 */       dataExchange = DOM_DATA_EXCHANGE;
/* 33 */     } else if (XmlTypeMarker.class.isAssignableFrom(clazz)) {
/* 34 */       dataExchange = XML_DATA_EXCHANGE;
/* 35 */     } else if (List.class.isAssignableFrom(clazz)) {
/* 36 */       dataExchange = LIST_DATA_EXCHANGE;
/* 37 */     } else if (Map.class.isAssignableFrom(clazz)) {
/* 38 */       dataExchange = MAP_DATA_EXCHANGE;
/* 39 */     } else if (TypeHandlerFactory.getTypeHandler(clazz) != null) {
/* 40 */       dataExchange = PRIMITIVE_DATA_EXCHANGE;
/*    */     } else {
/* 42 */       dataExchange = new JavaBeanDataExchange();
/*    */     } 
/* 44 */     return dataExchange;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/DataExchangeFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */