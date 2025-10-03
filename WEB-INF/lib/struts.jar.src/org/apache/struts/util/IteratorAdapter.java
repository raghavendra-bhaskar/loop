/*    */ package org.apache.struts.util;
/*    */ 
/*    */ import java.util.Enumeration;
/*    */ import java.util.Iterator;
/*    */ import java.util.NoSuchElementException;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IteratorAdapter
/*    */   implements Iterator
/*    */ {
/*    */   private Enumeration enum;
/*    */   
/*    */   public IteratorAdapter(Enumeration enum) {
/* 83 */     this.enum = enum;
/*    */   }
/*    */   
/*    */   public boolean hasNext() {
/* 87 */     return this.enum.hasMoreElements();
/*    */   }
/*    */   
/*    */   public Object next() {
/* 91 */     if (!this.enum.hasMoreElements()) {
/* 92 */       throw new NoSuchElementException("IteratorAdaptor.next() has no more elements");
/*    */     }
/* 94 */     return this.enum.nextElement();
/*    */   }
/*    */   public void remove() {
/* 97 */     throw new UnsupportedOperationException("Method IteratorAdaptor.remove() not implemented");
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/util/IteratorAdapter.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */