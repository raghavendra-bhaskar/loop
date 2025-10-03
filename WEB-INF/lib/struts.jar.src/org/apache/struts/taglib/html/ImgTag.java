/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.config.ModuleConfig;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImgTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  98 */   protected String align = null;
/*     */   
/*     */   public String getAlign() {
/* 101 */     return this.align;
/*     */   }
/*     */   
/*     */   public void setAlign(String align) {
/* 105 */     this.align = align;
/*     */   }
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
/* 124 */   protected String height = null;
/*     */   
/*     */   public String getHeight() {
/* 127 */     return this.height;
/*     */   }
/*     */   
/*     */   public void setHeight(String height) {
/* 131 */     this.height = height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 137 */   protected String hspace = null;
/*     */   
/*     */   public String getHspace() {
/* 140 */     return this.hspace;
/*     */   }
/*     */   
/*     */   public void setHspace(String hspace) {
/* 144 */     this.hspace = hspace;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 150 */   protected String imageName = null;
/*     */   
/*     */   public String getImageName() {
/* 153 */     return this.imageName;
/*     */   }
/*     */   
/*     */   public void setImageName(String imageName) {
/* 157 */     this.imageName = imageName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 163 */   protected String ismap = null;
/*     */   
/*     */   public String getIsmap() {
/* 166 */     return this.ismap;
/*     */   }
/*     */   
/*     */   public void setIsmap(String ismap) {
/* 170 */     this.ismap = ismap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 178 */   protected String lowsrc = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLowsrc() {
/* 185 */     return this.lowsrc;
/*     */   }
/*     */   
/*     */   public void setLowsrc(String lowsrc) {
/* 189 */     this.lowsrc = lowsrc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 195 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 201 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 204 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 208 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 215 */   protected String page = null;
/*     */   
/*     */   public String getPage() {
/* 218 */     return this.page;
/*     */   }
/*     */   
/*     */   public void setPage(String page) {
/* 222 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 229 */   protected String pageKey = null;
/*     */   
/*     */   public String getPageKey() {
/* 232 */     return this.pageKey;
/*     */   }
/*     */   
/*     */   public void setPageKey(String pageKey) {
/* 236 */     this.pageKey = pageKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 244 */   protected String paramId = null;
/*     */   
/*     */   public String getParamId() {
/* 247 */     return this.paramId;
/*     */   }
/*     */   
/*     */   public void setParamId(String paramId) {
/* 251 */     this.paramId = paramId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 257 */   protected String paramName = null;
/*     */   
/*     */   public String getParamName() {
/* 260 */     return this.paramName;
/*     */   }
/*     */   
/*     */   public void setParamName(String paramName) {
/* 264 */     this.paramName = paramName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 270 */   protected String paramProperty = null;
/*     */   
/*     */   public String getParamProperty() {
/* 273 */     return this.paramProperty;
/*     */   }
/*     */   
/*     */   public void setParamProperty(String paramProperty) {
/* 277 */     this.paramProperty = paramProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 283 */   protected String paramScope = null;
/*     */   
/*     */   public String getParamScope() {
/* 286 */     return this.paramScope;
/*     */   }
/*     */   
/*     */   public void setParamScope(String paramScope) {
/* 290 */     this.paramScope = paramScope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 296 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 299 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 303 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 309 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 312 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 316 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 322 */   protected String src = null;
/*     */   
/*     */   public String getSrc() {
/* 325 */     return this.src;
/*     */   }
/*     */   
/*     */   public void setSrc(String src) {
/* 329 */     this.src = src;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 336 */   protected String srcKey = null;
/*     */   
/*     */   public String getSrcKey() {
/* 339 */     return this.srcKey;
/*     */   }
/*     */   
/*     */   public void setSrcKey(String srcKey) {
/* 343 */     this.srcKey = srcKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 349 */   protected String usemap = null;
/*     */   
/*     */   public String getUsemap() {
/* 352 */     return this.usemap;
/*     */   }
/*     */   
/*     */   public void setUsemap(String usemap) {
/* 356 */     this.usemap = usemap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 362 */   protected String vspace = null;
/*     */   
/*     */   public String getVspace() {
/* 365 */     return this.vspace;
/*     */   }
/*     */   
/*     */   public void setVspace(String vspace) {
/* 369 */     this.vspace = vspace;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 375 */   protected String width = null;
/*     */   
/*     */   public String getWidth() {
/* 378 */     return this.width;
/*     */   }
/*     */   
/*     */   public void setWidth(String width) {
/* 382 */     this.width = width;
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
/*     */   public int doStartTag() throws JspException {
/* 395 */     return 2;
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
/*     */   public int doEndTag() throws JspException {
/* 407 */     HttpServletResponse response = (HttpServletResponse)this.pageContext.getResponse();
/* 408 */     StringBuffer results = new StringBuffer("<img");
/* 409 */     String tmp = src();
/* 410 */     String srcurl = url(tmp);
/* 411 */     if (srcurl != null) {
/* 412 */       results.append(" src=\"");
/* 413 */       results.append(response.encodeURL(srcurl));
/* 414 */       results.append("\"");
/*     */     } 
/* 416 */     String lowsrcurl = url(this.lowsrc);
/* 417 */     if (lowsrcurl != null) {
/* 418 */       results.append(" lowsrc=\"");
/* 419 */       results.append(response.encodeURL(lowsrcurl));
/* 420 */       results.append("\"");
/*     */     } 
/* 422 */     if (this.imageName != null) {
/* 423 */       results.append(" name=\"");
/* 424 */       results.append(this.imageName);
/* 425 */       results.append("\"");
/*     */     } 
/* 427 */     if (this.height != null) {
/* 428 */       results.append(" height=\"");
/* 429 */       results.append(this.height);
/* 430 */       results.append("\"");
/*     */     } 
/* 432 */     if (this.width != null) {
/* 433 */       results.append(" width=\"");
/* 434 */       results.append(this.width);
/* 435 */       results.append("\"");
/*     */     } 
/* 437 */     if (this.align != null) {
/* 438 */       results.append(" align=\"");
/* 439 */       results.append(this.align);
/* 440 */       results.append("\"");
/*     */     } 
/* 442 */     if (this.border != null) {
/* 443 */       results.append(" border=\"");
/* 444 */       results.append(this.border);
/* 445 */       results.append("\"");
/*     */     } 
/* 447 */     if (this.hspace != null) {
/* 448 */       results.append(" hspace=\"");
/* 449 */       results.append(this.hspace);
/* 450 */       results.append("\"");
/*     */     } 
/* 452 */     if (this.vspace != null) {
/* 453 */       results.append(" vspace=\"");
/* 454 */       results.append(this.vspace);
/* 455 */       results.append("\"");
/*     */     } 
/* 457 */     if (this.ismap != null) {
/* 458 */       results.append(" ismap=\"");
/* 459 */       results.append(this.ismap);
/* 460 */       results.append("\"");
/*     */     } 
/* 462 */     if (this.usemap != null) {
/* 463 */       results.append(" usemap=\"");
/* 464 */       results.append(this.usemap);
/* 465 */       results.append("\"");
/*     */     } 
/* 467 */     results.append(prepareStyles());
/* 468 */     results.append(prepareEventHandlers());
/* 469 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 472 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 475 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 484 */     super.release();
/*     */     
/* 486 */     this.border = null;
/* 487 */     this.height = null;
/* 488 */     this.hspace = null;
/* 489 */     this.imageName = null;
/* 490 */     this.ismap = null;
/* 491 */     this.lowsrc = null;
/* 492 */     this.name = null;
/* 493 */     this.page = null;
/* 494 */     this.pageKey = null;
/* 495 */     this.paramId = null;
/* 496 */     this.paramName = null;
/* 497 */     this.paramProperty = null;
/* 498 */     this.paramScope = null;
/* 499 */     this.property = null;
/* 500 */     this.scope = null;
/* 501 */     this.src = null;
/* 502 */     this.srcKey = null;
/* 503 */     this.usemap = null;
/* 504 */     this.vspace = null;
/* 505 */     this.width = null;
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
/*     */   protected String src() throws JspException {
/* 521 */     if (this.page != null) {
/* 522 */       if (this.src != null || this.srcKey != null || this.pageKey != null) {
/* 523 */         JspException e = new JspException(messages.getMessage("imgTag.src"));
/* 524 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 525 */         throw e;
/*     */       } 
/* 527 */       ModuleConfig config = (ModuleConfig)this.pageContext.getRequest().getAttribute("org.apache.struts.action.MODULE");
/*     */       
/* 529 */       HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 530 */       if (config == null) {
/* 531 */         return request.getContextPath() + this.page;
/*     */       }
/* 533 */       return request.getContextPath() + config.getPrefix() + this.page;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 538 */     if (this.pageKey != null) {
/* 539 */       if (this.src != null || this.srcKey != null) {
/* 540 */         JspException e = new JspException(messages.getMessage("imgTag.src"));
/* 541 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 542 */         throw e;
/*     */       } 
/* 544 */       ModuleConfig config = (ModuleConfig)this.pageContext.getRequest().getAttribute("org.apache.struts.action.MODULE");
/*     */       
/* 546 */       HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 547 */       if (config == null) {
/* 548 */         return request.getContextPath() + RequestUtils.message(this.pageContext, getBundle(), getLocale(), this.pageKey);
/*     */       }
/*     */ 
/*     */       
/* 552 */       return request.getContextPath() + config.getPrefix() + RequestUtils.message(this.pageContext, getBundle(), getLocale(), this.pageKey);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 560 */     if (this.src != null) {
/* 561 */       if (this.srcKey != null) {
/* 562 */         JspException e = new JspException(messages.getMessage("imgTag.src"));
/* 563 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 564 */         throw e;
/*     */       } 
/* 566 */       return this.src;
/*     */     } 
/*     */ 
/*     */     
/* 570 */     if (this.srcKey == null) {
/* 571 */       JspException e = new JspException(messages.getMessage("imgTag.src"));
/* 572 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 573 */       throw e;
/*     */     } 
/* 575 */     return RequestUtils.message(this.pageContext, getBundle(), getLocale(), this.srcKey);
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
/*     */   protected String url(String url) throws JspException {
/* 589 */     if (url == null) {
/* 590 */       return url;
/*     */     }
/*     */ 
/*     */     
/* 594 */     StringBuffer src = new StringBuffer(url);
/*     */ 
/*     */     
/* 597 */     if (this.paramId != null && this.paramName != null) {
/* 598 */       if (src.toString().indexOf('?') < 0) {
/* 599 */         src.append('?');
/*     */       } else {
/* 601 */         src.append("&amp;");
/*     */       } 
/* 603 */       src.append(this.paramId);
/* 604 */       src.append('=');
/* 605 */       Object value = RequestUtils.lookup(this.pageContext, this.paramName, this.paramProperty, this.paramScope);
/* 606 */       if (value != null) {
/* 607 */         src.append(RequestUtils.encodeURL(value.toString()));
/*     */       }
/*     */     } 
/*     */     
/* 611 */     if (this.property != null && this.name == null) {
/* 612 */       JspException e = new JspException(messages.getMessage("getter.name"));
/* 613 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 614 */       throw e;
/*     */     } 
/*     */     
/* 617 */     if (this.name == null) {
/* 618 */       return src.toString();
/*     */     }
/*     */ 
/*     */     
/* 622 */     Object mapObject = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/* 623 */     Map map = null;
/*     */     try {
/* 625 */       map = (Map)mapObject;
/*     */     } catch (ClassCastException e) {
/* 627 */       RequestUtils.saveException(this.pageContext, e);
/* 628 */       throw new JspException(messages.getMessage("imgTag.type"));
/*     */     } 
/*     */ 
/*     */     
/* 632 */     boolean question = (src.toString().indexOf("?") >= 0);
/* 633 */     Iterator keys = map.keySet().iterator();
/* 634 */     while (keys.hasNext()) {
/* 635 */       String key = keys.next();
/* 636 */       Object value = map.get(key);
/* 637 */       if (value == null) {
/* 638 */         if (question) {
/* 639 */           src.append("&amp;");
/*     */         } else {
/* 641 */           src.append('?');
/* 642 */           question = true;
/*     */         } 
/* 644 */         src.append(key);
/* 645 */         src.append('='); continue;
/*     */       } 
/* 647 */       if (value instanceof String[]) {
/* 648 */         String[] values = (String[])value;
/* 649 */         for (int i = 0; i < values.length; i++) {
/* 650 */           if (question) {
/* 651 */             src.append("&amp;");
/*     */           } else {
/* 653 */             src.append('?');
/* 654 */             question = true;
/*     */           } 
/* 656 */           src.append(key);
/* 657 */           src.append('=');
/* 658 */           src.append(RequestUtils.encodeURL(values[i]));
/*     */         } 
/*     */         continue;
/*     */       } 
/* 662 */       if (question) {
/* 663 */         src.append("&amp;");
/*     */       } else {
/* 665 */         src.append('?');
/* 666 */         question = true;
/*     */       } 
/* 668 */       src.append(key);
/* 669 */       src.append('=');
/* 670 */       src.append(RequestUtils.encodeURL(value.toString()));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 675 */     return src.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/ImgTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */