/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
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
/*     */ public class DefineTag
/*     */   extends BodyTagSupport
/*     */ {
/*  88 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  96 */   protected String body = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 106 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/* 109 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 113 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 120 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 123 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 127 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 134 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 137 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 141 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 148 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 151 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 155 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 162 */   protected String toScope = null;
/*     */   
/*     */   public String getToScope() {
/* 165 */     return this.toScope;
/*     */   }
/*     */   
/*     */   public void setToScope(String toScope) {
/* 169 */     this.toScope = toScope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 176 */   protected String type = null;
/*     */   
/*     */   public String getType() {
/* 179 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 183 */     this.type = type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 190 */   protected String value = null;
/*     */   
/*     */   public String getValue() {
/* 193 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/* 197 */     this.value = value;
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
/*     */   public int doStartTag() throws JspException {
/* 211 */     return 2;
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
/*     */   public int doAfterBody() throws JspException {
/* 224 */     if (this.bodyContent != null) {
/* 225 */       this.body = this.bodyContent.getString();
/* 226 */       if (this.body != null) {
/* 227 */         this.body = this.body.trim();
/*     */       }
/* 229 */       if (this.body.length() < 1) {
/* 230 */         this.body = null;
/*     */       }
/*     */     } 
/* 233 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 246 */     int n = 0;
/* 247 */     if (this.body != null) {
/* 248 */       n++;
/*     */     }
/* 250 */     if (this.name != null) {
/* 251 */       n++;
/*     */     }
/* 253 */     if (this.value != null) {
/* 254 */       n++;
/*     */     }
/* 256 */     if (n != 1) {
/* 257 */       JspException e = new JspException(messages.getMessage("define.value"));
/*     */       
/* 259 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 260 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 264 */     Object value = this.value;
/* 265 */     if (value == null && this.name != null) {
/* 266 */       value = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */     }
/* 268 */     if (value == null && this.body != null) {
/* 269 */       value = this.body;
/*     */     }
/* 271 */     if (value == null) {
/* 272 */       JspException e = new JspException(messages.getMessage("define.null"));
/*     */       
/* 274 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 275 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 279 */     int inScope = 1;
/*     */     try {
/* 281 */       if (this.toScope != null) {
/* 282 */         inScope = RequestUtils.getScope(this.toScope);
/*     */       }
/* 284 */     } catch (JspException e) {}
/*     */ 
/*     */ 
/*     */     
/* 288 */     this.pageContext.setAttribute(this.id, value, inScope);
/*     */ 
/*     */     
/* 291 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 300 */     super.release();
/* 301 */     this.body = null;
/* 302 */     this.id = null;
/* 303 */     this.name = null;
/* 304 */     this.property = null;
/* 305 */     this.scope = null;
/* 306 */     this.toScope = "page";
/* 307 */     this.type = null;
/* 308 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/DefineTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */