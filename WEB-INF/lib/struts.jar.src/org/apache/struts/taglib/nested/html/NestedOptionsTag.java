/*     */ package org.apache.struts.taglib.nested.html;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.html.OptionsTag;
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
/*     */ public class NestedOptionsTag
/*     */   extends OptionsTag
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public int doStartTag() throws JspException {
/*  86 */     this.originalName = getName();
/*  87 */     this.originalProperty = getProperty();
/*  88 */     this.originalLabelProperty = getLabelProperty();
/*     */ 
/*     */     
/*  91 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */ 
/*     */     
/*  94 */     if (this.originalLabelProperty != null)
/*     */     {
/*  96 */       if (getName() == null || "org.apache.struts.taglib.html.BEAN".equals(getName())) {
/*  97 */         setLabelProperty(NestedPropertyHelper.getAdjustedProperty(request, this.originalLabelProperty));
/*     */       } else {
/*     */         
/* 100 */         setLabelProperty(this.originalLabelProperty);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 105 */     NestedPropertyHelper.setNestedProperties(request, (NestedPropertySupport)this);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     return super.doStartTag();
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
/* 121 */     int i = super.doEndTag();
/*     */ 
/*     */     
/* 124 */     setName(this.originalName);
/* 125 */     setProperty(this.originalProperty);
/* 126 */     setLabelProperty(this.originalLabelProperty);
/*     */ 
/*     */     
/* 129 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 136 */     super.release();
/*     */     
/* 138 */     this.originalName = null;
/* 139 */     this.originalProperty = null;
/* 140 */     this.originalLabelProperty = null;
/*     */   }
/*     */ 
/*     */   
/* 144 */   private String originalName = null;
/* 145 */   private String originalProperty = null;
/* 146 */   private String originalLabelProperty = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/html/NestedOptionsTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */