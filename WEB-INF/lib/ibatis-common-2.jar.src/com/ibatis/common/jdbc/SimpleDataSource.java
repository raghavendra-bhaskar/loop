/*     */ package com.ibatis.common.jdbc;
/*     */ 
/*     */ import com.ibatis.common.beans.ClassInfo;
/*     */ import com.ibatis.common.exception.NestedRuntimeException;
/*     */ import com.ibatis.common.resources.Resources;
/*     */ import java.io.PrintWriter;
/*     */ import java.lang.reflect.InvocationHandler;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.Proxy;
/*     */ import java.sql.Connection;
/*     */ import java.sql.DriverManager;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Properties;
/*     */ import javax.sql.DataSource;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SimpleDataSource
/*     */   implements DataSource
/*     */ {
/*  39 */   private static final Log log = LogFactory.getLog(SimpleDataSource.class);
/*     */   
/*     */   private static final String PROP_JDBC_DRIVER = "JDBC.Driver";
/*     */   
/*     */   private static final String PROP_JDBC_URL = "JDBC.ConnectionURL";
/*     */   
/*     */   private static final String PROP_JDBC_USERNAME = "JDBC.Username";
/*     */   
/*     */   private static final String PROP_JDBC_PASSWORD = "JDBC.Password";
/*     */   
/*     */   private static final String PROP_JDBC_DEFAULT_AUTOCOMMIT = "JDBC.DefaultAutoCommit";
/*     */   private static final String PROP_POOL_MAX_ACTIVE_CONN = "Pool.MaximumActiveConnections";
/*     */   private static final String PROP_POOL_MAX_IDLE_CONN = "Pool.MaximumIdleConnections";
/*     */   private static final String PROP_POOL_MAX_CHECKOUT_TIME = "Pool.MaximumCheckoutTime";
/*     */   private static final String PROP_POOL_TIME_TO_WAIT = "Pool.TimeToWait";
/*     */   private static final String PROP_POOL_PING_QUERY = "Pool.PingQuery";
/*     */   private static final String PROP_POOL_PING_CONN_OLDER_THAN = "Pool.PingConnectionsOlderThan";
/*     */   private static final String PROP_POOL_PING_ENABLED = "Pool.PingEnabled";
/*     */   private static final String PROP_POOL_PING_CONN_NOT_USED_FOR = "Pool.PingConnectionsNotUsedFor";
/*     */   private int expectedConnectionTypeCode;
/*     */   private static final String ADD_DRIVER_PROPS_PREFIX = "Driver.";
/*  60 */   private static final int ADD_DRIVER_PROPS_PREFIX_LENGTH = "Driver.".length();
/*     */ 
/*     */   
/*  63 */   private static final Object POOL_LOCK = new Object();
/*  64 */   private List idleConnections = new ArrayList();
/*  65 */   private List activeConnections = new ArrayList();
/*  66 */   private long requestCount = 0L;
/*  67 */   private long accumulatedRequestTime = 0L;
/*  68 */   private long accumulatedCheckoutTime = 0L;
/*  69 */   private long claimedOverdueConnectionCount = 0L;
/*  70 */   private long accumulatedCheckoutTimeOfOverdueConnections = 0L;
/*  71 */   private long accumulatedWaitTime = 0L;
/*  72 */   private long hadToWaitCount = 0L;
/*  73 */   private long badConnectionCount = 0L;
/*     */   
/*     */   private String jdbcDriver;
/*     */   
/*     */   private String jdbcUrl;
/*     */   
/*     */   private String jdbcUsername;
/*     */   
/*     */   private String jdbcPassword;
/*     */   
/*     */   private boolean jdbcDefaultAutoCommit;
/*     */   
/*     */   private Properties driverProps;
/*     */   
/*     */   private boolean useDriverProps;
/*     */   
/*     */   private int poolMaximumActiveConnections;
/*     */   
/*     */   private int poolMaximumIdleConnections;
/*     */   private int poolMaximumCheckoutTime;
/*     */   private int poolTimeToWait;
/*     */   private String poolPingQuery;
/*     */   private boolean poolPingEnabled;
/*     */   private int poolPingConnectionsOlderThan;
/*     */   private int poolPingConnectionsNotUsedFor;
/*     */   static Class class$java$sql$Connection;
/*     */   
/*     */   public SimpleDataSource(Map props) {
/* 101 */     initialize(props);
/*     */   }
/*     */   
/*     */   private void initialize(Map props) {
/*     */     try {
/* 106 */       if (props == null) {
/* 107 */         throw new NestedRuntimeException("SimpleDataSource: The properties map passed to the initializer was null.");
/*     */       }
/*     */       
/* 110 */       if (!props.containsKey("JDBC.Driver") || !props.containsKey("JDBC.ConnectionURL") || !props.containsKey("JDBC.Username") || !props.containsKey("JDBC.Password"))
/*     */       {
/*     */ 
/*     */         
/* 114 */         throw new NestedRuntimeException("SimpleDataSource: Some properties were not set.");
/*     */       }
/*     */       
/* 117 */       this.jdbcDriver = (String)props.get("JDBC.Driver");
/* 118 */       this.jdbcUrl = (String)props.get("JDBC.ConnectionURL");
/* 119 */       this.jdbcUsername = (String)props.get("JDBC.Username");
/* 120 */       this.jdbcPassword = (String)props.get("JDBC.Password");
/*     */       
/* 122 */       this.poolMaximumActiveConnections = props.containsKey("Pool.MaximumActiveConnections") ? Integer.parseInt((String)props.get("Pool.MaximumActiveConnections")) : 10;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 127 */       this.poolMaximumIdleConnections = props.containsKey("Pool.MaximumIdleConnections") ? Integer.parseInt((String)props.get("Pool.MaximumIdleConnections")) : 5;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 132 */       this.poolMaximumCheckoutTime = props.containsKey("Pool.MaximumCheckoutTime") ? Integer.parseInt((String)props.get("Pool.MaximumCheckoutTime")) : 20000;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 137 */       this.poolTimeToWait = props.containsKey("Pool.TimeToWait") ? Integer.parseInt((String)props.get("Pool.TimeToWait")) : 20000;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 142 */       this.poolPingEnabled = props.containsKey("Pool.PingEnabled") ? Boolean.valueOf((String)props.get("Pool.PingEnabled")).booleanValue() : false;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 147 */       this.poolPingQuery = props.containsKey("Pool.PingQuery") ? (String)props.get("Pool.PingQuery") : "NO PING QUERY SET";
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 152 */       this.poolPingConnectionsOlderThan = props.containsKey("Pool.PingConnectionsOlderThan") ? Integer.parseInt((String)props.get("Pool.PingConnectionsOlderThan")) : 0;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 157 */       this.poolPingConnectionsNotUsedFor = props.containsKey("Pool.PingConnectionsNotUsedFor") ? Integer.parseInt((String)props.get("Pool.PingConnectionsNotUsedFor")) : 0;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 162 */       this.jdbcDefaultAutoCommit = props.containsKey("JDBC.DefaultAutoCommit") ? Boolean.valueOf((String)props.get("JDBC.DefaultAutoCommit")).booleanValue() : false;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 167 */       this.useDriverProps = false;
/* 168 */       Iterator propIter = props.keySet().iterator();
/* 169 */       this.driverProps = new Properties();
/* 170 */       this.driverProps.put("user", this.jdbcUsername);
/* 171 */       this.driverProps.put("password", this.jdbcPassword);
/* 172 */       while (propIter.hasNext()) {
/* 173 */         String name = propIter.next();
/* 174 */         String value = (String)props.get(name);
/* 175 */         if (name.startsWith("Driver.")) {
/* 176 */           this.driverProps.put(name.substring(ADD_DRIVER_PROPS_PREFIX_LENGTH), value);
/* 177 */           this.useDriverProps = true;
/*     */         } 
/*     */       } 
/*     */       
/* 181 */       this.expectedConnectionTypeCode = assembleConnectionTypeCode(this.jdbcUrl, this.jdbcUsername, this.jdbcPassword);
/*     */       
/* 183 */       Resources.instantiate(this.jdbcDriver);
/*     */     
/*     */     }
/* 186 */     catch (Exception e) {
/* 187 */       log.error("SimpleDataSource: Error while loading properties. Cause: " + e.toString(), e);
/* 188 */       throw new NestedRuntimeException("SimpleDataSource: Error while loading properties. Cause: " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private int assembleConnectionTypeCode(String url, String username, String password) {
/* 193 */     return ("" + url + username + password).hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Connection getConnection() throws SQLException {
/* 200 */     return popConnection(this.jdbcUsername, this.jdbcPassword).getProxyConnection();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Connection getConnection(String username, String password) throws SQLException {
/* 207 */     return popConnection(username, password).getProxyConnection();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLoginTimeout(int loginTimeout) throws SQLException {
/* 214 */     DriverManager.setLoginTimeout(loginTimeout);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLoginTimeout() throws SQLException {
/* 221 */     return DriverManager.getLoginTimeout();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLogWriter(PrintWriter logWriter) throws SQLException {
/* 228 */     DriverManager.setLogWriter(logWriter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PrintWriter getLogWriter() throws SQLException {
/* 235 */     return DriverManager.getLogWriter();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPoolPingConnectionsNotUsedFor() {
/* 244 */     return this.poolPingConnectionsNotUsedFor;
/*     */   }
/*     */   
/*     */   public String getJdbcDriver() {
/* 248 */     return this.jdbcDriver;
/*     */   }
/*     */   
/*     */   public String getJdbcUrl() {
/* 252 */     return this.jdbcUrl;
/*     */   }
/*     */   
/*     */   public String getJdbcUsername() {
/* 256 */     return this.jdbcUsername;
/*     */   }
/*     */   
/*     */   public String getJdbcPassword() {
/* 260 */     return this.jdbcPassword;
/*     */   }
/*     */   
/*     */   public int getPoolMaximumActiveConnections() {
/* 264 */     return this.poolMaximumActiveConnections;
/*     */   }
/*     */   
/*     */   public int getPoolMaximumIdleConnections() {
/* 268 */     return this.poolMaximumIdleConnections;
/*     */   }
/*     */   
/*     */   public int getPoolMaximumCheckoutTime() {
/* 272 */     return this.poolMaximumCheckoutTime;
/*     */   }
/*     */   
/*     */   public int getPoolTimeToWait() {
/* 276 */     return this.poolTimeToWait;
/*     */   }
/*     */   
/*     */   public String getPoolPingQuery() {
/* 280 */     return this.poolPingQuery;
/*     */   }
/*     */   
/*     */   public boolean isPoolPingEnabled() {
/* 284 */     return this.poolPingEnabled;
/*     */   }
/*     */   
/*     */   public int getPoolPingConnectionsOlderThan() {
/* 288 */     return this.poolPingConnectionsOlderThan;
/*     */   }
/*     */   
/*     */   private int getExpectedConnectionTypeCode() {
/* 292 */     return this.expectedConnectionTypeCode;
/*     */   }
/*     */   
/*     */   public long getRequestCount() {
/* 296 */     synchronized (POOL_LOCK) {
/* 297 */       return this.requestCount;
/*     */     } 
/*     */   }
/*     */   
/*     */   public long getAverageRequestTime() {
/* 302 */     synchronized (POOL_LOCK) {
/* 303 */       return (this.requestCount == 0L) ? 0L : (this.accumulatedRequestTime / this.requestCount);
/*     */     } 
/*     */   }
/*     */   
/*     */   public long getAverageWaitTime() {
/* 308 */     synchronized (POOL_LOCK) {
/* 309 */       return (this.hadToWaitCount == 0L) ? 0L : (this.accumulatedWaitTime / this.hadToWaitCount);
/*     */     } 
/*     */   }
/*     */   
/*     */   public long getHadToWaitCount() {
/* 314 */     synchronized (POOL_LOCK) {
/* 315 */       return this.hadToWaitCount;
/*     */     } 
/*     */   }
/*     */   
/*     */   public long getBadConnectionCount() {
/* 320 */     synchronized (POOL_LOCK) {
/* 321 */       return this.badConnectionCount;
/*     */     } 
/*     */   }
/*     */   
/*     */   public long getClaimedOverdueConnectionCount() {
/* 326 */     synchronized (POOL_LOCK) {
/* 327 */       return this.claimedOverdueConnectionCount;
/*     */     } 
/*     */   }
/*     */   
/*     */   public long getAverageOverdueCheckoutTime() {
/* 332 */     synchronized (POOL_LOCK) {
/* 333 */       return (this.claimedOverdueConnectionCount == 0L) ? 0L : (this.accumulatedCheckoutTimeOfOverdueConnections / this.claimedOverdueConnectionCount);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public long getAverageCheckoutTime() {
/* 339 */     synchronized (POOL_LOCK) {
/* 340 */       return (this.requestCount == 0L) ? 0L : (this.accumulatedCheckoutTime / this.requestCount);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getStatus() {
/* 345 */     StringBuffer buffer = new StringBuffer();
/*     */     
/* 347 */     buffer.append("\n===============================================================");
/* 348 */     buffer.append("\n jdbcDriver                     " + this.jdbcDriver);
/* 349 */     buffer.append("\n jdbcUrl                        " + this.jdbcUrl);
/* 350 */     buffer.append("\n jdbcUsername                   " + this.jdbcUsername);
/* 351 */     buffer.append("\n jdbcPassword                   " + ((this.jdbcPassword == null) ? "NULL" : "************"));
/* 352 */     buffer.append("\n poolMaxActiveConnections       " + this.poolMaximumActiveConnections);
/* 353 */     buffer.append("\n poolMaxIdleConnections         " + this.poolMaximumIdleConnections);
/* 354 */     buffer.append("\n poolMaxCheckoutTime            " + this.poolMaximumCheckoutTime);
/* 355 */     buffer.append("\n poolTimeToWait                 " + this.poolTimeToWait);
/* 356 */     buffer.append("\n poolPingEnabled                " + this.poolPingEnabled);
/* 357 */     buffer.append("\n poolPingQuery                  " + this.poolPingQuery);
/* 358 */     buffer.append("\n poolPingConnectionsOlderThan   " + this.poolPingConnectionsOlderThan);
/* 359 */     buffer.append("\n poolPingConnectionsNotUsedFor  " + this.poolPingConnectionsNotUsedFor);
/* 360 */     buffer.append("\n --------------------------------------------------------------");
/* 361 */     buffer.append("\n activeConnections              " + this.activeConnections.size());
/* 362 */     buffer.append("\n idleConnections                " + this.idleConnections.size());
/* 363 */     buffer.append("\n requestCount                   " + getRequestCount());
/* 364 */     buffer.append("\n averageRequestTime             " + getAverageRequestTime());
/* 365 */     buffer.append("\n averageCheckoutTime            " + getAverageCheckoutTime());
/* 366 */     buffer.append("\n claimedOverdue                 " + getClaimedOverdueConnectionCount());
/* 367 */     buffer.append("\n averageOverdueCheckoutTime     " + getAverageOverdueCheckoutTime());
/* 368 */     buffer.append("\n hadToWait                      " + getHadToWaitCount());
/* 369 */     buffer.append("\n averageWaitTime                " + getAverageWaitTime());
/* 370 */     buffer.append("\n badConnectionCount             " + getBadConnectionCount());
/* 371 */     buffer.append("\n===============================================================");
/* 372 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public void forceCloseAll() {
/* 376 */     synchronized (POOL_LOCK) {
/* 377 */       int i; for (i = this.activeConnections.size(); i > 0; i--) {
/*     */         try {
/* 379 */           SimplePooledConnection conn = this.activeConnections.remove(i - 1);
/* 380 */           conn.invalidate();
/*     */           
/* 382 */           Connection realConn = conn.getRealConnection();
/* 383 */           if (!realConn.getAutoCommit()) {
/* 384 */             realConn.rollback();
/*     */           }
/* 386 */           realConn.close();
/* 387 */         } catch (Exception e) {}
/*     */       } 
/*     */ 
/*     */       
/* 391 */       for (i = this.idleConnections.size(); i > 0; i--) {
/*     */         try {
/* 393 */           SimplePooledConnection conn = this.idleConnections.remove(i - 1);
/* 394 */           conn.invalidate();
/*     */           
/* 396 */           Connection realConn = conn.getRealConnection();
/* 397 */           if (!realConn.getAutoCommit()) {
/* 398 */             realConn.rollback();
/*     */           }
/* 400 */           realConn.close();
/* 401 */         } catch (Exception e) {}
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 406 */     if (log.isDebugEnabled()) {
/* 407 */       log.debug("SimpleDataSource forcefully closed/removed all connections.");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void pushConnection(SimplePooledConnection conn) throws SQLException {
/* 414 */     synchronized (POOL_LOCK) {
/* 415 */       this.activeConnections.remove(conn);
/* 416 */       if (conn.isValid()) {
/* 417 */         if (this.idleConnections.size() < this.poolMaximumIdleConnections && conn.getConnectionTypeCode() == getExpectedConnectionTypeCode()) {
/* 418 */           this.accumulatedCheckoutTime += conn.getCheckoutTime();
/* 419 */           if (!conn.getRealConnection().getAutoCommit()) {
/* 420 */             conn.getRealConnection().rollback();
/*     */           }
/* 422 */           SimplePooledConnection newConn = new SimplePooledConnection(conn.getRealConnection(), this);
/* 423 */           this.idleConnections.add(newConn);
/* 424 */           newConn.setCreatedTimestamp(conn.getCreatedTimestamp());
/* 425 */           newConn.setLastUsedTimestamp(conn.getLastUsedTimestamp());
/* 426 */           conn.invalidate();
/* 427 */           if (log.isDebugEnabled()) {
/* 428 */             log.debug("Returned connection " + newConn.getRealHashCode() + " to pool.");
/*     */           }
/* 430 */           POOL_LOCK.notifyAll();
/*     */         } else {
/* 432 */           this.accumulatedCheckoutTime += conn.getCheckoutTime();
/* 433 */           if (!conn.getRealConnection().getAutoCommit()) {
/* 434 */             conn.getRealConnection().rollback();
/*     */           }
/* 436 */           conn.getRealConnection().close();
/* 437 */           if (log.isDebugEnabled()) {
/* 438 */             log.debug("Closed connection " + conn.getRealHashCode() + ".");
/*     */           }
/* 440 */           conn.invalidate();
/*     */         } 
/*     */       } else {
/* 443 */         if (log.isDebugEnabled()) {
/* 444 */           log.debug("A bad connection (" + conn.getRealHashCode() + ") attempted to return to the pool, discarding connection.");
/*     */         }
/* 446 */         this.badConnectionCount++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private SimplePooledConnection popConnection(String username, String password) throws SQLException {
/* 453 */     boolean countedWait = false;
/* 454 */     SimplePooledConnection conn = null;
/* 455 */     long t = System.currentTimeMillis();
/* 456 */     int localBadConnectionCount = 0;
/*     */     
/* 458 */     while (conn == null) {
/* 459 */       synchronized (POOL_LOCK) {
/* 460 */         if (this.idleConnections.size() > 0) {
/*     */           
/* 462 */           conn = this.idleConnections.remove(0);
/* 463 */           if (log.isDebugEnabled()) {
/* 464 */             log.debug("Checked out connection " + conn.getRealHashCode() + " from pool.");
/*     */           
/*     */           }
/*     */         }
/* 468 */         else if (this.activeConnections.size() < this.poolMaximumActiveConnections) {
/*     */           
/* 470 */           if (this.useDriverProps) {
/* 471 */             conn = new SimplePooledConnection(DriverManager.getConnection(this.jdbcUrl, this.driverProps), this);
/*     */           } else {
/* 473 */             conn = new SimplePooledConnection(DriverManager.getConnection(this.jdbcUrl, this.jdbcUsername, this.jdbcPassword), this);
/*     */           } 
/* 475 */           Connection realConn = conn.getRealConnection();
/* 476 */           if (realConn.getAutoCommit() != this.jdbcDefaultAutoCommit) {
/* 477 */             realConn.setAutoCommit(this.jdbcDefaultAutoCommit);
/*     */           }
/* 479 */           if (log.isDebugEnabled()) {
/* 480 */             log.debug("Created connection " + conn.getRealHashCode() + ".");
/*     */           }
/*     */         } else {
/*     */           
/* 484 */           SimplePooledConnection oldestActiveConnection = this.activeConnections.get(0);
/* 485 */           long longestCheckoutTime = oldestActiveConnection.getCheckoutTime();
/* 486 */           if (longestCheckoutTime > this.poolMaximumCheckoutTime) {
/*     */             
/* 488 */             this.claimedOverdueConnectionCount++;
/* 489 */             this.accumulatedCheckoutTimeOfOverdueConnections += longestCheckoutTime;
/* 490 */             this.accumulatedCheckoutTime += longestCheckoutTime;
/* 491 */             this.activeConnections.remove(oldestActiveConnection);
/* 492 */             if (!oldestActiveConnection.getRealConnection().getAutoCommit()) {
/* 493 */               oldestActiveConnection.getRealConnection().rollback();
/*     */             }
/* 495 */             conn = new SimplePooledConnection(oldestActiveConnection.getRealConnection(), this);
/* 496 */             oldestActiveConnection.invalidate();
/* 497 */             if (log.isDebugEnabled()) {
/* 498 */               log.debug("Claimed overdue connection " + conn.getRealHashCode() + ".");
/*     */             }
/*     */           } else {
/*     */             
/*     */             try {
/* 503 */               if (!countedWait) {
/* 504 */                 this.hadToWaitCount++;
/* 505 */                 countedWait = true;
/*     */               } 
/* 507 */               if (log.isDebugEnabled()) {
/* 508 */                 log.debug("Waiting as long as " + this.poolTimeToWait + " milliseconds for connection.");
/*     */               }
/* 510 */               long wt = System.currentTimeMillis();
/* 511 */               POOL_LOCK.wait(this.poolTimeToWait);
/* 512 */               this.accumulatedWaitTime += System.currentTimeMillis() - wt;
/* 513 */             } catch (InterruptedException e) {
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 519 */         if (conn != null) {
/* 520 */           if (conn.isValid()) {
/* 521 */             if (!conn.getRealConnection().getAutoCommit()) {
/* 522 */               conn.getRealConnection().rollback();
/*     */             }
/* 524 */             conn.setConnectionTypeCode(assembleConnectionTypeCode(this.jdbcUrl, username, password));
/* 525 */             conn.setCheckoutTimestamp(System.currentTimeMillis());
/* 526 */             conn.setLastUsedTimestamp(System.currentTimeMillis());
/* 527 */             this.activeConnections.add(conn);
/* 528 */             this.requestCount++;
/* 529 */             this.accumulatedRequestTime += System.currentTimeMillis() - t;
/*     */           } else {
/* 531 */             if (log.isDebugEnabled()) {
/* 532 */               log.debug("A bad connection (" + conn.getRealHashCode() + ") was returned from the pool, getting another connection.");
/*     */             }
/* 534 */             this.badConnectionCount++;
/* 535 */             localBadConnectionCount++;
/* 536 */             conn = null;
/* 537 */             if (localBadConnectionCount > this.poolMaximumIdleConnections + 3) {
/* 538 */               if (log.isDebugEnabled()) {
/* 539 */                 log.debug("SimpleDataSource: Could not get a good connection to the database.");
/*     */               }
/* 541 */               throw new SQLException("SimpleDataSource: Could not get a good connection to the database.");
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 549 */     if (conn == null) {
/* 550 */       if (log.isDebugEnabled()) {
/* 551 */         log.debug("SimpleDataSource: Unknown severe error condition.  The connection pool returned a null connection.");
/*     */       }
/* 553 */       throw new SQLException("SimpleDataSource: Unknown severe error condition.  The connection pool returned a null connection.");
/*     */     } 
/*     */     
/* 556 */     return conn;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean pingConnection(SimplePooledConnection conn) {
/* 565 */     boolean result = true;
/*     */     
/*     */     try {
/* 568 */       result = !conn.getRealConnection().isClosed();
/* 569 */     } catch (SQLException e) {
/* 570 */       result = false;
/*     */     } 
/*     */     
/* 573 */     if (result && 
/* 574 */       this.poolPingEnabled && ((
/* 575 */       this.poolPingConnectionsOlderThan > 0 && conn.getAge() > this.poolPingConnectionsOlderThan) || (this.poolPingConnectionsNotUsedFor > 0 && conn.getTimeElapsedSinceLastUse() > this.poolPingConnectionsNotUsedFor))) {
/*     */       
/*     */       try {
/*     */         
/* 579 */         if (log.isDebugEnabled()) {
/* 580 */           log.debug("Testing connection " + conn.getRealHashCode() + "...");
/*     */         }
/* 582 */         Connection realConn = conn.getRealConnection();
/* 583 */         Statement statement = realConn.createStatement();
/* 584 */         ResultSet rs = statement.executeQuery(this.poolPingQuery);
/* 585 */         rs.close();
/* 586 */         statement.close();
/* 587 */         if (!realConn.getAutoCommit()) {
/* 588 */           realConn.rollback();
/*     */         }
/* 590 */         result = true;
/* 591 */         if (log.isDebugEnabled()) {
/* 592 */           log.debug("Connection " + conn.getRealHashCode() + " is GOOD!");
/*     */         }
/* 594 */       } catch (Exception e) {
/*     */         try {
/* 596 */           conn.getRealConnection().close();
/* 597 */         } catch (Exception e2) {}
/*     */ 
/*     */         
/* 600 */         result = false;
/* 601 */         if (log.isDebugEnabled()) {
/* 602 */           log.debug("Connection " + conn.getRealHashCode() + " is BAD!");
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 608 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Connection unwrapConnection(Connection conn) {
/* 619 */     if (conn instanceof SimplePooledConnection) {
/* 620 */       return ((SimplePooledConnection)conn).getRealConnection();
/*     */     }
/* 622 */     return conn;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/* 627 */     forceCloseAll();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class SimplePooledConnection
/*     */     implements InvocationHandler
/*     */   {
/*     */     private static final String CLOSE = "close";
/*     */ 
/*     */     
/* 638 */     private static final Class[] IFACES = new Class[] { (SimpleDataSource.class$java$sql$Connection == null) ? (SimpleDataSource.class$java$sql$Connection = SimpleDataSource.class$("java.sql.Connection")) : SimpleDataSource.class$java$sql$Connection };
/*     */     
/* 640 */     private int hashCode = 0;
/*     */     
/*     */     private SimpleDataSource dataSource;
/*     */     
/*     */     private Connection realConnection;
/*     */     
/*     */     private Connection proxyConnection;
/*     */     
/*     */     private long checkoutTimestamp;
/*     */     
/*     */     private long createdTimestamp;
/*     */     
/*     */     private long lastUsedTimestamp;
/*     */     private int connectionTypeCode;
/*     */     private boolean valid;
/*     */     
/*     */     public SimplePooledConnection(Connection connection, SimpleDataSource dataSource) {
/* 657 */       this.hashCode = connection.hashCode();
/* 658 */       this.realConnection = connection;
/* 659 */       this.dataSource = dataSource;
/* 660 */       this.createdTimestamp = System.currentTimeMillis();
/* 661 */       this.lastUsedTimestamp = System.currentTimeMillis();
/* 662 */       this.valid = true;
/*     */       
/* 664 */       this.proxyConnection = (Connection)Proxy.newProxyInstance(((SimpleDataSource.class$java$sql$Connection == null) ? (SimpleDataSource.class$java$sql$Connection = SimpleDataSource.class$("java.sql.Connection")) : SimpleDataSource.class$java$sql$Connection).getClassLoader(), IFACES, this);
/*     */     }
/*     */     
/*     */     public void invalidate() {
/* 668 */       this.valid = false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isValid() {
/* 675 */       return (this.valid && this.realConnection != null && this.dataSource.pingConnection(this));
/*     */     }
/*     */     
/*     */     public Connection getRealConnection() {
/* 679 */       return this.realConnection;
/*     */     }
/*     */     
/*     */     public Connection getProxyConnection() {
/* 683 */       return this.proxyConnection;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getRealHashCode() {
/* 692 */       if (this.realConnection == null) {
/* 693 */         return 0;
/*     */       }
/* 695 */       return this.realConnection.hashCode();
/*     */     }
/*     */ 
/*     */     
/*     */     public int getConnectionTypeCode() {
/* 700 */       return this.connectionTypeCode;
/*     */     }
/*     */     
/*     */     public void setConnectionTypeCode(int connectionTypeCode) {
/* 704 */       this.connectionTypeCode = connectionTypeCode;
/*     */     }
/*     */     
/*     */     public long getCreatedTimestamp() {
/* 708 */       return this.createdTimestamp;
/*     */     }
/*     */     
/*     */     public void setCreatedTimestamp(long createdTimestamp) {
/* 712 */       this.createdTimestamp = createdTimestamp;
/*     */     }
/*     */     
/*     */     public long getLastUsedTimestamp() {
/* 716 */       return this.lastUsedTimestamp;
/*     */     }
/*     */     
/*     */     public void setLastUsedTimestamp(long lastUsedTimestamp) {
/* 720 */       this.lastUsedTimestamp = lastUsedTimestamp;
/*     */     }
/*     */     
/*     */     public long getTimeElapsedSinceLastUse() {
/* 724 */       return System.currentTimeMillis() - this.lastUsedTimestamp;
/*     */     }
/*     */     
/*     */     public long getAge() {
/* 728 */       return System.currentTimeMillis() - this.createdTimestamp;
/*     */     }
/*     */     
/*     */     public long getCheckoutTimestamp() {
/* 732 */       return this.checkoutTimestamp;
/*     */     }
/*     */     
/*     */     public void setCheckoutTimestamp(long timestamp) {
/* 736 */       this.checkoutTimestamp = timestamp;
/*     */     }
/*     */     
/*     */     public long getCheckoutTime() {
/* 740 */       return System.currentTimeMillis() - this.checkoutTimestamp;
/*     */     }
/*     */     
/*     */     private Connection getValidConnection() {
/* 744 */       if (!this.valid) {
/* 745 */         throw new NestedRuntimeException("Error accessing SimplePooledConnection.  Connection has been invalidated (probably released back to the pool).");
/*     */       }
/* 747 */       return this.realConnection;
/*     */     }
/*     */     
/*     */     public int hashCode() {
/* 751 */       return this.hashCode;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 762 */       if (obj instanceof SimplePooledConnection)
/* 763 */         return (this.realConnection.hashCode() == ((SimplePooledConnection)obj).realConnection.hashCode()); 
/* 764 */       if (obj instanceof Connection) {
/* 765 */         return (this.hashCode == obj.hashCode());
/*     */       }
/* 767 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
/* 786 */       String methodName = method.getName();
/* 787 */       if ("close".hashCode() == methodName.hashCode() && "close".equals(methodName)) {
/* 788 */         this.dataSource.pushConnection(this);
/* 789 */         return null;
/*     */       } 
/*     */       try {
/* 792 */         return method.invoke(getValidConnection(), args);
/* 793 */       } catch (Throwable t) {
/* 794 */         throw ClassInfo.unwrapThrowable(t);
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/SimpleDataSource.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */