/*    */ package org.apache.struts.upload;
/*    */ 
/*    */ import java.io.IOException;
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
/*    */ public class ContentLengthExceededException
/*    */   extends IOException
/*    */ {
/*    */   protected String message;
/*    */   
/*    */   public ContentLengthExceededException() {
/* 75 */     this.message = "The Content-Length has been exceeded for this request";
/*    */   }
/*    */ 
/*    */   
/*    */   public ContentLengthExceededException(long contentLength) {
/* 80 */     this.message = "The Content-Length of " + contentLength + " bytes has been " + "exceeded";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMessage() {
/* 85 */     return this.message;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/ContentLengthExceededException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */