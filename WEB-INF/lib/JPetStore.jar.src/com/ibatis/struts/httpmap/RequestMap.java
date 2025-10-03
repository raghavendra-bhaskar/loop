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
/*    */ public class RequestMap
/*    */   extends BaseHttpMap
/*    */ {
/*    */   private HttpServletRequest request;
/*    */   
/*    */   public RequestMap(HttpServletRequest request) {
/* 20 */     this.request = request;
/*    */   }
/*    */   
/*    */   protected Enumeration getNames() {
/* 24 */     return this.request.getAttributeNames();
/*    */   }
/*    */   
/*    */   protected Object getValue(Object key) {
/* 28 */     return this.request.getAttribute(String.valueOf(key));
/*    */   }
/*    */   
/*    */   protected void putValue(Object key, Object value) {
/* 32 */     this.request.setAttribute(String.valueOf(key), value);
/*    */   }
/*    */   
/*    */   protected void removeValue(Object key) {
/* 36 */     this.request.removeAttribute(String.valueOf(key));
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/httpmap/RequestMap.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */