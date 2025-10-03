/*     */ package com.ibatis.sqlmap.engine.mapping.result;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ 
/*     */ 
/*     */ public class XmlList
/*     */   implements List
/*     */ {
/*     */   private List list;
/*     */   
/*     */   public XmlList(List list) {
/*  15 */     this.list = list;
/*     */   }
/*     */   
/*     */   public int size() {
/*  19 */     return this.list.size();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  23 */     return this.list.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean contains(Object o) {
/*  27 */     return this.list.contains(o);
/*     */   }
/*     */   
/*     */   public Iterator iterator() {
/*  31 */     return this.list.iterator();
/*     */   }
/*     */   
/*     */   public Object[] toArray() {
/*  35 */     return this.list.toArray();
/*     */   }
/*     */   
/*     */   public Object[] toArray(Object[] a) {
/*  39 */     return this.list.toArray(a);
/*     */   }
/*     */   
/*     */   public boolean add(Object o) {
/*  43 */     return this.list.add(o);
/*     */   }
/*     */   
/*     */   public boolean remove(Object o) {
/*  47 */     return this.list.remove(o);
/*     */   }
/*     */   
/*     */   public boolean containsAll(Collection c) {
/*  51 */     return this.list.containsAll(c);
/*     */   }
/*     */   
/*     */   public boolean addAll(Collection c) {
/*  55 */     return this.list.addAll(c);
/*     */   }
/*     */   
/*     */   public boolean addAll(int index, Collection c) {
/*  59 */     return this.list.addAll(index, c);
/*     */   }
/*     */   
/*     */   public boolean removeAll(Collection c) {
/*  63 */     return this.list.removeAll(c);
/*     */   }
/*     */   
/*     */   public boolean retainAll(Collection c) {
/*  67 */     return this.list.retainAll(c);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  71 */     this.list.clear();
/*     */   }
/*     */   
/*     */   public Object get(int index) {
/*  75 */     return this.list.get(index);
/*     */   }
/*     */   
/*     */   public Object set(int index, Object element) {
/*  79 */     return this.list.set(index, element);
/*     */   }
/*     */   
/*     */   public void add(int index, Object element) {
/*  83 */     this.list.add(index, element);
/*     */   }
/*     */   
/*     */   public Object remove(int index) {
/*  87 */     return this.list.remove(index);
/*     */   }
/*     */   
/*     */   public int indexOf(Object o) {
/*  91 */     return this.list.indexOf(o);
/*     */   }
/*     */   
/*     */   public int lastIndexOf(Object o) {
/*  95 */     return this.list.lastIndexOf(o);
/*     */   }
/*     */   
/*     */   public ListIterator listIterator() {
/*  99 */     return this.list.listIterator();
/*     */   }
/*     */   
/*     */   public ListIterator listIterator(int index) {
/* 103 */     return this.list.listIterator(index);
/*     */   }
/*     */   
/*     */   public List subList(int fromIndex, int toIndex) {
/* 107 */     return this.list.subList(fromIndex, toIndex);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 111 */     StringBuffer buffer = new StringBuffer();
/* 112 */     for (int i = 0, n = this.list.size(); i < n; i++) {
/* 113 */       buffer.append(this.list.get(i));
/* 114 */       buffer.append("\r\n");
/*     */     } 
/* 116 */     return buffer.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/result/XmlList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */