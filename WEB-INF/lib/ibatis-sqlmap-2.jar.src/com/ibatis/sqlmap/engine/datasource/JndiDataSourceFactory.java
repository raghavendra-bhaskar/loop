/*    */ package com.ibatis.sqlmap.engine.datasource;
/*    */ 
/*    */ import com.ibatis.sqlmap.client.SqlMapException;
/*    */ import java.util.Hashtable;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ import java.util.Properties;
/*    */ import javax.naming.Context;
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
/*    */ 
/*    */ 
/*    */ public class JndiDataSourceFactory
/*    */   implements DataSourceFactory
/*    */ {
/*    */   private static final String CONTEXT_SETTINGS = "context_settings";
/*    */   private DataSource dataSource;
/*    */   
/*    */   public void initialize(Map properties) {
/*    */     try {
/* 29 */       InitialContext initCtx = null;
/* 30 */       Hashtable context = getContextProperties(properties);
/*    */       
/* 32 */       if (context == null) {
/* 33 */         initCtx = new InitialContext();
/*    */       } else {
/* 35 */         initCtx = new InitialContext(context);
/*    */       } 
/*    */       
/* 38 */       if (properties.containsKey("DataSource")) {
/* 39 */         this.dataSource = (DataSource)initCtx.lookup((String)properties.get("DataSource"));
/* 40 */       } else if (properties.containsKey("DBJndiContext")) {
/* 41 */         this.dataSource = (DataSource)initCtx.lookup((String)properties.get("DBJndiContext"));
/* 42 */       } else if (properties.containsKey("DBFullJndiContext")) {
/* 43 */         this.dataSource = (DataSource)initCtx.lookup((String)properties.get("DBFullJndiContext"));
/* 44 */       } else if (properties.containsKey("DBInitialContext") && properties.containsKey("DBLookup")) {
/*    */         
/* 46 */         Context ctx = (Context)initCtx.lookup((String)properties.get("DBInitialContext"));
/* 47 */         this.dataSource = (DataSource)ctx.lookup((String)properties.get("DBLookup"));
/*    */       }
/*    */     
/* 50 */     } catch (NamingException e) {
/* 51 */       throw new SqlMapException("There was an error configuring JndiDataSourceDaoTransactionPool. Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public DataSource getDataSource() {
/* 56 */     return this.dataSource;
/*    */   }
/*    */   
/*    */   private static Hashtable getContextProperties(Map allProps) {
/* 60 */     String PREFIX = "context.";
/* 61 */     Hashtable contextProperties = null;
/* 62 */     Iterator keys = allProps.keySet().iterator();
/* 63 */     while (keys.hasNext()) {
/* 64 */       String key = keys.next();
/* 65 */       String value = (String)allProps.get(key);
/* 66 */       if (key.startsWith("context.")) {
/* 67 */         if (contextProperties == null) {
/* 68 */           contextProperties = new Properties();
/*    */         }
/* 70 */         contextProperties.put(key.substring("context.".length()), value);
/*    */       } 
/*    */     } 
/* 73 */     return contextProperties;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/datasource/JndiDataSourceFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */