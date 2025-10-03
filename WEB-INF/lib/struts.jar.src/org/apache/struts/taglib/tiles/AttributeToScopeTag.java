/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.taglib.tiles.util.TagUtils;
/*     */ import org.apache.struts.tiles.ComponentContext;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class AttributeToScopeTag
/*     */   extends TagSupport
/*     */ {
/*  86 */   private String scopeName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  91 */   private int scope = 1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  98 */   private String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProperty() {
/* 110 */     return this.property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String property) {
/* 121 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScope(String scope) {
/* 131 */     this.scopeName = scope;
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
/*     */   public int doStartTag() throws JspException {
/* 144 */     if (this.id == null) {
/* 145 */       this.id = this.property;
/*     */     }
/* 147 */     ComponentContext compContext = (ComponentContext)this.pageContext.getAttribute("org.apache.struts.taglib.tiles.CompContext", 2);
/*     */     
/* 149 */     if (compContext == null) {
/* 150 */       throw new JspException("Error  -  tag.useProperty  :  component  context  is  not  defined.  Check  tag  syntax");
/*     */     }
/* 152 */     Object value = compContext.getAttribute(this.property);
/* 153 */     if (value == null) {
/* 154 */       throw new JspException("Error  -  tag.useProperty  :  property  '" + this.property + "'  not  found  in  context.  Check  tag  syntax");
/*     */     }
/* 156 */     if (this.scopeName != null) {
/*     */       
/* 158 */       this.scope = TagUtils.getScope(this.scopeName, 1);
/* 159 */       this.pageContext.setAttribute(this.id, value, this.scope);
/*     */     } else {
/*     */       
/* 162 */       this.pageContext.setAttribute(this.id, value);
/*     */     } 
/*     */     
/* 165 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 178 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 186 */     super.release();
/* 187 */     this.property = null;
/* 188 */     this.scopeName = null;
/* 189 */     this.scope = 1;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/AttributeToScopeTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */