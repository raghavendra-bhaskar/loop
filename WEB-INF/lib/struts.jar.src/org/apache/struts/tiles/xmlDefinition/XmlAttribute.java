/*     */ package org.apache.struts.tiles.xmlDefinition;
/*     */ 
/*     */ import org.apache.struts.tiles.DefinitionNameAttribute;
/*     */ import org.apache.struts.tiles.DirectStringAttribute;
/*     */ import org.apache.struts.tiles.PathAttribute;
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
/*     */ public class XmlAttribute
/*     */ {
/*     */   private String name;
/*     */   private Object value;
/*  91 */   private String direct = null;
/*     */ 
/*     */ 
/*     */   
/*  95 */   private String valueType = null;
/*     */ 
/*     */ 
/*     */   
/*  99 */   private String role = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Object realValue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XmlAttribute() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XmlAttribute(String name, Object value) {
/* 120 */     this.name = name;
/* 121 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 131 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRole(String role) {
/* 142 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRole() {
/* 152 */     return this.role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String aName) {
/* 163 */     this.name = aName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAttribute() {
/* 173 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttribute(String aName) {
/* 183 */     this.name = aName;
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
/*     */   public Object getValue() {
/* 196 */     if (this.realValue == null)
/* 197 */       this.realValue = computeRealValue(); 
/* 198 */     return this.realValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(Object aValue) {
/* 208 */     this.realValue = null;
/* 209 */     this.value = aValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setContent(Object aValue) {
/* 219 */     setValue(aValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBody(String body) {
/* 228 */     if (body.length() == 0)
/*     */       return; 
/* 230 */     setValue(body);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDirect(String value) {
/* 239 */     this.direct = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setType(String value) {
/* 248 */     this.valueType = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Object computeRealValue() {
/* 256 */     Object realValue = this.value;
/*     */ 
/*     */ 
/*     */     
/* 260 */     if (this.direct != null)
/*     */     {
/* 262 */       if (Boolean.valueOf(this.direct).booleanValue() == true) {
/* 263 */         this.valueType = "string";
/*     */       } else {
/* 265 */         this.valueType = "path";
/*     */       }  } 
/* 267 */     if (this.value != null && this.valueType != null) {
/*     */       
/* 269 */       String strValue = this.value.toString();
/* 270 */       if (this.valueType.equalsIgnoreCase("string")) {
/*     */         
/* 272 */         realValue = new DirectStringAttribute(strValue);
/*     */       }
/* 274 */       else if (this.valueType.equalsIgnoreCase("page")) {
/*     */         
/* 276 */         realValue = new PathAttribute(strValue);
/*     */       }
/* 278 */       else if (this.valueType.equalsIgnoreCase("template")) {
/*     */         
/* 280 */         realValue = new PathAttribute(strValue);
/*     */       }
/* 282 */       else if (this.valueType.equalsIgnoreCase("instance")) {
/*     */         
/* 284 */         realValue = new DefinitionNameAttribute(strValue);
/*     */       } 
/*     */       
/* 287 */       if (this.role != null) {
/* 288 */         ((UntyppedAttribute)realValue).setRole(this.role);
/*     */       }
/*     */     } 
/*     */     
/* 292 */     if (this.role != null && this.value != null && this.valueType == null)
/*     */     {
/* 294 */       realValue = new UntyppedAttribute(this.value.toString(), this.role);
/*     */     }
/*     */     
/* 297 */     return realValue;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/xmlDefinition/XmlAttribute.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */