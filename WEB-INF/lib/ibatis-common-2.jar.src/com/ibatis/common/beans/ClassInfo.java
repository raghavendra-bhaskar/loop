/*     */ package com.ibatis.common.beans;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.UndeclaredThrowableException;
/*     */ import java.math.BigInteger;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Hashtable;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.TreeMap;
/*     */ import java.util.TreeSet;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class ClassInfo {
/*  20 */   private static final String[] EMPTY_STRING_ARRAY = new String[0];
/*  21 */   private static final Set SIMPLE_TYPE_SET = new HashSet();
/*  22 */   private static final Map CLASS_INFO_MAP = Collections.synchronizedMap(new HashMap());
/*     */   
/*     */   private String className;
/*  25 */   private String[] readablePropertyNames = EMPTY_STRING_ARRAY;
/*  26 */   private String[] writeablePropertyNames = EMPTY_STRING_ARRAY;
/*  27 */   private HashMap setMethods = new HashMap();
/*  28 */   private HashMap getMethods = new HashMap();
/*  29 */   private HashMap setTypes = new HashMap();
/*  30 */   private HashMap getTypes = new HashMap();
/*     */   
/*     */   static {
/*  33 */     SIMPLE_TYPE_SET.add(String.class);
/*  34 */     SIMPLE_TYPE_SET.add(Byte.class);
/*  35 */     SIMPLE_TYPE_SET.add(Short.class);
/*  36 */     SIMPLE_TYPE_SET.add(Character.class);
/*  37 */     SIMPLE_TYPE_SET.add(Integer.class);
/*  38 */     SIMPLE_TYPE_SET.add(Long.class);
/*  39 */     SIMPLE_TYPE_SET.add(Float.class);
/*  40 */     SIMPLE_TYPE_SET.add(Double.class);
/*  41 */     SIMPLE_TYPE_SET.add(Boolean.class);
/*  42 */     SIMPLE_TYPE_SET.add(Date.class);
/*  43 */     SIMPLE_TYPE_SET.add(Class.class);
/*  44 */     SIMPLE_TYPE_SET.add(BigInteger.class);
/*  45 */     SIMPLE_TYPE_SET.add(Collection.class);
/*  46 */     SIMPLE_TYPE_SET.add(HashMap.class);
/*  47 */     SIMPLE_TYPE_SET.add(TreeMap.class);
/*  48 */     SIMPLE_TYPE_SET.add(ArrayList.class);
/*  49 */     SIMPLE_TYPE_SET.add(LinkedList.class);
/*  50 */     SIMPLE_TYPE_SET.add(HashSet.class);
/*  51 */     SIMPLE_TYPE_SET.add(TreeSet.class);
/*  52 */     SIMPLE_TYPE_SET.add(Vector.class);
/*  53 */     SIMPLE_TYPE_SET.add(Hashtable.class);
/*  54 */     SIMPLE_TYPE_SET.add(Enumeration.class);
/*     */   }
/*     */   
/*     */   private ClassInfo(Class clazz) {
/*  58 */     this.className = clazz.getName();
/*  59 */     addMethods(clazz);
/*  60 */     Class superClass = clazz.getSuperclass();
/*  61 */     while (superClass != null) {
/*  62 */       addMethods(superClass);
/*  63 */       superClass = superClass.getSuperclass();
/*     */     } 
/*  65 */     this.readablePropertyNames = (String[])this.getMethods.keySet().toArray((Object[])new String[this.getMethods.keySet().size()]);
/*  66 */     this.writeablePropertyNames = (String[])this.setMethods.keySet().toArray((Object[])new String[this.setMethods.keySet().size()]);
/*     */   }
/*     */   
/*     */   private void addMethods(Class cls) {
/*  70 */     Method[] methods = cls.getMethods();
/*  71 */     for (int i = 0; i < methods.length; i++) {
/*  72 */       String name = methods[i].getName();
/*  73 */       if (name.startsWith("set") && name.length() > 3) {
/*  74 */         if ((methods[i].getParameterTypes()).length == 1) {
/*  75 */           name = dropCase(name);
/*  76 */           this.setMethods.put(name, methods[i]);
/*  77 */           this.setTypes.put(name, methods[i].getParameterTypes()[0]);
/*     */         } 
/*  79 */       } else if (name.startsWith("get") && name.length() > 3) {
/*  80 */         if ((methods[i].getParameterTypes()).length == 0) {
/*  81 */           name = dropCase(name);
/*  82 */           this.getMethods.put(name, methods[i]);
/*  83 */           this.getTypes.put(name, methods[i].getReturnType());
/*     */         } 
/*  85 */       } else if (name.startsWith("is") && name.length() > 2 && (
/*  86 */         methods[i].getParameterTypes()).length == 0) {
/*  87 */         name = dropCase(name);
/*  88 */         this.getMethods.put(name, methods[i]);
/*  89 */         this.getTypes.put(name, methods[i].getReturnType());
/*     */       } 
/*     */       
/*  92 */       name = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String dropCase(String name) {
/*  97 */     if (name.startsWith("is")) {
/*  98 */       name = name.substring(2);
/*  99 */     } else if (name.startsWith("get") || name.startsWith("set")) {
/* 100 */       name = name.substring(3);
/*     */     } else {
/* 102 */       throw new ProbeException("Error parsing property name '" + name + "'.  Didn't start with 'is', 'get' or 'set'.");
/*     */     } 
/*     */     
/* 105 */     if (name.length() == 1 || (name.length() > 1 && !Character.isUpperCase(name.charAt(1)))) {
/* 106 */       name = name.substring(0, 1).toLowerCase() + name.substring(1);
/*     */     }
/*     */     
/* 109 */     return name;
/*     */   }
/*     */   
/*     */   public static void main(String[] args) {
/* 113 */     System.out.println(dropCase("getFoo"));
/* 114 */     System.out.println(dropCase("getFOO"));
/* 115 */     System.out.println(dropCase("getF"));
/* 116 */     System.out.println(dropCase("setFoo"));
/* 117 */     System.out.println(dropCase("setFOO"));
/* 118 */     System.out.println(dropCase("setF"));
/* 119 */     System.out.println(dropCase("isFoo"));
/* 120 */     System.out.println(dropCase("isFOO"));
/* 121 */     System.out.println(dropCase("isF"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClassName() {
/* 128 */     return this.className;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method getSetter(String propertyName) {
/* 136 */     Method method = (Method)this.setMethods.get(propertyName);
/* 137 */     if (method == null) {
/* 138 */       throw new ProbeException("There is no WRITEABLE property named '" + propertyName + "' in class '" + this.className + "'");
/*     */     }
/* 140 */     return method;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method getGetter(String propertyName) {
/* 148 */     Method method = (Method)this.getMethods.get(propertyName);
/* 149 */     if (method == null) {
/* 150 */       throw new ProbeException("There is no READABLE property named '" + propertyName + "' in class '" + this.className + "'");
/*     */     }
/* 152 */     return method;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Class getSetterType(String propertyName) {
/* 160 */     Class clazz = (Class)this.setTypes.get(propertyName);
/* 161 */     if (clazz == null) {
/* 162 */       throw new ProbeException("There is no WRITEABLE property named '" + propertyName + "' in class '" + this.className + "'");
/*     */     }
/* 164 */     return clazz;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Class getGetterType(String propertyName) {
/* 172 */     Class clazz = (Class)this.getTypes.get(propertyName);
/* 173 */     if (clazz == null) {
/* 174 */       throw new ProbeException("There is no READABLE property named '" + propertyName + "' in class '" + this.className + "'");
/*     */     }
/* 176 */     return clazz;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getReadablePropertyNames() {
/* 183 */     return this.readablePropertyNames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getWriteablePropertyNames() {
/* 190 */     return this.writeablePropertyNames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasWritableProperty(String propertyName) {
/* 198 */     return this.setMethods.keySet().contains(propertyName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasReadableProperty(String propertyName) {
/* 206 */     return this.getMethods.keySet().contains(propertyName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isKnownType(Class clazz) {
/* 214 */     if (SIMPLE_TYPE_SET.contains(clazz))
/* 215 */       return true; 
/* 216 */     if (Collection.class.isAssignableFrom(clazz))
/* 217 */       return true; 
/* 218 */     if (Map.class.isAssignableFrom(clazz))
/* 219 */       return true; 
/* 220 */     if (List.class.isAssignableFrom(clazz))
/* 221 */       return true; 
/* 222 */     if (Set.class.isAssignableFrom(clazz))
/* 223 */       return true; 
/* 224 */     if (Iterator.class.isAssignableFrom(clazz)) {
/* 225 */       return true;
/*     */     }
/* 227 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ClassInfo getInstance(Class clazz) {
/* 238 */     synchronized (clazz) {
/* 239 */       ClassInfo cache = (ClassInfo)CLASS_INFO_MAP.get(clazz);
/* 240 */       if (cache == null) {
/* 241 */         cache = new ClassInfo(clazz);
/* 242 */         CLASS_INFO_MAP.put(clazz, cache);
/*     */       } 
/* 244 */       return cache;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Throwable unwrapThrowable(Throwable t) {
/* 253 */     Throwable t2 = t;
/*     */     while (true) {
/* 255 */       while (t2 instanceof InvocationTargetException)
/* 256 */         t2 = ((InvocationTargetException)t).getTargetException(); 
/* 257 */       if (t instanceof UndeclaredThrowableException) {
/* 258 */         t2 = ((UndeclaredThrowableException)t).getUndeclaredThrowable(); continue;
/*     */       }  break;
/* 260 */     }  return t2;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/ClassInfo.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */