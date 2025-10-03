/*     */ package com.ibatis.common.beans;
/*     */ 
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
/*     */ public class GenericProbe
/*     */   extends BaseProbe
/*     */ {
/*  19 */   private static final BaseProbe MAP_PROBE = new MapProbe();
/*  20 */   private static final BaseProbe BEAN_PROBE = new JavaBeanProbe();
/*  21 */   private static final BaseProbe DOM_PROBE = new DomProbe();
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
/*     */   public Object getObject(Object object, String name) {
/*  35 */     if (object instanceof java.util.Map)
/*  36 */       return MAP_PROBE.getObject(object, name); 
/*  37 */     if (object instanceof org.w3c.dom.Document) {
/*  38 */       return DOM_PROBE.getObject(object, name);
/*     */     }
/*  40 */     return BEAN_PROBE.getObject(object, name);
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
/*     */   public void setObject(Object object, String name, Object value) {
/*  53 */     if (object instanceof java.util.Map) {
/*  54 */       MAP_PROBE.setObject(object, name, value);
/*  55 */     } else if (object instanceof org.w3c.dom.Document) {
/*  56 */       DOM_PROBE.setObject(object, name, value);
/*     */     } else {
/*  58 */       BEAN_PROBE.setObject(object, name, value);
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
/*     */   public String[] getReadablePropertyNames(Object object) {
/*  70 */     if (object instanceof java.util.Map)
/*  71 */       return MAP_PROBE.getReadablePropertyNames(object); 
/*  72 */     if (object instanceof org.w3c.dom.Document) {
/*  73 */       return DOM_PROBE.getReadablePropertyNames(object);
/*     */     }
/*  75 */     return BEAN_PROBE.getReadablePropertyNames(object);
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
/*     */   public String[] getWriteablePropertyNames(Object object) {
/*  87 */     if (object instanceof java.util.Map)
/*  88 */       return MAP_PROBE.getWriteablePropertyNames(object); 
/*  89 */     if (object instanceof org.w3c.dom.Document) {
/*  90 */       return DOM_PROBE.getWriteablePropertyNames(object);
/*     */     }
/*  92 */     return BEAN_PROBE.getWriteablePropertyNames(object);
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
/*     */   public Class getPropertyTypeForSetter(Object object, String name) {
/* 106 */     if (object instanceof Class)
/* 107 */       return getClassPropertyTypeForSetter((Class)object, name); 
/* 108 */     if (object instanceof java.util.Map)
/* 109 */       return MAP_PROBE.getPropertyTypeForSetter(object, name); 
/* 110 */     if (object instanceof org.w3c.dom.Document) {
/* 111 */       return DOM_PROBE.getPropertyTypeForSetter(object, name);
/*     */     }
/* 113 */     return BEAN_PROBE.getPropertyTypeForSetter(object, name);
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
/*     */   public Class getPropertyTypeForGetter(Object object, String name) {
/* 126 */     if (object instanceof Class)
/* 127 */       return getClassPropertyTypeForGetter((Class)object, name); 
/* 128 */     if (object instanceof java.util.Map)
/* 129 */       return MAP_PROBE.getPropertyTypeForGetter(object, name); 
/* 130 */     if (object instanceof org.w3c.dom.Document) {
/* 131 */       return DOM_PROBE.getPropertyTypeForGetter(object, name);
/*     */     }
/* 133 */     return BEAN_PROBE.getPropertyTypeForGetter(object, name);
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
/*     */   public boolean hasWritableProperty(Object object, String propertyName) {
/* 146 */     if (object instanceof java.util.Map)
/* 147 */       return MAP_PROBE.hasWritableProperty(object, propertyName); 
/* 148 */     if (object instanceof org.w3c.dom.Document) {
/* 149 */       return DOM_PROBE.hasWritableProperty(object, propertyName);
/*     */     }
/* 151 */     return BEAN_PROBE.hasWritableProperty(object, propertyName);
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
/*     */   public boolean hasReadableProperty(Object object, String propertyName) {
/* 164 */     if (object instanceof java.util.Map)
/* 165 */       return MAP_PROBE.hasReadableProperty(object, propertyName); 
/* 166 */     if (object instanceof org.w3c.dom.Document) {
/* 167 */       return DOM_PROBE.hasReadableProperty(object, propertyName);
/*     */     }
/* 169 */     return BEAN_PROBE.hasReadableProperty(object, propertyName);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setProperty(Object object, String property, Object value) {
/* 174 */     if (object instanceof java.util.Map) {
/* 175 */       MAP_PROBE.setProperty(object, property, value);
/* 176 */     } else if (object instanceof org.w3c.dom.Document) {
/* 177 */       DOM_PROBE.setProperty(object, property, value);
/*     */     } else {
/* 179 */       BEAN_PROBE.setProperty(object, property, value);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected Object getProperty(Object object, String property) {
/* 184 */     if (object instanceof java.util.Map)
/* 185 */       return MAP_PROBE.getProperty(object, property); 
/* 186 */     if (object instanceof org.w3c.dom.Document) {
/* 187 */       return DOM_PROBE.getProperty(object, property);
/*     */     }
/* 189 */     return BEAN_PROBE.getProperty(object, property);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Class getClassPropertyTypeForSetter(Class type, String name) {
/* 195 */     if (name.indexOf('.') > -1) {
/* 196 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 197 */       while (parser.hasMoreTokens()) {
/* 198 */         name = parser.nextToken();
/* 199 */         type = ClassInfo.getInstance(type).getSetterType(name);
/*     */       } 
/*     */     } else {
/* 202 */       type = ClassInfo.getInstance(type).getSetterType(name);
/*     */     } 
/*     */     
/* 205 */     return type;
/*     */   }
/*     */ 
/*     */   
/*     */   private Class getClassPropertyTypeForGetter(Class type, String name) {
/* 210 */     if (name.indexOf('.') > -1) {
/* 211 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 212 */       while (parser.hasMoreTokens()) {
/* 213 */         name = parser.nextToken();
/* 214 */         type = ClassInfo.getInstance(type).getGetterType(name);
/*     */       } 
/*     */     } else {
/* 217 */       type = ClassInfo.getInstance(type).getGetterType(name);
/*     */     } 
/*     */     
/* 220 */     return type;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/GenericProbe.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */