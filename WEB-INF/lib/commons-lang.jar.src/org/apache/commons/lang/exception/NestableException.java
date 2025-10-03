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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NestableException
/*     */   extends Exception
/*     */   implements Nestable
/*     */ {
/* 131 */   protected NestableDelegate delegate = new NestableDelegate(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 137 */   private Throwable cause = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestableException() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestableException(String msg) {
/* 156 */     super(msg);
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
/*     */   public NestableException(Throwable cause) {
/* 169 */     this.cause = cause;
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
/*     */   public NestableException(String msg, Throwable cause) {
/* 182 */     super(msg);
/* 183 */     this.cause = cause;
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable getCause() {
/* 188 */     return this.cause;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 193 */     return this.delegate.getMessage(super.getMessage());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage(int index) {
/* 198 */     if (index == 0)
/*     */     {
/* 200 */       return super.getMessage();
/*     */     }
/*     */ 
/*     */     
/* 204 */     return this.delegate.getMessage(index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getMessages() {
/* 210 */     return this.delegate.getMessages();
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable getThrowable(int index) {
/* 215 */     return this.delegate.getThrowable(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getThrowableCount() {
/* 220 */     return this.delegate.getThrowableCount();
/*     */   }
/*     */ 
/*     */   
/*     */   public Throwable[] getThrowables() {
/* 225 */     return this.delegate.getThrowables();
/*     */   }
/*     */ 
/*     */   
/*     */   public int indexOfThrowable(Class type) {
/* 230 */     return this.delegate.indexOfThrowable(type, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int indexOfThrowable(Class type, int fromIndex) {
/* 235 */     return this.delegate.indexOfThrowable(type, fromIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace() {
/* 240 */     this.delegate.printStackTrace();
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintStream out) {
/* 245 */     this.delegate.printStackTrace(out);
/*     */   }
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintWriter out) {
/* 250 */     this.delegate.printStackTrace(out);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void printPartialStackTrace(PrintWriter out) {
/* 255 */     super.printStackTrace(out);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/exception/NestableException.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */