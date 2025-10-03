/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.common.minixml.MiniDom;
/*    */ import com.ibatis.common.minixml.MiniParser;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.BasicResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMapping;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class XmlDataExchange
/*    */   extends BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/*    */   public void initialize(Map properties) {}
/*    */   
/*    */   public Object[] getData(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 23 */     MiniDom dom = (new MiniParser((String)parameterObject)).getDom();
/*    */     
/* 25 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 26 */     Object[] values = new Object[mappings.length];
/*    */     
/* 28 */     for (int i = 0; i < mappings.length; i++) {
/* 29 */       values[i] = dom.getValue(mappings[i].getPropertyName());
/*    */     }
/*    */     
/* 32 */     return values;
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ResultMap resultMap, Object resultObject, Object[] values) {
/* 36 */     String name = ((BasicResultMap)resultMap).getXmlName();
/* 37 */     if (name == null) {
/* 38 */       name = "result";
/*    */     }
/*    */     
/* 41 */     MiniDom dom = new MiniDom(name);
/*    */     
/* 43 */     ResultMapping[] mappings = resultMap.getResultMappings();
/*    */     
/* 45 */     for (int i = 0; i < mappings.length; i++) {
/* 46 */       if (values[i] != null) {
/* 47 */         dom.setValue(mappings[i].getPropertyName(), values[i].toString());
/*    */       }
/*    */     } 
/*    */     
/* 51 */     dom.setIgnoreRoot(request.getSession().isIgnoreDomRoot());
/*    */     
/* 53 */     return dom.toString();
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ParameterMap parameterMap, Object parameterObject, Object[] values) {
/* 57 */     MiniDom dom = new MiniDom("outparam");
/*    */     
/* 59 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/*    */     
/* 61 */     for (int i = 0; i < mappings.length; i++) {
/* 62 */       if (values[i] != null) {
/* 63 */         dom.setValue(mappings[i].getPropertyName(), values[i].toString());
/*    */       }
/*    */     } 
/*    */     
/* 67 */     return dom.toString();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/XmlDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */