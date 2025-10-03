/*     */ package org.apache.struts.action;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ public class ActionMessages
/*     */   implements Serializable
/*     */ {
/*     */   public static final String GLOBAL_MESSAGE = "org.apache.struts.action.GLOBAL_MESSAGE";
/* 110 */   protected HashMap messages = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 116 */   protected int iCount = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionMessages() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionMessages(ActionMessages messages) {
/* 137 */     add(messages);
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
/*     */   public void add(String property, ActionMessage message) {
/* 150 */     ActionMessageItem item = (ActionMessageItem)this.messages.get(property);
/* 151 */     List list = null;
/*     */     
/* 153 */     if (item == null) {
/* 154 */       list = new ArrayList();
/* 155 */       item = new ActionMessageItem(this, list, this.iCount++);
/*     */       
/* 157 */       this.messages.put(property, item);
/*     */     } else {
/* 159 */       list = item.getList();
/*     */     } 
/*     */     
/* 162 */     list.add(message);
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
/*     */   
/*     */   public void add(ActionMessages messages) {
/* 179 */     if (messages == null) {
/*     */       return;
/*     */     }
/*     */     
/* 183 */     Iterator props = messages.properties();
/* 184 */     while (props.hasNext()) {
/* 185 */       String property = props.next();
/*     */ 
/*     */       
/* 188 */       Iterator msgs = messages.get(property);
/* 189 */       while (msgs.hasNext()) {
/* 190 */         ActionMessage msg = msgs.next();
/* 191 */         add(property, msg);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 201 */     this.messages.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean empty() {
/* 211 */     return isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 220 */     return this.messages.isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator get() {
/* 230 */     if (this.messages.isEmpty()) {
/* 231 */       return Collections.EMPTY_LIST.iterator();
/*     */     }
/*     */     
/* 234 */     ArrayList results = new ArrayList();
/* 235 */     ArrayList actionItems = new ArrayList();
/*     */     
/* 237 */     for (Iterator i = this.messages.values().iterator(); i.hasNext();) {
/* 238 */       actionItems.add(i.next());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 243 */     Collections.sort(actionItems, new Comparator(this) {
/*     */           public int compare(Object o1, Object o2) {
/* 245 */             return ((ActionMessages.ActionMessageItem)o1).getOrder() - ((ActionMessages.ActionMessageItem)o2).getOrder();
/*     */           }
/*     */           private final ActionMessages this$0;
/*     */         });
/* 249 */     for (Iterator iterator = actionItems.iterator(); iterator.hasNext(); ) {
/* 250 */       ActionMessageItem ami = (ActionMessageItem)iterator.next();
/*     */       
/* 252 */       for (Iterator messages = ami.getList().iterator(); messages.hasNext();) {
/* 253 */         results.add(messages.next());
/*     */       }
/*     */     } 
/*     */     
/* 257 */     return results.iterator();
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
/*     */   public Iterator get(String property) {
/* 269 */     ActionMessageItem item = (ActionMessageItem)this.messages.get(property);
/*     */     
/* 271 */     if (item == null) {
/* 272 */       return Collections.EMPTY_LIST.iterator();
/*     */     }
/* 274 */     return item.getList().iterator();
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
/*     */   public Iterator properties() {
/* 288 */     return this.messages.keySet().iterator();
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
/*     */   public int size() {
/* 300 */     int total = 0;
/*     */     
/* 302 */     for (Iterator i = this.messages.values().iterator(); i.hasNext(); ) {
/* 303 */       ActionMessageItem ami = i.next();
/* 304 */       total += ami.getList().size();
/*     */     } 
/*     */     
/* 307 */     return total;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int size(String property) {
/* 318 */     ActionMessageItem ami = (ActionMessageItem)this.messages.get(property);
/*     */     
/* 320 */     if (ami == null) {
/* 321 */       return 0;
/*     */     }
/* 323 */     return ami.getList().size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected class ActionMessageItem
/*     */     implements Serializable
/*     */   {
/*     */     protected List list;
/*     */ 
/*     */ 
/*     */     
/*     */     protected int iOrder;
/*     */ 
/*     */     
/*     */     private final ActionMessages this$0;
/*     */ 
/*     */ 
/*     */     
/*     */     public ActionMessageItem(ActionMessages this$0, List list, int iOrder) {
/* 344 */       this.this$0 = this$0; this.list = null; this.iOrder = 0;
/* 345 */       this.list = list;
/* 346 */       this.iOrder = iOrder;
/*     */     }
/*     */     
/*     */     public List getList() {
/* 350 */       return this.list;
/*     */     }
/*     */     
/*     */     public void setList(List list) {
/* 354 */       this.list = list;
/*     */     }
/*     */     
/*     */     public int getOrder() {
/* 358 */       return this.iOrder;
/*     */     }
/*     */     
/*     */     public void setOrder(int iOrder) {
/* 362 */       this.iOrder = iOrder;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/ActionMessages.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */