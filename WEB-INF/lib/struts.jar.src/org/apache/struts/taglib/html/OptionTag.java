/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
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
/*     */ public class OptionTag
/*     */   extends BodyTagSupport
/*     */ {
/*  91 */   protected static final Locale defaultLocale = Locale.getDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  96 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 102 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 110 */   protected String bundle = "org.apache.struts.action.MESSAGE";
/*     */   
/*     */   public String getBundle() {
/* 113 */     return this.bundle;
/*     */   }
/*     */   
/*     */   public void setBundle(String bundle) {
/* 117 */     this.bundle = bundle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean disabled = false;
/*     */ 
/*     */   
/*     */   public boolean getDisabled() {
/* 126 */     return this.disabled;
/*     */   }
/*     */   
/*     */   public void setDisabled(boolean disabled) {
/* 130 */     this.disabled = disabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 137 */   protected String key = null;
/*     */   
/*     */   public String getKey() {
/* 140 */     return this.key;
/*     */   }
/*     */   
/*     */   public void setKey(String key) {
/* 144 */     this.key = key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 151 */   protected String locale = "org.apache.struts.action.LOCALE";
/*     */   
/*     */   public String getLocale() {
/* 154 */     return this.locale;
/*     */   }
/*     */   
/*     */   public void setLocale(String locale) {
/* 158 */     this.locale = locale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   private String style = null;
/*     */   
/*     */   public String getStyle() {
/* 167 */     return this.style;
/*     */   }
/*     */   
/*     */   public void setStyle(String style) {
/* 171 */     this.style = style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 177 */   private String styleClass = null;
/*     */   
/*     */   public String getStyleClass() {
/* 180 */     return this.styleClass;
/*     */   }
/*     */   
/*     */   public void setStyleClass(String styleClass) {
/* 184 */     this.styleClass = styleClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 190 */   protected String styleId = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStyleId() {
/* 197 */     return this.styleId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStyleId(String styleId) {
/* 208 */     this.styleId = styleId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 217 */   protected String value = null;
/*     */   
/*     */   public String getValue() {
/* 220 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/* 224 */     this.value = value;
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
/* 237 */     this.text = null;
/*     */ 
/*     */     
/* 240 */     return 2;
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
/* 251 */     if (this.bodyContent != null) {
/* 252 */       String text = this.bodyContent.getString();
/* 253 */       if (text != null) {
/* 254 */         text = text.trim();
/* 255 */         if (text.length() > 0) {
/* 256 */           this.text = text;
/*     */         }
/*     */       } 
/*     */     } 
/* 260 */     return 0;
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
/* 271 */     ResponseUtils.write(this.pageContext, renderOptionElement());
/*     */     
/* 273 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderOptionElement() throws JspException {
/* 282 */     StringBuffer results = new StringBuffer("<option value=\"");
/*     */     
/* 284 */     results.append(this.value);
/* 285 */     results.append("\"");
/* 286 */     if (this.disabled) {
/* 287 */       results.append(" disabled=\"disabled\"");
/*     */     }
/* 289 */     if (selectTag().isMatched(this.value)) {
/* 290 */       results.append(" selected=\"selected\"");
/*     */     }
/* 292 */     if (this.style != null) {
/* 293 */       results.append(" style=\"");
/* 294 */       results.append(this.style);
/* 295 */       results.append("\"");
/*     */     } 
/* 297 */     if (this.styleId != null) {
/* 298 */       results.append(" id=\"");
/* 299 */       results.append(this.styleId);
/* 300 */       results.append("\"");
/*     */     } 
/* 302 */     if (this.styleClass != null) {
/* 303 */       results.append(" class=\"");
/* 304 */       results.append(this.styleClass);
/* 305 */       results.append("\"");
/*     */     } 
/* 307 */     results.append(">");
/*     */     
/* 309 */     results.append(text());
/*     */     
/* 311 */     results.append("</option>");
/* 312 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private SelectTag selectTag() throws JspException {
/* 320 */     SelectTag selectTag = (SelectTag)this.pageContext.getAttribute("org.apache.struts.taglib.html.SELECT");
/*     */ 
/*     */     
/* 323 */     if (selectTag == null) {
/* 324 */       JspException e = new JspException(messages.getMessage("optionTag.select"));
/*     */ 
/*     */       
/* 327 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 328 */       throw e;
/*     */     } 
/*     */     
/* 331 */     return selectTag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 338 */     super.release();
/* 339 */     this.bundle = "org.apache.struts.action.MESSAGE";
/* 340 */     this.disabled = false;
/* 341 */     this.key = null;
/* 342 */     this.locale = "org.apache.struts.action.LOCALE";
/* 343 */     this.style = null;
/* 344 */     this.styleClass = null;
/* 345 */     this.text = null;
/* 346 */     this.value = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String text() throws JspException {
/* 357 */     String optionText = this.text;
/*     */     
/* 359 */     if (optionText == null && this.key != null) {
/* 360 */       optionText = RequestUtils.message(this.pageContext, this.bundle, this.locale, this.key);
/*     */     }
/*     */ 
/*     */     
/* 364 */     if (optionText == null) {
/* 365 */       optionText = this.value;
/*     */     }
/*     */     
/* 368 */     return optionText;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/OptionTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */