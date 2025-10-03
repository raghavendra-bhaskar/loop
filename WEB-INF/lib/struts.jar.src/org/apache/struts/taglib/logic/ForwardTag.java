/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ import org.apache.struts.util.MessageResources;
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
/*     */ public class ForwardTag
/*     */   extends TagSupport
/*     */ {
/*  93 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.logic.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 102 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 105 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 109 */     this.name = name;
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
/* 123 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 137 */     ActionForward forward = null;
/* 138 */     ModuleConfig config = RequestUtils.getModuleConfig(this.pageContext);
/* 139 */     if (config != null)
/* 140 */       forward = (ActionForward)config.findForwardConfig(this.name); 
/* 141 */     if (forward == null) {
/* 142 */       JspException e = new JspException(messages.getMessage("forward.lookup", this.name));
/*     */       
/* 144 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 145 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 149 */     String path = forward.getPath();
/* 150 */     path = config.getPrefix() + path;
/*     */ 
/*     */     
/* 153 */     if (forward.getRedirect()) {
/* 154 */       HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */       
/* 156 */       HttpServletResponse response = (HttpServletResponse)this.pageContext.getResponse();
/*     */       
/*     */       try {
/* 159 */         if (path.startsWith("/"))
/* 160 */           path = request.getContextPath() + path; 
/* 161 */         response.sendRedirect(response.encodeRedirectURL(path));
/*     */       } catch (Exception e) {
/* 163 */         RequestUtils.saveException(this.pageContext, e);
/* 164 */         throw new JspException(messages.getMessage("forward.redirect", this.name, e.toString()));
/*     */       } 
/*     */     } else {
/*     */ 
/*     */       
/*     */       try {
/* 170 */         this.pageContext.forward(path);
/*     */       } catch (Exception e) {
/* 172 */         RequestUtils.saveException(this.pageContext, e);
/* 173 */         throw new JspException(messages.getMessage("forward.forward", this.name, e.toString()));
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     return 5;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 190 */     super.release();
/* 191 */     this.name = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/ForwardTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */