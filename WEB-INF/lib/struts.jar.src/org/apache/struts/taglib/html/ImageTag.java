/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.config.ModuleConfig;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImageTag
/*     */   extends SubmitTag
/*     */ {
/*  91 */   protected String align = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAlign() {
/*  97 */     return this.align;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAlign(String align) {
/* 104 */     this.align = align;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 111 */   protected String border = null;
/*     */   
/*     */   public String getBorder() {
/* 114 */     return this.border;
/*     */   }
/*     */   
/*     */   public void setBorder(String border) {
/* 118 */     this.border = border;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected String page = null;
/*     */   
/*     */   public String getPage() {
/* 128 */     return this.page;
/*     */   }
/*     */   
/*     */   public void setPage(String page) {
/* 132 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 139 */   protected String pageKey = null;
/*     */   
/*     */   public String getPageKey() {
/* 142 */     return this.pageKey;
/*     */   }
/*     */   
/*     */   public void setPageKey(String pageKey) {
/* 146 */     this.pageKey = pageKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 153 */   protected String property = "";
/*     */   
/*     */   public String getProperty() {
/* 156 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 160 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 167 */   protected String src = null;
/*     */   
/*     */   public String getSrc() {
/* 170 */     return this.src;
/*     */   }
/*     */   
/*     */   public void setSrc(String src) {
/* 174 */     this.src = src;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 181 */   protected String srcKey = null;
/*     */   
/*     */   public String getSrcKey() {
/* 184 */     return this.srcKey;
/*     */   }
/*     */   
/*     */   public void setSrcKey(String srcKey) {
/* 188 */     this.srcKey = srcKey;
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
/* 202 */     return 2;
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
/*     */   public int doEndTag() throws JspException {
/* 217 */     HttpServletResponse response = (HttpServletResponse)this.pageContext.getResponse();
/*     */     
/* 219 */     String tmp = null;
/* 220 */     StringBuffer results = new StringBuffer();
/* 221 */     results.append("<input type=\"image\"");
/* 222 */     if (this.property != null) {
/* 223 */       results.append(" name=\"");
/* 224 */       results.append(this.property);
/*     */       
/* 226 */       if (this.indexed)
/* 227 */         prepareIndex(results, null); 
/* 228 */       results.append("\"");
/*     */     } 
/*     */     
/* 231 */     tmp = src();
/* 232 */     if (tmp != null) {
/* 233 */       results.append(" src=\"");
/* 234 */       results.append(response.encodeURL(tmp));
/* 235 */       results.append("\"");
/*     */     } 
/* 237 */     if (this.align != null) {
/* 238 */       results.append(" align=\"");
/* 239 */       results.append(this.align);
/* 240 */       results.append("\"");
/*     */     } 
/* 242 */     if (this.border != null) {
/* 243 */       results.append(" border=\"");
/* 244 */       results.append(this.border);
/* 245 */       results.append("\"");
/*     */     } 
/* 247 */     if (this.value != null) {
/* 248 */       results.append(" value=\"");
/* 249 */       results.append(this.value);
/* 250 */       results.append("\"");
/*     */     } 
/* 252 */     if (this.accesskey != null) {
/* 253 */       results.append(" accesskey=\"");
/* 254 */       results.append(this.accesskey);
/* 255 */       results.append("\"");
/*     */     } 
/* 257 */     if (this.tabindex != null) {
/* 258 */       results.append(" tabindex=\"");
/* 259 */       results.append(this.tabindex);
/* 260 */       results.append("\"");
/*     */     } 
/* 262 */     results.append(prepareEventHandlers());
/* 263 */     results.append(prepareStyles());
/* 264 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 267 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 270 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 280 */     super.release();
/* 281 */     this.page = null;
/* 282 */     this.pageKey = null;
/* 283 */     this.property = "";
/* 284 */     this.src = null;
/* 285 */     this.srcKey = null;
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
/*     */   protected String src() throws JspException {
/* 303 */     if (this.page != null) {
/* 304 */       if (this.src != null || this.srcKey != null || this.pageKey != null) {
/*     */         
/* 306 */         JspException e = new JspException(SubmitTag.messages.getMessage("imgTag.src"));
/*     */         
/* 308 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 309 */         throw e;
/*     */       } 
/* 311 */       ModuleConfig config = (ModuleConfig)this.pageContext.getRequest().getAttribute("org.apache.struts.action.MODULE");
/*     */       
/* 313 */       HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */       
/* 315 */       if (config == null) {
/* 316 */         return request.getContextPath() + this.page;
/*     */       }
/* 318 */       return request.getContextPath() + config.getPrefix() + this.page;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 324 */     if (this.pageKey != null) {
/* 325 */       if (this.src != null || this.srcKey != null) {
/* 326 */         JspException e = new JspException(SubmitTag.messages.getMessage("imgTag.src"));
/*     */         
/* 328 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 329 */         throw e;
/*     */       } 
/* 331 */       ModuleConfig config = (ModuleConfig)this.pageContext.getRequest().getAttribute("org.apache.struts.action.MODULE");
/*     */       
/* 333 */       HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */       
/* 335 */       if (config == null) {
/* 336 */         return request.getContextPath() + RequestUtils.message(this.pageContext, getBundle(), getLocale(), this.pageKey);
/*     */       }
/*     */ 
/*     */       
/* 340 */       return request.getContextPath() + config.getPrefix() + RequestUtils.message(this.pageContext, getBundle(), getLocale(), this.pageKey);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 347 */     if (this.src != null) {
/* 348 */       if (this.srcKey != null) {
/* 349 */         JspException e = new JspException(SubmitTag.messages.getMessage("imgTag.src"));
/*     */         
/* 351 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 352 */         throw e;
/*     */       } 
/* 354 */       return this.src;
/*     */     } 
/*     */ 
/*     */     
/* 358 */     if (this.srcKey == null) {
/* 359 */       JspException e = new JspException(SubmitTag.messages.getMessage("imgTag.src"));
/*     */       
/* 361 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 362 */       throw e;
/*     */     } 
/* 364 */     return RequestUtils.message(this.pageContext, getBundle(), getLocale(), this.srcKey);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/ImageTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */