/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.Tag;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.tiles.AttributeDefinition;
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
/*     */ public class PutListTag
/*     */   extends TagSupport
/*     */   implements ComponentConstants, AddTagParent, PutListTagParent
/*     */ {
/*  82 */   private String attributeName = null;
/*     */   
/*  84 */   private List list = null;
/*     */   
/*  86 */   private String role = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 100 */     super.release();
/* 101 */     this.attributeName = null;
/* 102 */     this.role = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void releaseInternal() {
/* 110 */     this.list = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 118 */     this.attributeName = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 126 */     return this.attributeName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRole(String role) {
/* 135 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRole() {
/* 143 */     return this.role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getList() {
/* 151 */     return this.list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addElement(Object value) {
/* 158 */     if (this.list == null)
/* 159 */       this.list = new ArrayList(); 
/* 160 */     this.list.add(value);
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
/* 175 */     Object attributeValue = nestedTag.getList();
/*     */     
/* 177 */     if (nestedTag.getRole() != null) {
/*     */       
/* 179 */       UntyppedAttribute untyppedAttribute = new UntyppedAttribute(attributeValue);
/* 180 */       untyppedAttribute.setRole(nestedTag.getRole());
/* 181 */       attributeValue = untyppedAttribute;
/*     */     } 
/*     */     
/* 184 */     addElement(attributeValue);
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
/*     */   public void processNestedTag(AddTag nestedTag) throws JspException {
/* 199 */     Object attributeValue = nestedTag.getRealValue();
/*     */ 
/*     */     
/* 202 */     if (nestedTag.getRole() != null) {
/*     */       UntyppedAttribute untyppedAttribute;
/*     */       
/*     */       try {
/* 206 */         AttributeDefinition def = (AttributeDefinition)attributeValue;
/*     */       }
/*     */       catch (ClassCastException ex) {
/*     */         
/* 210 */         untyppedAttribute = new UntyppedAttribute(attributeValue);
/*     */       } 
/* 212 */       untyppedAttribute.setRole(nestedTag.getRole());
/* 213 */       attributeValue = untyppedAttribute;
/*     */     } 
/*     */     
/* 216 */     addElement(attributeValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 224 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 232 */     PutListTagParent enclosingParent = findEnclosingParent();
/* 233 */     enclosingParent.processNestedTag(this);
/*     */     
/* 235 */     releaseInternal();
/* 236 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected PutListTagParent findEnclosingParent() throws JspException {
/*     */     try {
/* 246 */       PutListTagParent parent = (PutListTagParent)TagSupport.findAncestorWithClass((Tag)this, PutListTagParent.class);
/* 247 */       if (parent == null)
/*     */       {
/* 249 */         throw new JspException("Error - tag putList : enclosing tag doesn't accept 'putList' tag.");
/*     */       }
/* 251 */       return parent;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 255 */       throw new JspException("Error - tag putList : enclosing tag doesn't accept 'putList' tag.");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/PutListTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */