/*     */ package org.apache.struts.action;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.collections.FastHashMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ActionMappings
/*     */   implements Serializable
/*     */ {
/*  92 */   protected FastHashMap mappings = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  98 */   protected transient ActionServlet servlet = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   protected ActionMapping unknown = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getFast() {
/* 115 */     return this.mappings.getFast();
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
/*     */   public void setFast(boolean fast) {
/* 127 */     this.mappings.setFast(fast);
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
/*     */   public ActionMapping getUnknown(ServletRequest request) {
/* 141 */     return getUnknown((HttpServletRequest)request);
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
/*     */   public ActionMapping getUnknown(HttpServletRequest request) {
/* 153 */     if (this.unknown != null) {
/* 154 */       return this.unknown;
/*     */     }
/* 156 */     String[] paths = findMappings();
/* 157 */     for (int i = 0; i < paths.length; i++) {
/* 158 */       ActionMapping mapping = findMapping(paths[i]);
/* 159 */       if (mapping.getUnknown()) {
/* 160 */         this.unknown = mapping;
/* 161 */         return mapping;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 166 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionServlet getServlet() {
/* 177 */     return this.servlet;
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
/*     */   public void setServlet(ActionServlet servlet) {
/* 189 */     this.servlet = servlet;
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
/*     */   public void addMapping(ActionMapping mapping) {
/* 204 */     this.mappings.put(mapping.getPath(), mapping);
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
/*     */   public ActionMapping findMapping(String path) {
/* 218 */     return (ActionMapping)this.mappings.get(path);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] findMappings() {
/* 229 */     return (String[])this.mappings.keySet().toArray((Object[])new String[this.mappings.size()]);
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
/*     */   public void removeMapping(ActionMapping mapping) {
/* 242 */     this.mappings.remove(mapping.getPath());
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/ActionMappings.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */