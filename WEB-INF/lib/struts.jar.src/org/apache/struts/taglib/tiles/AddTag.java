/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.Tag;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AddTag
/*     */   extends PutTag
/*     */ {
/*     */   protected void callParent() throws JspException {
/*  87 */     AddTagParent enclosingParent = findEnclosingPutListTagParent();
/*  88 */     enclosingParent.processNestedTag(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AddTagParent findEnclosingPutListTagParent() throws JspException {
/*     */     try {
/*  98 */       AddTagParent parent = (AddTagParent)TagSupport.findAncestorWithClass((Tag)this, AddTagParent.class);
/*  99 */       if (parent == null)
/*     */       {
/* 101 */         throw new JspException("Error - tag add : enclosing tag doesn't accept 'add' tag.");
/*     */       }
/* 103 */       return parent;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 107 */       throw new JspException("Error - tag add : enclosing tag doesn't accept 'add' tag.");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/AddTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */