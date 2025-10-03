/*    */ package com.ibatis.common.minixml;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MiniElement
/*    */ {
/*    */   private String name;
/*    */   private String bodyContent;
/*    */   private MiniElement parent;
/* 15 */   private List attributeList = new ArrayList(1);
/* 16 */   private List elementList = new ArrayList();
/*    */   
/* 18 */   private Map attributeMap = new HashMap(1);
/* 19 */   private Map elementMap = new HashMap();
/*    */ 
/*    */   
/*    */   public MiniElement() {}
/*    */   
/*    */   public MiniElement(String name) {
/* 25 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 29 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 33 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getBodyContent() {
/* 37 */     return this.bodyContent;
/*    */   }
/*    */   
/*    */   public void setBodyContent(String bodyContent) {
/* 41 */     this.bodyContent = bodyContent;
/*    */   }
/*    */   
/*    */   public MiniElement getParent() {
/* 45 */     return this.parent;
/*    */   }
/*    */   
/*    */   public void setParent(MiniElement parent) {
/* 49 */     this.parent = parent;
/*    */   }
/*    */   
/*    */   public void addAttribute(MiniAttribute attribute) {
/* 53 */     this.attributeList.add(attribute);
/* 54 */     this.attributeMap.put(attribute.getName(), attribute);
/*    */   }
/*    */   
/*    */   public MiniAttribute getAttribute(int i) {
/* 58 */     return this.attributeList.get(i);
/*    */   }
/*    */   
/*    */   public MiniAttribute getAttribute(String name) {
/* 62 */     return (MiniAttribute)this.attributeMap.get(name);
/*    */   }
/*    */   
/*    */   public MiniAttribute removeAttribute(int i) {
/* 66 */     return this.attributeList.remove(i);
/*    */   }
/*    */   
/*    */   public int getAttributeCount() {
/* 70 */     return this.attributeList.size();
/*    */   }
/*    */   
/*    */   public void addElement(MiniElement element) {
/* 74 */     this.elementList.add(element);
/* 75 */     element.setParent(this);
/* 76 */     this.elementMap.put(element.getName(), element);
/*    */   }
/*    */   
/*    */   public MiniElement getElement(int i) {
/* 80 */     return this.elementList.get(i);
/*    */   }
/*    */   
/*    */   public MiniElement getElement(String name) {
/* 84 */     return (MiniElement)this.elementMap.get(name);
/*    */   }
/*    */   
/*    */   public MiniElement removeElement(int i) {
/* 88 */     return this.elementList.remove(i);
/*    */   }
/*    */   
/*    */   public int getElementCount() {
/* 92 */     return this.elementList.size();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/minixml/MiniElement.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */