/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import java.util.Iterator;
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
/*     */ public final class ImportAttributeTag
/*     */   extends TagSupport
/*     */ {
/*  86 */   private String name = null;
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
/*     */   protected boolean isErrorIgnored = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 111 */     super.release();
/* 112 */     this.name = null;
/* 113 */     this.scopeName = null;
/* 114 */     this.scope = 1;
/* 115 */     this.isErrorIgnored = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 124 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 134 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScope(String scope) {
/* 143 */     this.scopeName = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getScope() {
/* 152 */     return this.scopeName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIgnore(boolean ignore) {
/* 162 */     this.isErrorIgnored = ignore;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getIgnore() {
/* 172 */     return this.isErrorIgnored;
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
/* 186 */     ComponentContext compContext = (ComponentContext)this.pageContext.getAttribute("org.apache.struts.taglib.tiles.CompContext", 2);
/* 187 */     if (compContext == null) {
/* 188 */       throw new JspException("Error - tag importAttribute : no tiles context found.");
/*     */     }
/*     */     
/* 191 */     this.scope = TagUtils.getScope(this.scopeName, 1);
/*     */ 
/*     */     
/* 194 */     if (this.name != null) {
/*     */       
/* 196 */       Object value = compContext.getAttribute(this.name);
/*     */       
/* 198 */       if (value == null) {
/* 199 */         if (!this.isErrorIgnored) {
/* 200 */           throw new JspException("Error - tag importAttribute : property '" + this.name + "' not found in context. Check tag syntax");
/*     */         }
/* 202 */         return 0;
/*     */       } 
/* 204 */       this.pageContext.setAttribute(this.name, value, this.scope);
/*     */     }
/*     */     else {
/*     */       
/* 208 */       Iterator names = compContext.getAttributeNames();
/* 209 */       while (names.hasNext()) {
/*     */         
/* 211 */         String name = names.next();
/* 212 */         this.pageContext.setAttribute(name, compContext.getAttribute(name), this.scope);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 217 */     return 0;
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
/* 230 */     return 6;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/ImportAttributeTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */