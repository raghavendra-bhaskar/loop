/*     */ package org.apache.struts.taglib.nested.logic;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.logic.GreaterEqualTag;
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
/*     */ public class NestedGreaterEqualTag
/*     */   extends GreaterEqualTag
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public int doStartTag() throws JspException {
/*  86 */     this.originalName = getName();
/*  87 */     this.originalProperty = getProperty();
/*     */ 
/*     */     
/*  90 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/*  92 */     NestedPropertyHelper.setNestedProperties(request, (NestedPropertySupport)this);
/*     */ 
/*     */     
/*  95 */     return super.doStartTag();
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
/* 106 */     int i = super.doEndTag();
/*     */ 
/*     */     
/* 109 */     setName(this.originalName);
/* 110 */     setProperty(this.originalProperty);
/*     */ 
/*     */     
/* 113 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 120 */     super.release();
/*     */     
/* 122 */     this.originalName = null;
/* 123 */     this.originalProperty = null;
/*     */   }
/*     */ 
/*     */   
/* 127 */   private String originalName = null;
/* 128 */   private String originalProperty = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/logic/NestedGreaterEqualTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */