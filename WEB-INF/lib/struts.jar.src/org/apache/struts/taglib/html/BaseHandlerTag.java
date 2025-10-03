/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.Locale;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
/*     */ import javax.servlet.jsp.tagext.Tag;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.commons.beanutils.BeanUtils;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.taglib.logic.IterateTag;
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
/*     */ public abstract class BaseHandlerTag
/*     */   extends BodyTagSupport
/*     */ {
/*  96 */   private static Log log = LogFactory.getLog(BaseHandlerTag.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 103 */   protected static final Locale defaultLocale = Locale.getDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 108 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected String accesskey = null;
/*     */ 
/*     */   
/* 117 */   protected String tabindex = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean indexed = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 129 */   private String onclick = null;
/*     */ 
/*     */   
/* 132 */   private String ondblclick = null;
/*     */ 
/*     */   
/* 135 */   private String onmouseover = null;
/*     */ 
/*     */   
/* 138 */   private String onmouseout = null;
/*     */ 
/*     */   
/* 141 */   private String onmousemove = null;
/*     */ 
/*     */   
/* 144 */   private String onmousedown = null;
/*     */ 
/*     */   
/* 147 */   private String onmouseup = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 152 */   private String onkeydown = null;
/*     */ 
/*     */   
/* 155 */   private String onkeyup = null;
/*     */ 
/*     */   
/* 158 */   private String onkeypress = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 163 */   private String onselect = null;
/*     */ 
/*     */   
/* 166 */   private String onchange = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 171 */   private String onblur = null;
/*     */ 
/*     */   
/* 174 */   private String onfocus = null;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean disabled = false;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean readonly = false;
/*     */ 
/*     */   
/* 185 */   private String style = null;
/*     */ 
/*     */   
/* 188 */   private String styleClass = null;
/*     */ 
/*     */   
/* 191 */   private String styleId = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 196 */   private String alt = null;
/*     */ 
/*     */   
/* 199 */   private String altKey = null;
/*     */ 
/*     */   
/* 202 */   private String bundle = null;
/*     */ 
/*     */   
/* 205 */   private String locale = "org.apache.struts.action.LOCALE";
/*     */ 
/*     */   
/* 208 */   private String title = null;
/*     */ 
/*     */   
/* 211 */   private String titleKey = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAccesskey(String accessKey) {
/* 219 */     this.accesskey = accessKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAccesskey() {
/* 224 */     return this.accesskey;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTabindex(String tabIndex) {
/* 229 */     this.tabindex = tabIndex;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTabindex() {
/* 234 */     return this.tabindex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIndexed(boolean indexed) {
/* 243 */     this.indexed = indexed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getIndexed() {
/* 250 */     return this.indexed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnclick(String onClick) {
/* 257 */     this.onclick = onClick;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnclick() {
/* 262 */     return this.onclick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOndblclick(String onDblClick) {
/* 267 */     this.ondblclick = onDblClick;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOndblclick() {
/* 272 */     return this.ondblclick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnmousedown(String onMouseDown) {
/* 277 */     this.onmousedown = onMouseDown;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnmousedown() {
/* 282 */     return this.onmousedown;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnmouseup(String onMouseUp) {
/* 287 */     this.onmouseup = onMouseUp;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnmouseup() {
/* 292 */     return this.onmouseup;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnmousemove(String onMouseMove) {
/* 297 */     this.onmousemove = onMouseMove;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnmousemove() {
/* 302 */     return this.onmousemove;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnmouseover(String onMouseOver) {
/* 307 */     this.onmouseover = onMouseOver;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnmouseover() {
/* 312 */     return this.onmouseover;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnmouseout(String onMouseOut) {
/* 317 */     this.onmouseout = onMouseOut;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnmouseout() {
/* 322 */     return this.onmouseout;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnkeydown(String onKeyDown) {
/* 329 */     this.onkeydown = onKeyDown;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnkeydown() {
/* 334 */     return this.onkeydown;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnkeyup(String onKeyUp) {
/* 339 */     this.onkeyup = onKeyUp;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnkeyup() {
/* 344 */     return this.onkeyup;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnkeypress(String onKeyPress) {
/* 349 */     this.onkeypress = onKeyPress;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnkeypress() {
/* 354 */     return this.onkeypress;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnchange(String onChange) {
/* 361 */     this.onchange = onChange;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnchange() {
/* 366 */     return this.onchange;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnselect(String onSelect) {
/* 371 */     this.onselect = onSelect;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnselect() {
/* 376 */     return this.onselect;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnblur(String onBlur) {
/* 383 */     this.onblur = onBlur;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnblur() {
/* 388 */     return this.onblur;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOnfocus(String onFocus) {
/* 393 */     this.onfocus = onFocus;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOnfocus() {
/* 398 */     return this.onfocus;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDisabled(boolean disabled) {
/* 403 */     this.disabled = disabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getDisabled() {
/* 408 */     return this.disabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setReadonly(boolean readonly) {
/* 413 */     this.readonly = readonly;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getReadonly() {
/* 418 */     return this.readonly;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStyle(String style) {
/* 425 */     this.style = style;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStyle() {
/* 430 */     return this.style;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStyleClass(String styleClass) {
/* 435 */     this.styleClass = styleClass;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStyleClass() {
/* 440 */     return this.styleClass;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStyleId(String styleId) {
/* 445 */     this.styleId = styleId;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStyleId() {
/* 450 */     return this.styleId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAlt() {
/* 457 */     return this.alt;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAlt(String alt) {
/* 462 */     this.alt = alt;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAltKey() {
/* 467 */     return this.altKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAltKey(String altKey) {
/* 472 */     this.altKey = altKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getBundle() {
/* 477 */     return this.bundle;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBundle(String bundle) {
/* 482 */     this.bundle = bundle;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLocale() {
/* 487 */     return this.locale;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocale(String locale) {
/* 492 */     this.locale = locale;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTitle() {
/* 497 */     return this.title;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTitle(String title) {
/* 502 */     this.title = title;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTitleKey() {
/* 507 */     return this.titleKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTitleKey(String titleKey) {
/* 512 */     this.titleKey = titleKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 522 */     super.release();
/* 523 */     this.accesskey = null;
/* 524 */     this.alt = null;
/* 525 */     this.altKey = null;
/* 526 */     this.bundle = null;
/* 527 */     this.indexed = false;
/* 528 */     this.locale = "org.apache.struts.action.LOCALE";
/* 529 */     this.onclick = null;
/* 530 */     this.ondblclick = null;
/* 531 */     this.onmouseover = null;
/* 532 */     this.onmouseout = null;
/* 533 */     this.onmousemove = null;
/* 534 */     this.onmousedown = null;
/* 535 */     this.onmouseup = null;
/* 536 */     this.onkeydown = null;
/* 537 */     this.onkeyup = null;
/* 538 */     this.onkeypress = null;
/* 539 */     this.onselect = null;
/* 540 */     this.onchange = null;
/* 541 */     this.onblur = null;
/* 542 */     this.onfocus = null;
/* 543 */     this.disabled = false;
/* 544 */     this.readonly = false;
/* 545 */     this.style = null;
/* 546 */     this.styleClass = null;
/* 547 */     this.styleId = null;
/* 548 */     this.tabindex = null;
/* 549 */     this.title = null;
/* 550 */     this.titleKey = null;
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
/*     */   protected String message(String literal, String key) throws JspException {
/* 567 */     if (literal != null) {
/* 568 */       if (key != null) {
/* 569 */         JspException e = new JspException(messages.getMessage("common.both"));
/* 570 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 571 */         throw e;
/*     */       } 
/* 573 */       return literal;
/*     */     } 
/*     */     
/* 576 */     if (key != null) {
/* 577 */       return RequestUtils.message(this.pageContext, getBundle(), getLocale(), key);
/*     */     }
/* 579 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 585 */   private Class loopTagSupportClass = null;
/* 586 */   private Method loopTagSupportGetStatus = null;
/* 587 */   private Class loopTagStatusClass = null;
/* 588 */   private Method loopTagStatusGetIndex = null;
/*     */   private boolean triedJstlInit = false;
/*     */   private boolean triedJstlSuccess = false;
/*     */   
/*     */   private Integer getJstlLoopIndex() {
/* 593 */     if (!this.triedJstlInit) {
/* 594 */       this.triedJstlInit = true;
/*     */       
/* 596 */       try { this.loopTagSupportClass = RequestUtils.applicationClass("javax.servlet.jsp.jstl.core.LoopTagSupport");
/*     */         
/* 598 */         this.loopTagSupportGetStatus = this.loopTagSupportClass.getDeclaredMethod("getLoopStatus", null);
/*     */         
/* 600 */         this.loopTagStatusClass = RequestUtils.applicationClass("javax.servlet.jsp.jstl.core.LoopTagStatus");
/*     */         
/* 602 */         this.loopTagStatusGetIndex = this.loopTagStatusClass.getDeclaredMethod("getIndex", null);
/*     */         
/* 604 */         this.triedJstlSuccess = true;
/*     */          }
/*     */       
/* 607 */       catch (ClassNotFoundException ex) {  }
/* 608 */       catch (NoSuchMethodException ex) {}
/*     */     } 
/* 610 */     if (this.triedJstlSuccess) {
/*     */       try {
/* 612 */         Object loopTag = TagSupport.findAncestorWithClass((Tag)this, this.loopTagSupportClass);
/* 613 */         if (loopTag == null) {
/* 614 */           return null;
/*     */         }
/* 616 */         Object status = this.loopTagSupportGetStatus.invoke(loopTag, null);
/* 617 */         return (Integer)this.loopTagStatusGetIndex.invoke(status, null);
/*     */       } catch (IllegalAccessException ex) {
/*     */         
/* 620 */         log.error(ex.getMessage(), ex);
/*     */       } catch (IllegalArgumentException ex) {
/*     */         
/* 623 */         log.error(ex.getMessage(), ex);
/*     */       } catch (InvocationTargetException ex) {
/*     */         
/* 626 */         log.error(ex.getMessage(), ex);
/*     */       } catch (NullPointerException ex) {
/*     */         
/* 629 */         log.error(ex.getMessage(), ex);
/*     */       } catch (ExceptionInInitializerError ex) {
/*     */         
/* 632 */         log.error(ex.getMessage(), ex);
/*     */       } 
/*     */     }
/* 635 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void prepareIndex(StringBuffer handlers, String name) throws JspException {
/* 645 */     int index = 0;
/* 646 */     boolean found = false;
/*     */ 
/*     */     
/* 649 */     IterateTag iterateTag = (IterateTag)TagSupport.findAncestorWithClass((Tag)this, IterateTag.class);
/*     */     
/* 651 */     if (iterateTag == null) {
/* 652 */       Integer i = getJstlLoopIndex();
/* 653 */       if (i != null) {
/* 654 */         index = i.intValue();
/* 655 */         found = true;
/*     */       } 
/*     */     } else {
/* 658 */       index = iterateTag.getIndex();
/* 659 */       found = true;
/*     */     } 
/* 661 */     if (!found) {
/*     */       
/* 663 */       JspException e = new JspException(messages.getMessage("indexed.noEnclosingIterate"));
/* 664 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 665 */       throw e;
/*     */     } 
/* 667 */     if (name != null)
/* 668 */       handlers.append(name); 
/* 669 */     handlers.append("[");
/* 670 */     handlers.append(index);
/* 671 */     handlers.append("]");
/* 672 */     if (name != null) {
/* 673 */       handlers.append(".");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String prepareStyles() throws JspException {
/* 682 */     String value = null;
/* 683 */     StringBuffer styles = new StringBuffer();
/* 684 */     if (this.style != null) {
/* 685 */       styles.append(" style=\"");
/* 686 */       styles.append(getStyle());
/* 687 */       styles.append("\"");
/*     */     } 
/* 689 */     if (this.styleClass != null) {
/* 690 */       styles.append(" class=\"");
/* 691 */       styles.append(getStyleClass());
/* 692 */       styles.append("\"");
/*     */     } 
/* 694 */     if (this.styleId != null) {
/* 695 */       styles.append(" id=\"");
/* 696 */       styles.append(getStyleId());
/* 697 */       styles.append("\"");
/*     */     } 
/* 699 */     value = message(this.title, this.titleKey);
/* 700 */     if (value != null) {
/* 701 */       styles.append(" title=\"");
/* 702 */       styles.append(value);
/* 703 */       styles.append("\"");
/*     */     } 
/* 705 */     value = message(this.alt, this.altKey);
/* 706 */     if (value != null) {
/* 707 */       styles.append(" alt=\"");
/* 708 */       styles.append(value);
/* 709 */       styles.append("\"");
/*     */     } 
/* 711 */     return styles.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String prepareEventHandlers() {
/* 719 */     StringBuffer handlers = new StringBuffer();
/* 720 */     prepareMouseEvents(handlers);
/* 721 */     prepareKeyEvents(handlers);
/* 722 */     prepareTextEvents(handlers);
/* 723 */     prepareFocusEvents(handlers);
/* 724 */     return handlers.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void prepareMouseEvents(StringBuffer handlers) {
/* 733 */     if (this.onclick != null) {
/* 734 */       handlers.append(" onclick=\"");
/* 735 */       handlers.append(getOnclick());
/* 736 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 739 */     if (this.ondblclick != null) {
/* 740 */       handlers.append(" ondblclick=\"");
/* 741 */       handlers.append(getOndblclick());
/* 742 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 745 */     if (this.onmouseover != null) {
/* 746 */       handlers.append(" onmouseover=\"");
/* 747 */       handlers.append(getOnmouseover());
/* 748 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 751 */     if (this.onmouseout != null) {
/* 752 */       handlers.append(" onmouseout=\"");
/* 753 */       handlers.append(getOnmouseout());
/* 754 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 757 */     if (this.onmousemove != null) {
/* 758 */       handlers.append(" onmousemove=\"");
/* 759 */       handlers.append(getOnmousemove());
/* 760 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 763 */     if (this.onmousedown != null) {
/* 764 */       handlers.append(" onmousedown=\"");
/* 765 */       handlers.append(getOnmousedown());
/* 766 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 769 */     if (this.onmouseup != null) {
/* 770 */       handlers.append(" onmouseup=\"");
/* 771 */       handlers.append(getOnmouseup());
/* 772 */       handlers.append("\"");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void prepareKeyEvents(StringBuffer handlers) {
/* 783 */     if (this.onkeydown != null) {
/* 784 */       handlers.append(" onkeydown=\"");
/* 785 */       handlers.append(getOnkeydown());
/* 786 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 789 */     if (this.onkeyup != null) {
/* 790 */       handlers.append(" onkeyup=\"");
/* 791 */       handlers.append(getOnkeyup());
/* 792 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 795 */     if (this.onkeypress != null) {
/* 796 */       handlers.append(" onkeypress=\"");
/* 797 */       handlers.append(getOnkeypress());
/* 798 */       handlers.append("\"");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void prepareTextEvents(StringBuffer handlers) {
/* 809 */     if (this.onselect != null) {
/* 810 */       handlers.append(" onselect=\"");
/* 811 */       handlers.append(getOnselect());
/* 812 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 815 */     if (this.onchange != null) {
/* 816 */       handlers.append(" onchange=\"");
/* 817 */       handlers.append(getOnchange());
/* 818 */       handlers.append("\"");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void prepareFocusEvents(StringBuffer handlers) {
/* 829 */     if (this.onblur != null) {
/* 830 */       handlers.append(" onblur=\"");
/* 831 */       handlers.append(getOnblur());
/* 832 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 835 */     if (this.onfocus != null) {
/* 836 */       handlers.append(" onfocus=\"");
/* 837 */       handlers.append(getOnfocus());
/* 838 */       handlers.append("\"");
/*     */     } 
/*     */     
/* 841 */     if (this.disabled) {
/* 842 */       handlers.append(" disabled=\"disabled\"");
/*     */     }
/*     */     
/* 845 */     if (this.readonly) {
/* 846 */       handlers.append(" readonly=\"readonly\"");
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
/*     */   protected boolean isXhtml() {
/* 859 */     String xhtml = (String)this.pageContext.getAttribute("org.apache.struts.globals.XHTML", 1);
/*     */ 
/*     */     
/* 862 */     if ("true".equalsIgnoreCase(xhtml)) {
/* 863 */       return true;
/*     */     }
/* 865 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String getElementClose() {
/* 876 */     if (isXhtml()) {
/* 877 */       return " />";
/*     */     }
/* 879 */     return ">";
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
/*     */   protected String lookupProperty(String beanName, String property) throws JspException {
/* 896 */     Object bean = RequestUtils.lookup(this.pageContext, beanName, null);
/* 897 */     if (bean == null) {
/* 898 */       throw new JspException(messages.getMessage("getter.bean", beanName));
/*     */     }
/*     */     
/*     */     try {
/* 902 */       return BeanUtils.getProperty(bean, property);
/*     */     } catch (IllegalAccessException e) {
/*     */       
/* 905 */       throw new JspException(messages.getMessage("getter.access", property, beanName));
/*     */     }
/*     */     catch (InvocationTargetException e) {
/*     */       
/* 909 */       Throwable t = e.getTargetException();
/* 910 */       throw new JspException(messages.getMessage("getter.result", property, t.toString()));
/*     */     }
/*     */     catch (NoSuchMethodException e) {
/*     */       
/* 914 */       throw new JspException(messages.getMessage("getter.method", property, beanName));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/BaseHandlerTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */