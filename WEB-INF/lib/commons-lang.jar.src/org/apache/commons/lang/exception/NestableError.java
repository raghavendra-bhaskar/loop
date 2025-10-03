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
/*     */ public class NestableError
/*     */   extends Error
/*     */   implements Nestable
/*     */ {
/*  73 */   protected NestableDelegate delegate = new NestableDelegate(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  79 */   private Throwable cause = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestableError() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestableError(String msg) {
/*  98 */     super(msg);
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
/*     */   public NestableError(Throwable cause) {
/* 111 */     this.cause = cause;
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
/*     */   public NestableError(String msg, Throwable cause) {
/* 124 */     super(msg);
/* 125 */     this.cause = cause;
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable getCause() {
/* 130 */     return this.cause;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 135 */     return this.delegate.getMessage(super.getMessage());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage(int index) {
/* 140 */     if (index == 0)
/*     */     {
/* 142 */       return super.getMessage();
/*     */     }
/*     */ 
/*     */     
/* 146 */     return this.delegate.getMessage(index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getMessages() {
/* 152 */     return this.delegate.getMessages();
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable getThrowable(int index) {
/* 157 */     return this.delegate.getThrowable(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getThrowableCount() {
/* 162 */     return this.delegate.getThrowableCount();
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable[] getThrowables() {
/* 167 */     return this.delegate.getThrowables();
/*     */   }
/*     */ 
/*     */   
/*     */   public int indexOfThrowable(Class type) {
/* 172 */     return this.delegate.indexOfThrowable(type, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int indexOfThrowable(Class type, int fromIndex) {
/* 177 */     return this.delegate.indexOfThrowable(type, fromIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace() {
/* 182 */     this.delegate.printStackTrace();
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintStream out) {
/* 187 */     this.delegate.printStackTrace(out);
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintWriter out) {
/* 192 */     this.delegate.printStackTrace(out);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void printPartialStackTrace(PrintWriter out) {
/* 197 */     super.printStackTrace(out);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/exception/NestableError.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */