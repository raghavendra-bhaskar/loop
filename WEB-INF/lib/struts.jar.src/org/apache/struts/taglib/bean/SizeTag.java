/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import java.lang.reflect.Array;
/*     */ import java.util.Collection;
/*     */ import java.util.Map;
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
/*     */ public class SizeTag
/*     */   extends TagSupport
/*     */ {
/*  93 */   protected Object collection = null;
/*     */   
/*     */   public Object getCollection() {
/*  96 */     return this.collection;
/*     */   }
/*     */   
/*     */   public void setCollection(Object collection) {
/* 100 */     this.collection = collection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 108 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/* 111 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 115 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 122 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.bean.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 131 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 134 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 138 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 145 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 148 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 152 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 159 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 162 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 166 */     this.scope = scope;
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
/* 181 */     Object value = this.collection;
/* 182 */     if (value == null) {
/* 183 */       if (this.name == null) {
/*     */ 
/*     */         
/* 186 */         JspException e = new JspException(messages.getMessage("size.noCollectionOrName"));
/*     */         
/* 188 */         RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 189 */         throw e;
/*     */       } 
/*     */       
/* 192 */       value = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */     } 
/*     */ 
/*     */     
/* 196 */     int size = 0;
/* 197 */     if (value == null) {
/* 198 */       JspException e = new JspException(messages.getMessage("size.collection"));
/*     */       
/* 200 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 201 */       throw e;
/* 202 */     }  if (value.getClass().isArray()) {
/* 203 */       size = Array.getLength(value);
/* 204 */     } else if (value instanceof Collection) {
/* 205 */       size = ((Collection)value).size();
/* 206 */     } else if (value instanceof Map) {
/* 207 */       size = ((Map)value).size();
/*     */     } else {
/* 209 */       JspException e = new JspException(messages.getMessage("size.collection"));
/*     */       
/* 211 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 212 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 216 */     this.pageContext.setAttribute(this.id, new Integer(size), 1);
/*     */     
/* 218 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 228 */     super.release();
/* 229 */     this.collection = null;
/* 230 */     this.id = null;
/* 231 */     this.name = null;
/* 232 */     this.property = null;
/* 233 */     this.scope = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/SizeTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */