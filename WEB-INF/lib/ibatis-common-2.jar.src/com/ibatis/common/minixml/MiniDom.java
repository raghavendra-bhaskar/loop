/*     */ package com.ibatis.common.minixml;
/*     */ 
/*     */ import java.util.StringTokenizer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MiniDom
/*     */ {
/*     */   private static final String TAB = "  ";
/*     */   private MiniElement rootElement;
/*     */   private boolean ignoreRoot;
/*     */   
/*     */   public MiniDom() {}
/*     */   
/*     */   public MiniDom(String name) {
/*  21 */     this.rootElement = new MiniElement(name);
/*     */   }
/*     */   
/*     */   public MiniElement getRootElement() {
/*  25 */     return this.rootElement;
/*     */   }
/*     */   
/*     */   public void setRootElement(MiniElement rootElement) {
/*  29 */     this.rootElement = rootElement;
/*     */   }
/*     */   
/*     */   public boolean isIgnoreRoot() {
/*  33 */     return this.ignoreRoot;
/*     */   }
/*     */   
/*     */   public void setIgnoreRoot(boolean ignoreRoot) {
/*  37 */     this.ignoreRoot = ignoreRoot;
/*     */   }
/*     */   
/*     */   public String getAttribute(String name) {
/*  41 */     StringTokenizer parser = new StringTokenizer(name, ".");
/*  42 */     MiniElement element = this.rootElement;
/*  43 */     String token = name;
/*  44 */     while (parser.countTokens() > 1) {
/*  45 */       token = parser.nextToken();
/*  46 */       MiniElement child = element.getElement(token);
/*  47 */       if (child == null) {
/*  48 */         return null;
/*     */       }
/*  50 */       element = child;
/*     */     } 
/*  52 */     token = parser.nextToken();
/*  53 */     MiniAttribute attribute = element.getAttribute(token);
/*  54 */     if (attribute == null) {
/*  55 */       return null;
/*     */     }
/*  57 */     return attribute.getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAttribute(String name, String value) {
/*  62 */     StringTokenizer parser = new StringTokenizer(name, ".");
/*  63 */     MiniElement element = this.rootElement;
/*  64 */     String token = name;
/*  65 */     while (parser.countTokens() > 1) {
/*  66 */       token = parser.nextToken();
/*  67 */       MiniElement child = element.getElement(token);
/*  68 */       if (child == null) {
/*  69 */         child = new MiniElement(token);
/*  70 */         element.addElement(child);
/*     */       } 
/*  72 */       element = child;
/*     */     } 
/*  74 */     token = parser.nextToken();
/*  75 */     MiniAttribute attribute = element.getAttribute(token);
/*  76 */     if (attribute == null) {
/*  77 */       attribute = new MiniAttribute(token, value);
/*  78 */       element.addAttribute(attribute);
/*     */     } else {
/*  80 */       attribute.setValue(value);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getValue(String name) {
/*  85 */     StringTokenizer parser = new StringTokenizer(name, ".");
/*  86 */     MiniElement element = this.rootElement;
/*  87 */     String token = name;
/*  88 */     while (parser.countTokens() > 0) {
/*  89 */       token = parser.nextToken();
/*  90 */       MiniElement child = element.getElement(token);
/*  91 */       if (child == null) {
/*  92 */         return null;
/*     */       }
/*  94 */       element = child;
/*     */     } 
/*  96 */     return element.getBodyContent();
/*     */   }
/*     */   
/*     */   public void setValue(String name, String value) {
/* 100 */     StringTokenizer parser = new StringTokenizer(name, ".");
/* 101 */     MiniElement element = this.rootElement;
/* 102 */     String token = name;
/* 103 */     while (parser.countTokens() > 0) {
/* 104 */       token = parser.nextToken();
/* 105 */       MiniElement child = element.getElement(token);
/* 106 */       if (child == null) {
/* 107 */         child = new MiniElement(token);
/* 108 */         element.addElement(child);
/*     */       } 
/* 110 */       element = child;
/*     */     } 
/* 112 */     element.setBodyContent(value);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 116 */     StringBuffer buffer = new StringBuffer();
/* 117 */     printElement(buffer, this.rootElement, 0, true);
/* 118 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   private void printElement(StringBuffer buffer, MiniElement element, int tabLevel, boolean isRoot) {
/* 122 */     if (!isRoot || (isRoot && !this.ignoreRoot)) {
/* 123 */       printTabs(buffer, tabLevel);
/* 124 */       printElementOpen(buffer, element);
/*     */     } 
/* 126 */     printElementBody(buffer, element);
/* 127 */     boolean hasElements = false;
/* 128 */     for (int i = 0, n = element.getElementCount(); i < n; i++) {
/* 129 */       hasElements = true;
/* 130 */       buffer.append("\r\n");
/* 131 */       printElement(buffer, element.getElement(i), tabLevel + 1, false);
/*     */     } 
/* 133 */     if (hasElements) {
/* 134 */       buffer.append("\r\n");
/* 135 */       printTabs(buffer, tabLevel);
/*     */     } 
/* 137 */     if (!isRoot || (isRoot && !this.ignoreRoot)) {
/* 138 */       printElementClose(buffer, element);
/*     */     }
/*     */   }
/*     */   
/*     */   private void printTabs(StringBuffer buffer, int tabLevel) {
/* 143 */     for (int i = 0; i < tabLevel; i++) {
/* 144 */       buffer.append("  ");
/*     */     }
/*     */   }
/*     */   
/*     */   private void printElementOpen(StringBuffer buffer, MiniElement element) {
/* 149 */     buffer.append("<");
/* 150 */     buffer.append(element.getName());
/* 151 */     for (int i = 0, n = element.getAttributeCount(); i < n; i++) {
/* 152 */       buffer.append(" ");
/* 153 */       printAttribute(buffer, element.getAttribute(i));
/*     */     } 
/* 155 */     buffer.append(">");
/*     */   }
/*     */   
/*     */   private void printElementBody(StringBuffer buffer, MiniElement element) {
/* 159 */     String bodyContent = element.getBodyContent();
/* 160 */     if (bodyContent != null) {
/* 161 */       buffer.append(bodyContent);
/*     */     }
/*     */   }
/*     */   
/*     */   private void printElementClose(StringBuffer buffer, MiniElement element) {
/* 166 */     buffer.append("</");
/* 167 */     buffer.append(element.getName());
/* 168 */     buffer.append(">");
/*     */   }
/*     */   
/*     */   private void printAttribute(StringBuffer buffer, MiniAttribute attribute) {
/* 172 */     buffer.append(attribute.getName());
/* 173 */     buffer.append("=\"");
/* 174 */     buffer.append(attribute.getValue());
/* 175 */     buffer.append("\"");
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/minixml/MiniDom.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */