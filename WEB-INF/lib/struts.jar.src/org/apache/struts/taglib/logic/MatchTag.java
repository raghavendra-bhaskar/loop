/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import javax.servlet.http.Cookie;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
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
/*     */ public class MatchTag
/*     */   extends ConditionalTagBase
/*     */ {
/*  90 */   protected String location = null;
/*     */   
/*     */   public String getLocation() {
/*  93 */     return this.location;
/*     */   }
/*     */   
/*     */   public void setLocation(String location) {
/*  97 */     this.location = location;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected String value = null;
/*     */   
/*     */   public String getValue() {
/* 108 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/* 112 */     this.value = value;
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
/* 124 */     super.release();
/* 125 */     this.location = null;
/* 126 */     this.value = null;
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
/*     */   protected boolean condition() throws JspException {
/* 144 */     return condition(true);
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
/*     */   protected boolean condition(boolean desired) throws JspException {
/* 162 */     String variable = null;
/* 163 */     if (this.cookie != null) {
/* 164 */       Cookie[] cookies = ((HttpServletRequest)this.pageContext.getRequest()).getCookies();
/*     */ 
/*     */       
/* 167 */       if (cookies == null)
/* 168 */         cookies = new Cookie[0]; 
/* 169 */       for (int i = 0; i < cookies.length; i++) {
/* 170 */         if (this.cookie.equals(cookies[i].getName())) {
/* 171 */           variable = cookies[i].getValue();
/*     */           break;
/*     */         } 
/*     */       } 
/* 175 */     } else if (this.header != null) {
/* 176 */       variable = ((HttpServletRequest)this.pageContext.getRequest()).getHeader(this.header);
/*     */     
/*     */     }
/* 179 */     else if (this.name != null) {
/* 180 */       Object value = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */       
/* 182 */       if (value != null)
/* 183 */         variable = value.toString(); 
/* 184 */     } else if (this.parameter != null) {
/* 185 */       variable = this.pageContext.getRequest().getParameter(this.parameter);
/*     */     } else {
/* 187 */       JspException e = new JspException(ConditionalTagBase.messages.getMessage("logic.selector"));
/*     */       
/* 189 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 190 */       throw e;
/*     */     } 
/* 192 */     if (variable == null) {
/* 193 */       JspException e = new JspException(ConditionalTagBase.messages.getMessage("logic.variable", this.value));
/*     */       
/* 195 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 196 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 200 */     boolean matched = false;
/* 201 */     if (this.location == null) {
/* 202 */       matched = (variable.indexOf(this.value) >= 0);
/* 203 */     } else if (this.location.equals("start")) {
/* 204 */       matched = variable.startsWith(this.value);
/* 205 */     } else if (this.location.equals("end")) {
/* 206 */       matched = variable.endsWith(this.value);
/*     */     } else {
/* 208 */       JspException e = new JspException(ConditionalTagBase.messages.getMessage("logic.location", this.location));
/*     */       
/* 210 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 211 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 215 */     return (matched == desired);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/MatchTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */