/*     */ package org.apache.commons.lang.enum;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public abstract class Enum
/*     */   implements Comparable, Serializable
/*     */ {
/* 124 */   private static final Map EMPTY_MAP = Collections.unmodifiableMap(new HashMap());
/*     */ 
/*     */ 
/*     */   
/* 128 */   private static final Map cEnumClasses = new HashMap();
/*     */ 
/*     */   
/*     */   private final String iName;
/*     */ 
/*     */   
/*     */   private static class Entry
/*     */   {
/*     */     private Entry() {}
/*     */ 
/*     */     
/* 139 */     final Map map = new HashMap(50);
/*     */     
/* 141 */     final List list = new ArrayList(25);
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected Enum(String name) {
/* 158 */     if (name == null || name.length() == 0) {
/* 159 */       throw new IllegalArgumentException("The Enum name must not be empty");
/*     */     }
/* 161 */     this.iName = name;
/* 162 */     Entry entry = (Entry)cEnumClasses.get(getClass().getName());
/* 163 */     if (entry == null) {
/* 164 */       entry = new Entry();
/* 165 */       cEnumClasses.put(getClass().getName(), entry);
/*     */     } 
/* 167 */     if (entry.map.containsKey(name)) {
/* 168 */       throw new IllegalArgumentException("The Enum name must be unique, '" + name + "' has already been added");
/*     */     }
/* 170 */     entry.map.put(name, this);
/* 171 */     entry.list.add(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Object readResolve() {
/* 180 */     return getEnum(getClass(), getName());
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
/*     */   protected static Enum getEnum(Class enumClass, String name) {
/* 192 */     if (enumClass == null) {
/* 193 */       throw new IllegalArgumentException("The Enum Class must not be null");
/*     */     }
/* 195 */     Entry entry = (Entry)cEnumClasses.get(enumClass.getName());
/* 196 */     if (entry == null) {
/* 197 */       return null;
/*     */     }
/* 199 */     return (Enum)entry.map.get(name);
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
/*     */   protected static Map getEnumMap(Class enumClass) {
/* 212 */     if (enumClass == null) {
/* 213 */       throw new IllegalArgumentException("The Enum Class must not be null");
/*     */     }
/* 215 */     if (!Enum.class.isAssignableFrom(enumClass)) {
/* 216 */       throw new IllegalArgumentException("The Class must be a subclass of Enum");
/*     */     }
/* 218 */     Entry entry = (Entry)cEnumClasses.get(enumClass.getName());
/* 219 */     if (entry == null) {
/* 220 */       return EMPTY_MAP;
/*     */     }
/* 222 */     return Collections.unmodifiableMap(entry.map);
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
/*     */   protected static List getEnumList(Class enumClass) {
/* 236 */     if (enumClass == null) {
/* 237 */       throw new IllegalArgumentException("The Enum Class must not be null");
/*     */     }
/* 239 */     if (!Enum.class.isAssignableFrom(enumClass)) {
/* 240 */       throw new IllegalArgumentException("The Class must be a subclass of Enum");
/*     */     }
/* 242 */     Entry entry = (Entry)cEnumClasses.get(enumClass.getName());
/* 243 */     if (entry == null) {
/* 244 */       return Collections.EMPTY_LIST;
/*     */     }
/* 246 */     return Collections.unmodifiableList(entry.list);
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
/*     */   protected static Iterator iterator(Class enumClass) {
/* 260 */     return getEnumList(enumClass).iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getName() {
/* 269 */     return this.iName;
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
/*     */   public final boolean equals(Object other) {
/* 281 */     if (other == this)
/* 282 */       return true; 
/* 283 */     if (other == null)
/* 284 */       return false; 
/* 285 */     if (other.getClass() == getClass())
/*     */     {
/* 287 */       return this.iName.equals(((Enum)other).iName); } 
/* 288 */     if (other.getClass().getName().equals(getClass().getName())) {
/*     */ 
/*     */       
/*     */       try { 
/* 292 */         return this.iName.equals(((Enum)other).iName);
/*     */         
/*     */          }
/*     */       
/* 296 */       catch (ClassCastException ex) { try {
/* 297 */           Method mth = other.getClass().getMethod("getName", null);
/* 298 */           String name = (String)mth.invoke(other, null);
/* 299 */           return this.iName.equals(name);
/* 300 */         } catch (NoSuchMethodException ex2) {
/*     */         
/* 302 */         } catch (IllegalAccessException ex2) {
/*     */         
/* 304 */         } catch (InvocationTargetException ex2) {}
/*     */ 
/*     */         
/* 307 */         return false; }
/*     */     
/*     */     }
/* 310 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int hashCode() {
/* 320 */     return 7 + this.iName.hashCode();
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
/*     */   public int compareTo(Object other) {
/* 334 */     return this.iName.compareTo(((Enum)other).iName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 345 */     String shortName = getClass().getName();
/* 346 */     int pos = shortName.lastIndexOf('.');
/* 347 */     if (pos != -1) {
/* 348 */       shortName = shortName.substring(pos + 1);
/*     */     }
/* 350 */     return shortName + "[" + getName() + "]";
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/enum/Enum.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */