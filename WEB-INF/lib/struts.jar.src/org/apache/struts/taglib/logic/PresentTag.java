/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import java.security.Principal;
/*     */ import java.util.StringTokenizer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PresentTag
/*     */   extends ConditionalTagBase
/*     */ {
/*     */   public static final String ROLE_DELIMITER = ",";
/*     */   
/*     */   protected boolean condition() throws JspException {
/* 100 */     return condition(true);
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
/*     */   protected boolean condition(boolean desired) throws JspException {
/* 117 */     boolean present = false;
/* 118 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/* 120 */     if (this.cookie != null) {
/* 121 */       Cookie[] cookies = request.getCookies();
/* 122 */       if (cookies != null) {
/* 123 */         for (int i = 0; i < cookies.length; i++) {
/* 124 */           if (this.cookie.equals(cookies[i].getName())) {
/* 125 */             present = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       }
/* 131 */     } else if (this.header != null) {
/* 132 */       String value = request.getHeader(this.header);
/* 133 */       present = (value != null);
/*     */     }
/* 135 */     else if (this.name != null) {
/* 136 */       Object value = null;
/*     */       try {
/* 138 */         if (this.property != null) {
/* 139 */           value = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */         } else {
/* 141 */           value = RequestUtils.lookup(this.pageContext, this.name, this.scope);
/*     */         } 
/*     */       } catch (JspException e) {
/* 144 */         value = null;
/*     */       } 
/* 146 */       present = (value != null);
/*     */     }
/* 148 */     else if (this.parameter != null) {
/* 149 */       String value = request.getParameter(this.parameter);
/* 150 */       present = (value != null);
/*     */     }
/* 152 */     else if (this.role != null) {
/* 153 */       StringTokenizer st = new StringTokenizer(this.role, ",", false);
/* 154 */       while (!present && st.hasMoreTokens()) {
/* 155 */         present = request.isUserInRole(st.nextToken());
/*     */       }
/*     */     }
/* 158 */     else if (this.user != null) {
/* 159 */       Principal principal = request.getUserPrincipal();
/* 160 */       present = (principal != null && this.user.equals(principal.getName()));
/*     */     } else {
/*     */       
/* 163 */       JspException e = new JspException(ConditionalTagBase.messages.getMessage("logic.selector"));
/*     */       
/* 165 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 166 */       throw e;
/*     */     } 
/*     */     
/* 169 */     return (present == desired);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/PresentTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */