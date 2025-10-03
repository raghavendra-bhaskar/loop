/*     */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*     */ 
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.SqlChild;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SqlTag
/*     */   implements SqlChild, DynamicParent
/*     */ {
/*     */   private String name;
/*     */   private SqlTagHandler handler;
/*     */   private String prependAttr;
/*     */   private String propertyAttr;
/*     */   private String comparePropertyAttr;
/*     */   private String compareValueAttr;
/*     */   private String openAttr;
/*     */   private String closeAttr;
/*     */   private String conjunctionAttr;
/*     */   private SqlTag parent;
/*  31 */   private List children = new ArrayList();
/*     */   
/*     */   public String getName() {
/*  34 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/*  38 */     this.name = name;
/*     */   }
/*     */   
/*     */   public SqlTagHandler getHandler() {
/*  42 */     return this.handler;
/*     */   }
/*     */   
/*     */   public void setHandler(SqlTagHandler handler) {
/*  46 */     this.handler = handler;
/*     */   }
/*     */   
/*     */   public boolean isPrependAvailable() {
/*  50 */     return (this.prependAttr != null && this.prependAttr.length() > 0);
/*     */   }
/*     */   
/*     */   public String getPrependAttr() {
/*  54 */     return this.prependAttr;
/*     */   }
/*     */   
/*     */   public void setPrependAttr(String prependAttr) {
/*  58 */     this.prependAttr = prependAttr;
/*     */   }
/*     */   
/*     */   public String getPropertyAttr() {
/*  62 */     return this.propertyAttr;
/*     */   }
/*     */   
/*     */   public void setPropertyAttr(String propertyAttr) {
/*  66 */     this.propertyAttr = propertyAttr;
/*     */   }
/*     */   
/*     */   public String getComparePropertyAttr() {
/*  70 */     return this.comparePropertyAttr;
/*     */   }
/*     */   
/*     */   public void setComparePropertyAttr(String comparePropertyAttr) {
/*  74 */     this.comparePropertyAttr = comparePropertyAttr;
/*     */   }
/*     */   
/*     */   public String getCompareValueAttr() {
/*  78 */     return this.compareValueAttr;
/*     */   }
/*     */   
/*     */   public void setCompareValueAttr(String compareValueAttr) {
/*  82 */     this.compareValueAttr = compareValueAttr;
/*     */   }
/*     */   
/*     */   public String getOpenAttr() {
/*  86 */     return this.openAttr;
/*     */   }
/*     */   
/*     */   public void setOpenAttr(String openAttr) {
/*  90 */     this.openAttr = openAttr;
/*     */   }
/*     */   
/*     */   public String getCloseAttr() {
/*  94 */     return this.closeAttr;
/*     */   }
/*     */   
/*     */   public void setCloseAttr(String closeAttr) {
/*  98 */     this.closeAttr = closeAttr;
/*     */   }
/*     */   
/*     */   public String getConjunctionAttr() {
/* 102 */     return this.conjunctionAttr;
/*     */   }
/*     */   
/*     */   public void setConjunctionAttr(String conjunctionAttr) {
/* 106 */     this.conjunctionAttr = conjunctionAttr;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addChild(SqlChild child) {
/* 111 */     if (child instanceof SqlTag) {
/* 112 */       ((SqlTag)child).parent = this;
/*     */     }
/* 114 */     this.children.add(child);
/*     */   }
/*     */   
/*     */   public Iterator getChildren() {
/* 118 */     return this.children.iterator();
/*     */   }
/*     */   
/*     */   public SqlTag getParent() {
/* 122 */     return this.parent;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/SqlTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */