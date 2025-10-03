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
/*     */ public class TextareaTag
/*     */   extends BaseInputTag
/*     */ {
/*  84 */   protected String name = "org.apache.struts.taglib.html.BEAN";
/*     */   
/*     */   public String getName() {
/*  87 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/*  91 */     this.name = name;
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
/*     */   public int doStartTag() throws JspException {
/* 106 */     ResponseUtils.write(this.pageContext, renderTextareaElement());
/*     */     
/* 108 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderTextareaElement() throws JspException {
/* 117 */     StringBuffer results = new StringBuffer("<textarea");
/*     */     
/* 119 */     results.append(" name=\"");
/*     */     
/* 121 */     if (this.indexed) {
/* 122 */       prepareIndex(results, this.name);
/*     */     }
/* 124 */     results.append(this.property);
/* 125 */     results.append("\"");
/* 126 */     if (this.accesskey != null) {
/* 127 */       results.append(" accesskey=\"");
/* 128 */       results.append(this.accesskey);
/* 129 */       results.append("\"");
/*     */     } 
/* 131 */     if (this.tabindex != null) {
/* 132 */       results.append(" tabindex=\"");
/* 133 */       results.append(this.tabindex);
/* 134 */       results.append("\"");
/*     */     } 
/* 136 */     if (this.cols != null) {
/* 137 */       results.append(" cols=\"");
/* 138 */       results.append(this.cols);
/* 139 */       results.append("\"");
/*     */     } 
/* 141 */     if (this.rows != null) {
/* 142 */       results.append(" rows=\"");
/* 143 */       results.append(this.rows);
/* 144 */       results.append("\"");
/*     */     } 
/* 146 */     results.append(prepareEventHandlers());
/* 147 */     results.append(prepareStyles());
/* 148 */     results.append(">");
/*     */     
/* 150 */     results.append(renderData());
/*     */     
/* 152 */     results.append("</textarea>");
/* 153 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String renderData() throws JspException {
/* 162 */     String data = this.value;
/*     */     
/* 164 */     if (data == null) {
/* 165 */       data = lookupProperty(this.name, this.property);
/*     */     }
/*     */     
/* 168 */     return (data == null) ? "" : ResponseUtils.filter(data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 176 */     super.release();
/* 177 */     this.name = "org.apache.struts.taglib.html.BEAN";
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/TextareaTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */