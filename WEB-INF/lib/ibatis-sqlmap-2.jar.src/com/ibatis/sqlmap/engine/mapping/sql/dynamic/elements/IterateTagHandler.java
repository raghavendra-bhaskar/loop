/*     */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*     */ 
/*     */ import com.ibatis.common.beans.Probe;
/*     */ import com.ibatis.common.beans.ProbeFactory;
/*     */ import com.ibatis.sqlmap.client.SqlMapException;
/*     */ import java.lang.reflect.Array;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class IterateTagHandler
/*     */   extends BaseTagHandler
/*     */ {
/*  17 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*     */   
/*     */   public int doStartFragment(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/*  20 */     IterateContext iterate = (IterateContext)ctx.getAttribute(tag);
/*  21 */     if (iterate == null) {
/*     */       Object collection;
/*  23 */       String prop = tag.getPropertyAttr();
/*  24 */       if (prop != null) {
/*  25 */         collection = PROBE.getObject(parameterObject, prop);
/*     */       } else {
/*  27 */         collection = parameterObject;
/*     */       } 
/*  29 */       iterate = new IterateContext(this, collection);
/*  30 */       ctx.setAttribute(tag, iterate);
/*     */     } 
/*  32 */     if (iterate != null && iterate.hasNext()) {
/*  33 */       return 1;
/*     */     }
/*  35 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int doEndFragment(SqlTagContext ctx, SqlTag tag, Object parameterObject, StringBuffer bodyContent) {
/*  40 */     IterateContext iterate = (IterateContext)ctx.getAttribute(tag);
/*     */     
/*  42 */     if (iterate.hasNext()) {
/*  43 */       iterate.next();
/*     */       
/*  45 */       String propName = tag.getPropertyAttr();
/*  46 */       if (propName == null) {
/*  47 */         propName = "";
/*     */       }
/*     */       
/*  50 */       String find = propName + "[]";
/*  51 */       String replace = propName + "[" + iterate.getIndex() + "]";
/*  52 */       replace(bodyContent, find, replace);
/*     */       
/*  54 */       if (iterate.isFirst()) {
/*  55 */         String open = tag.getOpenAttr();
/*  56 */         if (open != null) {
/*  57 */           bodyContent.insert(0, open);
/*     */         }
/*     */       } 
/*  60 */       if (!iterate.isLast()) {
/*  61 */         String conj = tag.getConjunctionAttr();
/*  62 */         if (conj != null) {
/*  63 */           bodyContent.append(conj);
/*     */         }
/*     */       } 
/*     */       
/*  67 */       if (iterate.isLast()) {
/*  68 */         String close = tag.getCloseAttr();
/*  69 */         if (close != null) {
/*  70 */           bodyContent.append(close);
/*     */         }
/*     */       } 
/*     */       
/*  74 */       return 2;
/*     */     } 
/*  76 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void doPrepend(SqlTagContext ctx, SqlTag tag, Object parameterObject, StringBuffer bodyContent) {
/*  81 */     IterateContext iterate = (IterateContext)ctx.getAttribute(tag);
/*  82 */     if (iterate.isFirst()) {
/*  83 */       super.doPrepend(ctx, tag, parameterObject, bodyContent);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void replace(StringBuffer buffer, String find, String replace) {
/*  88 */     int pos = buffer.toString().indexOf(find);
/*  89 */     int len = find.length();
/*  90 */     while (pos > -1) {
/*  91 */       buffer.replace(pos, pos + len, replace);
/*  92 */       pos = buffer.toString().indexOf(find);
/*     */     } 
/*     */   }
/*     */   
/*     */   private class IterateContext
/*     */     implements Iterator {
/*     */     private Iterator iterator;
/*     */     
/*     */     public IterateContext(IterateTagHandler this$0, Object collection) {
/* 101 */       this.this$0 = this$0; this.index = -1;
/* 102 */       if (collection instanceof Collection) {
/* 103 */         this.iterator = ((Collection)collection).iterator();
/* 104 */       } else if (collection instanceof Iterator) {
/* 105 */         this.iterator = (Iterator)collection;
/* 106 */       } else if (collection.getClass().isArray()) {
/* 107 */         List list = this$0.arrayToList(collection);
/* 108 */         this.iterator = list.iterator();
/*     */       } else {
/* 110 */         throw new SqlMapException("ParameterObject or property was not a Collection, Array or Iterator.");
/*     */       } 
/*     */     }
/*     */     private int index; private final IterateTagHandler this$0;
/*     */     public boolean hasNext() {
/* 115 */       return (this.iterator != null && this.iterator.hasNext());
/*     */     }
/*     */     
/*     */     public Object next() {
/* 119 */       this.index++;
/* 120 */       return this.iterator.next();
/*     */     }
/*     */     
/*     */     public void remove() {
/* 124 */       this.iterator.remove();
/*     */     }
/*     */     
/*     */     public int getIndex() {
/* 128 */       return this.index;
/*     */     }
/*     */     
/*     */     public boolean isFirst() {
/* 132 */       return (this.index == 0);
/*     */     }
/*     */     
/*     */     public boolean isLast() {
/* 136 */       return (this.iterator != null && !this.iterator.hasNext());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPostParseRequired() {
/* 142 */     return true;
/*     */   }
/*     */   
/*     */   private List arrayToList(Object array) {
/* 146 */     List list = null;
/* 147 */     if (array instanceof Object[]) {
/* 148 */       list = Arrays.asList((Object[])array);
/*     */     } else {
/* 150 */       list = new ArrayList();
/* 151 */       for (int i = 0, n = Array.getLength(array); i < n; i++) {
/* 152 */         list.add(Array.get(array, i));
/*     */       }
/*     */     } 
/* 155 */     return list;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/IterateTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */