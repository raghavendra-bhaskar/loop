/*     */ package org.apache.struts.tiles.xmlDefinition;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XmlDefinitionsSet
/*     */ {
/*  84 */   protected Map definitions = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putDefinition(XmlDefinition definition) {
/*  93 */     this.definitions.put(definition.getName(), definition);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XmlDefinition getDefinition(String name) {
/* 102 */     return (XmlDefinition)this.definitions.get(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getDefinitions() {
/* 110 */     return this.definitions;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resolveInheritances() throws NoSuchDefinitionException {
/* 119 */     Iterator i = this.definitions.values().iterator();
/* 120 */     while (i.hasNext()) {
/*     */       
/* 122 */       XmlDefinition definition = i.next();
/* 123 */       definition.resolveInheritance(this);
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
/*     */   public void extend(XmlDefinitionsSet child) {
/* 135 */     if (child == null)
/*     */       return; 
/* 137 */     Iterator i = child.getDefinitions().values().iterator();
/* 138 */     while (i.hasNext()) {
/*     */       
/* 140 */       XmlDefinition childInstance = i.next();
/* 141 */       XmlDefinition parentInstance = getDefinition(childInstance.getName());
/* 142 */       if (parentInstance != null) {
/*     */         
/* 144 */         parentInstance.overload(childInstance);
/*     */         continue;
/*     */       } 
/* 147 */       putDefinition(childInstance);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 155 */     return "definitions=" + this.definitions.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/xmlDefinition/XmlDefinitionsSet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */