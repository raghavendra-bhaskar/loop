/*    */ package com.ibatis.sqlmap.engine.exchange;
/*    */ 
/*    */ import com.ibatis.common.beans.Probe;
/*    */ import com.ibatis.common.beans.ProbeFactory;
/*    */ import com.ibatis.sqlmap.client.SqlMapException;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.BasicResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*    */ import com.ibatis.sqlmap.engine.mapping.result.ResultMapping;
/*    */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*    */ import java.util.Map;
/*    */ import javax.xml.parsers.DocumentBuilderFactory;
/*    */ import javax.xml.parsers.ParserConfigurationException;
/*    */ import org.w3c.dom.Document;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DomDataExchange
/*    */   extends BaseDataExchange
/*    */   implements DataExchange
/*    */ {
/*    */   public void initialize(Map properties) {}
/*    */   
/*    */   public Object[] getData(RequestScope request, ParameterMap parameterMap, Object parameterObject) {
/* 30 */     Probe probe = ProbeFactory.getProbe(parameterObject);
/*    */     
/* 32 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/* 33 */     Object[] values = new Object[mappings.length];
/*    */     
/* 35 */     for (int i = 0; i < mappings.length; i++) {
/* 36 */       values[i] = probe.getObject(parameterObject, mappings[i].getPropertyName());
/*    */     }
/*    */     
/* 39 */     return values;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object setData(RequestScope request, ResultMap resultMap, Object resultObject, Object[] values) {
/* 44 */     String name = ((BasicResultMap)resultMap).getXmlName();
/* 45 */     if (name == null) {
/* 46 */       name = "result";
/*    */     }
/*    */     
/* 49 */     if (resultObject == null) {
/*    */       try {
/* 51 */         Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
/* 52 */         doc.appendChild(doc.createElement(name));
/* 53 */         resultObject = doc;
/* 54 */       } catch (ParserConfigurationException e) {
/* 55 */         throw new SqlMapException("Error creating new Document for DOM result.  Cause: " + e, e);
/*    */       } 
/*    */     }
/*    */     
/* 59 */     Probe probe = ProbeFactory.getProbe(resultObject);
/*    */     
/* 61 */     ResultMapping[] mappings = resultMap.getResultMappings();
/*    */     
/* 63 */     for (int i = 0; i < mappings.length; i++) {
/* 64 */       if (values[i] != null) {
/* 65 */         probe.setObject(resultObject, mappings[i].getPropertyName(), values[i]);
/*    */       }
/*    */     } 
/*    */     
/* 69 */     return resultObject;
/*    */   }
/*    */   
/*    */   public Object setData(RequestScope request, ParameterMap parameterMap, Object parameterObject, Object[] values) {
/* 73 */     Probe probe = ProbeFactory.getProbe(parameterObject);
/*    */     
/* 75 */     ParameterMapping[] mappings = parameterMap.getParameterMappings();
/*    */     
/* 77 */     for (int i = 0; i < mappings.length; i++) {
/* 78 */       if (values[i] != null) {
/* 79 */         probe.setObject(parameterObject, mappings[i].getPropertyName(), values[i]);
/*    */       }
/*    */     } 
/*    */     
/* 83 */     return parameterObject;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/exchange/DomDataExchange.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */