/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.jsp.PageContext;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComponentContext
/*     */   implements Serializable
/*     */ {
/*     */   private Map attributes;
/*  89 */   private static Iterator EMPTY_ITERATOR = new EmptyIterator();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentContext() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentContext(ComponentDefinition instance) {
/* 107 */     this.attributes = new HashMap(instance.getAttributes());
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
/*     */   public ComponentContext(Map attributes) {
/* 121 */     if (attributes != null) {
/* 122 */       this.attributes = new HashMap(attributes);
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
/*     */   public void addAll(Map newAttributes) {
/* 134 */     if (this.attributes == null) {
/*     */       
/* 136 */       this.attributes = new HashMap(newAttributes);
/*     */       return;
/*     */     } 
/* 139 */     this.attributes.putAll(newAttributes);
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
/*     */   public void addMissing(Map defaultAttributes) {
/* 151 */     if (defaultAttributes == null)
/*     */       return; 
/* 153 */     if (this.attributes == null) {
/*     */       
/* 155 */       this.attributes = new HashMap(defaultAttributes);
/*     */       
/*     */       return;
/*     */     } 
/* 159 */     Set entries = defaultAttributes.entrySet();
/* 160 */     Iterator iterator = entries.iterator();
/* 161 */     while (iterator.hasNext()) {
/*     */       
/* 163 */       Map.Entry entry = iterator.next();
/* 164 */       if (!this.attributes.containsKey(entry.getKey()))
/*     */       {
/* 166 */         this.attributes.put(entry.getKey(), entry.getValue());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getAttribute(String name) {
/* 178 */     if (this.attributes == null)
/* 179 */       return null; 
/* 180 */     return this.attributes.get(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator getAttributeNames() {
/* 189 */     if (this.attributes == null)
/* 190 */       return EMPTY_ITERATOR; 
/* 191 */     return this.attributes.keySet().iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putAttribute(String name, Object value) {
/* 201 */     if (this.attributes == null) {
/* 202 */       this.attributes = new HashMap();
/*     */     }
/* 204 */     this.attributes.put(name, value);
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
/*     */   public Object findAttribute(String beanName, PageContext pageContext) {
/* 217 */     Object attribute = getAttribute(beanName);
/* 218 */     if (attribute == null)
/*     */     {
/* 220 */       attribute = pageContext.findAttribute(beanName);
/*     */     }
/* 222 */     return attribute;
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
/*     */   public Object getAttribute(String beanName, int scope, PageContext pageContext) {
/* 236 */     if (scope == 8)
/* 237 */       return getAttribute(beanName); 
/* 238 */     return pageContext.getAttribute(beanName, scope);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ComponentContext getContext(ServletRequest request) {
/* 248 */     return (ComponentContext)request.getAttribute("org.apache.struts.taglib.tiles.CompContext");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setContext(ComponentContext context, ServletRequest request) {
/* 258 */     request.setAttribute("org.apache.struts.taglib.tiles.CompContext", context);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/ComponentContext.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */