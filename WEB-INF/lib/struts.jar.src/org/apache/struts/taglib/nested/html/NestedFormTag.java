/*     */ package org.apache.struts.taglib.nested.html;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.html.FormTag;
/*     */ import org.apache.struts.taglib.nested.NestedNameSupport;
/*     */ import org.apache.struts.taglib.nested.NestedPropertyHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NestedFormTag
/*     */   extends FormTag
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public String getProperty() {
/*  82 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String newProperty) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/*  99 */     int temp = super.doStartTag();
/*     */     
/* 101 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/* 103 */     this.originalNesting = NestedPropertyHelper.getCurrentProperty(request);
/* 104 */     this.originalNestingName = NestedPropertyHelper.getCurrentName(request, this);
/*     */ 
/*     */     
/* 107 */     NestedPropertyHelper.setProperty(request, null);
/* 108 */     NestedPropertyHelper.setName(request, getBeanName());
/*     */ 
/*     */     
/* 111 */     return temp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 120 */     int temp = super.doEndTag();
/*     */ 
/*     */     
/* 123 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/* 125 */     if (this.originalNesting == null) {
/* 126 */       NestedPropertyHelper.deleteReference(request);
/*     */     } else {
/* 128 */       NestedPropertyHelper.setProperty(request, this.originalNesting);
/* 129 */       NestedPropertyHelper.setName(request, this.originalNestingName);
/*     */     } 
/*     */ 
/*     */     
/* 133 */     return temp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 141 */     super.release();
/*     */     
/* 143 */     this.originalNesting = null;
/* 144 */     this.originalNestingName = null;
/*     */   }
/*     */ 
/*     */   
/* 148 */   private String originalNesting = null;
/* 149 */   private String originalNestingName = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/html/NestedFormTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */