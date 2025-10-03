/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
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
/*     */ public class GetAttributeTag
/*     */   extends TagSupport
/*     */   implements ComponentConstants
/*     */ {
/*  81 */   private String attribute = null;
/*     */   
/*  83 */   private String role = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isErrorIgnored = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 102 */     super.release();
/* 103 */     this.attribute = null;
/* 104 */     this.role = null;
/* 105 */     this.isErrorIgnored = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttribute(String attribute) {
/* 113 */     this.attribute = attribute;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAttribute() {
/* 122 */     return this.attribute;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String value) {
/* 132 */     this.attribute = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 142 */     return this.attribute;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIgnore(boolean ignore) {
/* 152 */     this.isErrorIgnored = ignore;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getIgnore() {
/* 162 */     return this.isErrorIgnored;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRole(String role) {
/* 170 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRole() {
/* 179 */     return this.role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 189 */     if (this.role != null && !((HttpServletRequest)this.pageContext.getRequest()).isUserInRole(this.role))
/*     */     {
/* 191 */       return 6;
/*     */     }
/*     */ 
/*     */     
/* 195 */     ComponentContext compContext = (ComponentContext)this.pageContext.getAttribute("org.apache.struts.taglib.tiles.CompContext", 2);
/*     */     
/* 197 */     if (compContext == null) {
/* 198 */       throw new JspException("Error - tag.getAsString : component context is not defined. Check tag syntax");
/*     */     }
/* 200 */     Object value = compContext.getAttribute(this.attribute);
/* 201 */     if (value == null) {
/*     */       
/* 203 */       if (!this.isErrorIgnored) {
/* 204 */         throw new JspException("Error - tag.getAsString : attribute '" + this.attribute + "' not found in context. Check tag syntax");
/*     */       }
/* 206 */       return 6;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 212 */       this.pageContext.getOut().print(value);
/*     */     }
/*     */     catch (IOException ex) {
/*     */       
/* 216 */       ex.printStackTrace();
/* 217 */       throw new JspException("Error - tag.getProperty : IOException ");
/*     */     } 
/*     */     
/* 220 */     return 6;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/GetAttributeTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */