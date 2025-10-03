/*     */ package org.apache.struts.taglib.nested.html;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.html.SubmitTag;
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
/*     */ public class NestedSubmitTag
/*     */   extends SubmitTag
/*     */   implements NestedPropertySupport
/*     */ {
/*     */   public int doStartTag() throws JspException {
/*  85 */     this.originalProperty = getProperty();
/*     */ 
/*     */     
/*  88 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/*  90 */     NestedPropertyHelper.setNestedProperties(request, this);
/*     */ 
/*     */     
/*  93 */     return super.doStartTag();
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
/* 104 */     int i = super.doEndTag();
/*     */     
/* 106 */     setProperty(this.originalProperty);
/*     */     
/* 108 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 115 */     super.release();
/*     */     
/* 117 */     this.originalProperty = null;
/*     */   }
/*     */ 
/*     */   
/* 121 */   private String originalProperty = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/html/NestedSubmitTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */