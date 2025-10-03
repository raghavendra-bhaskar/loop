/*     */ package org.apache.struts.taglib.bean;
/*     */ 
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
/*     */ public class PageTag
/*     */   extends TagSupport
/*     */ {
/*  90 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/*  93 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  97 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 112 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 115 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 119 */     this.property = property;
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
/* 135 */     Object object = null;
/* 136 */     if ("application".equalsIgnoreCase(this.property)) {
/* 137 */       object = this.pageContext.getServletContext();
/* 138 */     } else if ("config".equalsIgnoreCase(this.property)) {
/* 139 */       object = this.pageContext.getServletConfig();
/* 140 */     } else if ("request".equalsIgnoreCase(this.property)) {
/* 141 */       object = this.pageContext.getRequest();
/* 142 */     } else if ("response".equalsIgnoreCase(this.property)) {
/* 143 */       object = this.pageContext.getResponse();
/* 144 */     } else if ("session".equalsIgnoreCase(this.property)) {
/* 145 */       object = this.pageContext.getSession();
/*     */     } else {
/* 147 */       JspException e = new JspException(messages.getMessage("page.selector", this.property));
/*     */       
/* 149 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 150 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 154 */     this.pageContext.setAttribute(this.id, object);
/* 155 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 165 */     super.release();
/* 166 */     this.id = null;
/* 167 */     this.property = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/PageTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */