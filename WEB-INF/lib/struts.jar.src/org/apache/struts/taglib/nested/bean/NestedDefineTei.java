/*    */ package org.apache.struts.taglib.nested.bean;
/*    */ 
/*    */ import javax.servlet.jsp.tagext.TagData;
/*    */ import javax.servlet.jsp.tagext.VariableInfo;
/*    */ import org.apache.struts.taglib.logic.IterateTei;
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
/*    */ public class NestedDefineTei
/*    */   extends IterateTei
/*    */ {
/*    */   public VariableInfo[] getVariableInfo(TagData data) {
/* 86 */     String type = (String)data.getAttribute("type");
/*    */ 
/*    */     
/* 89 */     if (type == null) {
/* 90 */       type = "java.lang.Object";
/*    */     }
/*    */ 
/*    */     
/* 94 */     VariableInfo[] vinfo = new VariableInfo[1];
/* 95 */     vinfo[0] = new VariableInfo(data.getAttributeString("id"), type, true, VariableInfo.AT_END);
/*    */ 
/*    */ 
/*    */     
/* 99 */     return vinfo;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/bean/NestedDefineTei.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */