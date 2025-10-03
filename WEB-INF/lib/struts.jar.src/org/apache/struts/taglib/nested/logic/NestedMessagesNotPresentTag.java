/*     */ package org.apache.struts.taglib.nested.logic;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.logic.MessagesNotPresentTag;
/*     */ import org.apache.struts.taglib.nested.NestedNameSupport;
/*     */ import org.apache.struts.taglib.nested.NestedPropertyHelper;
/*     */ import org.apache.struts.taglib.nested.NestedPropertySupport;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NestedMessagesNotPresentTag
/*     */   extends MessagesNotPresentTag
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public int doStartTag() throws JspException {
/*  88 */     this.originalName = getName();
/*  89 */     this.originalProperty = getProperty();
/*     */ 
/*     */     
/*  92 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/*  94 */     NestedPropertyHelper.setNestedProperties(request, (NestedPropertySupport)this);
/*     */ 
/*     */     
/*  97 */     return super.doStartTag();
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
/* 108 */     int i = super.doEndTag();
/*     */ 
/*     */     
/* 111 */     setName(this.originalName);
/* 112 */     setProperty(this.originalProperty);
/*     */ 
/*     */     
/* 115 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 122 */     super.release();
/*     */     
/* 124 */     this.originalName = null;
/* 125 */     this.originalProperty = null;
/*     */   }
/*     */ 
/*     */   
/* 129 */   private String originalName = null;
/* 130 */   private String originalProperty = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/logic/NestedMessagesNotPresentTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */