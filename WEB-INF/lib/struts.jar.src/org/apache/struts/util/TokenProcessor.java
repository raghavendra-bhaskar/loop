/*     */ package org.apache.struts.util;
/*     */ 
/*     */ import java.security.MessageDigest;
/*     */ import java.security.NoSuchAlgorithmException;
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
/*     */ public class TokenProcessor
/*     */ {
/*  89 */   private static TokenProcessor instance = new TokenProcessor();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TokenProcessor getInstance() {
/*  95 */     return instance;
/*     */   }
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
/*     */   public synchronized boolean isTokenValid(HttpServletRequest request) {
/* 122 */     return isTokenValid(request, false);
/*     */   }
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
/*     */   public synchronized boolean isTokenValid(HttpServletRequest request, boolean reset) {
/* 145 */     HttpSession session = request.getSession(false);
/* 146 */     if (session == null) {
/* 147 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 152 */     String saved = (String)session.getAttribute("org.apache.struts.action.TOKEN");
/* 153 */     if (saved == null) {
/* 154 */       return false;
/*     */     }
/*     */     
/* 157 */     if (reset) {
/* 158 */       resetToken(request);
/*     */     }
/*     */ 
/*     */     
/* 162 */     String token = request.getParameter("org.apache.struts.taglib.html.TOKEN");
/* 163 */     if (token == null) {
/* 164 */       return false;
/*     */     }
/*     */     
/* 167 */     return saved.equals(token);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void resetToken(HttpServletRequest request) {
/* 179 */     HttpSession session = request.getSession(false);
/* 180 */     if (session == null) {
/*     */       return;
/*     */     }
/* 183 */     session.removeAttribute("org.apache.struts.action.TOKEN");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void saveToken(HttpServletRequest request) {
/* 194 */     HttpSession session = request.getSession();
/* 195 */     String token = generateToken(request);
/* 196 */     if (token != null) {
/* 197 */       session.setAttribute("org.apache.struts.action.TOKEN", token);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String generateToken(HttpServletRequest request) {
/* 210 */     HttpSession session = request.getSession();
/*     */     try {
/* 212 */       byte[] id = session.getId().getBytes();
/* 213 */       byte[] now = (new Long(System.currentTimeMillis())).toString().getBytes();
/* 214 */       MessageDigest md = MessageDigest.getInstance("MD5");
/* 215 */       md.update(id);
/* 216 */       md.update(now);
/* 217 */       return toHex(md.digest());
/*     */     } catch (IllegalStateException e) {
/*     */       
/* 220 */       return null;
/*     */     } catch (NoSuchAlgorithmException e) {
/* 222 */       return null;
/*     */     } 
/*     */   }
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
/*     */   public String toHex(byte[] buffer) {
/* 236 */     StringBuffer sb = new StringBuffer();
/* 237 */     String s = null;
/* 238 */     for (int i = 0; i < buffer.length; i++) {
/* 239 */       s = Integer.toHexString(buffer[i] & 0xFF);
/* 240 */       if (s.length() < 2) {
/* 241 */         sb.append('0');
/*     */       }
/* 243 */       sb.append(s);
/*     */     } 
/* 245 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/util/TokenProcessor.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */