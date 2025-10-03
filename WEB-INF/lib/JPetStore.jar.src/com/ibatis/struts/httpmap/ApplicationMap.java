/*    */ package com.ibatis.struts.httpmap;
/*    */ 
/*    */ import java.util.Enumeration;
/*    */ import javax.servlet.ServletContext;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ApplicationMap
/*    */   extends BaseHttpMap
/*    */ {
/*    */   private ServletContext context;
/*    */   
/*    */   public ApplicationMap(HttpServletRequest request) {
/* 19 */     this.context = request.getSession().getServletContext();
/*    */   }
/*    */   
/*    */   protected Enumeration getNames() {
/* 23 */     return this.context.getAttributeNames();
/*    */   }
/*    */   
/*    */   protected Object getValue(Object key) {
/* 27 */     return this.context.getAttribute(String.valueOf(key));
/*    */   }
/*    */   
/*    */   protected void putValue(Object key, Object value) {
/* 31 */     this.context.setAttribute(String.valueOf(key), value);
/*    */   }
/*    */   
/*    */   protected void removeValue(Object key) {
/* 35 */     this.context.removeAttribute(String.valueOf(key));
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/httpmap/ApplicationMap.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */