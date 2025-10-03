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
/*     */ public class ResetTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  82 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  88 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  93 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  98 */   protected String value = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProperty() {
/* 107 */     return this.property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String property) {
/* 118 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 127 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(String value) {
/* 138 */     this.value = value;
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
/* 152 */     this.text = null;
/* 153 */     return 2;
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
/* 164 */     if (this.bodyContent != null) {
/* 165 */       String value = this.bodyContent.getString().trim();
/* 166 */       if (value.length() > 0) {
/* 167 */         this.text = value;
/*     */       }
/*     */     } 
/* 170 */     return 0;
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
/* 181 */     ResponseUtils.write(this.pageContext, renderResetElement(label()));
/*     */     
/* 183 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String label() {
/* 191 */     String label = this.value;
/*     */     
/* 193 */     if (label == null && this.text != null) {
/* 194 */       label = this.text;
/*     */     }
/*     */     
/* 197 */     if (label == null || label.length() < 1) {
/* 198 */       label = "Reset";
/*     */     }
/*     */     
/* 201 */     return label;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderResetElement(String label) throws JspException {
/* 212 */     StringBuffer results = new StringBuffer("<input type=\"reset\"");
/*     */     
/* 214 */     if (this.property != null) {
/* 215 */       results.append(" name=\"");
/* 216 */       results.append(this.property);
/* 217 */       results.append("\"");
/*     */     } 
/* 219 */     if (this.accesskey != null) {
/* 220 */       results.append(" accesskey=\"");
/* 221 */       results.append(this.accesskey);
/* 222 */       results.append("\"");
/*     */     } 
/* 224 */     if (this.tabindex != null) {
/* 225 */       results.append(" tabindex=\"");
/* 226 */       results.append(this.tabindex);
/* 227 */       results.append("\"");
/*     */     } 
/* 229 */     results.append(" value=\"");
/* 230 */     results.append(label);
/* 231 */     results.append("\"");
/* 232 */     results.append(prepareEventHandlers());
/* 233 */     results.append(prepareStyles());
/* 234 */     results.append(getElementClose());
/*     */     
/* 236 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 244 */     super.release();
/* 245 */     this.property = null;
/* 246 */     this.text = null;
/* 247 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/ResetTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */