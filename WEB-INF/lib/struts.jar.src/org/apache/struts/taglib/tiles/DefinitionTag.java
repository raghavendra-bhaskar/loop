/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.taglib.tiles.util.TagUtils;
/*     */ import org.apache.struts.tiles.AttributeDefinition;
/*     */ import org.apache.struts.tiles.ComponentDefinition;
/*     */ import org.apache.struts.tiles.UntyppedAttribute;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DefinitionTag
/*     */   extends DefinitionTagSupport
/*     */   implements PutTagParent, PutListTagParent
/*     */ {
/*     */   private String id;
/*     */   private String scope;
/*     */   private String extendsDefinition;
/*     */   private ComponentDefinition definition;
/*     */   
/*     */   public void release() {
/* 113 */     super.release();
/* 114 */     this.id = null;
/* 115 */     this.page = null;
/* 116 */     this.scope = null;
/* 117 */     this.role = null;
/* 118 */     this.extendsDefinition = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void releaseInternal() {
/* 126 */     this.definition = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putAttribute(String name, Object content) {
/* 136 */     this.definition.putAttribute(name, content);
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
/*     */   public void processNestedTag(PutTag nestedTag) throws JspException {
/* 151 */     Object attributeValue = nestedTag.getRealValue();
/*     */ 
/*     */     
/* 154 */     if (nestedTag.getRole() != null) {
/*     */       UntyppedAttribute untyppedAttribute;
/*     */       
/*     */       try {
/* 158 */         AttributeDefinition def = (AttributeDefinition)attributeValue;
/*     */       }
/*     */       catch (ClassCastException ex) {
/*     */         
/* 162 */         untyppedAttribute = new UntyppedAttribute(attributeValue);
/*     */       } 
/* 164 */       untyppedAttribute.setRole(nestedTag.getRole());
/* 165 */       attributeValue = untyppedAttribute;
/*     */     } 
/*     */     
/* 168 */     putAttribute(nestedTag.getName(), attributeValue);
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
/*     */   public void processNestedTag(PutListTag nestedTag) throws JspException {
/* 183 */     Object attributeValue = nestedTag.getList();
/*     */     
/* 185 */     if (nestedTag.getRole() != null) {
/*     */       
/* 187 */       UntyppedAttribute untyppedAttribute = new UntyppedAttribute(attributeValue);
/* 188 */       untyppedAttribute.setRole(nestedTag.getRole());
/* 189 */       attributeValue = untyppedAttribute;
/*     */     } 
/*     */     
/* 192 */     if (nestedTag.getName() == null) {
/* 193 */       throw new JspException("Error - PutList : attribute name is not defined. It is mandatory as the list is added to a 'definition'.");
/*     */     }
/* 195 */     putAttribute(nestedTag.getName(), attributeValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/* 204 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setId(String id) {
/* 213 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getScope() {
/* 222 */     return this.scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScope(String aScope) {
/* 231 */     this.scope = aScope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setExtends(String definitionName) {
/* 240 */     this.extendsDefinition = definitionName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getExtends() {
/* 249 */     return this.extendsDefinition;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 259 */     if (this.extendsDefinition != null && !this.extendsDefinition.equals("")) {
/*     */       
/* 261 */       ComponentDefinition parentDef = TagUtils.getComponentDefinition(this.extendsDefinition, this.pageContext);
/*     */ 
/*     */       
/* 264 */       this.definition = new ComponentDefinition(parentDef);
/*     */     } else {
/*     */       
/* 267 */       this.definition = new ComponentDefinition();
/*     */     } 
/*     */     
/* 270 */     if (this.page != null)
/* 271 */       this.definition.setTemplate(this.page); 
/* 272 */     if (this.role != null) {
/* 273 */       this.definition.setRole(this.role);
/*     */     }
/*     */ 
/*     */     
/* 277 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 286 */     TagUtils.setAttribute(this.pageContext, this.id, this.definition, this.scope);
/*     */     
/* 288 */     releaseInternal();
/* 289 */     return 6;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/DefinitionTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */