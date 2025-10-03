/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ConditionalTagBase
/*     */   extends TagSupport
/*     */ {
/*  87 */   protected String cookie = null;
/*     */   
/*     */   public String getCookie() {
/*  90 */     return this.cookie;
/*     */   }
/*     */   
/*     */   public void setCookie(String cookie) {
/*  94 */     this.cookie = cookie;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 101 */   protected String header = null;
/*     */   
/*     */   public String getHeader() {
/* 104 */     return this.header;
/*     */   }
/*     */   
/*     */   public void setHeader(String header) {
/* 108 */     this.header = header;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.logic.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 128 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 132 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 139 */   protected String parameter = null;
/*     */   
/*     */   public String getParameter() {
/* 142 */     return this.parameter;
/*     */   }
/*     */   
/*     */   public void setParameter(String parameter) {
/* 146 */     this.parameter = parameter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 153 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 156 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 160 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 167 */   protected String role = null;
/*     */   
/*     */   public String getRole() {
/* 170 */     return this.role;
/*     */   }
/*     */   
/*     */   public void setRole(String role) {
/* 174 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 182 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 185 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 189 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 196 */   protected String user = null;
/*     */   
/*     */   public String getUser() {
/* 199 */     return this.user;
/*     */   }
/*     */   
/*     */   public void setUser(String user) {
/* 203 */     this.user = user;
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
/* 218 */     if (condition()) {
/* 219 */       return 1;
/*     */     }
/* 221 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 233 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 243 */     super.release();
/* 244 */     this.cookie = null;
/* 245 */     this.header = null;
/* 246 */     this.name = null;
/* 247 */     this.parameter = null;
/* 248 */     this.property = null;
/* 249 */     this.role = null;
/* 250 */     this.scope = null;
/* 251 */     this.user = null;
/*     */   }
/*     */   
/*     */   protected abstract boolean condition() throws JspException;
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/ConditionalTagBase.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */