/*    */ package com.ibatis.struts.httpmap;
/*    */ 
/*    */ import java.util.Enumeration;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParameterMap
/*    */   extends BaseHttpMap
/*    */ {
/*    */   private HttpServletRequest request;
/*    */   
/*    */   public ParameterMap(HttpServletRequest request) {
/* 20 */     this.request = request;
/*    */   }
/*    */   
/*    */   protected Enumeration getNames() {
/* 24 */     return this.request.getParameterNames();
/*    */   }
/*    */   
/*    */   protected Object getValue(Object key) {
/* 28 */     return this.request.getParameter(String.valueOf(key));
/*    */   }
/*    */   
/*    */   protected Object[] getValues(Object key) {
/* 32 */     return (Object[])this.request.getParameterValues(String.valueOf(key));
/*    */   }
/*    */   
/*    */   protected void putValue(Object key, Object value) {
/* 36 */     throw new UnsupportedOperationException("Cannot put value to ParameterMap.");
/*    */   }
/*    */   
/*    */   protected void removeValue(Object key) {
/* 40 */     throw new UnsupportedOperationException("Cannot remove value from ParameterMap.");
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/httpmap/ParameterMap.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */