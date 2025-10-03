/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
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
/*     */ public abstract class BaseFieldTag
/*     */   extends BaseInputTag
/*     */ {
/*  85 */   protected String accept = null;
/*     */   
/*     */   public String getAccept() {
/*  88 */     return this.accept;
/*     */   }
/*     */   
/*     */   public void setAccept(String accept) {
/*  92 */     this.accept = accept;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  98 */   protected String name = "org.apache.struts.taglib.html.BEAN";
/*     */   
/*     */   public String getName() {
/* 101 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 105 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean redisplay = true;
/*     */ 
/*     */   
/*     */   public boolean getRedisplay() {
/* 114 */     return this.redisplay;
/*     */   }
/*     */   
/*     */   public void setRedisplay(boolean redisplay) {
/* 118 */     this.redisplay = redisplay;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected String type = null;
/*     */ 
/*     */ 
/*     */ 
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
/* 139 */     StringBuffer results = new StringBuffer("<input type=\"");
/* 140 */     results.append(this.type);
/* 141 */     results.append("\" name=\"");
/*     */     
/* 143 */     if (this.indexed)
/* 144 */       prepareIndex(results, this.name); 
/* 145 */     results.append(this.property);
/* 146 */     results.append("\"");
/* 147 */     if (this.accesskey != null) {
/* 148 */       results.append(" accesskey=\"");
/* 149 */       results.append(this.accesskey);
/* 150 */       results.append("\"");
/*     */     } 
/* 152 */     if (this.accept != null) {
/* 153 */       results.append(" accept=\"");
/* 154 */       results.append(this.accept);
/* 155 */       results.append("\"");
/*     */     } 
/* 157 */     if (this.maxlength != null) {
/* 158 */       results.append(" maxlength=\"");
/* 159 */       results.append(this.maxlength);
/* 160 */       results.append("\"");
/*     */     } 
/* 162 */     if (this.cols != null) {
/* 163 */       results.append(" size=\"");
/* 164 */       results.append(this.cols);
/* 165 */       results.append("\"");
/*     */     } 
/* 167 */     if (this.tabindex != null) {
/* 168 */       results.append(" tabindex=\"");
/* 169 */       results.append(this.tabindex);
/* 170 */       results.append("\"");
/*     */     } 
/* 172 */     results.append(" value=\"");
/* 173 */     if (this.value != null) {
/* 174 */       results.append(ResponseUtils.filter(this.value));
/* 175 */     } else if (this.redisplay || !"password".equals(this.type)) {
/* 176 */       Object value = RequestUtils.lookup(this.pageContext, this.name, this.property, null);
/* 177 */       if (value == null)
/* 178 */         value = ""; 
/* 179 */       results.append(ResponseUtils.filter(value.toString()));
/*     */     } 
/* 181 */     results.append("\"");
/* 182 */     results.append(prepareEventHandlers());
/* 183 */     results.append(prepareStyles());
/* 184 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 187 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 190 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 199 */     super.release();
/* 200 */     this.accept = null;
/* 201 */     this.name = "org.apache.struts.taglib.html.BEAN";
/* 202 */     this.redisplay = true;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/BaseFieldTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */