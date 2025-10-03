/*     */ package org.apache.commons.lang.exception;
/*     */ 
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.lang.reflect.Method;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.StringTokenizer;
/*     */ import org.apache.commons.lang.SystemUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExceptionUtils
/*     */ {
/*  82 */   protected static final String[] CAUSE_METHOD_NAMES = new String[] { "getCause", "getNextException", "getTargetException", "getException", "getSourceException", "getRootCause", "getCausedByException" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  97 */   protected static final Object[] CAUSE_METHOD_PARAMS = new Object[0];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Throwable getCause(Throwable t) {
/* 126 */     return getCause(t, CAUSE_METHOD_NAMES);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Throwable getCause(Throwable t, String[] methodNames) {
/* 137 */     Throwable cause = getCauseUsingWellKnownTypes(t);
/* 138 */     if (cause == null) {
/*     */       
/* 140 */       for (int i = 0; i < methodNames.length; i++) {
/*     */         
/* 142 */         cause = getCauseUsingMethodName(t, methodNames[i]);
/* 143 */         if (cause != null) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 149 */       if (cause == null)
/*     */       {
/* 151 */         cause = getCauseUsingFieldName(t, "detail");
/*     */       }
/*     */     } 
/* 154 */     return cause;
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
/*     */   public static Throwable getRootCause(Throwable t) {
/* 167 */     Throwable cause = getCause(t);
/* 168 */     if (cause != null) {
/*     */       
/* 170 */       t = cause;
/* 171 */       while ((t = getCause(t)) != null)
/*     */       {
/* 173 */         cause = t;
/*     */       }
/*     */     } 
/* 176 */     return cause;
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
/*     */   private static Throwable getCauseUsingWellKnownTypes(Throwable t) {
/* 190 */     if (t instanceof Nestable)
/*     */     {
/* 192 */       return ((Nestable)t).getCause();
/*     */     }
/* 194 */     if (t instanceof SQLException)
/*     */     {
/* 196 */       return ((SQLException)t).getNextException();
/*     */     }
/* 198 */     if (t instanceof InvocationTargetException)
/*     */     {
/* 200 */       return ((InvocationTargetException)t).getTargetException();
/*     */     }
/*     */ 
/*     */     
/* 204 */     return null;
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
/*     */   private static Throwable getCauseUsingMethodName(Throwable t, String methodName) {
/* 217 */     Method method = null;
/*     */     
/*     */     try {
/* 220 */       method = t.getClass().getMethod(methodName, null);
/*     */     
/*     */     }
/* 223 */     catch (NoSuchMethodException ignored) {
/*     */ 
/*     */     
/* 226 */     } catch (SecurityException ignored) {}
/*     */ 
/*     */     
/* 229 */     if (method != null && Throwable.class.isAssignableFrom(method.getReturnType())) {
/*     */       
/*     */       try {
/*     */ 
/*     */         
/* 234 */         return (Throwable)method.invoke(t, CAUSE_METHOD_PARAMS);
/*     */       
/*     */       }
/* 237 */       catch (IllegalAccessException ignored) {
/*     */ 
/*     */       
/* 240 */       } catch (IllegalArgumentException ignored) {
/*     */ 
/*     */       
/* 243 */       } catch (InvocationTargetException ignored) {}
/*     */     }
/*     */     
/* 246 */     return null;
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
/*     */   private static Throwable getCauseUsingFieldName(Throwable t, String fieldName) {
/* 258 */     Field field = null;
/*     */     
/*     */     try {
/* 261 */       field = t.getClass().getField(fieldName);
/*     */     
/*     */     }
/* 264 */     catch (NoSuchFieldException ignored) {
/*     */ 
/*     */     
/* 267 */     } catch (SecurityException ignored) {}
/*     */ 
/*     */     
/* 270 */     if (field != null && Throwable.class.isAssignableFrom(field.getType())) {
/*     */       
/*     */       try {
/*     */ 
/*     */         
/* 275 */         return (Throwable)field.get(t);
/*     */       
/*     */       }
/* 278 */       catch (IllegalAccessException ignored) {
/*     */ 
/*     */       
/* 281 */       } catch (IllegalArgumentException ignored) {}
/*     */     }
/*     */     
/* 284 */     return null;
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
/*     */   public static int getThrowableCount(Throwable t) {
/* 297 */     int count = 0;
/* 298 */     while (t != null) {
/*     */       
/* 300 */       count++;
/* 301 */       t = getCause(t);
/*     */     } 
/* 303 */     return count;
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
/*     */   public static Throwable[] getThrowables(Throwable t) {
/* 315 */     List list = new ArrayList();
/* 316 */     while (t != null) {
/*     */       
/* 318 */       list.add(t);
/* 319 */       t = getCause(t);
/*     */     } 
/* 321 */     return list.<Throwable>toArray(new Throwable[list.size()]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int indexOfThrowable(Throwable t, Class type) {
/* 332 */     return indexOfThrowable(t, type, 0);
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
/*     */   public static int indexOfThrowable(Throwable t, Class type, int fromIndex) {
/* 354 */     if (fromIndex < 0)
/*     */     {
/* 356 */       throw new IndexOutOfBoundsException("Throwable index out of range: " + fromIndex);
/*     */     }
/*     */     
/* 359 */     Throwable[] throwables = getThrowables(t);
/* 360 */     if (fromIndex >= throwables.length)
/*     */     {
/* 362 */       throw new IndexOutOfBoundsException("Throwable index out of range: " + fromIndex);
/*     */     }
/*     */     
/* 365 */     for (int i = fromIndex; i < throwables.length; i++) {
/*     */       
/* 367 */       if (throwables[i].getClass().equals(type))
/*     */       {
/* 369 */         return i;
/*     */       }
/*     */     } 
/* 372 */     return -1;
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
/*     */   public static String getStackTrace(Throwable t) {
/* 385 */     StringWriter sw = new StringWriter();
/* 386 */     PrintWriter pw = new PrintWriter(sw, true);
/* 387 */     t.printStackTrace(pw);
/* 388 */     return sw.getBuffer().toString();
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
/*     */   public static String[] getStackFrames(Throwable t) {
/* 401 */     return getStackFrames(getStackTrace(t));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static String[] getStackFrames(String stackTrace) {
/* 412 */     String linebreak = SystemUtils.LINE_SEPARATOR;
/* 413 */     StringTokenizer frames = new StringTokenizer(stackTrace, linebreak);
/* 414 */     List list = new LinkedList();
/* 415 */     while (frames.hasMoreTokens())
/*     */     {
/* 417 */       list.add(frames.nextToken());
/*     */     }
/* 419 */     return list.<String>toArray(new String[0]);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/exception/ExceptionUtils.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */