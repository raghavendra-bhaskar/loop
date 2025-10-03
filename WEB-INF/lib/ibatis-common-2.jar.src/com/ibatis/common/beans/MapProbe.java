/*     */ package com.ibatis.common.beans;
/*     */ 
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.StringTokenizer;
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
/*     */ public class MapProbe
/*     */   extends BaseProbe
/*     */   implements Probe
/*     */ {
/*  22 */   private static final BaseProbe PROBE = new GenericProbe();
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
/*     */   public String[] getReadablePropertyNames(Object object) {
/*  34 */     Set keySet = ((Map)object).keySet();
/*  35 */     return (String[])keySet.toArray((Object[])new String[keySet.size()]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getWriteablePropertyNames(Object object) {
/*  45 */     Set keySet = ((Map)object).keySet();
/*  46 */     return (String[])keySet.toArray((Object[])new String[keySet.size()]);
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
/*     */   public Class getPropertyTypeForSetter(Object object, String name) {
/*  58 */     Class type = object.getClass();
/*     */     
/*  60 */     Map map = (Map)object;
/*  61 */     Object value = map.get(name);
/*  62 */     if (value == null) {
/*  63 */       type = Object.class;
/*     */     } else {
/*  65 */       type = value.getClass();
/*     */     } 
/*     */     
/*  68 */     return type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Class getPropertyTypeForGetter(Object object, String name) {
/*  79 */     Class type = object.getClass();
/*     */     
/*  81 */     Map map = (Map)object;
/*  82 */     Object value = map.get(name);
/*  83 */     if (value == null) {
/*  84 */       type = Object.class;
/*     */     } else {
/*  86 */       type = value.getClass();
/*     */     } 
/*     */     
/*  89 */     return type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasWritableProperty(Object object, String propertyName) {
/* 100 */     return ((Map)object).containsKey(propertyName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasReadableProperty(Object object, String propertyName) {
/* 111 */     return ((Map)object).containsKey(propertyName);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Object getProperty(Object object, String name) {
/* 116 */     return ((Map)object).get(name);
/*     */   }
/*     */   
/*     */   protected void setProperty(Object object, String name, Object value) {
/* 120 */     ((Map)object).put(name, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObject(Object object, String name) {
/* 131 */     if (name.indexOf('.') > -1) {
/* 132 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 133 */       Object value = object;
/* 134 */       while (parser.hasMoreTokens()) {
/* 135 */         value = PROBE.getProperty(value, parser.nextToken());
/* 136 */         if (value == null) {
/*     */           break;
/*     */         }
/*     */       } 
/* 140 */       return value;
/* 141 */     }  if (name.indexOf('[') > -1) {
/* 142 */       return getIndexedProperty(object, name);
/*     */     }
/* 144 */     return getProperty(object, name);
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
/*     */   public void setObject(Object object, String name, Object value) {
/* 156 */     if (name.indexOf('.') > -1) {
/* 157 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 158 */       String property = parser.nextToken();
/* 159 */       Object child = object;
/* 160 */       while (parser.hasMoreTokens()) {
/* 161 */         Class type = getPropertyTypeForSetter(child, property);
/* 162 */         Object parent = child;
/* 163 */         child = getProperty(parent, property);
/* 164 */         if (child == null) {
/*     */           try {
/* 166 */             child = type.newInstance();
/* 167 */             PROBE.setObject(parent, property, child);
/* 168 */           } catch (Exception e) {
/* 169 */             throw new ProbeException("Cannot set value of property '" + name + "' because '" + property + "' is null and cannot be instantiated on instance of " + type.getName() + ". Cause:" + e.toString(), e);
/*     */           } 
/*     */         }
/* 172 */         property = parser.nextToken();
/*     */       } 
/* 174 */       setProperty(child, property, value);
/* 175 */     } else if (name.indexOf('.') > -1) {
/* 176 */       setIndexedProperty(object, name, value);
/*     */     } else {
/* 178 */       setProperty(object, name, value);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/MapProbe.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */