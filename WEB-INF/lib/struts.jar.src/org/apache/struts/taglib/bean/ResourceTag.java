/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.util.MessageResources;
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
/*     */ public class ResourceTag
/*     */   extends TagSupport
/*     */ {
/*     */   protected static final int BUFFER_SIZE = 256;
/* 100 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/* 103 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 107 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected String input = null;
/*     */   
/*     */   public String getInput() {
/* 117 */     return this.input;
/*     */   }
/*     */   
/*     */   public void setInput(String input) {
/* 121 */     this.input = input;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 128 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 137 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 140 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 144 */     this.name = name;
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
/* 159 */     InputStream stream = this.pageContext.getServletContext().getResourceAsStream(this.name);
/*     */     
/* 161 */     if (stream == null) {
/* 162 */       JspException e = new JspException(messages.getMessage("resource.get", this.name));
/*     */       
/* 164 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 165 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 169 */     if (this.input != null) {
/* 170 */       this.pageContext.setAttribute(this.id, stream);
/* 171 */       return 0;
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 176 */       StringBuffer sb = new StringBuffer();
/* 177 */       InputStreamReader reader = new InputStreamReader(stream);
/*     */       
/* 179 */       char[] buffer = new char[256];
/* 180 */       int n = 0;
/*     */       while (true) {
/* 182 */         n = reader.read(buffer);
/* 183 */         if (n < 1)
/*     */           break; 
/* 185 */         sb.append(buffer, 0, n);
/*     */       } 
/* 187 */       reader.close();
/* 188 */       this.pageContext.setAttribute(this.id, sb.toString());
/*     */     } catch (IOException e) {
/* 190 */       RequestUtils.saveException(this.pageContext, e);
/* 191 */       throw new JspException(messages.getMessage("resource.get", this.name));
/*     */     } 
/*     */     
/* 194 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 204 */     super.release();
/* 205 */     this.id = null;
/* 206 */     this.input = null;
/* 207 */     this.name = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/ResourceTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */