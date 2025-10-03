/*    */ package com.ibatis.sqlmap.client;
/*    */ 
/*    */ import com.ibatis.sqlmap.engine.builder.xml.XmlSqlMapClientBuilder;
/*    */ import java.io.Reader;
/*    */ import java.util.Properties;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SqlMapClientBuilder
/*    */ {
/*    */   public static SqlMapClient buildSqlMapClient(Reader reader) {
/* 49 */     return (new XmlSqlMapClientBuilder()).buildSqlMap(reader);
/*    */   }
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
/*    */   public static SqlMapClient buildSqlMapClient(Reader reader, Properties props) {
/* 64 */     return (new XmlSqlMapClientBuilder()).buildSqlMap(reader, props);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/client/SqlMapClientBuilder.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */