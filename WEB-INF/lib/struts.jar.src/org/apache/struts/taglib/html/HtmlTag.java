/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpSession;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.util.MessageResources;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HtmlTag
/*     */   extends TagSupport
/*     */ {
/*  96 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean locale = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getLocale() {
/* 106 */     return this.locale;
/*     */   }
/*     */   
/*     */   public void setLocale(boolean locale) {
/* 110 */     this.locale = locale;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean xhtml = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getXhtml() {
/* 120 */     return this.xhtml;
/*     */   }
/*     */   
/*     */   public void setXhtml(boolean xhtml) {
/* 124 */     this.xhtml = xhtml;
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
/* 137 */     StringBuffer sb = new StringBuffer("<html");
/*     */ 
/*     */     
/* 140 */     Locale currentLocale = getCurrentLocale();
/* 141 */     String lang = currentLocale.getLanguage();
/*     */ 
/*     */     
/* 144 */     boolean validLanguage = (lang != null && lang.length() > 0);
/*     */     
/* 146 */     if (this.xhtml) {
/* 147 */       this.pageContext.setAttribute("org.apache.struts.globals.XHTML", "true", 1);
/* 148 */       sb.append(" xmlns=\"http://www.w3.org/1999/xhtml\"");
/*     */     } 
/*     */     
/* 151 */     if ((this.locale || this.xhtml) && validLanguage) {
/* 152 */       sb.append(" lang=\"");
/* 153 */       sb.append(lang);
/* 154 */       sb.append("\"");
/*     */     } 
/*     */     
/* 157 */     if (this.xhtml && validLanguage) {
/* 158 */       sb.append(" xml:lang=\"");
/* 159 */       sb.append(lang);
/* 160 */       sb.append("\"");
/*     */     } 
/*     */     
/* 163 */     sb.append(">");
/*     */ 
/*     */     
/* 166 */     ResponseUtils.write(this.pageContext, sb.toString());
/*     */ 
/*     */     
/* 169 */     return 1;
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
/* 180 */     ResponseUtils.write(this.pageContext, "</html>");
/*     */ 
/*     */     
/* 183 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 192 */     this.locale = false;
/* 193 */     this.xhtml = false;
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
/*     */   protected Locale currentLocale() {
/* 211 */     HttpSession session = this.pageContext.getSession();
/* 212 */     if (this.locale && session == null) {
/* 213 */       session = ((HttpServletRequest)this.pageContext.getRequest()).getSession();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 218 */     Locale current = (Locale)session.getAttribute("org.apache.struts.action.LOCALE");
/* 219 */     if (current != null) {
/* 220 */       return current;
/*     */     }
/*     */ 
/*     */     
/* 224 */     if (!this.locale) {
/* 225 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 229 */     current = this.pageContext.getRequest().getLocale();
/* 230 */     session.setAttribute("org.apache.struts.action.LOCALE", current);
/* 231 */     return current;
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
/*     */   protected Locale getCurrentLocale() {
/* 243 */     Locale userLocale = RequestUtils.retrieveUserLocale(this.pageContext, "org.apache.struts.action.LOCALE");
/*     */ 
/*     */     
/* 246 */     if (this.locale) {
/* 247 */       HttpSession session = ((HttpServletRequest)this.pageContext.getRequest()).getSession();
/* 248 */       session.setAttribute("org.apache.struts.action.LOCALE", userLocale);
/*     */     } 
/*     */     
/* 251 */     return userLocale;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/HtmlTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */