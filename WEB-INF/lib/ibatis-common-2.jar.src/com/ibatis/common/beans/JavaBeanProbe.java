/*     */ package com.ibatis.common.beans;
/*     */ 
/*     */ import java.lang.reflect.Method;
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
/*     */ 
/*     */ public class JavaBeanProbe
/*     */   extends BaseProbe
/*     */ {
/*  21 */   private static final Object[] NO_ARGUMENTS = new Object[0];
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
/*  33 */     return ClassInfo.getInstance(object.getClass()).getReadablePropertyNames();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getWriteablePropertyNames(Object object) {
/*  43 */     return ClassInfo.getInstance(object.getClass()).getReadablePropertyNames();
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
/*  55 */     Class type = object.getClass();
/*     */     
/*  57 */     if (name.indexOf('.') > -1) {
/*  58 */       StringTokenizer parser = new StringTokenizer(name, ".");
/*  59 */       while (parser.hasMoreTokens()) {
/*  60 */         name = parser.nextToken();
/*  61 */         type = ClassInfo.getInstance(type).getSetterType(name);
/*     */       } 
/*     */     } else {
/*  64 */       type = ClassInfo.getInstance(type).getSetterType(name);
/*     */     } 
/*     */     
/*  67 */     return type;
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
/*     */   public static Class getPropertyTypeForSetter(Class type, String name) {
/*  80 */     if (name.indexOf('.') > -1) {
/*  81 */       StringTokenizer parser = new StringTokenizer(name, ".");
/*  82 */       while (parser.hasMoreTokens()) {
/*  83 */         name = parser.nextToken();
/*  84 */         type = ClassInfo.getInstance(type).getSetterType(name);
/*     */       } 
/*     */     } else {
/*  87 */       type = ClassInfo.getInstance(type).getSetterType(name);
/*     */     } 
/*     */     
/*  90 */     return type;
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
/* 101 */     Class type = object.getClass();
/*     */     
/* 103 */     if (name.indexOf('.') > -1) {
/* 104 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 105 */       while (parser.hasMoreTokens()) {
/* 106 */         name = parser.nextToken();
/* 107 */         type = ClassInfo.getInstance(type).getGetterType(name);
/*     */       } 
/*     */     } else {
/* 110 */       type = ClassInfo.getInstance(type).getGetterType(name);
/*     */     } 
/*     */     
/* 113 */     return type;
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
/*     */   public static Class getPropertyTypeForGetter(Class type, String name) {
/* 125 */     if (name.indexOf('.') > -1) {
/* 126 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 127 */       while (parser.hasMoreTokens()) {
/* 128 */         name = parser.nextToken();
/* 129 */         type = ClassInfo.getInstance(type).getGetterType(name);
/*     */       } 
/*     */     } else {
/* 132 */       type = ClassInfo.getInstance(type).getGetterType(name);
/*     */     } 
/*     */     
/* 135 */     return type;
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
/* 146 */     boolean hasProperty = false;
/* 147 */     if (propertyName.indexOf('.') > -1) {
/* 148 */       StringTokenizer parser = new StringTokenizer(propertyName, ".");
/* 149 */       Class type = object.getClass();
/* 150 */       while (parser.hasMoreTokens()) {
/* 151 */         propertyName = parser.nextToken();
/* 152 */         type = ClassInfo.getInstance(type).getGetterType(propertyName);
/* 153 */         hasProperty = ClassInfo.getInstance(type).hasWritableProperty(propertyName);
/*     */       } 
/*     */     } else {
/* 156 */       hasProperty = ClassInfo.getInstance(object.getClass()).hasWritableProperty(propertyName);
/*     */     } 
/* 158 */     return hasProperty;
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
/* 169 */     boolean hasProperty = false;
/* 170 */     if (propertyName.indexOf('.') > -1) {
/* 171 */       StringTokenizer parser = new StringTokenizer(propertyName, ".");
/* 172 */       Class type = object.getClass();
/* 173 */       while (parser.hasMoreTokens()) {
/* 174 */         propertyName = parser.nextToken();
/* 175 */         type = ClassInfo.getInstance(type).getGetterType(propertyName);
/* 176 */         hasProperty = ClassInfo.getInstance(type).hasReadableProperty(propertyName);
/*     */       } 
/*     */     } else {
/* 179 */       hasProperty = ClassInfo.getInstance(object.getClass()).hasReadableProperty(propertyName);
/*     */     } 
/* 181 */     return hasProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObject(Object object, String name, Object value) {
/* 192 */     if (name.indexOf('.') > -1) {
/* 193 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 194 */       String property = parser.nextToken();
/* 195 */       Object child = object;
/* 196 */       while (parser.hasMoreTokens()) {
/* 197 */         Class type = getPropertyTypeForSetter(child, property);
/* 198 */         Object parent = child;
/* 199 */         child = getProperty(parent, property);
/* 200 */         if (child == null) {
/*     */           try {
/* 202 */             child = type.newInstance();
/* 203 */             setObject(parent, property, child);
/* 204 */           } catch (Exception e) {
/* 205 */             throw new ProbeException("Cannot set value of property '" + name + "' because '" + property + "' is null and cannot be instantiated on instance of " + type.getName() + ". Cause:" + e.toString(), e);
/*     */           } 
/*     */         }
/* 208 */         property = parser.nextToken();
/*     */       } 
/* 210 */       setProperty(child, property, value);
/*     */     } else {
/* 212 */       setProperty(object, name, value);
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
/*     */   public Object getObject(Object object, String name) {
/* 224 */     if (name.indexOf('.') > -1) {
/* 225 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 226 */       Object value = object;
/* 227 */       while (parser.hasMoreTokens()) {
/* 228 */         value = getProperty(value, parser.nextToken());
/* 229 */         if (value == null) {
/*     */           break;
/*     */         }
/*     */       } 
/* 233 */       return value;
/*     */     } 
/* 235 */     return getProperty(object, name);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Object getProperty(Object object, String name) {
/* 240 */     ClassInfo classCache = ClassInfo.getInstance(object.getClass());
/*     */     try {
/* 242 */       Object value = null;
/* 243 */       if (name.indexOf("[") > -1) {
/* 244 */         value = getIndexedProperty(object, name);
/*     */       } else {
/* 246 */         Method method = classCache.getGetter(name);
/* 247 */         if (method == null) {
/* 248 */           throw new NoSuchMethodException("No GET method for property " + name + " on instance of " + object.getClass().getName());
/*     */         }
/*     */         try {
/* 251 */           value = method.invoke(object, NO_ARGUMENTS);
/* 252 */         } catch (Throwable t) {
/* 253 */           throw ClassInfo.unwrapThrowable(t);
/*     */         } 
/*     */       } 
/* 256 */       return value;
/* 257 */     } catch (ProbeException e) {
/* 258 */       throw e;
/* 259 */     } catch (Throwable t) {
/* 260 */       if (object == null) {
/* 261 */         throw new ProbeException("Could not get property '" + name + "' from null reference.  Cause: " + t.toString(), t);
/*     */       }
/* 263 */       throw new ProbeException("Could not get property '" + name + "' from " + object.getClass().getName() + ".  Cause: " + t.toString(), t);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setProperty(Object object, String name, Object value) {
/* 269 */     ClassInfo classCache = ClassInfo.getInstance(object.getClass());
/*     */     try {
/* 271 */       if (name.indexOf("[") > -1) {
/* 272 */         setIndexedProperty(object, name, value);
/*     */       } else {
/* 274 */         Method method = classCache.getSetter(name);
/* 275 */         if (method == null) {
/* 276 */           throw new NoSuchMethodException("No SET method for property " + name + " on instance of " + object.getClass().getName());
/*     */         }
/* 278 */         Object[] params = new Object[1];
/* 279 */         params[0] = value;
/*     */         try {
/* 281 */           method.invoke(object, params);
/* 282 */         } catch (Throwable t) {
/* 283 */           throw ClassInfo.unwrapThrowable(t);
/*     */         } 
/*     */       } 
/* 286 */     } catch (ProbeException e) {
/* 287 */       throw e;
/* 288 */     } catch (Throwable t) {
/* 289 */       if (object == null) {
/* 290 */         throw new ProbeException("Could not set property '" + name + "' for null reference.  Cause: " + t.toString(), t);
/*     */       }
/* 292 */       throw new ProbeException("Could not set property '" + name + "' for " + object.getClass().getName() + ".  Cause: " + t.toString(), t);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/JavaBeanProbe.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */