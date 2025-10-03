/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import javax.servlet.http.Cookie;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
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
/*     */ public class CookieTag
/*     */   extends TagSupport
/*     */ {
/*  93 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/*  96 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 100 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 107 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected String multiple = null;
/*     */   
/*     */   public String getMultiple() {
/* 118 */     return this.multiple;
/*     */   }
/*     */   
/*     */   public void setMultiple(String multiple) {
/* 122 */     this.multiple = multiple;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 129 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 132 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 136 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 143 */   protected String value = null;
/*     */   
/*     */   public String getValue() {
/* 146 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/* 150 */     this.value = value;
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
/*     */   public int doStartTag() throws JspException {
/* 165 */     ArrayList values = new ArrayList();
/* 166 */     Cookie[] cookies = ((HttpServletRequest)this.pageContext.getRequest()).getCookies();
/*     */     
/* 168 */     if (cookies == null) {
/* 169 */       cookies = new Cookie[0];
/*     */     }
/* 171 */     for (int i = 0; i < cookies.length; i++) {
/* 172 */       if (this.name.equals(cookies[i].getName()))
/* 173 */         values.add(cookies[i]); 
/*     */     } 
/* 175 */     if (values.size() < 1 && this.value != null)
/* 176 */       values.add(new Cookie(this.name, this.value)); 
/* 177 */     if (values.size() < 1) {
/* 178 */       JspException e = new JspException(messages.getMessage("cookie.get", this.name));
/*     */       
/* 180 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 181 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 185 */     if (this.multiple == null) {
/* 186 */       Cookie cookie = values.get(0);
/* 187 */       this.pageContext.setAttribute(this.id, cookie);
/*     */     } else {
/* 189 */       cookies = new Cookie[values.size()];
/* 190 */       this.pageContext.setAttribute(this.id, values.<Cookie>toArray(cookies));
/*     */     } 
/* 192 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 202 */     super.release();
/* 203 */     this.id = null;
/* 204 */     this.multiple = null;
/* 205 */     this.name = null;
/* 206 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/CookieTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */