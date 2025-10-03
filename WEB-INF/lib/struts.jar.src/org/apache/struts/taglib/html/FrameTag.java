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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FrameTag
/*     */   extends LinkTag
/*     */ {
/* 102 */   protected String frameborder = null;
/*     */   
/*     */   public String getFrameborder() {
/* 105 */     return this.frameborder;
/*     */   }
/*     */   
/*     */   public void setFrameborder(String frameborder) {
/* 109 */     this.frameborder = frameborder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 116 */   protected String frameName = null;
/*     */   
/*     */   public String getFrameName() {
/* 119 */     return this.frameName;
/*     */   }
/*     */   
/*     */   public void setFrameName(String frameName) {
/* 123 */     this.frameName = frameName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 130 */   protected String longdesc = null;
/*     */   
/*     */   public String getLongdesc() {
/* 133 */     return this.longdesc;
/*     */   }
/*     */   
/*     */   public void setLongdesc(String longdesc) {
/* 137 */     this.longdesc = longdesc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 144 */   protected int marginheight = 0;
/*     */   
/*     */   public int getMarginheight() {
/* 147 */     return this.marginheight;
/*     */   }
/*     */   
/*     */   public void setMarginheight(int marginheight) {
/* 151 */     this.marginheight = marginheight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 158 */   protected int marginwidth = 0;
/*     */   
/*     */   public int getMarginwidth() {
/* 161 */     return this.marginwidth;
/*     */   }
/*     */   
/*     */   public void setMarginwidth(int marginwidth) {
/* 165 */     this.marginwidth = marginwidth;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean noresize = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getNoresize() {
/* 175 */     return this.noresize;
/*     */   }
/*     */   
/*     */   public void setNoresize(boolean noresize) {
/* 179 */     this.noresize = noresize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 186 */   protected String scrolling = null;
/*     */   
/*     */   public String getScrolling() {
/* 189 */     return this.scrolling;
/*     */   }
/*     */   
/*     */   public void setScrolling(String scrolling) {
/* 193 */     this.scrolling = scrolling;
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
/* 208 */     StringBuffer results = new StringBuffer("<frame ");
/* 209 */     results.append("src=\"");
/* 210 */     results.append(calculateURL());
/* 211 */     results.append("\"");
/* 212 */     if (this.frameName != null) {
/* 213 */       results.append(" name=\"");
/* 214 */       results.append(this.frameName);
/* 215 */       results.append("\"");
/*     */     } 
/* 217 */     if (this.noresize) {
/* 218 */       results.append(" noresize=\"noresize\"");
/*     */     }
/* 220 */     if (this.scrolling != null) {
/* 221 */       results.append(" scrolling=\"");
/* 222 */       results.append(this.scrolling);
/* 223 */       results.append("\"");
/*     */     } 
/* 225 */     if (this.marginheight > 0) {
/* 226 */       results.append(" marginheight=\"");
/* 227 */       results.append(this.marginheight);
/* 228 */       results.append("\"");
/*     */     } 
/* 230 */     if (this.marginwidth > 0) {
/* 231 */       results.append(" marginwidth=\"");
/* 232 */       results.append(this.marginwidth);
/* 233 */       results.append("\"");
/*     */     } 
/* 235 */     if (this.frameborder != null) {
/* 236 */       results.append(" frameborder=\"");
/* 237 */       results.append(this.frameborder);
/* 238 */       results.append("\"");
/*     */     } 
/* 240 */     if (this.longdesc != null) {
/* 241 */       results.append(" longdesc=\"");
/* 242 */       results.append(this.longdesc);
/* 243 */       results.append("\"");
/*     */     } 
/* 245 */     results.append(prepareStyles());
/* 246 */     results.append(getElementClose());
/* 247 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 250 */     return 0;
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
/* 262 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 272 */     super.release();
/* 273 */     this.frameborder = null;
/* 274 */     this.frameName = null;
/* 275 */     this.longdesc = null;
/* 276 */     this.marginheight = 0;
/* 277 */     this.marginwidth = 0;
/* 278 */     this.noresize = false;
/* 279 */     this.scrolling = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/FrameTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */