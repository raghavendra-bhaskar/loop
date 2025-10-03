/*    */ package com.ibatis.sqlmap.engine.datasource;
/*    */ 
/*    */ import com.ibatis.common.jdbc.SimpleDataSource;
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
/*    */ public class SimpleDataSourceFactory
/*    */   implements DataSourceFactory
/*    */ {
/*    */   private DataSource dataSource;
/*    */   
/*    */   public void initialize(Map map) {
/* 21 */     this.dataSource = (DataSource)new SimpleDataSource(map);
/*    */   }
/*    */   
/*    */   public DataSource getDataSource() {
/* 25 */     return this.dataSource;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/datasource/SimpleDataSourceFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */