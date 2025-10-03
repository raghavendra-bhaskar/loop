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
/*    */ public class MaxLengthExceededException
/*    */   extends IOException
/*    */ {
/*    */   protected String message;
/*    */   
/*    */   public MaxLengthExceededException() {
/* 75 */     this.message = "The maximum length has been exceeded for this request";
/*    */   }
/*    */ 
/*    */   
/*    */   public MaxLengthExceededException(long maxLength) {
/* 80 */     this.message = "The maximum length of " + maxLength + " bytes has been " + "exceeded";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMessage() {
/* 85 */     return this.message;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/MaxLengthExceededException.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */