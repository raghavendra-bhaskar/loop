/*     */ package com.ibatis.common.beans;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.Map;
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
/*     */ public class LegacyBeanProbe
/*     */   extends BaseProbe
/*     */ {
/*  22 */   private static final Object[] NO_ARGUMENTS = new Object[0];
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
/*  34 */     return ClassInfo.getInstance(object.getClass()).getReadablePropertyNames();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getWriteablePropertyNames(Object object) {
/*  44 */     return ClassInfo.getInstance(object.getClass()).getReadablePropertyNames();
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
/*  56 */     Class type = object.getClass();
/*     */     
/*  58 */     if (object instanceof Class) {
/*  59 */       type = getClassPropertyTypeForSetter((Class)object, name);
/*  60 */     } else if (object instanceof Map) {
/*  61 */       Map map = (Map)object;
/*  62 */       Object value = map.get(name);
/*  63 */       if (value == null) {
/*  64 */         type = Object.class;
/*     */       } else {
/*  66 */         type = value.getClass();
/*     */       }
/*     */     
/*  69 */     } else if (name.indexOf('.') > -1) {
/*  70 */       StringTokenizer parser = new StringTokenizer(name, ".");
/*  71 */       while (parser.hasMoreTokens()) {
/*  72 */         name = parser.nextToken();
/*  73 */         type = ClassInfo.getInstance(type).getSetterType(name);
/*     */       } 
/*     */     } else {
/*  76 */       type = ClassInfo.getInstance(type).getSetterType(name);
/*     */     } 
/*     */ 
/*     */     
/*  80 */     return type;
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
/*  91 */     Class type = object.getClass();
/*     */     
/*  93 */     if (object instanceof Class) {
/*  94 */       type = getClassPropertyTypeForGetter((Class)object, name);
/*  95 */     } else if (object instanceof Map) {
/*  96 */       Map map = (Map)object;
/*  97 */       Object value = map.get(name);
/*  98 */       if (value == null) {
/*  99 */         type = Object.class;
/*     */       } else {
/* 101 */         type = value.getClass();
/*     */       }
/*     */     
/* 104 */     } else if (name.indexOf('.') > -1) {
/* 105 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 106 */       while (parser.hasMoreTokens()) {
/* 107 */         name = parser.nextToken();
/* 108 */         type = ClassInfo.getInstance(type).getGetterType(name);
/*     */       } 
/*     */     } else {
/* 111 */       type = ClassInfo.getInstance(type).getGetterType(name);
/*     */     } 
/*     */ 
/*     */     
/* 115 */     return type;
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
/*     */   private Class getClassPropertyTypeForGetter(Class type, String name) {
/* 127 */     if (name.indexOf('.') > -1) {
/* 128 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 129 */       while (parser.hasMoreTokens()) {
/* 130 */         name = parser.nextToken();
/* 131 */         type = ClassInfo.getInstance(type).getGetterType(name);
/*     */       } 
/*     */     } else {
/* 134 */       type = ClassInfo.getInstance(type).getGetterType(name);
/*     */     } 
/*     */     
/* 137 */     return type;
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
/*     */   private Class getClassPropertyTypeForSetter(Class type, String name) {
/* 150 */     if (name.indexOf('.') > -1) {
/* 151 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 152 */       while (parser.hasMoreTokens()) {
/* 153 */         name = parser.nextToken();
/* 154 */         type = ClassInfo.getInstance(type).getSetterType(name);
/*     */       } 
/*     */     } else {
/* 157 */       type = ClassInfo.getInstance(type).getSetterType(name);
/*     */     } 
/*     */     
/* 160 */     return type;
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
/* 171 */     if (name.indexOf('.') > -1) {
/* 172 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 173 */       Object value = object;
/* 174 */       while (parser.hasMoreTokens()) {
/* 175 */         value = getProperty(value, parser.nextToken());
/*     */         
/* 177 */         if (value == null) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */       
/* 182 */       return value;
/*     */     } 
/* 184 */     return getProperty(object, name);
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
/* 196 */     if (name.indexOf('.') > -1) {
/* 197 */       StringTokenizer parser = new StringTokenizer(name, ".");
/* 198 */       String property = parser.nextToken();
/* 199 */       Object child = object;
/* 200 */       while (parser.hasMoreTokens()) {
/* 201 */         Class type = getPropertyTypeForSetter(child, property);
/* 202 */         Object parent = child;
/* 203 */         child = getProperty(parent, property);
/* 204 */         if (child == null) {
/*     */           try {
/* 206 */             child = type.newInstance();
/* 207 */             setObject(parent, property, child);
/* 208 */           } catch (Exception e) {
/* 209 */             throw new ProbeException("Cannot set value of property '" + name + "' because '" + property + "' is null and cannot be instantiated on instance of " + type.getName() + ". Cause:" + e.toString(), e);
/*     */           } 
/*     */         }
/* 212 */         property = parser.nextToken();
/*     */       } 
/* 214 */       setProperty(child, property, value);
/*     */     } else {
/* 216 */       setProperty(object, name, value);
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
/*     */   public boolean hasWritableProperty(Object object, String propertyName) {
/* 229 */     boolean hasProperty = false;
/* 230 */     if (object instanceof Map) {
/* 231 */       hasProperty = ((Map)object).containsKey(propertyName);
/*     */     }
/* 233 */     else if (propertyName.indexOf('.') > -1) {
/* 234 */       StringTokenizer parser = new StringTokenizer(propertyName, ".");
/* 235 */       Class type = object.getClass();
/* 236 */       while (parser.hasMoreTokens()) {
/* 237 */         propertyName = parser.nextToken();
/* 238 */         type = ClassInfo.getInstance(type).getGetterType(propertyName);
/* 239 */         hasProperty = ClassInfo.getInstance(type).hasWritableProperty(propertyName);
/*     */       } 
/*     */     } else {
/* 242 */       hasProperty = ClassInfo.getInstance(object.getClass()).hasWritableProperty(propertyName);
/*     */     } 
/*     */     
/* 245 */     return hasProperty;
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
/* 256 */     boolean hasProperty = false;
/* 257 */     if (object instanceof Map) {
/* 258 */       hasProperty = ((Map)object).containsKey(propertyName);
/*     */     }
/* 260 */     else if (propertyName.indexOf('.') > -1) {
/* 261 */       StringTokenizer parser = new StringTokenizer(propertyName, ".");
/* 262 */       Class type = object.getClass();
/* 263 */       while (parser.hasMoreTokens()) {
/* 264 */         propertyName = parser.nextToken();
/* 265 */         type = ClassInfo.getInstance(type).getGetterType(propertyName);
/* 266 */         hasProperty = ClassInfo.getInstance(type).hasReadableProperty(propertyName);
/*     */       } 
/*     */     } else {
/* 269 */       hasProperty = ClassInfo.getInstance(object.getClass()).hasReadableProperty(propertyName);
/*     */     } 
/*     */     
/* 272 */     return hasProperty;
/*     */   }
/*     */   
/*     */   protected Object getProperty(Object object, String name) {
/* 276 */     ClassInfo classCache = ClassInfo.getInstance(object.getClass());
/*     */     try {
/* 278 */       Object value = null;
/* 279 */       if (name.indexOf("[") > -1) {
/* 280 */         value = getIndexedProperty(object, name);
/*     */       }
/* 282 */       else if (object instanceof Map) {
/* 283 */         value = ((Map)object).get(name);
/*     */       } else {
/* 285 */         Method method = classCache.getGetter(name);
/* 286 */         if (method == null) {
/* 287 */           throw new NoSuchMethodException("No GET method for property " + name + " on instance of " + object.getClass().getName());
/*     */         }
/*     */         try {
/* 290 */           value = method.invoke(object, NO_ARGUMENTS);
/* 291 */         } catch (Throwable t) {
/* 292 */           throw ClassInfo.unwrapThrowable(t);
/*     */         } 
/*     */       } 
/*     */       
/* 296 */       return value;
/* 297 */     } catch (ProbeException e) {
/* 298 */       throw e;
/* 299 */     } catch (Throwable t) {
/* 300 */       if (object == null) {
/* 301 */         throw new ProbeException("Could not get property '" + name + "' from null reference.  Cause: " + t.toString(), t);
/*     */       }
/* 303 */       throw new ProbeException("Could not get property '" + name + "' from " + object.getClass().getName() + ".  Cause: " + t.toString(), t);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setProperty(Object object, String name, Object value) {
/* 309 */     ClassInfo classCache = ClassInfo.getInstance(object.getClass());
/*     */     try {
/* 311 */       if (name.indexOf("[") > -1) {
/* 312 */         setIndexedProperty(object, name, value);
/*     */       }
/* 314 */       else if (object instanceof Map) {
/* 315 */         ((Map)object).put(name, value);
/*     */       } else {
/* 317 */         Method method = classCache.getSetter(name);
/* 318 */         if (method == null) {
/* 319 */           throw new NoSuchMethodException("No SET method for property " + name + " on instance of " + object.getClass().getName());
/*     */         }
/* 321 */         Object[] params = new Object[1];
/* 322 */         params[0] = value;
/*     */         try {
/* 324 */           method.invoke(object, params);
/* 325 */         } catch (Throwable t) {
/* 326 */           throw ClassInfo.unwrapThrowable(t);
/*     */         }
/*     */       
/*     */       } 
/* 330 */     } catch (ProbeException e) {
/* 331 */       throw e;
/* 332 */     } catch (Throwable t) {
/* 333 */       if (object == null) {
/* 334 */         throw new ProbeException("Could not set property '" + name + "' for null reference.  Cause: " + t.toString(), t);
/*     */       }
/* 336 */       throw new ProbeException("Could not set property '" + name + "' for " + object.getClass().getName() + ".  Cause: " + t.toString(), t);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/LegacyBeanProbe.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */