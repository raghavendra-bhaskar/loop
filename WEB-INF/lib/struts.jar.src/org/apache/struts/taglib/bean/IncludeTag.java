/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.net.URLConnection;
/*     */ import java.util.Map;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ import org.apache.struts.util.RequestUtils;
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
/*     */ 
/*     */ 
/*     */ public class IncludeTag
/*     */   extends TagSupport
/*     */ {
/*     */   protected static final int BUFFER_SIZE = 256;
/* 102 */   protected String anchor = null;
/*     */   
/*     */   public String getAnchor() {
/* 105 */     return this.anchor;
/*     */   }
/*     */   
/*     */   public void setAnchor(String anchor) {
/* 109 */     this.anchor = anchor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 116 */   protected String forward = null;
/*     */   
/*     */   public String getForward() {
/* 119 */     return this.forward;
/*     */   }
/*     */   
/*     */   public void setForward(String forward) {
/* 123 */     this.forward = forward;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 129 */   protected String href = null;
/*     */   
/*     */   public String getHref() {
/* 132 */     return this.href;
/*     */   }
/*     */   
/*     */   public void setHref(String href) {
/* 136 */     this.href = href;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 143 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/* 146 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 150 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 156 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 166 */     this.page = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 172 */   protected String page = null;
/*     */   
/*     */   public String getPage() {
/* 175 */     return this.page;
/*     */   }
/*     */   
/*     */   public void setPage(String page) {
/* 179 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean transaction = false;
/*     */ 
/*     */   
/*     */   public boolean getTransaction() {
/* 188 */     return this.transaction;
/*     */   }
/*     */   
/*     */   public void setTransaction(boolean transaction) {
/* 192 */     this.transaction = transaction;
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
/*     */   public int doStartTag() throws JspException {
/* 206 */     Map params = RequestUtils.computeParameters(this.pageContext, null, null, null, null, null, null, null, this.transaction);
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
/* 218 */     String urlString = null;
/* 219 */     URL url = null;
/*     */     try {
/* 221 */       urlString = RequestUtils.computeURL(this.pageContext, this.forward, this.href, this.page, params, this.anchor, false);
/*     */       
/* 223 */       if (urlString.indexOf(':') < 0) {
/* 224 */         HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 225 */         url = new URL(RequestUtils.requestURL(request), urlString);
/*     */       } else {
/* 227 */         url = new URL(urlString);
/*     */       } 
/*     */     } catch (MalformedURLException e) {
/* 230 */       RequestUtils.saveException(this.pageContext, e);
/* 231 */       throw new JspException(messages.getMessage("include.url", e.toString()));
/*     */     } 
/*     */     
/* 234 */     URLConnection conn = null;
/*     */     
/*     */     try {
/* 237 */       conn = url.openConnection();
/* 238 */       conn.setAllowUserInteraction(false);
/* 239 */       conn.setDoInput(true);
/* 240 */       conn.setDoOutput(false);
/*     */       
/* 242 */       HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 243 */       if (conn instanceof java.net.HttpURLConnection && urlString.startsWith(request.getContextPath()) && request.getRequestedSessionId() != null && request.isRequestedSessionIdFromCookie()) {
/*     */ 
/*     */ 
/*     */         
/* 247 */         StringBuffer stringBuffer = new StringBuffer("JSESSIONID=");
/* 248 */         stringBuffer.append(request.getRequestedSessionId());
/* 249 */         conn.setRequestProperty("Cookie", stringBuffer.toString());
/*     */       } 
/*     */       
/* 252 */       conn.connect();
/*     */     } catch (Exception e) {
/* 254 */       RequestUtils.saveException(this.pageContext, e);
/* 255 */       throw new JspException(messages.getMessage("include.open", url.toString(), e.toString()));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 260 */     StringBuffer sb = new StringBuffer();
/*     */     try {
/* 262 */       BufferedInputStream is = new BufferedInputStream(conn.getInputStream());
/* 263 */       InputStreamReader in = new InputStreamReader(is);
/* 264 */       char[] buffer = new char[256];
/* 265 */       int n = 0;
/*     */       while (true) {
/* 267 */         n = in.read(buffer);
/* 268 */         if (n < 1)
/*     */           break; 
/* 270 */         sb.append(buffer, 0, n);
/*     */       } 
/* 272 */       in.close();
/*     */     } catch (Exception e) {
/* 274 */       RequestUtils.saveException(this.pageContext, e);
/* 275 */       throw new JspException(messages.getMessage("include.read", url.toString(), e.toString()));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 280 */     this.pageContext.setAttribute(this.id, sb.toString());
/*     */ 
/*     */     
/* 283 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 290 */     super.release();
/* 291 */     this.anchor = null;
/* 292 */     this.forward = null;
/* 293 */     this.href = null;
/* 294 */     this.id = null;
/* 295 */     this.page = null;
/* 296 */     this.transaction = false;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/IncludeTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */