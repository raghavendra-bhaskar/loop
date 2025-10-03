/*     */ package org.apache.struts.util;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.JspWriter;
/*     */ import javax.servlet.jsp.PageContext;
/*     */ import javax.servlet.jsp.tagext.BodyContent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ResponseUtils
/*     */ {
/*  90 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.util.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String filter(String value) {
/* 108 */     if (value == null) {
/* 109 */       return null;
/*     */     }
/* 111 */     char[] content = new char[value.length()];
/* 112 */     value.getChars(0, value.length(), content, 0);
/* 113 */     StringBuffer result = new StringBuffer(content.length + 50);
/* 114 */     for (int i = 0; i < content.length; i++) {
/* 115 */       switch (content[i]) {
/*     */         case '<':
/* 117 */           result.append("&lt;");
/*     */           break;
/*     */         case '>':
/* 120 */           result.append("&gt;");
/*     */           break;
/*     */         case '&':
/* 123 */           result.append("&amp;");
/*     */           break;
/*     */         case '"':
/* 126 */           result.append("&quot;");
/*     */           break;
/*     */         case '\'':
/* 129 */           result.append("&#39;");
/*     */           break;
/*     */         default:
/* 132 */           result.append(content[i]); break;
/*     */       } 
/*     */     } 
/* 135 */     return result.toString();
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void write(PageContext pageContext, String text) throws JspException {
/* 155 */     JspWriter writer = pageContext.getOut();
/*     */     try {
/* 157 */       writer.print(text);
/*     */     } catch (IOException e) {
/* 159 */       RequestUtils.saveException(pageContext, e);
/* 160 */       throw new JspException(messages.getMessage("write.io", e.toString()));
/*     */     } 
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
/*     */ 
/*     */   
/*     */   public static void writePrevious(PageContext pageContext, String text) throws JspException {
/* 179 */     JspWriter writer = pageContext.getOut();
/* 180 */     if (writer instanceof BodyContent)
/* 181 */       writer = ((BodyContent)writer).getEnclosingWriter(); 
/*     */     try {
/* 183 */       writer.print(text);
/*     */     } catch (IOException e) {
/* 185 */       RequestUtils.saveException(pageContext, e);
/* 186 */       throw new JspException(messages.getMessage("write.io", e.toString()));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/util/ResponseUtils.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */