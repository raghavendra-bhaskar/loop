/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.http.HttpSession;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.JspWriter;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.action.ActionServlet;
/*     */ import org.apache.struts.config.FormBeanConfig;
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
/*     */ public class FormTag
/*     */   extends TagSupport
/*     */ {
/* 101 */   protected String action = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 106 */   protected ModuleConfig moduleConfig = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 111 */   protected String enctype = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 116 */   protected String focus = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected String focusIndex = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 130 */   protected static String lineEnd = System.getProperty("line.separator");
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 135 */   protected ActionMapping mapping = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 140 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 146 */   protected String method = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 151 */   protected String name = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 156 */   protected String onreset = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 161 */   protected String onsubmit = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 167 */   protected String scope = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 174 */   protected ActionServlet servlet = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 179 */   protected String style = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 184 */   protected String styleClass = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 189 */   protected String styleId = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 194 */   protected String target = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 199 */   protected String type = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 206 */   protected String beanName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 213 */   protected String beanScope = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 220 */   protected String beanType = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBeanName() {
/* 232 */     return this.beanName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAction() {
/* 241 */     return this.action;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAction(String action) {
/* 252 */     this.action = action;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEnctype() {
/* 261 */     return this.enctype;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEnctype(String enctype) {
/* 272 */     this.enctype = enctype;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFocus() {
/* 281 */     return this.focus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFocus(String focus) {
/* 292 */     this.focus = focus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMethod() {
/* 301 */     return this.method;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMethod(String method) {
/* 312 */     this.method = method;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 321 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 332 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOnreset() {
/* 341 */     return this.onreset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnreset(String onReset) {
/* 352 */     this.onreset = onReset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOnsubmit() {
/* 361 */     return this.onsubmit;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnsubmit(String onSubmit) {
/* 372 */     this.onsubmit = onSubmit;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getScope() {
/* 381 */     return this.scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScope(String scope) {
/* 392 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStyle() {
/* 401 */     return this.style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStyle(String style) {
/* 412 */     this.style = style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStyleClass() {
/* 421 */     return this.styleClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStyleClass(String styleClass) {
/* 432 */     this.styleClass = styleClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStyleId() {
/* 441 */     return this.styleId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStyleId(String styleId) {
/* 452 */     this.styleId = styleId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTarget() {
/* 461 */     return this.target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTarget(String target) {
/* 472 */     this.target = target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getType() {
/* 481 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setType(String type) {
/* 492 */     this.type = type;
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
/* 506 */     lookup();
/*     */ 
/*     */     
/* 509 */     StringBuffer results = new StringBuffer();
/*     */     
/* 511 */     results.append(renderFormStartElement());
/*     */     
/* 513 */     results.append(renderToken());
/*     */     
/* 515 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 518 */     this.pageContext.setAttribute("org.apache.struts.taglib.html.FORM", this, 2);
/*     */     
/* 520 */     initFormBean();
/*     */     
/* 522 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFormBean() throws JspException {
/* 532 */     int scope = 3;
/* 533 */     if ("request".equalsIgnoreCase(this.beanScope)) {
/* 534 */       scope = 2;
/*     */     }
/*     */     
/* 537 */     Object bean = this.pageContext.getAttribute(this.beanName, scope);
/* 538 */     if (bean == null) {
/* 539 */       if (this.type != null) {
/*     */         
/*     */         try {
/* 542 */           bean = RequestUtils.applicationInstance(this.beanType);
/* 543 */           if (bean != null) {
/* 544 */             ((ActionForm)bean).setServlet(this.servlet);
/*     */           }
/*     */         } catch (Exception e) {
/* 547 */           throw new JspException(messages.getMessage("formTag.create", this.type, e.toString()));
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 552 */         bean = RequestUtils.createActionForm((HttpServletRequest)this.pageContext.getRequest(), this.mapping, this.moduleConfig, this.servlet);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 559 */       if (bean instanceof ActionForm) {
/* 560 */         ((ActionForm)bean).reset(this.mapping, (HttpServletRequest)this.pageContext.getRequest());
/*     */       }
/* 562 */       if (bean == null) {
/* 563 */         throw new JspException(messages.getMessage("formTag.create", this.beanType));
/*     */       }
/* 565 */       this.pageContext.setAttribute(this.beanName, bean, scope);
/*     */     } 
/* 567 */     this.pageContext.setAttribute("org.apache.struts.taglib.html.BEAN", bean, 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderFormStartElement() {
/* 576 */     HttpServletResponse response = (HttpServletResponse)this.pageContext.getResponse();
/*     */ 
/*     */     
/* 579 */     StringBuffer results = new StringBuffer("<form");
/* 580 */     results.append(" name=\"");
/* 581 */     results.append(this.beanName);
/* 582 */     results.append("\"");
/* 583 */     results.append(" method=\"");
/* 584 */     results.append((this.method == null) ? "post" : this.method);
/* 585 */     results.append("\" action=\"");
/* 586 */     results.append(response.encodeURL(RequestUtils.getActionMappingURL(this.action, this.pageContext)));
/*     */ 
/*     */ 
/*     */     
/* 590 */     results.append("\"");
/*     */     
/* 592 */     if (this.styleClass != null) {
/* 593 */       results.append(" class=\"");
/* 594 */       results.append(this.styleClass);
/* 595 */       results.append("\"");
/*     */     } 
/* 597 */     if (this.enctype != null) {
/* 598 */       results.append(" enctype=\"");
/* 599 */       results.append(this.enctype);
/* 600 */       results.append("\"");
/*     */     } 
/* 602 */     if (this.onreset != null) {
/* 603 */       results.append(" onreset=\"");
/* 604 */       results.append(this.onreset);
/* 605 */       results.append("\"");
/*     */     } 
/* 607 */     if (this.onsubmit != null) {
/* 608 */       results.append(" onsubmit=\"");
/* 609 */       results.append(this.onsubmit);
/* 610 */       results.append("\"");
/*     */     } 
/* 612 */     if (this.style != null) {
/* 613 */       results.append(" style=\"");
/* 614 */       results.append(this.style);
/* 615 */       results.append("\"");
/*     */     } 
/* 617 */     if (this.styleId != null) {
/* 618 */       results.append(" id=\"");
/* 619 */       results.append(this.styleId);
/* 620 */       results.append("\"");
/*     */     } 
/* 622 */     if (this.target != null) {
/* 623 */       results.append(" target=\"");
/* 624 */       results.append(this.target);
/* 625 */       results.append("\"");
/*     */     } 
/* 627 */     results.append(">");
/* 628 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderToken() {
/* 637 */     StringBuffer results = new StringBuffer();
/* 638 */     HttpSession session = this.pageContext.getSession();
/*     */     
/* 640 */     if (session != null) {
/* 641 */       String token = (String)session.getAttribute("org.apache.struts.action.TOKEN");
/*     */ 
/*     */       
/* 644 */       if (token != null) {
/* 645 */         results.append("<input type=\"hidden\" name=\"");
/* 646 */         results.append("org.apache.struts.taglib.html.TOKEN");
/* 647 */         results.append("\" value=\"");
/* 648 */         results.append(token);
/* 649 */         if (isXhtml()) {
/* 650 */           results.append("\" />");
/*     */         } else {
/* 652 */           results.append("\">");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 657 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 668 */     this.pageContext.removeAttribute("org.apache.struts.taglib.html.BEAN", 2);
/* 669 */     this.pageContext.removeAttribute("org.apache.struts.taglib.html.FORM", 2);
/*     */ 
/*     */     
/* 672 */     StringBuffer results = new StringBuffer("</form>");
/*     */ 
/*     */     
/* 675 */     if (this.focus != null) {
/* 676 */       results.append(renderFocusJavascript());
/*     */     }
/*     */ 
/*     */     
/* 680 */     JspWriter writer = this.pageContext.getOut();
/*     */     try {
/* 682 */       writer.print(results.toString());
/*     */     } catch (IOException e) {
/* 684 */       throw new JspException(messages.getMessage("common.io", e.toString()));
/*     */     } 
/*     */ 
/*     */     
/* 688 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderFocusJavascript() {
/* 698 */     StringBuffer results = new StringBuffer();
/*     */     
/* 700 */     results.append(lineEnd);
/* 701 */     results.append("<script type=\"text/javascript\"");
/* 702 */     if (!isXhtml()) {
/* 703 */       results.append(" language=\"JavaScript\"");
/*     */     }
/* 705 */     results.append(">");
/* 706 */     results.append(lineEnd);
/*     */ 
/*     */     
/* 709 */     if (!isXhtml()) {
/* 710 */       results.append("  <!--");
/* 711 */       results.append(lineEnd);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 716 */     StringBuffer focusControl = new StringBuffer("document.forms[\"");
/* 717 */     focusControl.append(this.beanName);
/* 718 */     focusControl.append("\"].elements[\"");
/* 719 */     focusControl.append(this.focus);
/* 720 */     focusControl.append("\"]");
/*     */     
/* 722 */     results.append("  var focusControl = ");
/* 723 */     results.append(focusControl.toString());
/* 724 */     results.append(";");
/* 725 */     results.append(lineEnd);
/* 726 */     results.append(lineEnd);
/*     */     
/* 728 */     results.append("  if (focusControl.type != \"hidden\") {");
/* 729 */     results.append(lineEnd);
/*     */ 
/*     */     
/* 732 */     String index = "";
/* 733 */     if (this.focusIndex != null) {
/* 734 */       StringBuffer sb = new StringBuffer("[");
/* 735 */       sb.append(this.focusIndex);
/* 736 */       sb.append("]");
/* 737 */       index = sb.toString();
/*     */     } 
/* 739 */     results.append("     focusControl");
/* 740 */     results.append(index);
/* 741 */     results.append(".focus();");
/* 742 */     results.append(lineEnd);
/*     */     
/* 744 */     results.append("  }");
/* 745 */     results.append(lineEnd);
/*     */     
/* 747 */     if (!isXhtml()) {
/* 748 */       results.append("  // -->");
/* 749 */       results.append(lineEnd);
/*     */     } 
/*     */     
/* 752 */     results.append("</script>");
/* 753 */     results.append(lineEnd);
/* 754 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 762 */     super.release();
/* 763 */     this.action = null;
/* 764 */     this.moduleConfig = null;
/* 765 */     this.enctype = null;
/* 766 */     this.focus = null;
/* 767 */     this.focusIndex = null;
/* 768 */     this.mapping = null;
/* 769 */     this.method = null;
/* 770 */     this.name = null;
/* 771 */     this.onreset = null;
/* 772 */     this.onsubmit = null;
/* 773 */     this.scope = null;
/* 774 */     this.servlet = null;
/* 775 */     this.style = null;
/* 776 */     this.styleClass = null;
/* 777 */     this.styleId = null;
/* 778 */     this.target = null;
/* 779 */     this.type = null;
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
/*     */   protected void lookup() throws JspException {
/* 795 */     this.moduleConfig = RequestUtils.getModuleConfig(this.pageContext);
/*     */     
/* 797 */     if (this.moduleConfig == null) {
/* 798 */       JspException e = new JspException(messages.getMessage("formTag.collections"));
/* 799 */       this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", e, 2);
/* 800 */       throw e;
/*     */     } 
/* 802 */     this.servlet = (ActionServlet)this.pageContext.getServletContext().getAttribute("org.apache.struts.action.ACTION_SERVLET");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 807 */     String mappingName = RequestUtils.getActionMappingName(this.action);
/* 808 */     this.mapping = (ActionMapping)this.moduleConfig.findActionConfig(mappingName);
/* 809 */     if (this.mapping == null) {
/* 810 */       JspException e = new JspException(messages.getMessage("formTag.mapping", mappingName));
/* 811 */       this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", e, 2);
/* 812 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 816 */     if (this.name != null) {
/* 817 */       if (this.type == null) {
/* 818 */         JspException e = new JspException(messages.getMessage("formTag.nameType"));
/* 819 */         this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", e, 2);
/* 820 */         throw e;
/*     */       } 
/* 822 */       this.beanName = this.name;
/* 823 */       this.beanScope = (this.scope == null) ? "session" : this.scope;
/* 824 */       this.beanType = this.type;
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 829 */     FormBeanConfig formBeanConfig = this.moduleConfig.findFormBeanConfig(this.mapping.getName());
/* 830 */     if (formBeanConfig == null) {
/* 831 */       JspException e = new JspException(messages.getMessage("formTag.formBean", this.mapping.getName()));
/*     */       
/* 833 */       this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", e, 2);
/* 834 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 838 */     this.beanName = this.mapping.getAttribute();
/* 839 */     this.beanScope = this.mapping.getScope();
/* 840 */     this.beanType = formBeanConfig.getType();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isXhtml() {
/* 847 */     return RequestUtils.isXhtml(this.pageContext);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFocusIndex() {
/* 855 */     return this.focusIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFocusIndex(String focusIndex) {
/* 863 */     this.focusIndex = focusIndex;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/FormTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */