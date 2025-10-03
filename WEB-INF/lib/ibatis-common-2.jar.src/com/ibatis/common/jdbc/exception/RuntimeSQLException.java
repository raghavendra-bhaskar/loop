/*    */ package com.ibatis.common.jdbc.exception;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RuntimeSQLException
/*    */   extends NestedRuntimeException
/*    */ {
/*    */   public RuntimeSQLException() {}
/*    */   
/*    */   public RuntimeSQLException(String msg) {
/* 20 */     super(msg);
/*    */   }
/*    */   
/*    */   public RuntimeSQLException(SQLException sqlException) {
/* 24 */     super(sqlException);
/*    */   }
/*    */   
/*    */   public RuntimeSQLException(String msg, SQLException sqlException) {
/* 28 */     super(msg, sqlException);
/*    */   }
/*    */   
/*    */   public String getSQLState() {
/* 32 */     Throwable cause = getCause();
/* 33 */     if (cause instanceof SQLException) {
/* 34 */       return ((SQLException)cause).getSQLState();
/*    */     }
/* 36 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getErrorCode() {
/* 42 */     Throwable cause = getCause();
/* 43 */     if (cause instanceof SQLException) {
/* 44 */       return ((SQLException)cause).getErrorCode();
/*    */     }
/* 46 */     return -1;
/*    */   }
/*    */ 
/*    */   
/*    */   public SQLException getNextException() {
/* 51 */     Throwable cause = getCause();
/* 52 */     if (cause instanceof SQLException) {
/* 53 */       return ((SQLException)cause).getNextException();
/*    */     }
/* 55 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void setNextException(SQLException ex) {
/* 60 */     Throwable cause = getCause();
/* 61 */     if (cause instanceof SQLException)
/* 62 */       ((SQLException)cause).setNextException(ex); 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/exception/RuntimeSQLException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */