/*     */ package com.ibatis.common.exception;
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
/*     */ public class NestedRuntimeException
/*     */   extends RuntimeException
/*     */ {
/*     */   private static final String CAUSED_BY = "\nCaused by: ";
/*  16 */   private Throwable cause = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestedRuntimeException() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestedRuntimeException(String msg) {
/*  29 */     super(msg);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestedRuntimeException(Throwable cause) {
/*  38 */     this.cause = cause;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestedRuntimeException(String msg, Throwable cause) {
/*  47 */     super(msg);
/*  48 */     this.cause = cause;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Throwable getCause() {
/*  57 */     return this.cause;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  66 */     if (this.cause == null) {
/*  67 */       return super.toString();
/*     */     }
/*  69 */     return super.toString() + "\nCaused by: " + this.cause.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void printStackTrace() {
/*  77 */     super.printStackTrace();
/*  78 */     if (this.cause != null) {
/*  79 */       System.err.println("\nCaused by: ");
/*  80 */       this.cause.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintStream ps) {
/*  90 */     super.printStackTrace(ps);
/*  91 */     if (this.cause != null) {
/*  92 */       ps.println("\nCaused by: ");
/*  93 */       this.cause.printStackTrace(ps);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void printStackTrace(PrintWriter pw) {
/* 103 */     super.printStackTrace(pw);
/* 104 */     if (this.cause != null) {
/* 105 */       pw.println("\nCaused by: ");
/* 106 */       this.cause.printStackTrace(pw);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/exception/NestedRuntimeException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */