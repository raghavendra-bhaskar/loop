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
/*     */ 
/*     */ public class CancelTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  87 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  94 */   protected String property = "org.apache.struts.taglib.html.CANCEL";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 100 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 106 */   protected String value = null;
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
/*     */   public void setProperty(String property) {
/* 125 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 133 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(String value) {
/* 142 */     this.value = value;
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
/* 156 */     this.text = null;
/* 157 */     return 2;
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
/*     */   public int doAfterBody() throws JspException {
/* 169 */     if (this.bodyContent != null) {
/* 170 */       String value = this.bodyContent.getString().trim();
/* 171 */       if (value.length() > 0)
/* 172 */         this.text = value; 
/*     */     } 
/* 174 */     return 0;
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
/* 186 */     String label = this.value;
/* 187 */     if (label == null && this.text != null)
/* 188 */       label = this.text; 
/* 189 */     if (label == null || label.trim().length() < 1) {
/* 190 */       label = "Cancel";
/*     */     }
/*     */     
/* 193 */     StringBuffer results = new StringBuffer();
/* 194 */     results.append("<input type=\"submit\"");
/* 195 */     results.append(" name=\"");
/* 196 */     results.append(this.property);
/* 197 */     results.append("\"");
/* 198 */     if (this.accesskey != null) {
/* 199 */       results.append(" accesskey=\"");
/* 200 */       results.append(this.accesskey);
/* 201 */       results.append("\"");
/*     */     } 
/* 203 */     if (this.tabindex != null) {
/* 204 */       results.append(" tabindex=\"");
/* 205 */       results.append(this.tabindex);
/* 206 */       results.append("\"");
/*     */     } 
/* 208 */     results.append(" value=\"");
/* 209 */     results.append(label);
/* 210 */     results.append("\"");
/* 211 */     results.append(prepareEventHandlers());
/* 212 */     results.append(prepareStyles());
/*     */ 
/*     */     
/* 215 */     if (results.toString().indexOf("onclick=") == -1) {
/* 216 */       results.append(" onclick=\"bCancel=true;\"");
/*     */     }
/*     */     
/* 219 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 222 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 225 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 235 */     super.release();
/* 236 */     this.property = "org.apache.struts.taglib.html.CANCEL";
/* 237 */     this.text = null;
/* 238 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/CancelTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */