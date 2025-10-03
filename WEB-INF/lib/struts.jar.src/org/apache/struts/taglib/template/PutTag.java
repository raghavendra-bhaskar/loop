/*     */ package org.apache.struts.taglib.template;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
/*     */ import javax.servlet.jsp.tagext.Tag;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.taglib.template.util.Content;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PutTag
/*     */   extends BodyTagSupport
/*     */ {
/*     */   private String name;
/*     */   private String role;
/*  98 */   private String content = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   private String direct = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 116 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRole(String role) {
/* 127 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setContent(String content) {
/* 138 */     this.content = content;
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
/*     */   public void setDirect(String direct) {
/* 150 */     this.direct = direct;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 160 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRole() {
/* 170 */     return this.role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getContent() {
/* 180 */     return this.content;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDirect() {
/* 189 */     if (hasBody()) return "true"; 
/* 190 */     return (this.direct == null) ? "false" : "true";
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
/* 203 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/* 205 */     if (this.role != null && !request.isUserInRole(this.role)) {
/* 206 */       return 6;
/*     */     }
/* 208 */     InsertTag insertTag = (InsertTag)getAncestor("org.apache.struts.taglib.template.InsertTag");
/*     */ 
/*     */     
/* 211 */     if (insertTag == null) {
/* 212 */       throw new JspException("PutTag.doEndTag(): No InsertTag ancestor");
/*     */     }
/*     */     
/* 215 */     insertTag.put(this.name, new Content(getActualContent(), getDirect()));
/*     */     
/* 217 */     return 6;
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
/*     */   public void release() {
/* 229 */     super.release();
/* 230 */     this.name = this.content = this.direct = this.role = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getActualContent() throws JspException {
/* 241 */     String bodyAndContentMismatchError = "Please specify template content in this tag's body or with the content attribute, but not both.";
/*     */ 
/*     */     
/* 244 */     String bodyAndDirectMismatchError = "If content is specified in the tag body, the direct attribute must be true.";
/*     */ 
/*     */ 
/*     */     
/* 248 */     boolean hasBody = hasBody(), contentSpecified = (this.content != null);
/*     */     
/* 250 */     if ((hasBody && contentSpecified) || (!hasBody && !contentSpecified)) {
/* 251 */       throw new JspException(bodyAndContentMismatchError);
/*     */     }
/* 253 */     if (hasBody && this.direct != null && this.direct.equalsIgnoreCase("false")) {
/* 254 */       throw new JspException(bodyAndDirectMismatchError);
/*     */     }
/* 256 */     return hasBody ? this.bodyContent.getString() : this.content;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean hasBody() {
/* 266 */     if (this.bodyContent == null)
/* 267 */       return false; 
/* 268 */     return !this.bodyContent.getString().equals("");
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
/*     */   private TagSupport getAncestor(String className) throws JspException {
/* 281 */     Class klass = null;
/*     */     try {
/* 283 */       klass = RequestUtils.applicationClass(className);
/*     */     } catch (ClassNotFoundException ex) {
/*     */       
/* 286 */       this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", ex, 2);
/*     */       
/* 288 */       throw new JspException(ex.getMessage());
/*     */     } 
/* 290 */     return (TagSupport)TagSupport.findAncestorWithClass((Tag)this, klass);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/template/PutTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */