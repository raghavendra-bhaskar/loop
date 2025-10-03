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
/*     */ public final class UseAttributeTag
/*     */   extends TagSupport
/*     */ {
/*  86 */   private String classname = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  92 */   private String scopeName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  97 */   private int scope = 1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   private String attributeName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isErrorIgnored = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 122 */     super.release();
/* 123 */     this.attributeName = null;
/* 124 */     this.classname = null;
/* 125 */     this.scope = 1;
/* 126 */     this.scopeName = null;
/* 127 */     this.isErrorIgnored = false;
/*     */ 
/*     */     
/* 130 */     this.id = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClassname() {
/* 138 */     return this.classname;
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
/*     */   public void setClassname(String name) {
/* 150 */     this.classname = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String value) {
/* 158 */     this.attributeName = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 166 */     return this.attributeName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScope(String scope) {
/* 175 */     this.scopeName = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getScope() {
/* 183 */     return this.scopeName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIgnore(boolean ignore) {
/* 191 */     this.isErrorIgnored = ignore;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getIgnore() {
/* 199 */     return this.isErrorIgnored;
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
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 213 */     String localId = this.id;
/* 214 */     if (localId == null) {
/* 215 */       localId = this.attributeName;
/*     */     }
/* 217 */     ComponentContext compContext = (ComponentContext)this.pageContext.getAttribute("org.apache.struts.taglib.tiles.CompContext", 2);
/* 218 */     if (compContext == null) {
/* 219 */       throw new JspException("Error - tag useAttribute : no tiles context found.");
/*     */     }
/* 221 */     Object value = compContext.getAttribute(this.attributeName);
/*     */     
/* 223 */     if (value == null) {
/* 224 */       if (!this.isErrorIgnored) {
/* 225 */         throw new JspException("Error - tag useAttribute : attribute '" + this.attributeName + "' not found in context. Check tag syntax");
/*     */       }
/* 227 */       return 0;
/*     */     } 
/* 229 */     if (this.scopeName != null) {
/*     */       
/* 231 */       this.scope = TagUtils.getScope(this.scopeName, 1);
/* 232 */       if (this.scope != 8) {
/* 233 */         this.pageContext.setAttribute(localId, value, this.scope);
/*     */       }
/*     */     } else {
/* 236 */       this.pageContext.setAttribute(localId, value);
/*     */     } 
/*     */     
/* 239 */     return 0;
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
/* 252 */     return 6;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/UseAttributeTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */