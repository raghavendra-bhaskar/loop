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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HiddenTag
/*     */   extends BaseFieldTag
/*     */ {
/*     */   protected boolean write = false;
/*     */   
/*     */   public boolean getWrite() {
/* 103 */     return this.write;
/*     */   }
/*     */   
/*     */   public void setWrite(boolean write) {
/* 107 */     this.write = write;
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
/* 123 */     super.doStartTag();
/*     */ 
/*     */     
/* 126 */     if (!this.write) {
/* 127 */       return 2;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 133 */     String results = null;
/* 134 */     if (this.value != null) {
/* 135 */       results = ResponseUtils.filter(this.value);
/*     */     } else {
/* 137 */       Object value = RequestUtils.lookup(this.pageContext, this.name, this.property, null);
/*     */       
/* 139 */       if (value == null) {
/* 140 */         results = "";
/*     */       } else {
/* 142 */         results = ResponseUtils.filter(value.toString());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 147 */     ResponseUtils.write(this.pageContext, results);
/* 148 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 158 */     super.release();
/* 159 */     this.write = false;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/HiddenTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */