/*     */ package org.apache.struts.taglib.logic;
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
/*     */ public class IterateTei
/*     */   extends TagExtraInfo
/*     */ {
/*     */   public VariableInfo[] getVariableInfo(TagData data) {
/*  83 */     VariableInfo[] arrayOfVariableInfo1, variables = new VariableInfo[2];
/*     */ 
/*     */     
/*  86 */     int counter = 0;
/*     */ 
/*     */     
/*  89 */     String id = data.getAttributeString("id");
/*  90 */     String type = data.getAttributeString("type");
/*  91 */     if (id != null) {
/*  92 */       if (type == null) {
/*  93 */         type = "java.lang.Object";
/*     */       }
/*  95 */       variables[counter++] = new VariableInfo(data.getAttributeString("id"), type, true, VariableInfo.NESTED);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     String indexId = data.getAttributeString("indexId");
/* 102 */     if (indexId != null) {
/* 103 */       variables[counter++] = new VariableInfo(indexId, "java.lang.Integer", true, VariableInfo.NESTED);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     if (counter > 0) {
/* 110 */       arrayOfVariableInfo1 = new VariableInfo[counter];
/* 111 */       System.arraycopy(variables, 0, arrayOfVariableInfo1, 0, counter);
/*     */     } else {
/* 113 */       arrayOfVariableInfo1 = new VariableInfo[0];
/*     */     } 
/* 115 */     return arrayOfVariableInfo1;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/IterateTei.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */