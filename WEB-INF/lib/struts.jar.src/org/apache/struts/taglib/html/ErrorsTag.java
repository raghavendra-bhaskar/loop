/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.Locale;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.action.ActionError;
/*     */ import org.apache.struts.action.ActionErrors;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ErrorsTag
/*     */   extends TagSupport
/*     */ {
/* 107 */   protected String bundle = null;
/*     */   
/*     */   public String getBundle() {
/* 110 */     return this.bundle;
/*     */   }
/*     */   
/*     */   public void setBundle(String bundle) {
/* 114 */     this.bundle = bundle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 121 */   protected static Locale defaultLocale = Locale.getDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 126 */   protected static String lineEnd = System.getProperty("line.separator");
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 131 */   protected String locale = "org.apache.struts.action.LOCALE";
/*     */   
/*     */   public String getLocale() {
/* 134 */     return this.locale;
/*     */   }
/*     */   
/*     */   public void setLocale(String locale) {
/* 138 */     this.locale = locale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 144 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 150 */   protected String name = "org.apache.struts.action.ERROR";
/*     */   
/*     */   public String getName() {
/* 153 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 157 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 167 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 171 */     this.property = property;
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
/* 184 */     ActionErrors errors = null;
/*     */     try {
/* 186 */       errors = RequestUtils.getActionErrors(this.pageContext, this.name);
/*     */     } catch (JspException e) {
/* 188 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 189 */       throw e;
/*     */     } 
/*     */     
/* 192 */     if (errors == null || errors.isEmpty()) {
/* 193 */       return 1;
/*     */     }
/*     */     
/* 196 */     boolean headerPresent = RequestUtils.present(this.pageContext, this.bundle, this.locale, "errors.header");
/*     */ 
/*     */     
/* 199 */     boolean footerPresent = RequestUtils.present(this.pageContext, this.bundle, this.locale, "errors.footer");
/*     */ 
/*     */     
/* 202 */     boolean prefixPresent = RequestUtils.present(this.pageContext, this.bundle, this.locale, "errors.prefix");
/*     */ 
/*     */     
/* 205 */     boolean suffixPresent = RequestUtils.present(this.pageContext, this.bundle, this.locale, "errors.suffix");
/*     */ 
/*     */ 
/*     */     
/* 209 */     StringBuffer results = new StringBuffer();
/* 210 */     boolean headerDone = false;
/* 211 */     String message = null;
/* 212 */     Iterator reports = (this.property == null) ? errors.get() : errors.get(this.property);
/*     */     
/* 214 */     while (reports.hasNext()) {
/* 215 */       ActionError report = reports.next();
/* 216 */       if (!headerDone) {
/* 217 */         if (headerPresent) {
/* 218 */           message = RequestUtils.message(this.pageContext, this.bundle, this.locale, "errors.header");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 225 */           results.append(message);
/* 226 */           results.append(lineEnd);
/*     */         } 
/* 228 */         headerDone = true;
/*     */       } 
/*     */       
/* 231 */       if (prefixPresent) {
/* 232 */         message = RequestUtils.message(this.pageContext, this.bundle, this.locale, "errors.prefix");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 238 */         results.append(message);
/*     */       } 
/*     */       
/* 241 */       message = RequestUtils.message(this.pageContext, this.bundle, this.locale, report.getKey(), report.getValues());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 249 */       if (message != null) {
/* 250 */         results.append(message);
/* 251 */         results.append(lineEnd);
/*     */       } 
/*     */       
/* 254 */       if (suffixPresent) {
/* 255 */         message = RequestUtils.message(this.pageContext, this.bundle, this.locale, "errors.suffix");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 261 */         results.append(message);
/*     */       } 
/*     */     } 
/*     */     
/* 265 */     if (headerDone && footerPresent) {
/* 266 */       message = RequestUtils.message(this.pageContext, this.bundle, this.locale, "errors.footer");
/*     */       
/* 268 */       results.append(message);
/* 269 */       results.append(lineEnd);
/*     */     } 
/*     */     
/* 272 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */     
/* 274 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 282 */     super.release();
/* 283 */     this.bundle = "org.apache.struts.action.MESSAGE";
/* 284 */     this.locale = "org.apache.struts.action.LOCALE";
/* 285 */     this.name = "org.apache.struts.action.ERROR";
/* 286 */     this.property = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/ErrorsTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */