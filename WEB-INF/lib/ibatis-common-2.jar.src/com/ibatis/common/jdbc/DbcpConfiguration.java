/*     */ package com.ibatis.common.jdbc;
/*     */ 
/*     */ import com.ibatis.common.beans.Probe;
/*     */ import com.ibatis.common.beans.ProbeFactory;
/*     */ import com.ibatis.common.exception.NestedRuntimeException;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import javax.sql.DataSource;
/*     */ import org.apache.commons.dbcp.BasicDataSource;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DbcpConfiguration
/*     */ {
/*  20 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private DataSource dataSource;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DbcpConfiguration(Map properties) {
/*     */     try {
/*  32 */       this.dataSource = (DataSource)legacyDbcpConfiguration(properties);
/*  33 */       if (this.dataSource == null) {
/*  34 */         this.dataSource = (DataSource)newDbcpConfiguration(properties);
/*     */       }
/*     */     }
/*  37 */     catch (Exception e) {
/*  38 */       throw new NestedRuntimeException("Error initializing DbcpDataSourceFactory.  Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DataSource getDataSource() {
/*  48 */     return this.dataSource;
/*     */   }
/*     */   
/*     */   private BasicDataSource newDbcpConfiguration(Map map) {
/*  52 */     BasicDataSource basicDataSource = new BasicDataSource();
/*  53 */     Iterator props = map.keySet().iterator();
/*  54 */     while (props.hasNext()) {
/*  55 */       String propertyName = props.next();
/*  56 */       if (PROBE.hasWritableProperty(basicDataSource, propertyName)) {
/*  57 */         String value = (String)map.get(propertyName);
/*  58 */         Object convertedValue = convertValue(basicDataSource, propertyName, value);
/*  59 */         PROBE.setObject(basicDataSource, propertyName, convertedValue);
/*     */       } 
/*     */     } 
/*  62 */     return basicDataSource;
/*     */   }
/*     */   
/*     */   private Object convertValue(Object object, String propertyName, String value) {
/*  66 */     Object convertedValue = value;
/*  67 */     Class targetType = PROBE.getPropertyTypeForSetter(object, propertyName);
/*  68 */     if (targetType == Integer.class || targetType == int.class) {
/*  69 */       convertedValue = Integer.valueOf(value);
/*  70 */     } else if (targetType == Long.class || targetType == long.class) {
/*  71 */       convertedValue = Long.valueOf(value);
/*  72 */     } else if (targetType == Boolean.class || targetType == boolean.class) {
/*  73 */       convertedValue = Boolean.valueOf(value);
/*     */     } 
/*  75 */     return convertedValue;
/*     */   }
/*     */   
/*     */   private BasicDataSource legacyDbcpConfiguration(Map map) {
/*  79 */     BasicDataSource basicDataSource = null;
/*  80 */     if (map.containsKey("JDBC.Driver")) {
/*  81 */       basicDataSource = new BasicDataSource();
/*  82 */       String driver = (String)map.get("JDBC.Driver");
/*  83 */       String url = (String)map.get("JDBC.ConnectionURL");
/*  84 */       String username = (String)map.get("JDBC.Username");
/*  85 */       String password = (String)map.get("JDBC.Password");
/*  86 */       String validationQuery = (String)map.get("Pool.ValidationQuery");
/*  87 */       String maxActive = (String)map.get("Pool.MaximumActiveConnections");
/*  88 */       String maxIdle = (String)map.get("Pool.MaximumIdleConnections");
/*  89 */       String maxWait = (String)map.get("Pool.MaximumWait");
/*     */       
/*  91 */       basicDataSource.setUrl(url);
/*  92 */       basicDataSource.setDriverClassName(driver);
/*  93 */       basicDataSource.setUsername(username);
/*  94 */       basicDataSource.setPassword(password);
/*     */       
/*  96 */       if (notEmpty(validationQuery)) {
/*  97 */         basicDataSource.setValidationQuery(validationQuery);
/*     */       }
/*     */       
/* 100 */       if (notEmpty(maxActive)) {
/* 101 */         basicDataSource.setMaxActive(Integer.parseInt(maxActive));
/*     */       }
/*     */       
/* 104 */       if (notEmpty(maxIdle)) {
/* 105 */         basicDataSource.setMaxIdle(Integer.parseInt(maxIdle));
/*     */       }
/*     */       
/* 108 */       if (notEmpty(maxWait)) {
/* 109 */         basicDataSource.setMaxWait(Integer.parseInt(maxWait));
/*     */       }
/*     */     } 
/*     */     
/* 113 */     return basicDataSource;
/*     */   }
/*     */   
/*     */   private boolean notEmpty(String s) {
/* 117 */     return (s != null && s.length() > 0);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/DbcpConfiguration.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */