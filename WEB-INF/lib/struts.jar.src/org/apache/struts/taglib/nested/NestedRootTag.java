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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NestedRootTag
/*     */   extends BodyTagSupport
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public String getProperty() {
/*  93 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String property) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 104 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 110 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 121 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */ 
/*     */     
/* 124 */     this.originalName = this.name;
/* 125 */     this.originalNesting = NestedPropertyHelper.getCurrentProperty(request);
/* 126 */     this.originalNestingName = NestedPropertyHelper.getCurrentName(request, this);
/*     */ 
/*     */     
/* 129 */     if (this.name != null) {
/* 130 */       NestedPropertyHelper.setProperty(request, "");
/* 131 */       NestedPropertyHelper.setName(request, this.name);
/*     */     } 
/*     */ 
/*     */     
/* 135 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doAfterBody() throws JspException {
/* 145 */     if (this.bodyContent != null) {
/* 146 */       ResponseUtils.writePrevious(this.pageContext, this.bodyContent.getString());
/* 147 */       this.bodyContent.clearBody();
/*     */     } 
/*     */     
/* 150 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 160 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/* 162 */     if (this.originalNesting == null) {
/* 163 */       NestedPropertyHelper.deleteReference(request);
/*     */     } else {
/* 165 */       NestedPropertyHelper.setName(request, this.originalNestingName);
/* 166 */       NestedPropertyHelper.setProperty(request, "nestOne");
/*     */     } 
/* 168 */     this.name = this.originalName;
/*     */     
/* 170 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 178 */     super.release();
/* 179 */     this.name = null;
/* 180 */     this.originalName = null;
/* 181 */     this.originalNesting = null;
/* 182 */     this.originalNestingName = null;
/*     */   }
/*     */ 
/*     */   
/* 186 */   private String name = null;
/* 187 */   private String originalName = "";
/* 188 */   private String originalNesting = "";
/* 189 */   private String originalNestingName = "";
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/NestedRootTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */