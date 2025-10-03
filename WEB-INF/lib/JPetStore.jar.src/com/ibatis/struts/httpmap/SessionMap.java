/*    */ package com.ibatis.struts.httpmap;
/*    */ 
/*    */ import java.util.Enumeration;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpSession;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SessionMap
/*    */   extends BaseHttpMap
/*    */ {
/*    */   private HttpSession session;
/*    */   
/*    */   public SessionMap(HttpServletRequest request) {
/* 21 */     this.session = request.getSession();
/*    */   }
/*    */   
/*    */   protected Enumeration getNames() {
/* 25 */     return this.session.getAttributeNames();
/*    */   }
/*    */   
/*    */   protected Object getValue(Object key) {
/* 29 */     return this.session.getAttribute(String.valueOf(key));
/*    */   }
/*    */   
/*    */   protected void putValue(Object key, Object value) {
/* 33 */     this.session.setAttribute(String.valueOf(key), value);
/*    */   }
/*    */   
/*    */   protected void removeValue(Object key) {
/* 37 */     this.session.removeAttribute(String.valueOf(key));
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/httpmap/SessionMap.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */