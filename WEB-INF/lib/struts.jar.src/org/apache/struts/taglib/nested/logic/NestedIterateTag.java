/*     */ package org.apache.struts.taglib.nested.logic;
/*     */ 
/*     */ import java.util.Map;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.logic.IterateTag;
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
/*     */ public class NestedIterateTag
/*     */   extends IterateTag
/*     */   implements NestedNameSupport
/*     */ {
/*     */   public int doStartTag() throws JspException {
/*  89 */     this.originalName = getName();
/*  90 */     this.originalProperty = getProperty();
/*     */ 
/*     */     
/*  93 */     if (this.id == null || this.id.trim().length() == 0) this.id = this.property;
/*     */ 
/*     */     
/*  96 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */ 
/*     */     
/*  99 */     this.originalNesting = NestedPropertyHelper.getCurrentProperty(request);
/* 100 */     this.originalNestingName = NestedPropertyHelper.getCurrentName(request, this);
/*     */ 
/*     */ 
/*     */     
/* 104 */     if (getName() == null) {
/*     */       
/* 106 */       this.nesting = NestedPropertyHelper.getAdjustedProperty(request, getProperty());
/*     */     } else {
/*     */       
/* 109 */       this.nesting = getProperty();
/*     */     } 
/*     */ 
/*     */     
/* 113 */     NestedPropertyHelper.setNestedProperties(request, (NestedPropertySupport)this);
/*     */ 
/*     */     
/* 116 */     int temp = super.doStartTag();
/*     */ 
/*     */     
/* 119 */     NestedPropertyHelper.setName(request, getName());
/* 120 */     NestedPropertyHelper.setProperty(request, deriveNestedProperty());
/*     */ 
/*     */     
/* 123 */     return temp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String deriveNestedProperty() {
/* 131 */     Object idObj = this.pageContext.getAttribute(this.id);
/* 132 */     if (idObj instanceof Map.Entry) {
/* 133 */       return this.nesting + "(" + ((Map.Entry)idObj).getKey() + ")";
/*     */     }
/* 135 */     return this.nesting + "[" + getIndex() + "]";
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
/* 147 */     int temp = super.doAfterBody();
/* 148 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 149 */     if (temp != 0)
/*     */     {
/* 151 */       NestedPropertyHelper.setProperty(request, deriveNestedProperty());
/*     */     }
/*     */     
/* 154 */     return temp;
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
/* 165 */     int i = super.doEndTag();
/*     */ 
/*     */     
/* 168 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/* 170 */     setName(this.originalName);
/* 171 */     setProperty(this.originalProperty);
/*     */ 
/*     */     
/* 174 */     if (this.originalNesting == null) {
/* 175 */       NestedPropertyHelper.deleteReference(request);
/*     */     } else {
/* 177 */       NestedPropertyHelper.setProperty(request, this.originalNesting);
/* 178 */       NestedPropertyHelper.setName(request, this.originalNestingName);
/*     */     } 
/*     */     
/* 181 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 189 */     super.release();
/*     */     
/* 191 */     this.originalName = null;
/* 192 */     this.originalProperty = null;
/* 193 */     this.originalNesting = null;
/* 194 */     this.originalNestingName = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 199 */   private String nesting = null;
/*     */ 
/*     */   
/* 202 */   private String originalName = null;
/* 203 */   private String originalProperty = null;
/*     */ 
/*     */   
/* 206 */   private String originalNesting = null;
/* 207 */   private String originalNestingName = null;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/logic/NestedIterateTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */