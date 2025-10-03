/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.commons.beanutils.BeanUtils;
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
/*     */ public class SelectTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  89 */   protected String[] match = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  95 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 103 */   protected String multiple = null;
/*     */   
/*     */   public String getMultiple() {
/* 106 */     return this.multiple;
/*     */   }
/*     */   
/*     */   public void setMultiple(String multiple) {
/* 110 */     this.multiple = multiple;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 117 */   protected String name = "org.apache.struts.taglib.html.BEAN";
/*     */   
/*     */   public String getName() {
/* 120 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 124 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 131 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 137 */   protected String saveBody = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 144 */   protected String size = null;
/*     */   
/*     */   public String getSize() {
/* 147 */     return this.size;
/*     */   }
/*     */   
/*     */   public void setSize(String size) {
/* 151 */     this.size = size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 158 */   protected String value = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMatched(String value) {
/* 170 */     if (this.match == null || value == null) {
/* 171 */       return false;
/*     */     }
/*     */     
/* 174 */     for (int i = 0; i < this.match.length; i++) {
/* 175 */       if (value.equals(this.match[i])) {
/* 176 */         return true;
/*     */       }
/*     */     } 
/* 179 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProperty() {
/* 188 */     return this.property;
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
/*     */   public void setProperty(String property) {
/* 200 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 210 */     return this.value;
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
/*     */   public void setValue(String value) {
/* 222 */     this.value = value;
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
/*     */   public int doStartTag() throws JspException {
/* 239 */     ResponseUtils.write(this.pageContext, renderSelectStartElement());
/*     */ 
/*     */     
/* 242 */     this.pageContext.setAttribute("org.apache.struts.taglib.html.SELECT", this);
/*     */     
/* 244 */     calculateMatchValues();
/*     */     
/* 246 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderSelectStartElement() throws JspException {
/* 255 */     StringBuffer results = new StringBuffer("<select");
/*     */     
/* 257 */     results.append(" name=\"");
/*     */     
/* 259 */     if (this.indexed) {
/* 260 */       prepareIndex(results, this.name);
/*     */     }
/* 262 */     results.append(this.property);
/* 263 */     results.append("\"");
/* 264 */     if (this.accesskey != null) {
/* 265 */       results.append(" accesskey=\"");
/* 266 */       results.append(this.accesskey);
/* 267 */       results.append("\"");
/*     */     } 
/* 269 */     if (this.multiple != null) {
/* 270 */       results.append(" multiple=\"multiple\"");
/*     */     }
/* 272 */     if (this.size != null) {
/* 273 */       results.append(" size=\"");
/* 274 */       results.append(this.size);
/* 275 */       results.append("\"");
/*     */     } 
/* 277 */     if (this.tabindex != null) {
/* 278 */       results.append(" tabindex=\"");
/* 279 */       results.append(this.tabindex);
/* 280 */       results.append("\"");
/*     */     } 
/* 282 */     results.append(prepareEventHandlers());
/* 283 */     results.append(prepareStyles());
/* 284 */     results.append(">");
/*     */     
/* 286 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void calculateMatchValues() throws JspException {
/* 294 */     if (this.value != null) {
/* 295 */       this.match = new String[1];
/* 296 */       this.match[0] = this.value;
/*     */     } else {
/*     */       
/* 299 */       Object bean = RequestUtils.lookup(this.pageContext, this.name, null);
/* 300 */       if (bean == null) {
/* 301 */         JspException e = new JspException(messages.getMessage("getter.bean", this.name));
/*     */ 
/*     */         
/* 304 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 305 */         throw e;
/*     */       } 
/*     */       
/*     */       try {
/* 309 */         this.match = BeanUtils.getArrayProperty(bean, this.property);
/* 310 */         if (this.match == null) {
/* 311 */           this.match = new String[0];
/*     */         }
/*     */       } catch (IllegalAccessException e) {
/*     */         
/* 315 */         RequestUtils.saveException(this.pageContext, e);
/* 316 */         throw new JspException(messages.getMessage("getter.access", this.property, this.name));
/*     */       }
/*     */       catch (InvocationTargetException e) {
/*     */         
/* 320 */         Throwable t = e.getTargetException();
/* 321 */         RequestUtils.saveException(this.pageContext, t);
/* 322 */         throw new JspException(messages.getMessage("getter.result", this.property, t.toString()));
/*     */       }
/*     */       catch (NoSuchMethodException e) {
/*     */         
/* 326 */         RequestUtils.saveException(this.pageContext, e);
/* 327 */         throw new JspException(messages.getMessage("getter.method", this.property, this.name));
/*     */       } 
/*     */     } 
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
/* 342 */     if (this.bodyContent != null) {
/* 343 */       String value = this.bodyContent.getString();
/* 344 */       if (value == null) {
/* 345 */         value = "";
/*     */       }
/*     */       
/* 348 */       this.saveBody = value.trim();
/*     */     } 
/*     */     
/* 351 */     return 0;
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
/* 363 */     this.pageContext.removeAttribute("org.apache.struts.taglib.html.SELECT");
/*     */ 
/*     */     
/* 366 */     StringBuffer results = new StringBuffer();
/* 367 */     if (this.saveBody != null) {
/* 368 */       results.append(this.saveBody);
/*     */     }
/* 370 */     results.append("</select>");
/*     */     
/* 372 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */     
/* 374 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 382 */     super.release();
/* 383 */     this.match = null;
/* 384 */     this.multiple = null;
/* 385 */     this.name = "org.apache.struts.taglib.html.BEAN";
/* 386 */     this.property = null;
/* 387 */     this.saveBody = null;
/* 388 */     this.size = null;
/* 389 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/SelectTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */