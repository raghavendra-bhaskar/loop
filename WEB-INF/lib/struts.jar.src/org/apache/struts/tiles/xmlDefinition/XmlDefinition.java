/*     */ package org.apache.struts.tiles.xmlDefinition;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.tiles.ComponentDefinition;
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
/*     */ public class XmlDefinition
/*     */   extends ComponentDefinition
/*     */ {
/*     */   private String inherit;
/*  83 */   protected static Log log = LogFactory.getLog(XmlDefinition.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isVisited = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAttribute(XmlAttribute attribute) {
/* 108 */     putAttribute(attribute.getName(), attribute.getValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setExtends(String name) {
/* 118 */     this.inherit = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getExtends() {
/* 128 */     return this.inherit;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isExtending() {
/* 137 */     return (this.inherit != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIsVisited(boolean isVisited) {
/* 146 */     this.isVisited = isVisited;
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
/*     */   public void resolveInheritance(XmlDefinitionsSet definitionsSet) throws NoSuchDefinitionException {
/* 160 */     if (this.isVisited || !isExtending()) {
/*     */       return;
/*     */     }
/* 163 */     if (log.isDebugEnabled()) {
/* 164 */       log.debug("Resolve definition for child name='" + getName() + "' extends='" + getExtends() + "'.");
/*     */     }
/*     */ 
/*     */     
/* 168 */     setIsVisited(true);
/*     */ 
/*     */     
/* 171 */     XmlDefinition parent = definitionsSet.getDefinition(getExtends());
/* 172 */     if (parent == null) {
/*     */       
/* 174 */       String msg = "Error while resolving definition inheritance: child '" + getName() + "' can't find its ancestor '" + getExtends() + "'. Please check your description file.";
/*     */ 
/*     */       
/* 177 */       log.error(msg);
/*     */       
/* 179 */       throw new NoSuchDefinitionException(msg);
/*     */     } 
/*     */     
/* 182 */     parent.resolveInheritance(definitionsSet);
/*     */ 
/*     */     
/* 185 */     Iterator parentAttributes = parent.getAttributes().keySet().iterator();
/* 186 */     while (parentAttributes.hasNext()) {
/*     */       
/* 188 */       String name = parentAttributes.next();
/* 189 */       if (!getAttributes().containsKey(name)) {
/* 190 */         putAttribute(name, parent.getAttribute(name));
/*     */       }
/*     */     } 
/* 193 */     if (this.path == null)
/* 194 */       setPath(parent.getPath()); 
/* 195 */     if (this.role == null)
/* 196 */       setRole(parent.getRole()); 
/* 197 */     if (this.controller == null) {
/*     */       
/* 199 */       setController(parent.getController());
/* 200 */       setControllerType(parent.getControllerType());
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
/*     */   public void overload(XmlDefinition child) {
/* 213 */     if (child.getPath() != null)
/*     */     {
/* 215 */       this.path = child.getPath();
/*     */     }
/* 217 */     if (child.getExtends() != null)
/*     */     {
/* 219 */       this.inherit = child.getExtends();
/*     */     }
/* 221 */     if (child.getRole() != null)
/*     */     {
/* 223 */       this.role = child.getRole();
/*     */     }
/* 225 */     if (child.getController() != null) {
/*     */       
/* 227 */       this.controller = child.getController();
/* 228 */       this.controllerType = child.getControllerType();
/*     */     } 
/*     */     
/* 231 */     this.attributes.putAll(child.getAttributes());
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/xmlDefinition/XmlDefinition.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */