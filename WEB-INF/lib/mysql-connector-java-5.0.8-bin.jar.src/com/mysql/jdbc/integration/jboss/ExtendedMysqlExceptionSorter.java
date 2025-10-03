/*    */ package com.mysql.jdbc.integration.jboss;
/*    */ 
/*    */ import java.sql.SQLException;
/*    */ import org.jboss.resource.adapter.jdbc.vendor.MySQLExceptionSorter;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ExtendedMysqlExceptionSorter
/*    */   extends MySQLExceptionSorter
/*    */ {
/*    */   public boolean isExceptionFatal(SQLException ex) {
/* 45 */     String sqlState = ex.getSQLState();
/*    */     
/* 47 */     if (sqlState != null && sqlState.startsWith("08")) {
/* 48 */       return true;
/*    */     }
/*    */     
/* 51 */     return super.isExceptionFatal(ex);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/mysql-connector-java-5.0.8-bin.jar!/com/mysql/jdbc/integration/jboss/ExtendedMysqlExceptionSorter.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */