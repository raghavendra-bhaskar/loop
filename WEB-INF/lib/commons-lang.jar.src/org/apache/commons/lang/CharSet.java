/*     */ package org.apache.commons.lang;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CharSet
/*     */ {
/*  69 */   private LinkedList set = new LinkedList();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected CharSet(String[] set) {
/*  77 */     int sz = set.length;
/*  78 */     for (int i = 0; i < sz; i++) {
/*  79 */       add(set[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(char ch) {
/*  90 */     Iterator iterator = this.set.iterator();
/*  91 */     boolean bool = false;
/*  92 */     while (iterator.hasNext()) {
/*  93 */       CharRange range = iterator.next();
/*  94 */       if (range.isNegated()) {
/*  95 */         if (!range.inRange(ch))
/*  96 */           bool = true; 
/*     */         continue;
/*     */       } 
/*  99 */       if (range.inRange(ch)) {
/* 100 */         bool = true;
/*     */       }
/*     */     } 
/*     */     
/* 104 */     return bool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void add(String str) {
/* 114 */     int sz = str.length();
/* 115 */     CharRange range = null;
/*     */     
/* 117 */     if ("-".equals(str)) {
/* 118 */       range = new CharRange('-');
/* 119 */       this.set.add(range);
/*     */       
/*     */       return;
/*     */     } 
/* 123 */     boolean end = false;
/* 124 */     boolean negated = false;
/* 125 */     for (int i = 0; i < sz; i++) {
/* 126 */       char ch = str.charAt(i);
/* 127 */       if (ch == '-') {
/* 128 */         end = true;
/*     */       
/*     */       }
/* 131 */       else if (end) {
/* 132 */         range.setEnd(ch);
/*     */       
/*     */       }
/* 135 */       else if (ch == '^') {
/* 136 */         negated = true;
/*     */       } else {
/*     */         
/* 139 */         range = new CharRange(ch);
/* 140 */         range.setNegated(negated);
/* 141 */         this.set.add(range);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 151 */     return this.set.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/CharSet.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */