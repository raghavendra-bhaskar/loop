/*     */ package org.apache.struts.taglib.nested;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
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
/*     */ public class NestedWriteNestingTag
/*     */   extends BodyTagSupport
/*     */ {
/*     */   public String getProperty() {
/*  84 */     return this.property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String newProperty) {
/*  91 */     this.property = newProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getFilter() {
/*  99 */     return this.filter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFilter(boolean newFilter) {
/* 106 */     this.filter = newFilter;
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
/*     */   public int doStartTag() throws JspException {
/* 118 */     this.originalProperty = this.property;
/*     */     
/* 120 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 121 */     String nesting = NestedPropertyHelper.getAdjustedProperty(request, this.property);
/*     */ 
/*     */     
/* 124 */     if (this.filter) {
/* 125 */       ResponseUtils.write(this.pageContext, ResponseUtils.filter(nesting));
/*     */     } else {
/* 127 */       ResponseUtils.write(this.pageContext, nesting);
/*     */     } 
/*     */ 
/*     */     
/* 131 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 136 */     int i = super.doEndTag();
/*     */     
/* 138 */     this.property = this.originalProperty;
/*     */     
/* 140 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 148 */     super.release();
/* 149 */     this.filter = false;
/* 150 */     this.property = null;
/* 151 */     this.originalProperty = null;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean filter = false;
/* 156 */   private String property = null;
/* 157 */   private String originalProperty = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/NestedWriteNestingTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */