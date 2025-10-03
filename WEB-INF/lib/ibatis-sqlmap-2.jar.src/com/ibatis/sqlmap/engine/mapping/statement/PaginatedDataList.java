/*     */ package com.ibatis.sqlmap.engine.mapping.statement;
/*     */ 
/*     */ import com.ibatis.common.exception.NestedRuntimeException;
/*     */ import com.ibatis.common.util.PaginatedList;
/*     */ import com.ibatis.sqlmap.client.SqlMapExecutor;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PaginatedDataList
/*     */   implements PaginatedList
/*     */ {
/*     */   private SqlMapExecutor sqlMapExecutor;
/*     */   private String statementName;
/*     */   private Object parameterObject;
/*     */   private int pageSize;
/*     */   private int index;
/*     */   private List prevPageList;
/*     */   private List currentPageList;
/*     */   private List nextPageList;
/*     */   
/*     */   public PaginatedDataList(SqlMapExecutor sqlMapExecutor, String statementName, Object parameterObject, int pageSize) throws SQLException {
/*  31 */     this.sqlMapExecutor = sqlMapExecutor;
/*  32 */     this.statementName = statementName;
/*  33 */     this.parameterObject = parameterObject;
/*  34 */     this.pageSize = pageSize;
/*  35 */     this.index = 0;
/*  36 */     pageTo(0);
/*     */   }
/*     */   
/*     */   private void pageForward() {
/*     */     try {
/*  41 */       this.prevPageList = this.currentPageList;
/*  42 */       this.currentPageList = this.nextPageList;
/*  43 */       this.nextPageList = getList(this.index + 1, this.pageSize);
/*  44 */     } catch (SQLException e) {
/*  45 */       throw new NestedRuntimeException("Unexpected error while repaginating paged list.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void pageBack() {
/*     */     try {
/*  51 */       this.nextPageList = this.currentPageList;
/*  52 */       this.currentPageList = this.prevPageList;
/*  53 */       if (this.index > 0) {
/*  54 */         this.prevPageList = getList(this.index - 1, this.pageSize);
/*     */       } else {
/*  56 */         this.prevPageList = new ArrayList();
/*     */       } 
/*  58 */     } catch (SQLException e) {
/*  59 */       throw new NestedRuntimeException("Unexpected error while repaginating paged list.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void safePageTo(int idx) {
/*     */     try {
/*  65 */       pageTo(idx);
/*  66 */     } catch (SQLException e) {
/*  67 */       throw new NestedRuntimeException("Unexpected error while repaginating paged list.  Cause: " + e, e);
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
/*     */   
/*     */   public void pageTo(int idx) throws SQLException {
/*     */     List list;
/*  83 */     this.index = idx;
/*     */ 
/*     */ 
/*     */     
/*  87 */     if (idx < 1) {
/*  88 */       list = getList(idx, this.pageSize * 2);
/*     */     } else {
/*  90 */       list = getList(idx - 1, this.pageSize * 3);
/*     */     } 
/*     */     
/*  93 */     if (list.size() < 1) {
/*  94 */       this.prevPageList = new ArrayList(0);
/*  95 */       this.currentPageList = new ArrayList(0);
/*  96 */       this.nextPageList = new ArrayList(0);
/*     */     }
/*  98 */     else if (idx < 1) {
/*  99 */       this.prevPageList = new ArrayList(0);
/* 100 */       if (list.size() <= this.pageSize) {
/* 101 */         this.currentPageList = list.subList(0, list.size());
/* 102 */         this.nextPageList = new ArrayList(0);
/*     */       } else {
/* 104 */         this.currentPageList = list.subList(0, this.pageSize);
/* 105 */         this.nextPageList = list.subList(this.pageSize, list.size());
/*     */       }
/*     */     
/* 108 */     } else if (list.size() <= this.pageSize) {
/* 109 */       this.prevPageList = list.subList(0, list.size());
/* 110 */       this.currentPageList = new ArrayList(0);
/* 111 */       this.nextPageList = new ArrayList(0);
/* 112 */     } else if (list.size() <= this.pageSize * 2) {
/* 113 */       this.prevPageList = list.subList(0, this.pageSize);
/* 114 */       this.currentPageList = list.subList(this.pageSize, list.size());
/* 115 */       this.nextPageList = new ArrayList(0);
/*     */     } else {
/* 117 */       this.prevPageList = list.subList(0, this.pageSize);
/* 118 */       this.currentPageList = list.subList(this.pageSize, this.pageSize * 2);
/* 119 */       this.nextPageList = list.subList(this.pageSize * 2, list.size());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List getList(int idx, int localPageSize) throws SQLException {
/* 128 */     return this.sqlMapExecutor.queryForList(this.statementName, this.parameterObject, idx * this.pageSize, localPageSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean nextPage() {
/* 133 */     if (isNextPageAvailable()) {
/* 134 */       this.index++;
/* 135 */       pageForward();
/* 136 */       return true;
/*     */     } 
/* 138 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean previousPage() {
/* 143 */     if (isPreviousPageAvailable()) {
/* 144 */       this.index--;
/* 145 */       pageBack();
/* 146 */       return true;
/*     */     } 
/* 148 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void gotoPage(int pageNumber) {
/* 153 */     safePageTo(pageNumber);
/*     */   }
/*     */   
/*     */   public int getPageSize() {
/* 157 */     return this.pageSize;
/*     */   }
/*     */   
/*     */   public boolean isFirstPage() {
/* 161 */     return (this.index == 0);
/*     */   }
/*     */   
/*     */   public boolean isMiddlePage() {
/* 165 */     return (!isFirstPage() && !isLastPage());
/*     */   }
/*     */   
/*     */   public boolean isLastPage() {
/* 169 */     return (this.nextPageList.size() < 1);
/*     */   }
/*     */   
/*     */   public boolean isNextPageAvailable() {
/* 173 */     return (this.nextPageList.size() > 0);
/*     */   }
/*     */   
/*     */   public boolean isPreviousPageAvailable() {
/* 177 */     return (this.prevPageList.size() > 0);
/*     */   }
/*     */   
/*     */   public int size() {
/* 181 */     return this.currentPageList.size();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 185 */     return this.currentPageList.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean contains(Object o) {
/* 189 */     return this.currentPageList.contains(o);
/*     */   }
/*     */   
/*     */   public Iterator iterator() {
/* 193 */     return this.currentPageList.iterator();
/*     */   }
/*     */   
/*     */   public Object[] toArray() {
/* 197 */     return this.currentPageList.toArray();
/*     */   }
/*     */   
/*     */   public Object[] toArray(Object[] a) {
/* 201 */     return this.currentPageList.toArray(a);
/*     */   }
/*     */   
/*     */   public boolean containsAll(Collection c) {
/* 205 */     return this.currentPageList.containsAll(c);
/*     */   }
/*     */   
/*     */   public Object get(int index) {
/* 209 */     return this.currentPageList.get(index);
/*     */   }
/*     */   
/*     */   public int indexOf(Object o) {
/* 213 */     return this.currentPageList.indexOf(o);
/*     */   }
/*     */   
/*     */   public int lastIndexOf(Object o) {
/* 217 */     return this.currentPageList.lastIndexOf(o);
/*     */   }
/*     */   
/*     */   public ListIterator listIterator() {
/* 221 */     return this.currentPageList.listIterator();
/*     */   }
/*     */   
/*     */   public ListIterator listIterator(int index) {
/* 225 */     return this.currentPageList.listIterator(index);
/*     */   }
/*     */   
/*     */   public List subList(int fromIndex, int toIndex) {
/* 229 */     return this.currentPageList.subList(fromIndex, toIndex);
/*     */   }
/*     */   
/*     */   public boolean add(Object o) {
/* 233 */     return this.currentPageList.add(o);
/*     */   }
/*     */   
/*     */   public boolean remove(Object o) {
/* 237 */     return this.currentPageList.remove(o);
/*     */   }
/*     */   
/*     */   public boolean addAll(Collection c) {
/* 241 */     return this.currentPageList.addAll(c);
/*     */   }
/*     */   
/*     */   public boolean addAll(int index, Collection c) {
/* 245 */     return this.currentPageList.addAll(index, c);
/*     */   }
/*     */   
/*     */   public boolean removeAll(Collection c) {
/* 249 */     return this.currentPageList.removeAll(c);
/*     */   }
/*     */   
/*     */   public boolean retainAll(Collection c) {
/* 253 */     return this.currentPageList.retainAll(c);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 257 */     this.currentPageList.clear();
/*     */   }
/*     */   
/*     */   public Object set(int index, Object element) {
/* 261 */     return this.currentPageList.set(index, element);
/*     */   }
/*     */   
/*     */   public void add(int index, Object element) {
/* 265 */     this.currentPageList.add(index, element);
/*     */   }
/*     */   
/*     */   public Object remove(int index) {
/* 269 */     return this.currentPageList.remove(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPageIndex() {
/* 274 */     return this.index;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/statement/PaginatedDataList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */