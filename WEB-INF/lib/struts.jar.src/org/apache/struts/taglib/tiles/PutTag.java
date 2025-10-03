/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
/*     */ import javax.servlet.jsp.tagext.Tag;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.taglib.tiles.util.TagUtils;
/*     */ import org.apache.struts.tiles.DefinitionNameAttribute;
/*     */ import org.apache.struts.tiles.DirectStringAttribute;
/*     */ import org.apache.struts.tiles.PathAttribute;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PutTag
/*     */   extends BodyTagSupport
/*     */   implements ComponentConstants
/*     */ {
/* 112 */   protected String attributeName = null;
/*     */   
/* 114 */   private Object value = null;
/*     */   
/* 116 */   private String direct = null;
/*     */   
/* 118 */   private String valueType = null;
/*     */   
/* 120 */   private String beanName = null;
/*     */   
/* 122 */   private String beanProperty = null;
/*     */   
/* 124 */   private String beanScope = null;
/*     */   
/* 126 */   private String role = null;
/*     */ 
/*     */ 
/*     */   
/* 130 */   protected Object realValue = null;
/*     */ 
/*     */ 
/*     */ 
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
/* 144 */     super.release();
/*     */     
/* 146 */     this.attributeName = null;
/* 147 */     this.valueType = null;
/* 148 */     this.direct = null;
/* 149 */     this.value = null;
/* 150 */     this.beanName = null;
/* 151 */     this.beanProperty = null;
/* 152 */     this.beanScope = null;
/* 153 */     this.role = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void releaseInternal() {
/* 161 */     this.realValue = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String value) {
/* 168 */     this.attributeName = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 175 */     return this.attributeName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(String value) {
/* 183 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 191 */     return (String)this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(Object value) {
/* 198 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObjectValue(Object value) {
/* 206 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setContent(String value) {
/* 214 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getContent() {
/* 222 */     return (String)this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setContent(Object value) {
/* 229 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDirect(String isDirect) {
/* 237 */     this.direct = isDirect;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setType(String value) {
/* 244 */     this.valueType = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getType() {
/* 251 */     return this.valueType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBeanName(String value) {
/* 258 */     this.beanName = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBeanName() {
/* 265 */     return this.beanName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBeanProperty(String value) {
/* 272 */     this.beanProperty = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBeanProperty() {
/* 279 */     return this.beanProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBeanScope(String value) {
/* 286 */     this.beanScope = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBeanScope() {
/* 293 */     return this.beanScope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRole(String role) {
/* 302 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRole() {
/* 310 */     return this.role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getRealValue() throws JspException {
/* 321 */     if (this.realValue == null) {
/* 322 */       computeRealValue();
/*     */     }
/* 324 */     return this.realValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void computeRealValue() throws JspException {
/* 334 */     this.realValue = this.value;
/*     */ 
/*     */     
/* 337 */     if (this.value == null && this.beanName == null)
/*     */     {
/*     */       
/* 340 */       if (this.bodyContent != null) {
/* 341 */         this.realValue = this.bodyContent.getString();
/*     */       } else {
/* 343 */         this.realValue = "";
/*     */       } 
/*     */     }
/*     */     
/* 347 */     if (this.realValue == null && this.beanName != null) {
/*     */       
/* 349 */       getRealValueFromBean();
/*     */ 
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */     
/* 357 */     if (this.valueType == null && this.direct != null)
/*     */     {
/* 359 */       if (Boolean.valueOf(this.direct).booleanValue() == true) {
/* 360 */         this.valueType = "string";
/*     */       } else {
/* 362 */         this.valueType = "path";
/*     */       } 
/*     */     }
/* 365 */     if (this.realValue != null && this.valueType != null && !(this.value instanceof org.apache.struts.tiles.AttributeDefinition)) {
/*     */       
/* 367 */       String strValue = this.realValue.toString();
/* 368 */       if (this.valueType.equalsIgnoreCase("string")) {
/*     */         
/* 370 */         this.realValue = new DirectStringAttribute(strValue);
/*     */       }
/* 372 */       else if (this.valueType.equalsIgnoreCase("page")) {
/*     */         
/* 374 */         this.realValue = new PathAttribute(strValue);
/*     */       }
/* 376 */       else if (this.valueType.equalsIgnoreCase("template")) {
/*     */         
/* 378 */         this.realValue = new PathAttribute(strValue);
/*     */       }
/* 380 */       else if (this.valueType.equalsIgnoreCase("instance")) {
/*     */         
/* 382 */         this.realValue = new DefinitionNameAttribute(strValue);
/*     */       }
/* 384 */       else if (this.valueType.equalsIgnoreCase("definition")) {
/*     */         
/* 386 */         this.realValue = new DefinitionNameAttribute(strValue);
/*     */       }
/*     */       else {
/*     */         
/* 390 */         throw new JspException("Warning - Tag put : Bad type '" + this.valueType + "'.");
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
/*     */ 
/*     */   
/*     */   protected void getRealValueFromBean() throws JspException {
/*     */     try {
/* 405 */       Object bean = TagUtils.retrieveBean(this.beanName, this.beanScope, this.pageContext);
/* 406 */       if (bean != null && this.beanProperty != null) {
/* 407 */         this.realValue = TagUtils.getProperty(bean, this.beanProperty);
/*     */       } else {
/* 409 */         this.realValue = bean;
/*     */       } 
/*     */     } catch (NoSuchMethodException ex) {
/*     */       
/* 413 */       throw new JspException("Error - component.PutAttributeTag : Error while retrieving value from bean '" + this.beanName + "' with property '" + this.beanProperty + "' in scope '" + this.beanScope + "'. (exception : " + ex.getMessage());
/*     */ 
/*     */     
/*     */     }
/*     */     catch (InvocationTargetException ex) {
/*     */ 
/*     */ 
/*     */       
/* 421 */       throw new JspException("Error - component.PutAttributeTag : Error while retrieving value from bean '" + this.beanName + "' with property '" + this.beanProperty + "' in scope '" + this.beanScope + "'. (exception : " + ex.getMessage());
/*     */ 
/*     */     
/*     */     }
/*     */     catch (IllegalAccessException ex) {
/*     */ 
/*     */ 
/*     */       
/* 429 */       throw new JspException("Error - component.PutAttributeTag : Error while retrieving value from bean '" + this.beanName + "' with property '" + this.beanProperty + "' in scope '" + this.beanScope + "'. (exception : " + ex.getMessage());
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
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 443 */     if (this.value == null && this.beanName == null) {
/* 444 */       return 2;
/*     */     }
/* 446 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 455 */     callParent();
/*     */     
/* 457 */     releaseInternal();
/*     */     
/* 459 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void callParent() throws JspException {
/* 469 */     PutTagParent enclosingParent = findEnclosingPutTagParent();
/* 470 */     enclosingParent.processNestedTag(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected PutTagParent findEnclosingPutTagParent() throws JspException {
/*     */     try {
/* 480 */       PutTagParent parent = (PutTagParent)TagSupport.findAncestorWithClass((Tag)this, PutTagParent.class);
/* 481 */       if (parent == null)
/*     */       {
/* 483 */         throw new JspException("Error - tag put : enclosing tag doesn't accept 'put' tag.");
/*     */       }
/* 485 */       return parent;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 489 */       throw new JspException("Error - tag put : enclosing tag doesn't accept 'put' tag.");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/PutTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */