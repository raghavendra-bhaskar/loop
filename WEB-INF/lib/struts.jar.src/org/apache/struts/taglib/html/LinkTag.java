/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.net.MalformedURLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.Tag;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.taglib.logic.IterateTag;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ import org.apache.struts.util.ResponseUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LinkTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  92 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 101 */   protected String anchor = null;
/*     */   
/*     */   public String getAnchor() {
/* 104 */     return this.anchor;
/*     */   }
/*     */   
/*     */   public void setAnchor(String anchor) {
/* 108 */     this.anchor = anchor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected String forward = null;
/*     */   
/*     */   public String getForward() {
/* 118 */     return this.forward;
/*     */   }
/*     */   
/*     */   public void setForward(String forward) {
/* 122 */     this.forward = forward;
/*     */   }
/*     */ 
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
/* 143 */   protected String linkName = null;
/*     */   
/*     */   public String getLinkName() {
/* 146 */     return this.linkName;
/*     */   }
/*     */   
/*     */   public void setLinkName(String linkName) {
/* 150 */     this.linkName = linkName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 157 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 167 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 171 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 179 */   protected String page = null;
/*     */   
/*     */   public String getPage() {
/* 182 */     return this.page;
/*     */   }
/*     */   
/*     */   public void setPage(String page) {
/* 186 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 194 */   protected String action = null;
/*     */   
/*     */   public String getAction() {
/* 197 */     return this.action;
/*     */   }
/*     */   
/*     */   public void setAction(String action) {
/* 201 */     this.action = action;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 208 */   protected String paramId = null;
/*     */   
/*     */   public String getParamId() {
/* 211 */     return this.paramId;
/*     */   }
/*     */   
/*     */   public void setParamId(String paramId) {
/* 215 */     this.paramId = paramId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 222 */   protected String paramName = null;
/*     */   
/*     */   public String getParamName() {
/* 225 */     return this.paramName;
/*     */   }
/*     */   
/*     */   public void setParamName(String paramName) {
/* 229 */     this.paramName = paramName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 236 */   protected String paramProperty = null;
/*     */   
/*     */   public String getParamProperty() {
/* 239 */     return this.paramProperty;
/*     */   }
/*     */   
/*     */   public void setParamProperty(String paramProperty) {
/* 243 */     this.paramProperty = paramProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 250 */   protected String paramScope = null;
/*     */   
/*     */   public String getParamScope() {
/* 253 */     return this.paramScope;
/*     */   }
/*     */   
/*     */   public void setParamScope(String paramScope) {
/* 257 */     this.paramScope = paramScope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 264 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 267 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 271 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 278 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 281 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 285 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 292 */   protected String target = null;
/*     */   
/*     */   public String getTarget() {
/* 295 */     return this.target;
/*     */   }
/*     */   
/*     */   public void setTarget(String target) {
/* 299 */     this.target = target;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean transaction = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getTransaction() {
/* 309 */     return this.transaction;
/*     */   }
/*     */   
/*     */   public void setTransaction(boolean transaction) {
/* 313 */     this.transaction = transaction;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 319 */   protected String indexId = null;
/*     */   
/*     */   public String getIndexId() {
/* 322 */     return this.indexId;
/*     */   }
/*     */   
/*     */   public void setIndexId(String indexId) {
/* 326 */     this.indexId = indexId;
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
/*     */   public int doStartTag() throws JspException {
/* 342 */     if (this.linkName != null) {
/* 343 */       StringBuffer stringBuffer = new StringBuffer("<a name=\"");
/* 344 */       stringBuffer.append(this.linkName);
/* 345 */       stringBuffer.append("\">");
/* 346 */       ResponseUtils.write(this.pageContext, stringBuffer.toString());
/* 347 */       return 2;
/*     */     } 
/*     */ 
/*     */     
/* 351 */     StringBuffer results = new StringBuffer("<a href=\"");
/*     */     
/* 353 */     results.append(calculateURL());
/* 354 */     results.append("\"");
/* 355 */     if (this.target != null) {
/* 356 */       results.append(" target=\"");
/* 357 */       results.append(this.target);
/* 358 */       results.append("\"");
/*     */     } 
/* 360 */     if (this.accesskey != null) {
/* 361 */       results.append(" accesskey=\"");
/* 362 */       results.append(this.accesskey);
/* 363 */       results.append("\"");
/*     */     } 
/* 365 */     if (this.tabindex != null) {
/* 366 */       results.append(" tabindex=\"");
/* 367 */       results.append(this.tabindex);
/* 368 */       results.append("\"");
/*     */     } 
/* 370 */     results.append(prepareStyles());
/* 371 */     results.append(prepareEventHandlers());
/* 372 */     results.append(">");
/*     */ 
/*     */     
/* 375 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 378 */     this.text = null;
/* 379 */     return 2;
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
/*     */   public int doAfterBody() throws JspException {
/* 392 */     if (this.bodyContent != null) {
/* 393 */       String value = this.bodyContent.getString().trim();
/* 394 */       if (value.length() > 0)
/* 395 */         this.text = value; 
/*     */     } 
/* 397 */     return 0;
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
/* 410 */     StringBuffer results = new StringBuffer();
/* 411 */     if (this.text != null)
/* 412 */       results.append(this.text); 
/* 413 */     results.append("</a>");
/*     */ 
/*     */     
/* 416 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 419 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 429 */     super.release();
/* 430 */     this.anchor = null;
/* 431 */     this.forward = null;
/* 432 */     this.href = null;
/* 433 */     this.linkName = null;
/* 434 */     this.name = null;
/* 435 */     this.page = null;
/* 436 */     this.action = null;
/* 437 */     this.paramId = null;
/* 438 */     this.paramName = null;
/* 439 */     this.paramProperty = null;
/* 440 */     this.paramScope = null;
/* 441 */     this.property = null;
/* 442 */     this.scope = null;
/* 443 */     this.target = null;
/* 444 */     this.text = null;
/* 445 */     this.transaction = false;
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
/*     */   protected String calculateURL() throws JspException {
/* 462 */     Map params = RequestUtils.computeParameters(this.pageContext, this.paramId, this.paramName, this.paramProperty, this.paramScope, this.name, this.property, this.scope, this.transaction);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 468 */     if (this.indexed) {
/*     */ 
/*     */       
/* 471 */       IterateTag iterateTag = (IterateTag)TagSupport.findAncestorWithClass((Tag)this, IterateTag.class);
/*     */       
/* 473 */       if (iterateTag == null) {
/*     */ 
/*     */         
/* 476 */         JspException e = new JspException(messages.getMessage("indexed.noEnclosingIterate"));
/*     */         
/* 478 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 479 */         throw e;
/*     */       } 
/*     */ 
/*     */       
/* 483 */       if (params == null) {
/* 484 */         params = new HashMap();
/*     */       }
/* 486 */       if (this.indexId != null) {
/* 487 */         params.put(this.indexId, Integer.toString(iterateTag.getIndex()));
/*     */       } else {
/* 489 */         params.put("index", Integer.toString(iterateTag.getIndex()));
/*     */       } 
/*     */     } 
/*     */     
/* 493 */     String url = null;
/*     */     try {
/* 495 */       url = RequestUtils.computeURL(this.pageContext, this.forward, this.href, this.page, this.action, params, this.anchor, false);
/*     */     } catch (MalformedURLException e) {
/*     */       
/* 498 */       RequestUtils.saveException(this.pageContext, e);
/* 499 */       throw new JspException(messages.getMessage("rewrite.url", e.toString()));
/*     */     } 
/*     */     
/* 502 */     return url;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/LinkTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */