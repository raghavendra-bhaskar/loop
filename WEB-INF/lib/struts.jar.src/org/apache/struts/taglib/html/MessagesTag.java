/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.action.ActionMessage;
/*     */ import org.apache.struts.action.ActionMessages;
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
/*     */ public class MessagesTag
/*     */   extends BodyTagSupport
/*     */ {
/*  93 */   protected static MessageResources messageResources = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  99 */   private static Log log = LogFactory.getLog(MessagesTag.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected Iterator iterator = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean processed = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected String id = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 120 */   protected String bundle = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected String locale = "org.apache.struts.action.LOCALE";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 130 */   protected String name = "org.apache.struts.action.ERROR";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 136 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 141 */   protected String header = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 146 */   protected String footer = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 152 */   protected String message = null;
/*     */   
/*     */   public String getId() {
/* 155 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 159 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getBundle() {
/* 163 */     return this.bundle;
/*     */   }
/*     */   
/*     */   public void setBundle(String bundle) {
/* 167 */     this.bundle = bundle;
/*     */   }
/*     */   
/*     */   public String getLocale() {
/* 171 */     return this.locale;
/*     */   }
/*     */   
/*     */   public void setLocale(String locale) {
/* 175 */     this.locale = locale;
/*     */   }
/*     */   
/*     */   public String getName() {
/* 179 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 183 */     this.name = name;
/*     */   }
/*     */   
/*     */   public String getProperty() {
/* 187 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 191 */     this.property = property;
/*     */   }
/*     */   
/*     */   public String getHeader() {
/* 195 */     return this.header;
/*     */   }
/*     */   
/*     */   public void setHeader(String header) {
/* 199 */     this.header = header;
/*     */   }
/*     */   
/*     */   public String getFooter() {
/* 203 */     return this.footer;
/*     */   }
/*     */   
/*     */   public void setFooter(String footer) {
/* 207 */     this.footer = footer;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/* 211 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/* 215 */     this.message = message;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 226 */     this.processed = false;
/*     */ 
/*     */     
/* 229 */     ActionMessages messages = null;
/*     */ 
/*     */     
/* 232 */     String name = this.name;
/*     */     
/* 234 */     if (this.message != null && "true".equalsIgnoreCase(this.message)) {
/* 235 */       name = "org.apache.struts.action.ACTION_MESSAGE";
/*     */     }
/*     */     
/*     */     try {
/* 239 */       messages = RequestUtils.getActionMessages(this.pageContext, name);
/*     */     } catch (JspException e) {
/* 241 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 242 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 246 */     this.iterator = (this.property == null) ? messages.get() : messages.get(this.property);
/*     */ 
/*     */     
/* 249 */     if (!this.iterator.hasNext()) {
/* 250 */       return 0;
/*     */     }
/*     */     
/* 253 */     ActionMessage report = this.iterator.next();
/* 254 */     String msg = RequestUtils.message(this.pageContext, this.bundle, this.locale, report.getKey(), report.getValues());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 262 */     if (msg != null) {
/* 263 */       this.pageContext.setAttribute(this.id, msg);
/*     */     } else {
/* 265 */       this.pageContext.removeAttribute(this.id);
/*     */ 
/*     */       
/* 268 */       if (log.isDebugEnabled()) {
/* 269 */         log.debug(messageResources.getMessage("messageTag.resources", report.getKey()));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 276 */     if (this.header != null && this.header.length() > 0) {
/* 277 */       String headerMessage = RequestUtils.message(this.pageContext, this.bundle, this.locale, this.header);
/*     */ 
/*     */       
/* 280 */       if (headerMessage != null) {
/* 281 */         ResponseUtils.write(this.pageContext, headerMessage);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 287 */     this.processed = true;
/*     */     
/* 289 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doAfterBody() throws JspException {
/* 300 */     if (this.bodyContent != null) {
/* 301 */       ResponseUtils.writePrevious(this.pageContext, this.bodyContent.getString());
/* 302 */       this.bodyContent.clearBody();
/*     */     } 
/*     */ 
/*     */     
/* 306 */     if (this.iterator.hasNext()) {
/* 307 */       ActionMessage report = this.iterator.next();
/* 308 */       String msg = RequestUtils.message(this.pageContext, this.bundle, this.locale, report.getKey(), report.getValues());
/*     */ 
/*     */ 
/*     */       
/* 312 */       this.pageContext.setAttribute(this.id, msg);
/*     */       
/* 314 */       return 2;
/*     */     } 
/* 316 */     return 0;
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
/* 328 */     if (this.processed && this.footer != null && this.footer.length() > 0) {
/* 329 */       String footerMessage = RequestUtils.message(this.pageContext, this.bundle, this.locale, this.footer);
/*     */       
/* 331 */       if (footerMessage != null)
/*     */       {
/* 333 */         ResponseUtils.write(this.pageContext, footerMessage);
/*     */       }
/*     */     } 
/*     */     
/* 337 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 345 */     super.release();
/* 346 */     this.iterator = null;
/* 347 */     this.processed = false;
/* 348 */     this.id = null;
/* 349 */     this.bundle = null;
/* 350 */     this.locale = "org.apache.struts.action.LOCALE";
/* 351 */     this.name = "org.apache.struts.action.ERROR";
/* 352 */     this.property = null;
/* 353 */     this.header = null;
/* 354 */     this.footer = null;
/* 355 */     this.message = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/MessagesTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */