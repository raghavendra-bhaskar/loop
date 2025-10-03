/*     */ package org.apache.struts.taglib.bean;
/*     */ 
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
/*     */ public class ParameterTag
/*     */   extends TagSupport
/*     */ {
/*  91 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/*  94 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  98 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected String multiple = null;
/*     */   
/*     */   public String getMultiple() {
/* 117 */     return this.multiple;
/*     */   }
/*     */   
/*     */   public void setMultiple(String multiple) {
/* 121 */     this.multiple = multiple;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 128 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 131 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 135 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 143 */   protected String value = null;
/*     */   
/*     */   public String getValue() {
/* 146 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/* 150 */     this.value = value;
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
/* 165 */     if (this.multiple == null) {
/* 166 */       String value = this.pageContext.getRequest().getParameter(this.name);
/*     */       
/* 168 */       if (value == null && this.value != null)
/* 169 */         value = this.value; 
/* 170 */       if (value == null) {
/* 171 */         JspException e = new JspException(messages.getMessage("parameter.get", this.name));
/*     */         
/* 173 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 174 */         throw e;
/*     */       } 
/* 176 */       this.pageContext.setAttribute(this.id, value);
/* 177 */       return 0;
/*     */     } 
/*     */ 
/*     */     
/* 181 */     String[] values = this.pageContext.getRequest().getParameterValues(this.name);
/*     */     
/* 183 */     if ((values == null || values.length == 0) && 
/* 184 */       this.value != null) {
/* 185 */       values = new String[1];
/* 186 */       values[0] = this.value;
/*     */     } 
/*     */     
/* 189 */     if (values == null || values.length == 0) {
/* 190 */       JspException e = new JspException(messages.getMessage("parameter.get", this.name));
/*     */       
/* 192 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 193 */       throw e;
/*     */     } 
/* 195 */     this.pageContext.setAttribute(this.id, values);
/* 196 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 206 */     super.release();
/* 207 */     this.id = null;
/* 208 */     this.multiple = null;
/* 209 */     this.name = null;
/* 210 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/ParameterTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */