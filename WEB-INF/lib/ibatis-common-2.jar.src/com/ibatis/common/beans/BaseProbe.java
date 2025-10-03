/*     */ package com.ibatis.common.beans;
/*     */ 
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class BaseProbe
/*     */   implements Probe
/*     */ {
/*     */   protected abstract void setProperty(Object paramObject1, String paramString, Object paramObject2);
/*     */   
/*     */   protected abstract Object getProperty(Object paramObject, String paramString);
/*     */   
/*     */   public abstract String[] getReadablePropertyNames(Object paramObject);
/*     */   
/*     */   public abstract String[] getWriteablePropertyNames(Object paramObject);
/*     */   
/*     */   protected Object getIndexedProperty(Object object, String indexedName) {
/*  35 */     Object value = null;
/*     */     
/*     */     try {
/*  38 */       String name = indexedName.substring(0, indexedName.indexOf("["));
/*  39 */       int i = Integer.parseInt(indexedName.substring(indexedName.indexOf("[") + 1, indexedName.indexOf("]")));
/*  40 */       value = getProperty(object, name);
/*  41 */       if (value instanceof List) {
/*  42 */         value = ((List)value).get(i);
/*  43 */       } else if (value instanceof Object[]) {
/*  44 */         value = ((Object[])value)[i];
/*  45 */       } else if (value instanceof char[]) {
/*  46 */         value = new Character(((char[])value)[i]);
/*  47 */       } else if (value instanceof boolean[]) {
/*  48 */         value = new Boolean(((boolean[])value)[i]);
/*  49 */       } else if (value instanceof byte[]) {
/*  50 */         value = new Byte(((byte[])value)[i]);
/*  51 */       } else if (value instanceof double[]) {
/*  52 */         value = new Double(((double[])value)[i]);
/*  53 */       } else if (value instanceof float[]) {
/*  54 */         value = new Float(((float[])value)[i]);
/*  55 */       } else if (value instanceof int[]) {
/*  56 */         value = new Integer(((int[])value)[i]);
/*  57 */       } else if (value instanceof long[]) {
/*  58 */         value = new Long(((long[])value)[i]);
/*  59 */       } else if (value instanceof short[]) {
/*  60 */         value = new Short(((short[])value)[i]);
/*     */       } else {
/*  62 */         throw new ProbeException("The '" + name + "' property of the " + object.getClass().getName() + " class is not a List or Array.");
/*     */       }
/*     */     
/*  65 */     } catch (ProbeException e) {
/*  66 */       throw e;
/*  67 */     } catch (Exception e) {
/*  68 */       throw new ProbeException("Error getting ordinal value from JavaBean. Cause " + e, e);
/*     */     } 
/*     */     
/*  71 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setIndexedProperty(Object object, String indexedName, Object value) {
/*     */     try {
/*  77 */       String name = indexedName.substring(0, indexedName.indexOf("["));
/*  78 */       int i = Integer.parseInt(indexedName.substring(indexedName.indexOf("[") + 1, indexedName.indexOf("]")));
/*  79 */       Object list = getProperty(object, name);
/*  80 */       if (list instanceof List) {
/*  81 */         ((List)list).set(i, value);
/*  82 */       } else if (value instanceof Object[]) {
/*  83 */         value = ((Object[])value)[i];
/*  84 */       } else if (value instanceof char[]) {
/*  85 */         ((char[])value)[i] = ((Character)value).charValue();
/*  86 */       } else if (value instanceof boolean[]) {
/*  87 */         ((boolean[])value)[i] = ((Boolean)value).booleanValue();
/*  88 */       } else if (value instanceof byte[]) {
/*  89 */         ((byte[])value)[i] = ((Byte)value).byteValue();
/*  90 */       } else if (value instanceof double[]) {
/*  91 */         ((double[])value)[i] = ((Double)value).doubleValue();
/*  92 */       } else if (value instanceof float[]) {
/*  93 */         ((float[])value)[i] = ((Float)value).floatValue();
/*  94 */       } else if (value instanceof int[]) {
/*  95 */         ((int[])value)[i] = ((Integer)value).intValue();
/*  96 */       } else if (value instanceof long[]) {
/*  97 */         ((long[])value)[i] = ((Long)value).longValue();
/*  98 */       } else if (value instanceof short[]) {
/*  99 */         ((short[])value)[i] = ((Short)value).shortValue();
/*     */       } else {
/* 101 */         throw new ProbeException("The '" + name + "' property of the " + object.getClass().getName() + " class is not a List or Array.");
/*     */       } 
/* 103 */     } catch (ProbeException e) {
/* 104 */       throw e;
/* 105 */     } catch (Exception e) {
/* 106 */       throw new ProbeException("Error getting ordinal value from JavaBean. Cause " + e, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/BaseProbe.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */