/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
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
/*     */ public class ButtonTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  85 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  91 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  97 */   protected String value = null;
/*     */ 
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
/*     */   public void setProperty(String property) {
/* 116 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 124 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(String value) {
/* 133 */     this.value = value;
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
/* 147 */     this.text = null;
/* 148 */     return 2;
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
/* 159 */     if (this.bodyContent != null) {
/* 160 */       String value = this.bodyContent.getString().trim();
/* 161 */       if (value.length() > 0)
/* 162 */         this.text = value; 
/*     */     } 
/* 164 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 178 */     String label = this.value;
/* 179 */     if (label == null && this.text != null)
/* 180 */       label = this.text; 
/* 181 */     if (label == null || label.trim().length() < 1) {
/* 182 */       label = "Click";
/*     */     }
/*     */     
/* 185 */     StringBuffer results = new StringBuffer();
/* 186 */     results.append("<input type=\"button\"");
/* 187 */     if (this.property != null) {
/* 188 */       results.append(" name=\"");
/* 189 */       results.append(this.property);
/*     */       
/* 191 */       if (this.indexed)
/* 192 */         prepareIndex(results, (String)null); 
/* 193 */       results.append("\"");
/*     */     } 
/* 195 */     if (this.accesskey != null) {
/* 196 */       results.append(" accesskey=\"");
/* 197 */       results.append(this.accesskey);
/* 198 */       results.append("\"");
/*     */     } 
/* 200 */     if (this.tabindex != null) {
/* 201 */       results.append(" tabindex=\"");
/* 202 */       results.append(this.tabindex);
/* 203 */       results.append("\"");
/*     */     } 
/* 205 */     results.append(" value=\"");
/* 206 */     results.append(label);
/* 207 */     results.append("\"");
/* 208 */     results.append(prepareEventHandlers());
/* 209 */     results.append(prepareStyles());
/* 210 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 213 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 216 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 226 */     super.release();
/* 227 */     this.property = null;
/* 228 */     this.text = null;
/* 229 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/ButtonTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */