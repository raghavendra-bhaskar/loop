/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.action.ActionErrors;
/*     */ import org.apache.struts.action.ActionMessages;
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
/*     */ public class MessagesPresentTag
/*     */   extends ConditionalTagBase
/*     */ {
/*  85 */   protected String message = null;
/*     */ 
/*     */   
/*     */   public MessagesPresentTag() {
/*  89 */     this.name = "org.apache.struts.action.ERROR";
/*     */   }
/*     */   
/*     */   public String getMessage() {
/*  93 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/*  97 */     this.message = message;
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
/*     */   protected boolean condition() throws JspException {
/* 110 */     return condition(true);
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
/*     */   protected boolean condition(boolean desired) throws JspException {
/* 126 */     ActionMessages am = null;
/*     */     
/* 128 */     if (this.message != null && "true".equalsIgnoreCase(this.message)) {
/* 129 */       this.name = "org.apache.struts.action.ACTION_MESSAGE";
/*     */     }
/*     */     
/* 132 */     boolean bMessages = false;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 137 */       if ("org.apache.struts.action.ERROR".equals(this.name)) {
/* 138 */         ActionErrors actionErrors = RequestUtils.getActionErrors(this.pageContext, this.name);
/*     */       } else {
/* 140 */         am = RequestUtils.getActionMessages(this.pageContext, this.name);
/*     */       } 
/*     */     } catch (JspException e) {
/* 143 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 144 */       throw e;
/*     */     } 
/*     */     
/* 147 */     Iterator iterator = null;
/*     */     
/* 149 */     if (this.property == null) {
/* 150 */       iterator = am.get();
/*     */     } else {
/* 152 */       iterator = am.get(this.property);
/*     */     } 
/* 154 */     if (iterator.hasNext()) {
/* 155 */       bMessages = true;
/*     */     }
/* 157 */     return (bMessages == desired);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 165 */     super.release();
/* 166 */     this.name = "org.apache.struts.action.ERROR";
/* 167 */     this.message = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/MessagesPresentTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */