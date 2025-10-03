/*     */ package org.apache.struts.action;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import org.apache.struts.config.ActionConfig;
/*     */ import org.apache.struts.config.ExceptionConfig;
/*     */ import org.apache.struts.config.ForwardConfig;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ActionMapping
/*     */   extends ActionConfig
/*     */ {
/*     */   public ExceptionConfig findException(Class type) {
/* 108 */     ExceptionConfig config = null;
/*     */ 
/*     */     
/*     */     do {
/* 112 */       String name = type.getName();
/* 113 */       config = findExceptionConfig(name);
/* 114 */       if (config != null) {
/* 115 */         return config;
/*     */       }
/*     */ 
/*     */       
/* 119 */       config = getModuleConfig().findExceptionConfig(name);
/* 120 */       if (config != null) {
/* 121 */         return config;
/*     */       }
/*     */ 
/*     */       
/* 125 */       type = type.getSuperclass();
/* 126 */     } while (type != null);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 131 */     return null;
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
/*     */   public ActionForward findForward(String name) {
/* 147 */     ForwardConfig config = findForwardConfig(name);
/* 148 */     if (config == null) {
/* 149 */       config = getModuleConfig().findForwardConfig(name);
/*     */     }
/* 151 */     return (ActionForward)config;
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
/*     */   public String[] findForwards() {
/* 163 */     ArrayList results = new ArrayList();
/* 164 */     ForwardConfig[] fcs = findForwardConfigs();
/* 165 */     for (int i = 0; i < fcs.length; i++) {
/* 166 */       results.add(fcs[i].getName());
/*     */     }
/* 168 */     return results.<String>toArray(new String[results.size()]);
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
/*     */   public ActionForward getInputForward() {
/* 181 */     if (getModuleConfig().getControllerConfig().getInputForward()) {
/* 182 */       return findForward(getInput());
/*     */     }
/* 184 */     return new ActionForward(getInput());
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/ActionMapping.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */