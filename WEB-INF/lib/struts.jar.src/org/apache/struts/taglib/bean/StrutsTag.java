/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.config.ModuleConfig;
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
/*     */ public class StrutsTag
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
/* 113 */   protected String formBean = null;
/*     */   
/*     */   public String getFormBean() {
/* 116 */     return this.formBean;
/*     */   }
/*     */   
/*     */   public void setFormBean(String formBean) {
/* 120 */     this.formBean = formBean;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 127 */   protected String forward = null;
/*     */   
/*     */   public String getForward() {
/* 130 */     return this.forward;
/*     */   }
/*     */   
/*     */   public void setForward(String forward) {
/* 134 */     this.forward = forward;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 141 */   protected String mapping = null;
/*     */   
/*     */   public String getMapping() {
/* 144 */     return this.mapping;
/*     */   }
/*     */   
/*     */   public void setMapping(String mapping) {
/* 148 */     this.mapping = mapping;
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
/* 164 */     int n = 0;
/* 165 */     if (this.formBean != null)
/* 166 */       n++; 
/* 167 */     if (this.forward != null)
/* 168 */       n++; 
/* 169 */     if (this.mapping != null)
/* 170 */       n++; 
/* 171 */     if (n != 1) {
/* 172 */       JspException e = new JspException(messages.getMessage("struts.selector"));
/*     */       
/* 174 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 175 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 179 */     ModuleConfig config = RequestUtils.getModuleConfig(this.pageContext);
/*     */ 
/*     */     
/* 182 */     Object object = null;
/* 183 */     String selector = null;
/* 184 */     if (this.formBean != null) {
/* 185 */       selector = this.formBean;
/* 186 */       object = config.findFormBeanConfig(this.formBean);
/* 187 */     } else if (this.forward != null) {
/* 188 */       selector = this.forward;
/* 189 */       object = config.findForwardConfig(this.forward);
/* 190 */     } else if (this.mapping != null) {
/* 191 */       selector = this.mapping;
/* 192 */       object = config.findActionConfig(this.mapping);
/*     */     } 
/* 194 */     if (object == null) {
/* 195 */       JspException e = new JspException(messages.getMessage("struts.missing", selector));
/*     */       
/* 197 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 198 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 202 */     this.pageContext.setAttribute(this.id, object);
/* 203 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 213 */     super.release();
/* 214 */     this.id = null;
/* 215 */     this.formBean = null;
/* 216 */     this.forward = null;
/* 217 */     this.mapping = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/StrutsTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */