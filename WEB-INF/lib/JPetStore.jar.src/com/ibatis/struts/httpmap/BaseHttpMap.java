/*    */ package com.ibatis.struts.httpmap;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import java.util.Enumeration;
/*    */ import java.util.HashSet;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ 
/*    */ public abstract class BaseHttpMap implements Map {
/*    */   public int size() {
/* 14 */     return keySet().size();
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 18 */     return (keySet().size() == 0);
/*    */   }
/*    */   
/*    */   public boolean containsKey(Object key) {
/* 22 */     return keySet().contains(key);
/*    */   }
/*    */   
/*    */   public boolean containsValue(Object value) {
/* 26 */     return values().contains(value);
/*    */   }
/*    */   
/*    */   public Object get(Object key) {
/* 30 */     return getValue(key);
/*    */   }
/*    */   
/*    */   public Object put(Object key, Object value) {
/* 34 */     Object old = getValue(key);
/* 35 */     putValue(key, value);
/* 36 */     return old;
/*    */   }
/*    */   
/*    */   public Object remove(Object key) {
/* 40 */     Object old = getValue(key);
/* 41 */     removeValue(key);
/* 42 */     return old;
/*    */   }
/*    */   
/*    */   public void putAll(Map map) {
/* 46 */     Iterator i = map.keySet().iterator();
/* 47 */     while (i.hasNext()) {
/* 48 */       Object key = i.next();
/* 49 */       putValue(key, map.get(key));
/*    */     } 
/*    */   }
/*    */   
/*    */   public void clear() {
/* 54 */     Iterator i = keySet().iterator();
/* 55 */     while (i.hasNext()) {
/* 56 */       removeValue(i.next());
/*    */     }
/*    */   }
/*    */   
/*    */   public Set keySet() {
/* 61 */     Set keySet = new HashSet();
/* 62 */     Enumeration enum = getNames();
/* 63 */     while (enum.hasMoreElements()) {
/* 64 */       keySet.add(enum.nextElement());
/*    */     }
/* 66 */     return keySet;
/*    */   }
/*    */   
/*    */   public Collection values() {
/* 70 */     List list = new ArrayList();
/* 71 */     Enumeration enum = getNames();
/* 72 */     while (enum.hasMoreElements()) {
/* 73 */       list.add(getValue(enum.nextElement()));
/*    */     }
/* 75 */     return list;
/*    */   }
/*    */   
/*    */   public Set entrySet() {
/* 79 */     return new HashSet();
/*    */   }
/*    */   
/*    */   protected abstract Enumeration getNames();
/*    */   
/*    */   protected abstract Object getValue(Object paramObject);
/*    */   
/*    */   protected abstract void putValue(Object paramObject1, Object paramObject2);
/*    */   
/*    */   protected abstract void removeValue(Object paramObject);
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/struts/httpmap/BaseHttpMap.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */