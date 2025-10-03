/*     */ package org.apache.struts.taglib.template;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ import org.apache.struts.taglib.template.util.Content;
/*     */ import org.apache.struts.taglib.template.util.ContentMap;
/*     */ import org.apache.struts.taglib.template.util.ContentMapStack;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsertTag
/*     */   extends TagSupport
/*     */ {
/*     */   private ContentMap map;
/*     */   private String template;
/*     */   
/*     */   public void setTemplate(String template) {
/* 108 */     this.template = template;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTemplate() {
/* 118 */     return this.template;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ContentMap getContentMap() {
/* 128 */     return this.map;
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
/*     */   public int doStartTag() throws JspException {
/* 140 */     this.map = new ContentMap();
/* 141 */     ContentMapStack.push(this.pageContext, this.map);
/* 142 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 152 */     String prefix = "";
/* 153 */     ModuleConfig config = RequestUtils.getModuleConfig(this.pageContext);
/* 154 */     if (config != null) {
/* 155 */       prefix = config.getPrefix();
/*     */     }
/*     */     try {
/* 158 */       this.pageContext.include(prefix + this.template);
/*     */     } catch (IOException ex) {
/* 160 */       saveException(ex);
/* 161 */       throw new JspException(ex.getMessage());
/*     */     } catch (ServletException ex) {
/* 163 */       saveException((Throwable)ex);
/* 164 */       throw new JspException(ex.getMessage());
/*     */     } 
/* 166 */     ContentMapStack.pop(this.pageContext);
/* 167 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void put(String name, Content content) {
/* 178 */     this.map.put(name, content);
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
/* 189 */     super.release();
/* 190 */     this.template = null;
/* 191 */     this.map = null;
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
/* 204 */     if (this.pageContext.getAttribute("org.apache.struts.action.EXCEPTION", 2) != null) {
/*     */       return;
/*     */     }
/*     */     
/* 208 */     this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", exception, 2);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/template/InsertTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */