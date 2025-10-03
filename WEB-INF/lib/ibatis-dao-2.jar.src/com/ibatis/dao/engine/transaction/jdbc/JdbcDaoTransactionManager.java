/*    */ package com.ibatis.dao.engine.transaction.jdbc;
/*    */ 
/*    */ import com.ibatis.common.jdbc.DbcpConfiguration;
/*    */ import com.ibatis.common.jdbc.SimpleDataSource;
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoTransaction;
/*    */ import com.ibatis.dao.engine.transaction.DaoTransactionManager;
/*    */ import java.util.Hashtable;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ import java.util.Properties;
/*    */ import javax.naming.InitialContext;
/*    */ import javax.naming.NamingException;
/*    */ import javax.sql.DataSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JdbcDaoTransactionManager
/*    */   implements DaoTransactionManager
/*    */ {
/*    */   private DataSource dataSource;
/*    */   
/*    */   public void configure(Properties properties) {
/* 28 */     if (properties.containsKey("DataSource")) {
/* 29 */       String type = (String)properties.get("DataSource");
/* 30 */       if ("SIMPLE".equals(type)) {
/* 31 */         configureSimpleDataSource(properties);
/* 32 */       } else if ("DBCP".equals(type)) {
/* 33 */         configureDbcp(properties);
/* 34 */       } else if ("JNDI".equals(type)) {
/* 35 */         configureJndi(properties);
/*    */       } else {
/* 37 */         throw new DaoException("DAO Transaction Manager properties must include a value for 'DataSource' of SIMPLE, DBCP or JNDI.");
/*    */       } 
/*    */     } else {
/* 40 */       throw new DaoException("DAO Transaction Manager properties must include a value for 'DataSource' of SIMPLE, DBCP or JNDI.");
/*    */     } 
/*    */   }
/*    */   
/*    */   public DaoTransaction startTransaction() {
/* 45 */     return new JdbcDaoTransaction(this.dataSource);
/*    */   }
/*    */   
/*    */   private void configureSimpleDataSource(Map properties) {
/* 49 */     this.dataSource = (DataSource)new SimpleDataSource(properties);
/*    */   }
/*    */   
/*    */   private void configureDbcp(Map properties) {
/* 53 */     DbcpConfiguration dbcp = new DbcpConfiguration(properties);
/* 54 */     this.dataSource = dbcp.getDataSource();
/*    */   }
/*    */   
/*    */   private void configureJndi(Map properties) {
/*    */     try {
/* 59 */       Hashtable contextProps = getContextProperties(properties);
/* 60 */       InitialContext initCtx = null;
/* 61 */       if (contextProps == null) {
/* 62 */         initCtx = new InitialContext();
/*    */       } else {
/* 64 */         initCtx = new InitialContext(contextProps);
/*    */       } 
/* 66 */       this.dataSource = (DataSource)initCtx.lookup((String)properties.get("DataSource"));
/* 67 */     } catch (NamingException e) {
/* 68 */       throw new DaoException("There was an error configuring the DataSource from JNDI.  Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   private boolean notEmpty(String s) {
/* 73 */     return (s != null && s.length() > 0);
/*    */   }
/*    */   
/*    */   public void commitTransaction(DaoTransaction trans) {
/* 77 */     ((JdbcDaoTransaction)trans).commit();
/*    */   }
/*    */   
/*    */   public void rollbackTransaction(DaoTransaction trans) {
/* 81 */     ((JdbcDaoTransaction)trans).rollback();
/*    */   }
/*    */   
/*    */   private static Hashtable getContextProperties(Map allProps) {
/* 85 */     String PREFIX = "context.";
/* 86 */     Hashtable contextProperties = null;
/* 87 */     Iterator keys = allProps.keySet().iterator();
/* 88 */     while (keys.hasNext()) {
/* 89 */       String key = keys.next();
/* 90 */       String value = (String)allProps.get(key);
/* 91 */       if (key.startsWith("context.")) {
/* 92 */         if (contextProperties == null) {
/* 93 */           contextProperties = new Properties();
/*    */         }
/* 95 */         contextProperties.put(key.substring("context.".length()), value);
/*    */       } 
/*    */     } 
/* 98 */     return contextProperties;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/transaction/jdbc/JdbcDaoTransactionManager.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */