/*     */ package org.apache.struts.taglib.bean;
/*     */ 
/*     */ import javax.servlet.jsp.tagext.TagData;
/*     */ import javax.servlet.jsp.tagext.TagExtraInfo;
/*     */ import javax.servlet.jsp.tagext.VariableInfo;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PageTei
/*     */   extends TagExtraInfo
/*     */ {
/*     */   public VariableInfo[] getVariableInfo(TagData data) {
/*  87 */     String type = null;
/*  88 */     String property = data.getAttributeString("property");
/*  89 */     if ("application".equalsIgnoreCase(property)) {
/*  90 */       type = "javax.servlet.ServletContext";
/*  91 */     } else if ("config".equalsIgnoreCase(property)) {
/*  92 */       type = "javax.servlet.ServletConfig";
/*  93 */     } else if ("request".equalsIgnoreCase(property)) {
/*  94 */       type = "javax.servlet.ServletRequest";
/*  95 */     } else if ("response".equalsIgnoreCase(property)) {
/*  96 */       type = "javax.servlet.ServletResponse";
/*  97 */     } else if ("session".equalsIgnoreCase(property)) {
/*  98 */       type = "javax.servlet.http.HttpSession";
/*     */     } else {
/* 100 */       type = "java.lang.Object";
/*     */     } 
/* 102 */     return new VariableInfo[] { new VariableInfo(data.getAttributeString("id"), type, true, VariableInfo.AT_BEGIN) };
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/PageTei.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */