/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.Map;
/*     */ import javax.servlet.jsp.JspException;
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
/*     */ public class EmptyTag
/*     */   extends ConditionalTagBase
/*     */ {
/*     */   protected boolean condition() throws JspException {
/*  94 */     return condition(true);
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
/* 110 */     if (this.name == null) {
/* 111 */       JspException e = new JspException(ConditionalTagBase.messages.getMessage("empty.noNameAttribute"));
/*     */       
/* 113 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 114 */       throw e;
/*     */     } 
/*     */     
/* 117 */     boolean empty = true;
/*     */     
/* 119 */     Object value = null;
/* 120 */     if (this.property == null) {
/* 121 */       value = RequestUtils.lookup(this.pageContext, this.name, this.scope);
/*     */     } else {
/* 123 */       value = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */     } 
/*     */     
/* 126 */     if (value != null)
/*     */     {
/* 128 */       if (value instanceof String) {
/* 129 */         String strValue = (String)value;
/* 130 */         empty = (strValue.length() < 1);
/*     */       }
/* 132 */       else if (value instanceof Collection) {
/* 133 */         Collection collValue = (Collection)value;
/* 134 */         empty = collValue.isEmpty();
/*     */       }
/* 136 */       else if (value instanceof Map) {
/* 137 */         Map mapValue = (Map)value;
/* 138 */         empty = mapValue.isEmpty();
/*     */       } else {
/*     */         
/* 141 */         empty = false;
/*     */       } 
/*     */     }
/*     */     
/* 145 */     return (empty == desired);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/EmptyTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */