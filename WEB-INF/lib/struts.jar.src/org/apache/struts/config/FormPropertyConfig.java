/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.lang.reflect.Array;
/*     */ import org.apache.commons.beanutils.ConvertUtils;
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
/*     */ public class FormPropertyConfig
/*     */   implements Serializable
/*     */ {
/*     */   public FormPropertyConfig() {}
/*     */   
/*     */   public FormPropertyConfig(String name, String type, String initial) {
/* 106 */     this(name, type, initial, 0);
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
/*     */   
/*     */   public FormPropertyConfig(String name, String type, String initial, int size) {
/* 124 */     setName(name);
/* 125 */     setType(type);
/* 126 */     setInitial(initial);
/* 127 */     setSize(size);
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
/*     */   protected boolean configured = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 147 */   protected String initial = null;
/*     */   
/*     */   public String getInitial() {
/* 150 */     return this.initial;
/*     */   }
/*     */   
/*     */   public void setInitial(String initial) {
/* 154 */     if (this.configured) {
/* 155 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 157 */     this.initial = initial;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 167 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 171 */     if (this.configured) {
/* 172 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 174 */     this.name = name;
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
/* 185 */   protected int size = 0;
/*     */   
/*     */   public int getSize() {
/* 188 */     return this.size;
/*     */   }
/*     */   
/*     */   public void setSize(int size) {
/* 192 */     if (this.configured) {
/* 193 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 195 */     if (size < 0) {
/* 196 */       throw new IllegalArgumentException("size < 0");
/*     */     }
/* 198 */     this.size = size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 208 */   protected String type = null;
/*     */   
/*     */   public String getType() {
/* 211 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 215 */     if (this.configured) {
/* 216 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 218 */     this.type = type;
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
/*     */   public Class getTypeClass() {
/* 230 */     String baseType = getType();
/* 231 */     boolean indexed = false;
/* 232 */     if (baseType.endsWith("[]")) {
/* 233 */       baseType = baseType.substring(0, baseType.length() - 2);
/* 234 */       indexed = true;
/*     */     } 
/*     */ 
/*     */     
/* 238 */     Class baseClass = null;
/* 239 */     if ("boolean".equals(baseType)) {
/* 240 */       baseClass = boolean.class;
/* 241 */     } else if ("byte".equals(baseType)) {
/* 242 */       Class clazz = byte.class;
/* 243 */     } else if ("char".equals(baseType)) {
/* 244 */       Class clazz = char.class;
/* 245 */     } else if ("double".equals(baseType)) {
/* 246 */       Class clazz = double.class;
/* 247 */     } else if ("float".equals(baseType)) {
/* 248 */       Class clazz = float.class;
/* 249 */     } else if ("int".equals(baseType)) {
/* 250 */       Class clazz = int.class;
/* 251 */     } else if ("long".equals(baseType)) {
/* 252 */       Class clazz = long.class;
/* 253 */     } else if ("short".equals(baseType)) {
/* 254 */       Class clazz = short.class;
/*     */     } else {
/* 256 */       ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
/*     */       
/* 258 */       if (classLoader == null) {
/* 259 */         classLoader = getClass().getClassLoader();
/*     */       }
/*     */       try {
/* 262 */         baseClass = (Class)classLoader.loadClass(baseType);
/*     */       } catch (Throwable t) {
/* 264 */         baseClass = null;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 269 */     if (indexed) {
/* 270 */       return Array.newInstance(baseClass, 0).getClass();
/*     */     }
/* 272 */     return baseClass;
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
/*     */   public Object initial() {
/* 315 */     Object initialValue = null;
/*     */     try {
/* 317 */       Class clazz = getTypeClass();
/* 318 */       if (clazz.isArray()) {
/* 319 */         if (this.initial != null) {
/* 320 */           initialValue = ConvertUtils.convert(this.initial, clazz);
/*     */         } else {
/*     */           
/* 323 */           initialValue = Array.newInstance(clazz.getComponentType(), this.size);
/*     */           
/* 325 */           for (int i = 0; i < this.size; i++) {
/*     */             try {
/* 327 */               Array.set(initialValue, i, clazz.getComponentType().newInstance());
/*     */             
/*     */             }
/* 330 */             catch (Throwable t) {}
/*     */           }
/*     */         
/*     */         }
/*     */       
/* 335 */       } else if (this.initial != null) {
/* 336 */         initialValue = ConvertUtils.convert(this.initial, clazz);
/*     */       } else {
/* 338 */         initialValue = clazz.newInstance();
/*     */       } 
/*     */     } catch (Throwable t) {
/*     */       
/* 342 */       initialValue = null;
/*     */     } 
/* 344 */     return initialValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void freeze() {
/* 354 */     this.configured = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 364 */     StringBuffer sb = new StringBuffer("FormPropertyConfig[");
/* 365 */     sb.append("name=");
/* 366 */     sb.append(this.name);
/* 367 */     sb.append(",type=");
/* 368 */     sb.append(this.type);
/* 369 */     sb.append(",initial=");
/* 370 */     sb.append(this.initial);
/* 371 */     sb.append("]");
/* 372 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/FormPropertyConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */