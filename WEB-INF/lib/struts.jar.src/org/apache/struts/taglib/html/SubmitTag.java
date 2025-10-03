/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.util.MessageResources;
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
/*     */ public class SubmitTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  86 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  93 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  99 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected String value = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProperty() {
/* 116 */     return this.property;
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
/* 128 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 138 */     return this.value;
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
/* 150 */     this.value = value;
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
/*     */   public int doStartTag() throws JspException {
/* 166 */     this.text = null;
/* 167 */     return 2;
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
/* 180 */     if (this.bodyContent != null) {
/* 181 */       String value = this.bodyContent.getString().trim();
/* 182 */       if (value.length() > 0) {
/* 183 */         this.text = value;
/*     */       }
/*     */     } 
/* 186 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 201 */     String label = this.value;
/* 202 */     if (label == null && this.text != null) {
/* 203 */       label = this.text;
/*     */     }
/* 205 */     if (label == null || label.length() < 1) {
/* 206 */       label = "Submit";
/*     */     }
/*     */ 
/*     */     
/* 210 */     StringBuffer results = new StringBuffer();
/* 211 */     results.append("<input type=\"submit\"");
/* 212 */     if (this.property != null) {
/* 213 */       results.append(" name=\"");
/* 214 */       results.append(this.property);
/*     */       
/* 216 */       if (this.indexed) {
/* 217 */         prepareIndex(results, (String)null);
/*     */       }
/* 219 */       results.append("\"");
/*     */     } 
/*     */     
/* 222 */     if (this.accesskey != null) {
/* 223 */       results.append(" accesskey=\"");
/* 224 */       results.append(this.accesskey);
/* 225 */       results.append("\"");
/*     */     } 
/* 227 */     if (this.tabindex != null) {
/* 228 */       results.append(" tabindex=\"");
/* 229 */       results.append(this.tabindex);
/* 230 */       results.append("\"");
/*     */     } 
/* 232 */     results.append(" value=\"");
/* 233 */     results.append(label);
/* 234 */     results.append("\"");
/* 235 */     results.append(prepareEventHandlers());
/* 236 */     results.append(prepareStyles());
/* 237 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 240 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 243 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 253 */     super.release();
/* 254 */     this.property = null;
/* 255 */     this.text = null;
/* 256 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/SubmitTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */