/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.MalformedURLException;
/*     */ import java.util.Map;
/*     */ import javax.servlet.http.HttpServletResponse;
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
/*     */ public class RedirectTag
/*     */   extends TagSupport
/*     */ {
/*  92 */   protected String anchor = null;
/*     */   
/*     */   public String getAnchor() {
/*  95 */     return this.anchor;
/*     */   }
/*     */   
/*     */   public void setAnchor(String anchor) {
/*  99 */     this.anchor = anchor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 106 */   protected String forward = null;
/*     */   
/*     */   public String getForward() {
/* 109 */     return this.forward;
/*     */   }
/*     */   
/*     */   public void setForward(String forward) {
/* 113 */     this.forward = forward;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 120 */   protected String href = null;
/*     */   
/*     */   public String getHref() {
/* 123 */     return this.href;
/*     */   }
/*     */   
/*     */   public void setHref(String href) {
/* 127 */     this.href = href;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 134 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.logic.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 142 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 145 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 149 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 157 */   protected String page = null;
/*     */   
/*     */   public String getPage() {
/* 160 */     return this.page;
/*     */   }
/*     */   
/*     */   public void setPage(String page) {
/* 164 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 171 */   protected String paramId = null;
/*     */   
/*     */   public String getParamId() {
/* 174 */     return this.paramId;
/*     */   }
/*     */   
/*     */   public void setParamId(String paramId) {
/* 178 */     this.paramId = paramId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 185 */   protected String paramName = null;
/*     */   
/*     */   public String getParamName() {
/* 188 */     return this.paramName;
/*     */   }
/*     */   
/*     */   public void setParamName(String paramName) {
/* 192 */     this.paramName = paramName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 199 */   protected String paramProperty = null;
/*     */   
/*     */   public String getParamProperty() {
/* 202 */     return this.paramProperty;
/*     */   }
/*     */   
/*     */   public void setParamProperty(String paramProperty) {
/* 206 */     this.paramProperty = paramProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 213 */   protected String paramScope = null;
/*     */   
/*     */   public String getParamScope() {
/* 216 */     return this.paramScope;
/*     */   }
/*     */   
/*     */   public void setParamScope(String paramScope) {
/* 220 */     this.paramScope = paramScope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 227 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 230 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 234 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 241 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 244 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 248 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean transaction = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getTransaction() {
/* 258 */     return this.transaction;
/*     */   }
/*     */   
/*     */   public void setTransaction(boolean transaction) {
/* 262 */     this.transaction = transaction;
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
/* 276 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 289 */     Map params = RequestUtils.computeParameters(this.pageContext, this.paramId, this.paramName, this.paramProperty, this.paramScope, this.name, this.property, this.scope, this.transaction);
/*     */ 
/*     */     
/* 292 */     String url = null;
/*     */     try {
/* 294 */       url = RequestUtils.computeURL(this.pageContext, this.forward, this.href, this.page, params, this.anchor, true);
/*     */     } catch (MalformedURLException e) {
/*     */       
/* 297 */       RequestUtils.saveException(this.pageContext, e);
/* 298 */       throw new JspException(messages.getMessage("redirect.url", e.toString()));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 303 */     HttpServletResponse response = (HttpServletResponse)this.pageContext.getResponse();
/*     */     
/*     */     try {
/* 306 */       response.sendRedirect(url);
/*     */     } catch (IOException e) {
/* 308 */       RequestUtils.saveException(this.pageContext, e);
/* 309 */       throw new JspException(e.getMessage());
/*     */     } 
/*     */ 
/*     */     
/* 313 */     return 5;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 323 */     super.release();
/* 324 */     this.anchor = null;
/* 325 */     this.forward = null;
/* 326 */     this.href = null;
/* 327 */     this.name = null;
/* 328 */     this.page = null;
/* 329 */     this.paramId = null;
/* 330 */     this.paramName = null;
/* 331 */     this.paramProperty = null;
/* 332 */     this.paramScope = null;
/* 333 */     this.property = null;
/* 334 */     this.scope = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/RedirectTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */