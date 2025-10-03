/*    */ package org.apache.struts.taglib.bean;
/*    */ 
/*    */ import javax.servlet.jsp.tagext.TagData;
/*    */ import javax.servlet.jsp.tagext.TagExtraInfo;
/*    */ import javax.servlet.jsp.tagext.VariableInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StrutsTei
/*    */   extends TagExtraInfo
/*    */ {
/*    */   public VariableInfo[] getVariableInfo(TagData data) {
/* 87 */     String type = null;
/* 88 */     if (data.getAttribute("formBean") != null) {
/* 89 */       type = "org.apache.struts.action.ActionFormBean";
/* 90 */     } else if (data.getAttribute("forward") != null) {
/* 91 */       type = "org.apache.struts.action.ActionForward";
/* 92 */     } else if (data.getAttribute("mapping") != null) {
/* 93 */       type = "org.apache.struts.action.ActionMapping";
/*    */     } else {
/* 95 */       type = "java.lang.Object";
/*    */     } 
/* 97 */     return new VariableInfo[] { new VariableInfo(data.getAttributeString("id"), type, true, VariableInfo.AT_BEGIN) };
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/bean/StrutsTei.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */