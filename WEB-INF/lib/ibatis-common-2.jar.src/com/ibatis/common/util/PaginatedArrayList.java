/*     */ package com.ibatis.common.util;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ 
/*     */ public class PaginatedArrayList
/*     */   implements PaginatedList
/*     */ {
/*  12 */   private static final ArrayList EMPTY_LIST = new ArrayList(0);
/*     */   
/*     */   private List list;
/*     */   private List page;
/*     */   private int pageSize;
/*     */   private int index;
/*     */   
/*     */   public PaginatedArrayList(int pageSize) {
/*  20 */     this.pageSize = pageSize;
/*  21 */     this.index = 0;
/*  22 */     this.list = new ArrayList();
/*  23 */     repaginate();
/*     */   }
/*     */   
/*     */   public PaginatedArrayList(int initialCapacity, int pageSize) {
/*  27 */     this.pageSize = pageSize;
/*  28 */     this.index = 0;
/*  29 */     this.list = new ArrayList(initialCapacity);
/*  30 */     repaginate();
/*     */   }
/*     */   
/*     */   public PaginatedArrayList(Collection c, int pageSize) {
/*  34 */     this.pageSize = pageSize;
/*  35 */     this.index = 0;
/*  36 */     this.list = new ArrayList(c);
/*  37 */     repaginate();
/*     */   }
/*     */   
/*     */   private void repaginate() {
/*  41 */     if (this.list.isEmpty()) {
/*  42 */       this.page = EMPTY_LIST;
/*     */     } else {
/*  44 */       int start = this.index * this.pageSize;
/*  45 */       int end = start + this.pageSize - 1;
/*  46 */       if (end >= this.list.size()) {
/*  47 */         end = this.list.size() - 1;
/*     */       }
/*  49 */       if (start >= this.list.size()) {
/*  50 */         this.index = 0;
/*  51 */         repaginate();
/*  52 */       } else if (start < 0) {
/*  53 */         this.index = this.list.size() / this.pageSize;
/*  54 */         if (this.list.size() % this.pageSize == 0) {
/*  55 */           this.index--;
/*     */         }
/*  57 */         repaginate();
/*     */       } else {
/*  59 */         this.page = this.list.subList(start, end + 1);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/*  67 */     return this.page.size();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  71 */     return this.page.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean contains(Object o) {
/*  75 */     return this.page.contains(o);
/*     */   }
/*     */   
/*     */   public Iterator iterator() {
/*  79 */     return this.page.iterator();
/*     */   }
/*     */   
/*     */   public Object[] toArray() {
/*  83 */     return this.page.toArray();
/*     */   }
/*     */   
/*     */   public Object[] toArray(Object[] a) {
/*  87 */     return this.page.toArray(a);
/*     */   }
/*     */   
/*     */   public boolean containsAll(Collection c) {
/*  91 */     return this.page.containsAll(c);
/*     */   }
/*     */   
/*     */   public Object get(int index) {
/*  95 */     return this.page.get(index);
/*     */   }
/*     */   
/*     */   public int indexOf(Object o) {
/*  99 */     return this.page.indexOf(o);
/*     */   }
/*     */   
/*     */   public int lastIndexOf(Object o) {
/* 103 */     return this.page.lastIndexOf(o);
/*     */   }
/*     */   
/*     */   public ListIterator listIterator() {
/* 107 */     return this.page.listIterator();
/*     */   }
/*     */   
/*     */   public ListIterator listIterator(int index) {
/* 111 */     return this.page.listIterator(index);
/*     */   }
/*     */   
/*     */   public List subList(int fromIndex, int toIndex) {
/* 115 */     return this.page.subList(fromIndex, toIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean add(Object o) {
/* 121 */     boolean b = this.list.add(o);
/* 122 */     repaginate();
/* 123 */     return b;
/*     */   }
/*     */   
/*     */   public boolean remove(Object o) {
/* 127 */     boolean b = this.list.remove(o);
/* 128 */     repaginate();
/* 129 */     return b;
/*     */   }
/*     */   
/*     */   public boolean addAll(Collection c) {
/* 133 */     boolean b = this.list.addAll(c);
/* 134 */     repaginate();
/* 135 */     return b;
/*     */   }
/*     */   
/*     */   public boolean addAll(int index, Collection c) {
/* 139 */     boolean b = this.list.addAll(index, c);
/* 140 */     repaginate();
/* 141 */     return b;
/*     */   }
/*     */   
/*     */   public boolean removeAll(Collection c) {
/* 145 */     boolean b = this.list.removeAll(c);
/* 146 */     repaginate();
/* 147 */     return b;
/*     */   }
/*     */   
/*     */   public boolean retainAll(Collection c) {
/* 151 */     boolean b = this.list.retainAll(c);
/* 152 */     repaginate();
/* 153 */     return b;
/*     */   }
/*     */   
/*     */   public void clear() {
/* 157 */     this.list.clear();
/* 158 */     repaginate();
/*     */   }
/*     */   
/*     */   public Object set(int index, Object element) {
/* 162 */     Object o = this.list.set(index, element);
/* 163 */     repaginate();
/* 164 */     return o;
/*     */   }
/*     */   
/*     */   public void add(int index, Object element) {
/* 168 */     this.list.add(index, element);
/* 169 */     repaginate();
/*     */   }
/*     */   
/*     */   public Object remove(int index) {
/* 173 */     Object o = this.list.remove(index);
/* 174 */     repaginate();
/* 175 */     return o;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPageSize() {
/* 181 */     return this.pageSize;
/*     */   }
/*     */   
/*     */   public boolean isFirstPage() {
/* 185 */     return (this.index == 0);
/*     */   }
/*     */   
/*     */   public boolean isMiddlePage() {
/* 189 */     return (!isFirstPage() && !isLastPage());
/*     */   }
/*     */   
/*     */   public boolean isLastPage() {
/* 193 */     return (this.list.size() - (this.index + 1) * this.pageSize < 1);
/*     */   }
/*     */   
/*     */   public boolean isNextPageAvailable() {
/* 197 */     return !isLastPage();
/*     */   }
/*     */   
/*     */   public boolean isPreviousPageAvailable() {
/* 201 */     return !isFirstPage();
/*     */   }
/*     */   
/*     */   public boolean nextPage() {
/* 205 */     if (isNextPageAvailable()) {
/* 206 */       this.index++;
/* 207 */       repaginate();
/* 208 */       return true;
/*     */     } 
/* 210 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean previousPage() {
/* 215 */     if (isPreviousPageAvailable()) {
/* 216 */       this.index--;
/* 217 */       repaginate();
/* 218 */       return true;
/*     */     } 
/* 220 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void gotoPage(int pageNumber) {
/* 225 */     this.index = pageNumber;
/* 226 */     repaginate();
/*     */   }
/*     */   
/*     */   public int getPageIndex() {
/* 230 */     return this.index;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/util/PaginatedArrayList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */