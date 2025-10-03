/*    */ package com.ibatis.struts.httpmap;
/*    */ 
/*    */ import java.util.Enumeration;
/*    */ import javax.servlet.http.Cookie;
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
/*    */ public class CookieMap
/*    */   extends BaseHttpMap
/*    */ {
/*    */   private Cookie[] cookies;
/*    */   
/*    */   public CookieMap(HttpServletRequest request) {
/* 21 */     this.cookies = request.getCookies();
/*    */   }
/*    */   
/*    */   protected Enumeration getNames() {
/* 25 */     return new CookieEnumerator(this.cookies);
/*    */   }
/*    */   
/*    */   protected Object getValue(Object key) {
/* 29 */     for (int i = 0; i < this.cookies.length; i++) {
/* 30 */       if (key.equals(this.cookies[i].getName())) {
/* 31 */         return this.cookies[i].getValue();
/*    */       }
/*    */     } 
/* 34 */     return null;
/*    */   }
/*    */   
/*    */   protected void putValue(Object key, Object value) {
/* 38 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   protected void removeValue(Object key) {
/* 42 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private class CookieEnumerator
/*    */     implements Enumeration
/*    */   {
/* 50 */     private int i = 0;
/*    */     private Cookie[] cookieArray;
/*    */     private final CookieMap this$0;
/*    */     
/*    */     public CookieEnumerator(Cookie[] cookies) {
/* 55 */       this.cookieArray = cookies;
/*    */     }
/*    */     
/*    */     public synchronized boolean hasMoreElements() {
/* 59 */       return (this.cookieArray.length > this.i);
/*    */     }
/*    */     
/*    */     public synchronized Object nextElement() {
/* 63 */       Object element = this.cookieArray[this.i];
/* 64 */       this.i++;
/* 65 */       return element;
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/httpmap/CookieMap.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */