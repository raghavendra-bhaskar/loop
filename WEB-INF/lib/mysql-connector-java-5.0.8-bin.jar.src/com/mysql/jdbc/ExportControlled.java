/*    */ package com.mysql.jdbc;
/*    */ 
/*    */ import java.io.BufferedInputStream;
/*    */ import java.io.BufferedOutputStream;
/*    */ import java.io.IOException;
/*    */ import javax.net.ssl.SSLSocket;
/*    */ import javax.net.ssl.SSLSocketFactory;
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
/*    */ public class ExportControlled
/*    */ {
/*    */   protected static boolean enabled() {
/* 43 */     return true;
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
/*    */ 
/*    */ 
/*    */   
/*    */   protected static void transformSocketToSSLSocket(MysqlIO mysqlIO) throws CommunicationsException {
/* 61 */     SSLSocketFactory sslFact = (SSLSocketFactory)SSLSocketFactory.getDefault();
/*    */ 
/*    */     
/*    */     try {
/* 65 */       mysqlIO.mysqlConnection = sslFact.createSocket(mysqlIO.mysqlConnection, mysqlIO.host, mysqlIO.port, true);
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 70 */       ((SSLSocket)mysqlIO.mysqlConnection).setEnabledProtocols(new String[] { "TLSv1" });
/*    */       
/* 72 */       ((SSLSocket)mysqlIO.mysqlConnection).startHandshake();
/*    */ 
/*    */       
/* 75 */       if (mysqlIO.connection.getUseUnbufferedInput()) {
/* 76 */         mysqlIO.mysqlInput = mysqlIO.mysqlConnection.getInputStream();
/*    */       } else {
/* 78 */         mysqlIO.mysqlInput = new BufferedInputStream(mysqlIO.mysqlConnection.getInputStream(), 16384);
/*    */       } 
/*    */ 
/*    */       
/* 82 */       mysqlIO.mysqlOutput = new BufferedOutputStream(mysqlIO.mysqlConnection.getOutputStream(), 16384);
/*    */ 
/*    */       
/* 85 */       mysqlIO.mysqlOutput.flush();
/* 86 */     } catch (IOException ioEx) {
/* 87 */       throw new CommunicationsException(mysqlIO.connection, mysqlIO.lastPacketSentTimeMs, ioEx);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/mysql-connector-java-5.0.8-bin.jar!/com/mysql/jdbc/ExportControlled.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */