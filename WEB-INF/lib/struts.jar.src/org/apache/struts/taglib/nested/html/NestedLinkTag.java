/*     */ package org.apache.struts.taglib.nested.html;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.html.LinkTag;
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
/*     */ 
/*     */ public class NestedLinkTag
/*     */   extends LinkTag
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public int doStartTag() throws JspException {
/*     */     String str;
/*  84 */     this.origName = getName();
/*  85 */     this.origProperty = getProperty();
/*  86 */     this.origParamProperty = getParamProperty();
/*     */ 
/*     */     
/*  89 */     boolean doProperty = (this.origProperty != null && this.origProperty.length() > 0);
/*  90 */     boolean doParam = (this.origParamProperty != null && this.origParamProperty.length() > 0);
/*     */ 
/*     */     
/*  93 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/*  95 */     boolean hasName = (getName() != null && getName().trim().length() > 0);
/*     */     
/*  97 */     if (hasName) {
/*  98 */       str = getName();
/*     */     } else {
/* 100 */       str = NestedPropertyHelper.getCurrentName(request, this);
/*     */     } 
/*     */     
/* 103 */     setName(str);
/*     */ 
/*     */     
/* 106 */     if (doProperty && !hasName) {
/* 107 */       setProperty(NestedPropertyHelper.getAdjustedProperty(request, this.origProperty));
/*     */     }
/*     */     
/* 110 */     if (doParam) {
/* 111 */       setName(null);
/* 112 */       setParamName(str);
/* 113 */       setParamProperty(NestedPropertyHelper.getAdjustedProperty(request, this.origParamProperty));
/*     */     } 
/*     */ 
/*     */     
/* 117 */     return super.doStartTag();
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
/* 128 */     int i = super.doEndTag();
/*     */ 
/*     */     
/* 131 */     setName(this.origName);
/* 132 */     setProperty(this.origProperty);
/* 133 */     setParamProperty(this.origParamProperty);
/*     */ 
/*     */     
/* 136 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 143 */     super.release();
/*     */     
/* 145 */     this.origName = null;
/* 146 */     this.origProperty = null;
/* 147 */     this.origParamProperty = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 152 */   private String origName = null;
/* 153 */   private String origProperty = null;
/* 154 */   private String origParamProperty = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/html/NestedLinkTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */