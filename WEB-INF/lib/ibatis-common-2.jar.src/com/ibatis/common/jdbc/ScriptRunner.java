/*     */ package com.ibatis.common.jdbc;
/*     */ 
/*     */ import com.ibatis.common.resources.Resources;
/*     */ import java.io.IOException;
/*     */ import java.io.LineNumberReader;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.Reader;
/*     */ import java.sql.Connection;
/*     */ import java.sql.DriverManager;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.ResultSetMetaData;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
/*     */ import java.util.Map;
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
/*     */ public class ScriptRunner
/*     */ {
/*     */   private String driver;
/*     */   private String url;
/*     */   private String username;
/*     */   private String password;
/*     */   private boolean stopOnError;
/*     */   private boolean autoCommit;
/*  35 */   private PrintWriter logWriter = new PrintWriter(System.out);
/*  36 */   private PrintWriter errorLogWriter = new PrintWriter(System.err);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ScriptRunner() {
/*  42 */     this.stopOnError = false;
/*  43 */     this.autoCommit = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ScriptRunner(Map props) {
/*  52 */     setDriver((String)props.get("driver"));
/*  53 */     setUrl((String)props.get("url"));
/*  54 */     setUsername((String)props.get("username"));
/*  55 */     setPassword((String)props.get("password"));
/*  56 */     setStopOnError("true".equals(props.get("stopOnError")));
/*  57 */     setAutoCommit("true".equals(props.get("autoCommit")));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStopOnError() {
/*  66 */     return this.stopOnError;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStopOnError(boolean stopOnError) {
/*  75 */     this.stopOnError = stopOnError;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAutoCommit() {
/*  84 */     return this.autoCommit;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAutoCommit(boolean autoCommit) {
/*  93 */     this.autoCommit = autoCommit;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PrintWriter getLogWriter() {
/* 102 */     return this.logWriter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLogWriter(PrintWriter logWriter) {
/* 111 */     this.logWriter = logWriter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PrintWriter getErrorLogWriter() {
/* 120 */     return this.errorLogWriter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setErrorLogWriter(PrintWriter errorLogWriter) {
/* 129 */     this.errorLogWriter = errorLogWriter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDriver() {
/* 138 */     return this.driver;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDriver(String driver) {
/* 147 */     this.driver = driver;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUrl() {
/* 156 */     return this.url;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUrl(String url) {
/* 165 */     this.url = url;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsername() {
/* 174 */     return this.username;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUsername(String username) {
/* 183 */     this.username = username;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPassword() {
/* 192 */     return this.password;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPassword(String password) {
/* 201 */     this.password = password;
/*     */   }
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
/*     */   public void runScript(Reader reader) throws ClassNotFoundException, SQLException, IOException, IllegalAccessException, InstantiationException {
/* 217 */     DriverManager.registerDriver(Resources.classForName(this.driver).newInstance());
/* 218 */     Connection conn = DriverManager.getConnection(this.url, this.username, this.password);
/* 219 */     if (conn.getAutoCommit() != this.autoCommit) {
/* 220 */       conn.setAutoCommit(this.autoCommit);
/*     */     }
/* 222 */     runScript(conn, reader);
/* 223 */     conn.close();
/*     */   }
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
/*     */   public void runScript(Connection conn, Reader reader) throws IOException, SQLException {
/* 236 */     StringBuffer command = null;
/*     */     try {
/* 238 */       LineNumberReader lineReader = new LineNumberReader(reader);
/* 239 */       String line = null;
/* 240 */       while ((line = lineReader.readLine()) != null) {
/* 241 */         if (command == null) {
/* 242 */           command = new StringBuffer();
/*     */         }
/* 244 */         String trimmedLine = line.trim();
/* 245 */         if (trimmedLine.startsWith("--")) {
/* 246 */           println(trimmedLine);
/*     */           
/*     */           continue;
/*     */         } 
/* 250 */         if (trimmedLine.length() < 1 || trimmedLine.startsWith("//"))
/*     */           continue; 
/* 252 */         if (trimmedLine.endsWith(";")) {
/* 253 */           command.append(line.substring(0, line.lastIndexOf(";")));
/* 254 */           command.append(" ");
/* 255 */           Statement statement = conn.createStatement();
/*     */           
/* 257 */           println(command);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 262 */           boolean hasResults = false;
/* 263 */           if (this.stopOnError) {
/* 264 */             hasResults = statement.execute(command.toString());
/*     */           } else {
/*     */             try {
/* 267 */               statement.execute(command.toString());
/* 268 */             } catch (SQLException e) {
/* 269 */               e.fillInStackTrace();
/* 270 */               printlnError("Error executing: " + command);
/* 271 */               printlnError(e);
/*     */             } 
/*     */           } 
/*     */           
/* 275 */           if (this.autoCommit && !conn.getAutoCommit()) {
/* 276 */             conn.commit();
/*     */           }
/*     */           
/* 279 */           ResultSet rs = statement.getResultSet();
/* 280 */           if (hasResults && rs != null) {
/* 281 */             ResultSetMetaData md = rs.getMetaData();
/* 282 */             int cols = md.getColumnCount(); int i;
/* 283 */             for (i = 0; i < cols; i++) {
/* 284 */               String name = md.getColumnName(i);
/* 285 */               print(name + "\t");
/*     */             } 
/* 287 */             println("");
/* 288 */             while (rs.next()) {
/* 289 */               for (i = 0; i < cols; i++) {
/* 290 */                 String value = rs.getString(i);
/* 291 */                 print(value + "\t");
/*     */               } 
/* 293 */               println("");
/*     */             } 
/*     */           } 
/*     */           
/* 297 */           command = null;
/*     */           try {
/* 299 */             statement.close();
/* 300 */           } catch (Exception e) {}
/*     */ 
/*     */           
/* 303 */           Thread.yield(); continue;
/*     */         } 
/* 305 */         command.append(line);
/* 306 */         command.append(" ");
/*     */       } 
/*     */       
/* 309 */       if (!this.autoCommit) {
/* 310 */         conn.commit();
/*     */       }
/* 312 */     } catch (SQLException e) {
/* 313 */       e.fillInStackTrace();
/* 314 */       printlnError("Error executing: " + command);
/* 315 */       printlnError(e);
/*     */       
/* 317 */       throw e;
/* 318 */     } catch (IOException e) {
/* 319 */       e.fillInStackTrace();
/* 320 */       printlnError("Error executing: " + command);
/* 321 */       printlnError(e);
/*     */       
/* 323 */       throw e;
/*     */     } finally {
/* 325 */       conn.rollback();
/* 326 */       flush();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void print(Object o) {
/* 331 */     if (this.logWriter != null) {
/* 332 */       System.out.print(o);
/*     */     }
/*     */   }
/*     */   
/*     */   private void println(Object o) {
/* 337 */     if (this.logWriter != null) {
/* 338 */       this.logWriter.println(o);
/*     */     }
/*     */   }
/*     */   
/*     */   private void printlnError(Object o) {
/* 343 */     if (this.errorLogWriter != null) {
/* 344 */       this.errorLogWriter.println(o);
/*     */     }
/*     */   }
/*     */   
/*     */   private void flush() {
/* 349 */     if (this.logWriter != null) {
/* 350 */       this.logWriter.flush();
/*     */     }
/* 352 */     if (this.errorLogWriter != null)
/* 353 */       this.errorLogWriter.flush(); 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/jdbc/ScriptRunner.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */