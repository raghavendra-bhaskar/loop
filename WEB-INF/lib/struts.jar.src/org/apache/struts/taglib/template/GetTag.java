/*     */ package org.apache.struts.taglib.template;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.taglib.template.util.Content;
/*     */ import org.apache.struts.taglib.template.util.ContentMap;
/*     */ import org.apache.struts.taglib.template.util.ContentMapStack;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GetTag
/*     */   extends TagSupport
/*     */ {
/*     */   private boolean flush = false;
/*     */   private String name;
/*     */   private String role;
/*     */   
/*     */   public void setFlush(boolean flush) {
/* 113 */     this.flush = flush;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 124 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRole(String role) {
/* 135 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getFlush() {
/* 145 */     return this.flush;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 156 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRole() {
/* 166 */     return this.role;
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
/*     */   public int doStartTag() throws JspException {
/* 179 */     HttpServletRequest request = (HttpServletRequest)this.pageContext.getRequest();
/*     */     
/* 181 */     if (this.role != null && !request.isUserInRole(this.role)) {
/* 182 */       return 0;
/*     */     }
/* 184 */     ContentMap map = ContentMapStack.peek(this.pageContext);
/* 185 */     Content content = map.get(this.name);
/*     */     
/* 187 */     if (content != null) {
/* 188 */       if (content.isDirect()) {
/*     */         try {
/* 190 */           this.pageContext.getOut().print(content.toString());
/*     */         } catch (IOException ex) {
/*     */           
/* 193 */           saveException(ex);
/* 194 */           throw new JspException(ex.getMessage());
/*     */         } 
/*     */       } else {
/*     */         
/*     */         try {
/* 199 */           if (this.flush)
/* 200 */             this.pageContext.getOut().flush(); 
/* 201 */           this.pageContext.include(content.toString());
/*     */         } catch (IOException ex) {
/* 203 */           saveException(ex);
/* 204 */           throw new JspException(ex.getMessage());
/*     */         } catch (ServletException ex) {
/* 206 */           saveException((Throwable)ex);
/* 207 */           throw new JspException(ex.getMessage());
/*     */         } 
/*     */       } 
/*     */     }
/* 211 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 222 */     super.release();
/* 223 */     this.name = this.role = null;
/* 224 */     this.flush = false;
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
/*     */   private void saveException(Throwable exception) {
/* 237 */     if (this.pageContext.getAttribute("org.apache.struts.action.EXCEPTION", 2) != null) {
/*     */       return;
/*     */     }
/*     */     
/* 241 */     this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", exception, 2);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/template/GetTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */