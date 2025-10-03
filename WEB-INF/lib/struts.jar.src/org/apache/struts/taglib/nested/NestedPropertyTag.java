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
/*     */ public class NestedPropertyTag
/*     */   extends BodyTagSupport
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public String getName() {
/*  84 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setName(String newNamed) {}
/*     */   
/*     */   public String getProperty() {
/*  91 */     return this.property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String newProperty) {
/* 100 */     this.property = newProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 110 */     this.originalProperty = this.property;
/*     */     
/* 112 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 113 */     this.originalNest = NestedPropertyHelper.getCurrentProperty(request);
/* 114 */     this.originalName = NestedPropertyHelper.getCurrentName(request, this);
/*     */     
/* 116 */     String nested = NestedPropertyHelper.getAdjustedProperty(request, this.originalProperty);
/* 117 */     NestedPropertyHelper.setProperty(request, nested);
/* 118 */     NestedPropertyHelper.setName(request, this.originalName);
/*     */ 
/*     */     
/* 121 */     return 2;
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
/*     */   public int doAfterBody() throws JspException {
/* 133 */     if (this.bodyContent != null) {
/* 134 */       ResponseUtils.writePrevious(this.pageContext, this.bodyContent.getString());
/* 135 */       this.bodyContent.clearBody();
/*     */     } 
/*     */     
/* 138 */     return 0;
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
/* 149 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 150 */     if (this.originalNest == null) {
/* 151 */       NestedPropertyHelper.deleteReference(request);
/*     */     } else {
/* 153 */       NestedPropertyHelper.setName(request, this.originalName);
/* 154 */       NestedPropertyHelper.setProperty(request, this.originalNest);
/*     */     } 
/* 156 */     this.property = this.originalProperty;
/* 157 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 165 */     super.release();
/* 166 */     this.property = null;
/* 167 */     this.originalNest = null;
/* 168 */     this.originalName = null;
/* 169 */     this.originalProperty = null;
/*     */   }
/*     */ 
/*     */   
/* 173 */   private String property = null;
/* 174 */   private String originalNest = null;
/* 175 */   private String originalName = null;
/* 176 */   private String originalProperty = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/NestedPropertyTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */