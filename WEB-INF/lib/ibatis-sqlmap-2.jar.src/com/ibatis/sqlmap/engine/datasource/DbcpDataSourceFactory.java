/*    */ package com.ibatis.sqlmap.engine.datasource;
/*    */ 
/*    */ import com.ibatis.common.jdbc.DbcpConfiguration;
/*    */ import java.util.Map;
/*    */ import javax.sql.DataSource;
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
/*    */ public class DbcpDataSourceFactory
/*    */   implements DataSourceFactory
/*    */ {
/*    */   private DataSource dataSource;
/*    */   
/*    */   public void initialize(Map map) {
/* 22 */     DbcpConfiguration dbcp = new DbcpConfiguration(map);
/* 23 */     this.dataSource = dbcp.getDataSource();
/*    */   }
/*    */   
/*    */   public DataSource getDataSource() {
/* 27 */     return this.dataSource;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/datasource/DbcpDataSourceFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */