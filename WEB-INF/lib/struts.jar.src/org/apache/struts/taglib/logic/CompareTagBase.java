/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import javax.servlet.http.Cookie;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.commons.beanutils.PropertyUtils;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class CompareTagBase
/*     */   extends ConditionalTagBase
/*     */ {
/*     */   protected static final int DOUBLE_COMPARE = 0;
/*     */   protected static final int LONG_COMPARE = 1;
/*     */   protected static final int STRING_COMPARE = 2;
/* 110 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.logic.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 122 */   public String value = null;
/*     */   
/*     */   public String getValue() {
/* 125 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/* 129 */     this.value = value;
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
/* 141 */     super.release();
/* 142 */     this.value = null;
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
/*     */   protected abstract boolean condition() throws JspException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean condition(int desired1, int desired2) throws JspException {
/* 176 */     int type = -1;
/* 177 */     double doubleValue = 0.0D;
/* 178 */     long longValue = 0L;
/* 179 */     if (type < 0 && this.value.length() > 0) {
/*     */       try {
/* 181 */         doubleValue = Double.parseDouble(this.value);
/* 182 */         type = 0;
/*     */       }
/* 184 */       catch (NumberFormatException e) {}
/*     */     }
/*     */     
/* 187 */     if (type < 0 && this.value.length() > 0) {
/*     */       try {
/* 189 */         longValue = Long.parseLong(this.value);
/* 190 */         type = 1;
/*     */       }
/* 192 */       catch (NumberFormatException e) {}
/*     */     }
/*     */     
/* 195 */     if (type < 0) {
/* 196 */       type = 2;
/*     */     }
/*     */ 
/*     */     
/* 200 */     Object variable = null;
/* 201 */     if (this.cookie != null) {
/* 202 */       Cookie[] cookies = ((HttpServletRequest)this.pageContext.getRequest()).getCookies();
/*     */ 
/*     */       
/* 205 */       if (cookies == null)
/* 206 */         cookies = new Cookie[0]; 
/* 207 */       for (int i = 0; i < cookies.length; i++) {
/* 208 */         if (this.cookie.equals(cookies[i].getName())) {
/* 209 */           variable = cookies[i].getValue();
/*     */           break;
/*     */         } 
/*     */       } 
/* 213 */     } else if (this.header != null) {
/* 214 */       variable = ((HttpServletRequest)this.pageContext.getRequest()).getHeader(this.header);
/*     */     
/*     */     }
/* 217 */     else if (this.name != null) {
/* 218 */       Object bean = RequestUtils.lookup(this.pageContext, this.name, this.scope);
/* 219 */       if (this.property != null) {
/* 220 */         if (bean == null) {
/* 221 */           JspException e = new JspException(messages.getMessage("logic.bean", this.name));
/*     */           
/* 223 */           RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 224 */           throw e;
/*     */         } 
/*     */         try {
/* 227 */           variable = PropertyUtils.getProperty(bean, this.property);
/*     */         } catch (InvocationTargetException e) {
/* 229 */           Throwable t = e.getTargetException();
/* 230 */           if (t == null)
/* 231 */             t = e; 
/* 232 */           RequestUtils.saveException(this.pageContext, t);
/* 233 */           throw new JspException(messages.getMessage("logic.property", this.name, this.property, t.toString()));
/*     */         }
/*     */         catch (Throwable t) {
/*     */           
/* 237 */           RequestUtils.saveException(this.pageContext, t);
/* 238 */           throw new JspException(messages.getMessage("logic.property", this.name, this.property, t.toString()));
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 243 */         variable = bean;
/*     */       } 
/* 245 */     } else if (this.parameter != null) {
/* 246 */       variable = this.pageContext.getRequest().getParameter(this.parameter);
/*     */     } else {
/*     */       
/* 249 */       JspException e = new JspException(messages.getMessage("logic.selector"));
/*     */       
/* 251 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 252 */       throw e;
/*     */     } 
/* 254 */     if (variable == null) {
/* 255 */       variable = "";
/*     */     }
/*     */ 
/*     */     
/* 259 */     int result = 0;
/* 260 */     if (type == 0) {
/*     */       
/* 262 */       try { double doubleVariable = Double.parseDouble(variable.toString());
/*     */         
/* 264 */         if (doubleVariable < doubleValue) {
/* 265 */           result = -1;
/* 266 */         } else if (doubleVariable > doubleValue) {
/* 267 */           result = 1;
/*     */         }  }
/* 269 */       catch (NumberFormatException e) { result = variable.toString().compareTo(this.value); }
/*     */     
/* 271 */     } else if (type == 1) {
/*     */       
/* 273 */       try { long longVariable = Long.parseLong(variable.toString());
/* 274 */         if (longVariable < longValue) {
/* 275 */           result = -1;
/* 276 */         } else if (longVariable > longValue) {
/* 277 */           result = 1;
/*     */         }  }
/* 279 */       catch (NumberFormatException e) { result = variable.toString().compareTo(this.value); }
/*     */     
/*     */     } else {
/* 282 */       result = variable.toString().compareTo(this.value);
/*     */     } 
/*     */ 
/*     */     
/* 286 */     if (result < 0) {
/* 287 */       result = -1;
/* 288 */     } else if (result > 0) {
/* 289 */       result = 1;
/*     */     } 
/*     */     
/* 292 */     return (result == desired1 || result == desired2);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/CompareTagBase.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */