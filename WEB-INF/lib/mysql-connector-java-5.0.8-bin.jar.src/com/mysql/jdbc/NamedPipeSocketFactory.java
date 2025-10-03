/*     */ package com.mysql.jdbc;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.RandomAccessFile;
/*     */ import java.net.Socket;
/*     */ import java.net.SocketException;
/*     */ import java.util.Properties;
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
/*     */ public class NamedPipeSocketFactory
/*     */   implements SocketFactory
/*     */ {
/*     */   private static final String NAMED_PIPE_PROP_NAME = "namedPipePath";
/*     */   private Socket namedPipeSocket;
/*     */   
/*     */   class NamedPipeSocket
/*     */     extends Socket
/*     */   {
/*     */     private boolean isClosed;
/*     */     private RandomAccessFile namedPipeFile;
/*     */     private final NamedPipeSocketFactory this$0;
/*     */     
/*     */     NamedPipeSocket(NamedPipeSocketFactory this$0, String filePath) throws IOException {
/*  51 */       this.this$0 = this$0; this.isClosed = false;
/*  52 */       if (filePath == null || filePath.length() == 0) {
/*  53 */         throw new IOException(Messages.getString("NamedPipeSocketFactory.4"));
/*     */       }
/*     */ 
/*     */       
/*  57 */       this.namedPipeFile = new RandomAccessFile(filePath, "rw");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public synchronized void close() throws IOException {
/*  64 */       this.namedPipeFile.close();
/*  65 */       this.isClosed = true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InputStream getInputStream() throws IOException {
/*  72 */       return new NamedPipeSocketFactory.RandomAccessFileInputStream(this.this$0, this.namedPipeFile);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public OutputStream getOutputStream() throws IOException {
/*  79 */       return new NamedPipeSocketFactory.RandomAccessFileOutputStream(this.this$0, this.namedPipeFile);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isClosed() {
/*  86 */       return this.isClosed;
/*     */     }
/*     */   }
/*     */   
/*     */   class RandomAccessFileInputStream
/*     */     extends InputStream {
/*     */     RandomAccessFile raFile;
/*     */     private final NamedPipeSocketFactory this$0;
/*     */     
/*     */     RandomAccessFileInputStream(NamedPipeSocketFactory this$0, RandomAccessFile file) {
/*  96 */       this.this$0 = this$0;
/*  97 */       this.raFile = file;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int available() throws IOException {
/* 104 */       return -1;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void close() throws IOException {
/* 111 */       this.raFile.close();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int read() throws IOException {
/* 118 */       return this.raFile.read();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int read(byte[] b) throws IOException {
/* 125 */       return this.raFile.read(b);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int read(byte[] b, int off, int len) throws IOException {
/* 132 */       return this.raFile.read(b, off, len);
/*     */     }
/*     */   }
/*     */   
/*     */   class RandomAccessFileOutputStream
/*     */     extends OutputStream {
/*     */     RandomAccessFile raFile;
/*     */     private final NamedPipeSocketFactory this$0;
/*     */     
/*     */     RandomAccessFileOutputStream(NamedPipeSocketFactory this$0, RandomAccessFile file) {
/* 142 */       this.this$0 = this$0;
/* 143 */       this.raFile = file;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void close() throws IOException {
/* 150 */       this.raFile.close();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void write(byte[] b) throws IOException {
/* 157 */       this.raFile.write(b);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void write(byte[] b, int off, int len) throws IOException {
/* 164 */       this.raFile.write(b, off, len);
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
/*     */     public void write(int b) throws IOException {}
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
/*     */   public Socket afterHandshake() throws SocketException, IOException {
/* 189 */     return this.namedPipeSocket;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Socket beforeHandshake() throws SocketException, IOException {
/* 196 */     return this.namedPipeSocket;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Socket connect(String host, int portNumber, Properties props) throws SocketException, IOException {
/* 204 */     String namedPipePath = props.getProperty("namedPipePath");
/*     */     
/* 206 */     if (namedPipePath == null) {
/* 207 */       namedPipePath = "\\\\.\\pipe\\MySQL";
/* 208 */     } else if (namedPipePath.length() == 0) {
/* 209 */       throw new SocketException(Messages.getString("NamedPipeSocketFactory.2") + "namedPipePath" + Messages.getString("NamedPipeSocketFactory.3"));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     this.namedPipeSocket = new NamedPipeSocket(this, namedPipePath);
/*     */     
/* 217 */     return this.namedPipeSocket;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/mysql-connector-java-5.0.8-bin.jar!/com/mysql/jdbc/NamedPipeSocketFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */