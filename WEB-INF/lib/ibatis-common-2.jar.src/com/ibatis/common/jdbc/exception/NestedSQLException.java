/*    */ package com.ibatis.common.jdbc.exception;
/*    */ 
/*    */ import java.io.PrintStream;
/*    */ import java.io.PrintWriter;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NestedSQLException
/*    */   extends SQLException
/*    */ {
/*    */   private static final String CAUSED_BY = "\nCaused by: ";
/* 14 */   private Throwable cause = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public NestedSQLException(String msg) {
/* 21 */     super(msg);
/*    */   }
/*    */   
/*    */   public NestedSQLException(String reason, String SQLState) {
/* 25 */     super(reason, SQLState);
/*    */   }
/*    */   
/*    */   public NestedSQLException(String reason, String SQLState, int vendorCode) {
/* 29 */     super(reason, SQLState, vendorCode);
/*    */   }
/*    */   
/*    */   public NestedSQLException(String msg, Throwable cause) {
/* 33 */     super(msg);
/* 34 */     this.cause = cause;
/*    */   }
/*    */   
/*    */   public NestedSQLException(String reason, String SQLState, Throwable cause) {
/* 38 */     super(reason, SQLState);
/* 39 */     this.cause = cause;
/*    */   }
/*    */   
/*    */   public NestedSQLException(String reason, String SQLState, int vendorCode, Throwable cause) {
/* 43 */     super(reason, SQLState, vendorCode);
/* 44 */     this.cause = cause;
/*    */   }
/*    */ 
/*    */   
/*    */   public NestedSQLException(Throwable cause) {
/* 49 */     this.cause = cause;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Throwable getCause() {
/* 56 */     return this.cause;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 60 */     if (this.cause == null) {
/* 61 */       return super.toString();
/*    */     }
/* 63 */     return super.toString() + "\nCaused by: " + this.cause.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public void printStackTrace() {
/* 68 */     super.printStackTrace();
/* 69 */     if (this.cause != null) {
/* 70 */       System.err.println("\nCaused by: ");
/* 71 */       this.cause.printStackTrace();
/*    */     } 
/*    */   }
/*    */   
/*    */   public void printStackTrace(PrintStream ps) {
/* 76 */     super.printStackTrace(ps);
/* 77 */     if (this.cause != null) {
/* 78 */       ps.println("\nCaused by: ");
/* 79 */       this.cause.printStackTrace(ps);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void printStackTrace(PrintWriter pw) {
/* 84 */     super.printStackTrace(pw);
/* 85 */     if (this.cause != null) {
/* 86 */       pw.println("\nCaused by: ");
/* 87 */       this.cause.printStackTrace(pw);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/exception/NestedSQLException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */