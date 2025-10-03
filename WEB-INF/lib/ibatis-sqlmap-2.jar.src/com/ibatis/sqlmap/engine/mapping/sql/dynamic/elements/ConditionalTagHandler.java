/*     */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements;
/*     */ 
/*     */ import com.ibatis.common.beans.Probe;
/*     */ import com.ibatis.common.beans.ProbeFactory;
/*     */ import com.ibatis.common.exception.NestedRuntimeException;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ import java.text.DateFormat;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ConditionalTagHandler
/*     */   extends BaseTagHandler
/*     */ {
/*  21 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*     */   
/*     */   public static final long NOT_COMPARABLE = -9223372036854775808L;
/*     */   private static final String DATE_MASK = "yyyy/MM/dd hh:mm:ss";
/*  25 */   private static final DateFormat DATE_FORMAT = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartFragment(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/*  30 */     if (isCondition(ctx, tag, parameterObject)) {
/*  31 */       return 1;
/*     */     }
/*  33 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int doEndFragment(SqlTagContext ctx, SqlTag tag, Object parameterObject, StringBuffer bodyContent) {
/*  38 */     return 1;
/*     */   } protected long compare(SqlTagContext ctx, SqlTag tag, Object parameterObject) {
/*     */     Object value1;
/*     */     Class type;
/*  42 */     String propertyName = tag.getPropertyAttr();
/*  43 */     String comparePropertyName = tag.getComparePropertyAttr();
/*  44 */     String compareValue = tag.getCompareValueAttr();
/*     */     
/*  46 */     String prop = tag.getPropertyAttr();
/*     */ 
/*     */     
/*  49 */     if (prop != null) {
/*  50 */       value1 = PROBE.getObject(parameterObject, propertyName);
/*  51 */       type = PROBE.getPropertyTypeForGetter(parameterObject, propertyName);
/*     */     } else {
/*  53 */       value1 = parameterObject;
/*  54 */       if (value1 != null) {
/*  55 */         type = parameterObject.getClass();
/*     */       } else {
/*  57 */         type = Object.class;
/*     */       } 
/*     */     } 
/*  60 */     if (comparePropertyName != null) {
/*  61 */       Object value2 = PROBE.getObject(parameterObject, comparePropertyName);
/*  62 */       return compareValues(type, value1, value2);
/*  63 */     }  if (compareValue != null) {
/*  64 */       return compareValues(type, value1, compareValue);
/*     */     }
/*  66 */     throw new NestedRuntimeException("Error comparing in conditional fragment.  Uknown 'compare to' values.");
/*     */   }
/*     */ 
/*     */   
/*     */   protected long compareValues(Class type, Object value1, Object value2) {
/*  71 */     long result = Long.MIN_VALUE;
/*     */     
/*  73 */     if (value1 == null || value2 == null) {
/*  74 */       result = (value1 == value2) ? 0L : Long.MIN_VALUE;
/*     */     } else {
/*  76 */       if (value2.getClass() != type) {
/*  77 */         value2 = convertValue(type, value2.toString());
/*     */       }
/*  79 */       if (value2 instanceof String && type != String.class) {
/*  80 */         value1 = value1.toString();
/*     */       }
/*  82 */       if (!(value1 instanceof Comparable) || !(value2 instanceof Comparable)) {
/*  83 */         value1 = value1.toString();
/*  84 */         value2 = value2.toString();
/*     */       } 
/*  86 */       result = ((Comparable)value1).compareTo(value2);
/*     */     } 
/*     */     
/*  89 */     return result;
/*     */   }
/*     */   
/*     */   protected Object convertValue(Class type, String value) {
/*  93 */     if (type == String.class)
/*  94 */       return value; 
/*  95 */     if (type == Byte.class || type == byte.class)
/*  96 */       return Byte.valueOf(value); 
/*  97 */     if (type == Short.class || type == short.class)
/*  98 */       return Short.valueOf(value); 
/*  99 */     if (type == Character.class || type == char.class)
/* 100 */       return new Character(value.charAt(0)); 
/* 101 */     if (type == Integer.class || type == int.class)
/* 102 */       return Integer.valueOf(value); 
/* 103 */     if (type == Long.class || type == long.class)
/* 104 */       return Long.valueOf(value); 
/* 105 */     if (type == Float.class || type == float.class)
/* 106 */       return Float.valueOf(value); 
/* 107 */     if (type == Double.class || type == double.class)
/* 108 */       return Double.valueOf(value); 
/* 109 */     if (type == Boolean.class || type == boolean.class)
/* 110 */       return Boolean.valueOf(value); 
/* 111 */     if (type == Date.class)
/*     */       try {
/* 113 */         return DATE_FORMAT.parse(value);
/* 114 */       } catch (ParseException e) {
/* 115 */         throw new NestedRuntimeException("Error parsing date.  Cause: " + e, e);
/*     */       }  
/* 117 */     if (type == BigInteger.class)
/* 118 */       return new BigInteger(value); 
/* 119 */     if (type == BigDecimal.class) {
/* 120 */       return new BigDecimal(value);
/*     */     }
/* 122 */     return value;
/*     */   }
/*     */   
/*     */   public abstract boolean isCondition(SqlTagContext paramSqlTagContext, SqlTag paramSqlTag, Object paramObject);
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/elements/ConditionalTagHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */