/*     */ package org.apache.struts.tiles.xmlDefinition;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletRequest;
/*     */ import org.apache.struts.tiles.ComponentDefinition;
/*     */ import org.apache.struts.tiles.ComponentDefinitionsFactory;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.FactoryNotFoundException;
/*     */ import org.apache.struts.tiles.NoSuchDefinitionException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class FactorySet
/*     */   implements ComponentDefinitionsFactory
/*     */ {
/*  87 */   protected Map factories = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract Object getDefinitionsFactoryKey(String paramString, ServletRequest paramServletRequest, ServletContext paramServletContext);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract DefinitionsFactory getDefaultFactory();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefinitionsFactory getFactory(Object key, ServletRequest request, ServletContext servletContext) throws DefinitionsFactoryException {
/* 117 */     if (key == null) {
/* 118 */       return getDefaultFactory();
/*     */     }
/* 120 */     Object factory = this.factories.get(key);
/* 121 */     if (factory == null)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 126 */       synchronized (this.factories) {
/*     */         
/* 128 */         factory = this.factories.get(key);
/* 129 */         if (factory == null) {
/*     */           
/* 131 */           factory = createFactory(key, request, servletContext);
/* 132 */           this.factories.put(key, factory);
/*     */         } 
/*     */       } 
/*     */     }
/* 136 */     return (DefinitionsFactory)factory;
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
/*     */   public ComponentDefinition getDefinition(String name, ServletRequest request, ServletContext servletContext) throws NoSuchDefinitionException, DefinitionsFactoryException {
/* 151 */     if (this.factories == null) {
/* 152 */       throw new FactoryNotFoundException("No definitions factory defined");
/*     */     }
/* 154 */     Object key = getDefinitionsFactoryKey(name, request, servletContext);
/* 155 */     DefinitionsFactory factory = getFactory(key, request, servletContext);
/* 156 */     return factory.getDefinition(name, request, servletContext);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract DefinitionsFactory createFactory(Object paramObject, ServletRequest paramServletRequest, ServletContext paramServletContext) throws DefinitionsFactoryException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void initFactory(ServletContext paramServletContext, Map paramMap) throws DefinitionsFactoryException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FactorySet() {
/* 185 */     this.factories = new HashMap();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 194 */     Iterator i = this.factories.values().iterator();
/* 195 */     StringBuffer buff = new StringBuffer("all FactorySet's factory : \n");
/* 196 */     while (i.hasNext())
/*     */     {
/* 198 */       buff.append(i.next().toString()).append("\n");
/*     */     }
/* 200 */     return buff.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/xmlDefinition/FactorySet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */