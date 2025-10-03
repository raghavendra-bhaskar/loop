/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import java.util.Locale;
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
/*     */ 
/*     */ 
/*     */ public class MessageTag
/*     */   extends TagSupport
/*     */ {
/*  96 */   protected String arg0 = null;
/*     */   
/*     */   public String getArg0() {
/*  99 */     return this.arg0;
/*     */   }
/*     */   
/*     */   public void setArg0(String arg0) {
/* 103 */     this.arg0 = arg0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 110 */   protected String arg1 = null;
/*     */   
/*     */   public String getArg1() {
/* 113 */     return this.arg1;
/*     */   }
/*     */   
/*     */   public void setArg1(String arg1) {
/* 117 */     this.arg1 = arg1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 124 */   protected String arg2 = null;
/*     */   
/*     */   public String getArg2() {
/* 127 */     return this.arg2;
/*     */   }
/*     */   
/*     */   public void setArg2(String arg2) {
/* 131 */     this.arg2 = arg2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 138 */   protected String arg3 = null;
/*     */   
/*     */   public String getArg3() {
/* 141 */     return this.arg3;
/*     */   }
/*     */   
/*     */   public void setArg3(String arg3) {
/* 145 */     this.arg3 = arg3;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 152 */   protected String arg4 = null;
/*     */   
/*     */   public String getArg4() {
/* 155 */     return this.arg4;
/*     */   }
/*     */   
/*     */   public void setArg4(String arg4) {
/* 159 */     this.arg4 = arg4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 166 */   protected String bundle = null;
/*     */   
/*     */   public String getBundle() {
/* 169 */     return this.bundle;
/*     */   }
/*     */   
/*     */   public void setBundle(String bundle) {
/* 173 */     this.bundle = bundle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 180 */   protected static final Locale defaultLocale = Locale.getDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 186 */   protected String key = null;
/*     */   
/*     */   public String getKey() {
/* 189 */     return this.key;
/*     */   }
/*     */   
/*     */   public void setKey(String key) {
/* 193 */     this.key = key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 200 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 203 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 207 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 214 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 217 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 221 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 228 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 231 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 235 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 242 */   protected String localeKey = "org.apache.struts.action.LOCALE";
/*     */   
/*     */   public String getLocale() {
/* 245 */     return this.localeKey;
/*     */   }
/*     */   
/*     */   public void setLocale(String localeKey) {
/* 249 */     this.localeKey = localeKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 256 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 271 */     String key = this.key;
/* 272 */     if (key == null) {
/*     */       
/* 274 */       Object value = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */       
/* 276 */       if (value != null && !(value instanceof String)) {
/* 277 */         JspException e = new JspException(messages.getMessage("message.property", key));
/*     */         
/* 279 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 280 */         throw e;
/*     */       } 
/* 282 */       key = (String)value;
/*     */     } 
/*     */ 
/*     */     
/* 286 */     Object[] args = new Object[5];
/* 287 */     args[0] = this.arg0;
/* 288 */     args[1] = this.arg1;
/* 289 */     args[2] = this.arg2;
/* 290 */     args[3] = this.arg3;
/* 291 */     args[4] = this.arg4;
/*     */ 
/*     */     
/* 294 */     String message = RequestUtils.message(this.pageContext, this.bundle, this.localeKey, key, args);
/*     */     
/* 296 */     if (message == null) {
/* 297 */       JspException e = new JspException(messages.getMessage("message.message", "\"" + key + "\""));
/*     */       
/* 299 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 300 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 304 */     ResponseUtils.write(this.pageContext, message);
/*     */ 
/*     */     
/* 307 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 317 */     super.release();
/* 318 */     this.arg0 = null;
/* 319 */     this.arg1 = null;
/* 320 */     this.arg2 = null;
/* 321 */     this.arg3 = null;
/* 322 */     this.arg4 = null;
/* 323 */     this.bundle = "org.apache.struts.action.MESSAGE";
/* 324 */     this.key = null;
/* 325 */     this.name = null;
/* 326 */     this.property = null;
/* 327 */     this.scope = null;
/* 328 */     this.localeKey = "org.apache.struts.action.LOCALE";
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/MessageTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */