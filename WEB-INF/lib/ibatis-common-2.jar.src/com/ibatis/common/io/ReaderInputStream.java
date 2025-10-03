/*     */ package com.ibatis.common.io;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.io.Reader;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.io.Writer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReaderInputStream
/*     */   extends InputStream
/*     */ {
/*     */   protected Reader reader;
/*     */   protected ByteArrayOutputStream byteArrayOut;
/*     */   protected Writer writer;
/*     */   protected char[] chars;
/*     */   protected byte[] buffer;
/*     */   protected int index;
/*     */   protected int length;
/*     */   
/*     */   public ReaderInputStream(Reader reader) {
/*  58 */     this.reader = reader;
/*  59 */     this.byteArrayOut = new ByteArrayOutputStream();
/*  60 */     this.writer = new OutputStreamWriter(this.byteArrayOut);
/*  61 */     this.chars = new char[1024];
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
/*     */   public ReaderInputStream(Reader reader, String encoding) throws UnsupportedEncodingException {
/*  73 */     this.reader = reader;
/*  74 */     this.byteArrayOut = new ByteArrayOutputStream();
/*  75 */     this.writer = new OutputStreamWriter(this.byteArrayOut, encoding);
/*  76 */     this.chars = new char[1024];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/*  83 */     if (this.index >= this.length)
/*  84 */       fillBuffer(); 
/*  85 */     if (this.index >= this.length)
/*  86 */       return -1; 
/*  87 */     return 0xFF & this.buffer[this.index++];
/*     */   }
/*     */   
/*     */   protected void fillBuffer() throws IOException {
/*  91 */     if (this.length < 0)
/*     */       return; 
/*  93 */     int numChars = this.reader.read(this.chars);
/*  94 */     if (numChars < 0) {
/*  95 */       this.length = -1;
/*     */     } else {
/*  97 */       this.byteArrayOut.reset();
/*  98 */       this.writer.write(this.chars, 0, numChars);
/*  99 */       this.writer.flush();
/* 100 */       this.buffer = this.byteArrayOut.toByteArray();
/* 101 */       this.length = this.buffer.length;
/* 102 */       this.index = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] data, int off, int len) throws IOException {
/* 110 */     if (this.index >= this.length)
/* 111 */       fillBuffer(); 
/* 112 */     if (this.index >= this.length)
/* 113 */       return -1; 
/* 114 */     int amount = Math.min(len, this.length - this.index);
/* 115 */     System.arraycopy(this.buffer, this.index, data, off, amount);
/* 116 */     this.index += amount;
/* 117 */     return amount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int available() throws IOException {
/* 124 */     return (this.index < this.length) ? (this.length - this.index) : ((this.length >= 0 && this.reader.ready()) ? 1 : 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 132 */     this.reader.close();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/io/ReaderInputStream.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */