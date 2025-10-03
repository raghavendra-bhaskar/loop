/*     */ package org.apache.commons.lang.exception;
/*     */ 
/*     */ import java.io.PrintStream;
/*     */ import java.io.PrintWriter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NestableRuntimeException
/*     */   extends RuntimeException
/*     */   implements Nestable
/*     */ {
/*  78 */   protected NestableDelegate delegate = new NestableDelegate(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  84 */   private Throwable cause = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestableRuntimeException() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestableRuntimeException(String msg) {
/* 103 */     super(msg);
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
/*     */   public NestableRuntimeException(Throwable cause) {
/* 116 */     this.cause = cause;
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
/*     */   public NestableRuntimeException(String msg, Throwable cause) {
/* 129 */     super(msg);
/* 130 */     this.cause = cause;
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable getCause() {
/* 135 */     return this.cause;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 140 */     return this.delegate.getMessage(super.getMessage());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage(int index) {
/* 145 */     if (index == 0)
/*     */     {
/* 147 */       return super.getMessage();
/*     */     }
/*     */ 
/*     */     
/* 151 */     return this.delegate.getMessage(index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getMessages() {
/* 157 */     return this.delegate.getMessages();
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable getThrowable(int index) {
/* 162 */     return this.delegate.getThrowable(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getThrowableCount() {
/* 167 */     return this.delegate.getThrowableCount();
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable[] getThrowables() {
/* 172 */     return this.delegate.getThrowables();
/*     */   }
/*     */ 
/*     */   
/*     */   public int indexOfThrowable(Class type) {
/* 177 */     return this.delegate.indexOfThrowable(type, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int indexOfThrowable(Class type, int fromIndex) {
/* 182 */     return this.delegate.indexOfThrowable(type, fromIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace() {
/* 187 */     this.delegate.printStackTrace();
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintStream out) {
/* 192 */     this.delegate.printStackTrace(out);
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintWriter out) {
/* 197 */     this.delegate.printStackTrace(out);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void printPartialStackTrace(PrintWriter out) {
/* 202 */     super.printStackTrace(out);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/exception/NestableRuntimeException.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */