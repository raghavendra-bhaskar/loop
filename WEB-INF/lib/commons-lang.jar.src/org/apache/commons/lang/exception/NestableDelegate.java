/*     */ package org.apache.commons.lang.exception;
/*     */ 
/*     */ import java.io.PrintStream;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.Serializable;
/*     */ import java.io.StringWriter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NestableDelegate
/*     */   implements Serializable
/*     */ {
/*     */   private static final transient String MUST_BE_THROWABLE = "The Nestable implementation passed to the NestableDelegate(Nestable) constructor must extend java.lang.Throwable";
/*  84 */   private Throwable nestable = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   NestableDelegate(Nestable nestable) {
/*  95 */     if (nestable instanceof Throwable) {
/*     */       
/*  97 */       this.nestable = (Throwable)nestable;
/*     */     }
/*     */     else {
/*     */       
/* 101 */       throw new IllegalArgumentException("The Nestable implementation passed to the NestableDelegate(Nestable) constructor must extend java.lang.Throwable");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String getMessage(int index) {
/* 119 */     Throwable t = getThrowable(index);
/* 120 */     if (Nestable.class.isInstance(t))
/*     */     {
/* 122 */       return ((Nestable)t).getMessage(0);
/*     */     }
/*     */ 
/*     */     
/* 126 */     return t.getMessage();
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
/*     */   String getMessage(String baseMsg) {
/* 144 */     StringBuffer msg = new StringBuffer();
/* 145 */     if (baseMsg != null)
/*     */     {
/* 147 */       msg.append(baseMsg);
/*     */     }
/*     */     
/* 150 */     Throwable nestedCause = ExceptionUtils.getCause(this.nestable);
/* 151 */     if (nestedCause != null) {
/*     */       
/* 153 */       String causeMsg = nestedCause.getMessage();
/* 154 */       if (causeMsg != null) {
/*     */         
/* 156 */         if (baseMsg != null)
/*     */         {
/* 158 */           msg.append(": ");
/*     */         }
/* 160 */         msg.append(causeMsg);
/*     */       } 
/*     */     } 
/*     */     
/* 164 */     return (msg.length() > 0) ? msg.toString() : null;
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
/*     */   String[] getMessages() {
/* 179 */     Throwable[] throwables = getThrowables();
/* 180 */     String[] msgs = new String[throwables.length];
/* 181 */     for (int i = 0; i < throwables.length; i++)
/*     */     {
/* 183 */       msgs[i] = Nestable.class.isInstance(throwables[i]) ? ((Nestable)throwables[i]).getMessage(0) : throwables[i].getMessage();
/*     */     }
/*     */ 
/*     */     
/* 187 */     return msgs;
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
/*     */   Throwable getThrowable(int index) {
/* 203 */     if (index == 0)
/*     */     {
/* 205 */       return this.nestable;
/*     */     }
/* 207 */     Throwable[] throwables = getThrowables();
/* 208 */     return throwables[index];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getThrowableCount() {
/* 219 */     return ExceptionUtils.getThrowableCount(this.nestable);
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
/*     */   Throwable[] getThrowables() {
/* 231 */     return ExceptionUtils.getThrowables(this.nestable);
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
/*     */   int indexOfThrowable(Class type, int fromIndex) {
/* 251 */     return ExceptionUtils.indexOfThrowable(this.nestable, type, fromIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void printStackTrace() {
/* 260 */     printStackTrace(System.err);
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
/*     */   public void printStackTrace(PrintStream out) {
/* 272 */     synchronized (out) {
/*     */       
/* 274 */       PrintWriter pw = new PrintWriter(out, false);
/* 275 */       printStackTrace(pw);
/*     */       
/* 277 */       pw.flush();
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
/*     */   public void printStackTrace(PrintWriter out) {
/* 289 */     synchronized (out) {
/*     */       
/* 291 */       String[] st = getStackFrames(this.nestable);
/* 292 */       Throwable nestedCause = ExceptionUtils.getCause(this.nestable);
/* 293 */       if (nestedCause != null) {
/*     */         
/* 295 */         if (nestedCause instanceof Nestable) {
/*     */ 
/*     */           
/* 298 */           ((Nestable)nestedCause).printStackTrace(out);
/*     */         }
/*     */         else {
/*     */           
/* 302 */           String[] nst = getStackFrames(nestedCause);
/* 303 */           for (int j = 0; j < nst.length; j++)
/*     */           {
/* 305 */             out.println(nst[j]);
/*     */           }
/*     */         } 
/* 308 */         out.print("rethrown as ");
/*     */       } 
/*     */ 
/*     */       
/* 312 */       for (int i = 0; i < st.length; i++)
/*     */       {
/* 314 */         out.println(st[i]);
/*     */       }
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
/*     */   
/*     */   private String[] getStackFrames(Throwable t) {
/* 329 */     StringWriter sw = new StringWriter();
/* 330 */     PrintWriter pw = new PrintWriter(sw, true);
/*     */ 
/*     */     
/* 333 */     if (t instanceof Nestable) {
/*     */       
/* 335 */       ((Nestable)t).printPartialStackTrace(pw);
/*     */     }
/*     */     else {
/*     */       
/* 339 */       t.printStackTrace(pw);
/*     */     } 
/* 341 */     return ExceptionUtils.getStackFrames(sw.getBuffer().toString());
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/exception/NestableDelegate.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */