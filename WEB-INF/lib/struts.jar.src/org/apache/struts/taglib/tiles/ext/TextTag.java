/*     */ package org.apache.struts.taglib.tiles.ext;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.html.BaseFieldTag;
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
/*     */ public class TextTag
/*     */   extends BaseFieldTag
/*     */ {
/*  93 */   protected String prefix = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 100 */     super.release();
/* 101 */     this.prefix = null;
/*     */   }
/*     */   
/*     */   public String getPrefix() {
/* 105 */     return this.prefix;
/*     */   }
/*     */   
/*     */   public void setPrefix(String prefix) {
/* 109 */     this.prefix = prefix;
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
/*     */   public TextTag() {
/* 121 */     this.type = "text";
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
/* 132 */     StringBuffer results = new StringBuffer("<input type=\"");
/* 133 */     results.append(this.type);
/* 134 */     results.append("\" name=\"");
/*     */     
/* 136 */     if (this.prefix != null) {
/* 137 */       results.append(this.prefix);
/*     */     }
/* 139 */     results.append(this.property);
/* 140 */     results.append("\"");
/* 141 */     if (this.accesskey != null) {
/* 142 */       results.append(" accesskey=\"");
/* 143 */       results.append(this.accesskey);
/* 144 */       results.append("\"");
/*     */     } 
/* 146 */     if (this.accept != null) {
/* 147 */       results.append(" accept=\"");
/* 148 */       results.append(this.accept);
/* 149 */       results.append("\"");
/*     */     } 
/* 151 */     if (this.maxlength != null) {
/* 152 */       results.append(" maxlength=\"");
/* 153 */       results.append(this.maxlength);
/* 154 */       results.append("\"");
/*     */     } 
/* 156 */     if (this.cols != null) {
/* 157 */       results.append(" size=\"");
/* 158 */       results.append(this.cols);
/* 159 */       results.append("\"");
/*     */     } 
/* 161 */     if (this.tabindex != null) {
/* 162 */       results.append(" tabindex=\"");
/* 163 */       results.append(this.tabindex);
/* 164 */       results.append("\"");
/*     */     } 
/* 166 */     results.append(" value=\"");
/* 167 */     if (this.value != null) {
/* 168 */       results.append(ResponseUtils.filter(this.value));
/* 169 */     } else if (this.redisplay || !"password".equals(this.type)) {
/* 170 */       Object value = RequestUtils.lookup(this.pageContext, this.name, this.property, null);
/*     */       
/* 172 */       if (value == null)
/* 173 */         value = ""; 
/* 174 */       results.append(ResponseUtils.filter(value.toString()));
/*     */     } 
/* 176 */     results.append("\"");
/* 177 */     results.append(prepareEventHandlers());
/* 178 */     results.append(prepareStyles());
/* 179 */     results.append(">");
/*     */ 
/*     */     
/* 182 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 185 */     return 2;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/ext/TextTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */