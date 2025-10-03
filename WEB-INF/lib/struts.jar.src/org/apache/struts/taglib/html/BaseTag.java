/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.JspWriter;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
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
/*     */ 
/*     */ 
/*     */ public class BaseTag
/*     */   extends TagSupport
/*     */ {
/*  94 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 100 */   protected String server = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected String target = null;
/*     */   
/*     */   public String getTarget() {
/* 108 */     return this.target;
/*     */   }
/*     */   
/*     */   public void setTarget(String target) {
/* 112 */     this.target = target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 121 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/* 122 */     String serverName = (this.server == null) ? request.getServerName() : this.server;
/*     */     
/* 124 */     String baseTag = renderBaseElement(request.getScheme(), serverName, request.getServerPort(), request.getRequestURI());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 131 */     JspWriter out = this.pageContext.getOut();
/*     */     try {
/* 133 */       out.write(baseTag);
/*     */     } catch (IOException e) {
/* 135 */       this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", e, 2);
/* 136 */       throw new JspException(messages.getMessage("common.io", e.toString()));
/*     */     } 
/*     */     
/* 139 */     return 1;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderBaseElement(String scheme, String serverName, int port, String uri) {
/* 158 */     StringBuffer tag = new StringBuffer("<base href=\"");
/* 159 */     tag.append(scheme);
/* 160 */     tag.append("://");
/*     */     
/* 162 */     tag.append(serverName);
/* 163 */     if (!"http".equals(scheme) || port != 80)
/*     */     {
/* 165 */       if (!"https".equals(scheme) || port != 443) {
/*     */ 
/*     */         
/* 168 */         tag.append(":");
/* 169 */         tag.append(port);
/*     */       } 
/*     */     }
/* 172 */     tag.append(uri);
/* 173 */     tag.append("\"");
/*     */     
/* 175 */     if (this.target != null) {
/* 176 */       tag.append(" target=\"");
/* 177 */       tag.append(this.target);
/* 178 */       tag.append("\"");
/*     */     } 
/*     */     
/* 181 */     if (RequestUtils.isXhtml(this.pageContext)) {
/* 182 */       tag.append(" />");
/*     */     } else {
/* 184 */       tag.append(">");
/*     */     } 
/*     */     
/* 187 */     return tag.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getServer() {
/* 195 */     return this.server;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setServer(String server) {
/* 203 */     this.server = server;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/BaseTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */