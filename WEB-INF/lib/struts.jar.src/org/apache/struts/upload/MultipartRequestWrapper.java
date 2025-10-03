/*     */ package org.apache.struts.upload;
/*     */ 
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.security.Principal;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Vector;
/*     */ import javax.servlet.RequestDispatcher;
/*     */ import javax.servlet.ServletInputStream;
/*     */ import javax.servlet.http.Cookie;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpSession;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultipartRequestWrapper
/*     */   implements HttpServletRequest
/*     */ {
/*     */   protected Map parameters;
/*     */   protected HttpServletRequest request;
/*     */   
/*     */   public MultipartRequestWrapper(HttpServletRequest request) {
/* 108 */     this.request = request;
/* 109 */     this.parameters = new HashMap();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String name, String value) {
/* 118 */     String[] mValue = (String[])this.parameters.get(name);
/* 119 */     if (mValue == null) {
/* 120 */       mValue = new String[0];
/*     */     }
/* 122 */     String[] newValue = new String[mValue.length + 1];
/* 123 */     System.arraycopy(mValue, 0, newValue, 0, mValue.length);
/* 124 */     newValue[mValue.length] = value;
/*     */     
/* 126 */     this.parameters.put(name, newValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParameter(String name) {
/* 136 */     String value = this.request.getParameter(name);
/* 137 */     if (value == null) {
/* 138 */       String[] mValue = (String[])this.parameters.get(name);
/* 139 */       if (mValue != null && mValue.length > 0) {
/* 140 */         value = mValue[0];
/*     */       }
/*     */     } 
/* 143 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Enumeration getParameterNames() {
/* 152 */     Enumeration baseParams = this.request.getParameterNames();
/* 153 */     Vector list = new Vector();
/* 154 */     while (baseParams.hasMoreElements()) {
/* 155 */       list.add(baseParams.nextElement());
/*     */     }
/* 157 */     Collection multipartParams = this.parameters.keySet();
/* 158 */     Iterator iterator = multipartParams.iterator();
/* 159 */     while (iterator.hasNext()) {
/* 160 */       list.add(iterator.next());
/*     */     }
/* 162 */     return Collections.enumeration(list);
/*     */   }
/*     */   
/*     */   public String[] getParameterValues(String name) {
/* 166 */     String[] value = this.request.getParameterValues(name);
/* 167 */     if (value == null) {
/* 168 */       value = (String[])this.parameters.get(name);
/*     */     }
/* 170 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpServletRequest getRequest() {
/* 177 */     return this.request;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getAttribute(String name) {
/* 182 */     return this.request.getAttribute(name);
/*     */   }
/*     */   public Enumeration getAttributeNames() {
/* 185 */     return this.request.getAttributeNames();
/*     */   }
/*     */   public String getCharacterEncoding() {
/* 188 */     return this.request.getCharacterEncoding();
/*     */   }
/*     */   public int getContentLength() {
/* 191 */     return this.request.getContentLength();
/*     */   }
/*     */   public String getContentType() {
/* 194 */     return this.request.getContentType();
/*     */   }
/*     */   public ServletInputStream getInputStream() throws IOException {
/* 197 */     return this.request.getInputStream();
/*     */   }
/*     */   public String getProtocol() {
/* 200 */     return this.request.getProtocol();
/*     */   }
/*     */   public String getScheme() {
/* 203 */     return this.request.getScheme();
/*     */   }
/*     */   public String getServerName() {
/* 206 */     return this.request.getServerName();
/*     */   }
/*     */   public int getServerPort() {
/* 209 */     return this.request.getServerPort();
/*     */   }
/*     */   public BufferedReader getReader() throws IOException {
/* 212 */     return this.request.getReader();
/*     */   }
/*     */   public String getRemoteAddr() {
/* 215 */     return this.request.getRemoteAddr();
/*     */   }
/*     */   public String getRemoteHost() {
/* 218 */     return this.request.getRemoteHost();
/*     */   }
/*     */   public void setAttribute(String name, Object o) {
/* 221 */     this.request.setAttribute(name, o);
/*     */   }
/*     */   public void removeAttribute(String name) {
/* 224 */     this.request.removeAttribute(name);
/*     */   }
/*     */   public Locale getLocale() {
/* 227 */     return this.request.getLocale();
/*     */   }
/*     */   public Enumeration getLocales() {
/* 230 */     return this.request.getLocales();
/*     */   }
/*     */   public boolean isSecure() {
/* 233 */     return this.request.isSecure();
/*     */   }
/*     */   public RequestDispatcher getRequestDispatcher(String path) {
/* 236 */     return this.request.getRequestDispatcher(path);
/*     */   }
/*     */   public String getRealPath(String path) {
/* 239 */     return this.request.getRealPath(path);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAuthType() {
/* 244 */     return this.request.getAuthType();
/*     */   }
/*     */   public Cookie[] getCookies() {
/* 247 */     return this.request.getCookies();
/*     */   }
/*     */   public long getDateHeader(String name) {
/* 250 */     return this.request.getDateHeader(name);
/*     */   }
/*     */   public String getHeader(String name) {
/* 253 */     return this.request.getHeader(name);
/*     */   }
/*     */   public Enumeration getHeaders(String name) {
/* 256 */     return this.request.getHeaders(name);
/*     */   }
/*     */   public Enumeration getHeaderNames() {
/* 259 */     return this.request.getHeaderNames();
/*     */   }
/*     */   public int getIntHeader(String name) {
/* 262 */     return this.request.getIntHeader(name);
/*     */   }
/*     */   public String getMethod() {
/* 265 */     return this.request.getMethod();
/*     */   }
/*     */   public String getPathInfo() {
/* 268 */     return this.request.getPathInfo();
/*     */   }
/*     */   public String getPathTranslated() {
/* 271 */     return this.request.getPathTranslated();
/*     */   }
/*     */   public String getContextPath() {
/* 274 */     return this.request.getContextPath();
/*     */   }
/*     */   public String getQueryString() {
/* 277 */     return this.request.getQueryString();
/*     */   }
/*     */   public String getRemoteUser() {
/* 280 */     return this.request.getRemoteUser();
/*     */   }
/*     */   public boolean isUserInRole(String user) {
/* 283 */     return this.request.isUserInRole(user);
/*     */   }
/*     */   public Principal getUserPrincipal() {
/* 286 */     return this.request.getUserPrincipal();
/*     */   }
/*     */   public String getRequestedSessionId() {
/* 289 */     return this.request.getRequestedSessionId();
/*     */   }
/*     */   public String getRequestURI() {
/* 292 */     return this.request.getRequestURI();
/*     */   }
/*     */   public String getServletPath() {
/* 295 */     return this.request.getServletPath();
/*     */   }
/*     */   public HttpSession getSession(boolean create) {
/* 298 */     return this.request.getSession(create);
/*     */   }
/*     */   public HttpSession getSession() {
/* 301 */     return this.request.getSession();
/*     */   }
/*     */   public boolean isRequestedSessionIdValid() {
/* 304 */     return this.request.isRequestedSessionIdValid();
/*     */   }
/*     */   public boolean isRequestedSessionIdFromURL() {
/* 307 */     return this.request.isRequestedSessionIdFromURL();
/*     */   }
/*     */   public boolean isRequestedSessionIdFromUrl() {
/* 310 */     return this.request.isRequestedSessionIdFromUrl();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getParameterMap() {
/* 320 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCharacterEncoding(String encoding) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StringBuffer getRequestURL() {
/* 336 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRequestedSessionIdFromCookie() {
/* 344 */     return false;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/MultipartRequestWrapper.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */