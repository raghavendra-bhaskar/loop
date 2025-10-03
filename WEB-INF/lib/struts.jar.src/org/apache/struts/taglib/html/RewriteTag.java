/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.net.MalformedURLException;
/*     */ import java.util.Map;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ import org.apache.struts.util.ResponseUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RewriteTag
/*     */   extends LinkTag
/*     */ {
/*     */   public int doStartTag() throws JspException {
/*  91 */     Map params = RequestUtils.computeParameters(this.pageContext, this.paramId, this.paramName, this.paramProperty, this.paramScope, this.name, this.property, this.scope, this.transaction);
/*     */ 
/*     */ 
/*     */     
/*  95 */     String url = null;
/*     */ 
/*     */     
/*     */     try {
/*  99 */       url = RequestUtils.computeURL(this.pageContext, this.forward, this.href, this.page, null, params, this.anchor, false, isXhtml());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     catch (MalformedURLException e) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 112 */       RequestUtils.saveException(this.pageContext, e);
/* 113 */       throw new JspException(LinkTag.messages.getMessage("rewrite.url", e.toString()));
/*     */     } 
/*     */ 
/*     */     
/* 117 */     ResponseUtils.write(this.pageContext, url);
/*     */     
/* 119 */     return 0;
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
/* 132 */     return 6;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/RewriteTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */