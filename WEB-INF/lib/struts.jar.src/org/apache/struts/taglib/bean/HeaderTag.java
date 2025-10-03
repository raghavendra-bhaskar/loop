/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Enumeration;
/*     */ import javax.servlet.http.HttpServletRequest;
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
/*     */ public class HeaderTag
/*     */   extends TagSupport
/*     */ {
/*  93 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/*  96 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 100 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 107 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected String multiple = null;
/*     */   
/*     */   public String getMultiple() {
/* 118 */     return this.multiple;
/*     */   }
/*     */   
/*     */   public void setMultiple(String multiple) {
/* 122 */     this.multiple = multiple;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 129 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 132 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 136 */     this.name = name;
/*     */   }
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
/* 166 */       String value = ((HttpServletRequest)this.pageContext.getRequest()).getHeader(this.name);
/*     */       
/* 168 */       if (value == null && this.value != null)
/* 169 */         value = this.value; 
/* 170 */       if (value == null) {
/* 171 */         JspException e = new JspException(messages.getMessage("header.get", this.name));
/*     */         
/* 173 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 174 */         throw e;
/*     */       } 
/* 176 */       this.pageContext.setAttribute(this.id, value);
/* 177 */       return 0;
/*     */     } 
/*     */ 
/*     */     
/* 181 */     ArrayList values = new ArrayList();
/* 182 */     Enumeration items = ((HttpServletRequest)this.pageContext.getRequest()).getHeaders(this.name);
/*     */     
/* 184 */     while (items.hasMoreElements())
/* 185 */       values.add(items.nextElement()); 
/* 186 */     if (values.size() == 0 && this.value != null)
/* 187 */       values.add(this.value); 
/* 188 */     String[] headers = new String[values.size()];
/* 189 */     if (headers.length == 0) {
/* 190 */       JspException e = new JspException(messages.getMessage("header.get", this.name));
/*     */       
/* 192 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 193 */       throw e;
/*     */     } 
/* 195 */     this.pageContext.setAttribute(this.id, values.<String>toArray(headers));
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


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/HeaderTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */