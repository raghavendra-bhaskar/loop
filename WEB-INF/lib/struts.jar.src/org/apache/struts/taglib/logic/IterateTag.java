/*     */ package org.apache.struts.taglib.logic;
/*     */ 
/*     */ import java.lang.reflect.Array;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Enumeration;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
/*     */ import org.apache.commons.collections.IteratorUtils;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ import org.apache.struts.util.ResponseUtils;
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
/*     */ public class IterateTag
/*     */   extends BodyTagSupport
/*     */ {
/*  99 */   protected Iterator iterator = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   protected int lengthCount = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 109 */   protected int lengthValue = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.logic.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 120 */   protected int offsetValue = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean started = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 132 */   protected Object collection = null;
/*     */   
/*     */   public Object getCollection() {
/* 135 */     return this.collection;
/*     */   }
/*     */   
/*     */   public void setCollection(Object collection) {
/* 139 */     this.collection = collection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 145 */   protected String id = null;
/*     */   
/*     */   public String getId() {
/* 148 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 152 */     this.id = id;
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
/*     */   public int getIndex() {
/* 167 */     if (this.started) {
/* 168 */       return this.offsetValue + this.lengthCount - 1;
/*     */     }
/* 170 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 176 */   protected String indexId = null;
/*     */   
/*     */   public String getIndexId() {
/* 179 */     return this.indexId;
/*     */   }
/*     */   
/*     */   public void setIndexId(String indexId) {
/* 183 */     this.indexId = indexId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 189 */   protected String length = null;
/*     */   
/*     */   public String getLength() {
/* 192 */     return this.length;
/*     */   }
/*     */   
/*     */   public void setLength(String length) {
/* 196 */     this.length = length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 202 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 205 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 209 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 215 */   protected String offset = null;
/*     */   
/*     */   public String getOffset() {
/* 218 */     return this.offset;
/*     */   }
/*     */   
/*     */   public void setOffset(String offset) {
/* 222 */     this.offset = offset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 228 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 231 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 235 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 241 */   protected String scope = null;
/*     */   
/*     */   public String getScope() {
/* 244 */     return this.scope;
/*     */   }
/*     */   
/*     */   public void setScope(String scope) {
/* 248 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 254 */   protected String type = null;
/*     */   
/*     */   public String getType() {
/* 257 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 261 */     this.type = type;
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
/*     */   public int doStartTag() throws JspException {
/* 275 */     Object collection = this.collection;
/* 276 */     if (collection == null) {
/* 277 */       collection = RequestUtils.lookup(this.pageContext, this.name, this.property, this.scope);
/*     */     }
/*     */     
/* 280 */     if (collection == null) {
/* 281 */       JspException e = new JspException(messages.getMessage("iterate.collection"));
/* 282 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 283 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 287 */     if (collection.getClass().isArray()) {
/*     */ 
/*     */       
/*     */       try {
/* 291 */         this.iterator = Arrays.<Object>asList((Object[])collection).iterator();
/*     */       } catch (ClassCastException e) {
/*     */         
/* 294 */         int length = Array.getLength(collection);
/* 295 */         ArrayList c = new ArrayList(length);
/* 296 */         for (int j = 0; j < length; j++) {
/* 297 */           c.add(Array.get(collection, j));
/*     */         }
/* 299 */         this.iterator = c.iterator();
/*     */       } 
/* 301 */     } else if (collection instanceof Collection) {
/* 302 */       this.iterator = ((Collection)collection).iterator();
/* 303 */     } else if (collection instanceof Iterator) {
/* 304 */       this.iterator = (Iterator)collection;
/* 305 */     } else if (collection instanceof Map) {
/* 306 */       this.iterator = ((Map)collection).entrySet().iterator();
/* 307 */     } else if (collection instanceof Enumeration) {
/* 308 */       this.iterator = IteratorUtils.asIterator((Enumeration)collection);
/*     */     } else {
/* 310 */       JspException e = new JspException(messages.getMessage("iterate.iterator"));
/* 311 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 312 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 316 */     if (this.offset == null) {
/* 317 */       this.offsetValue = 0;
/*     */     } else {
/*     */       try {
/* 320 */         this.offsetValue = Integer.parseInt(this.offset);
/*     */       } catch (NumberFormatException e) {
/* 322 */         Integer offsetObject = (Integer)RequestUtils.lookup(this.pageContext, this.offset, null);
/* 323 */         if (offsetObject == null) {
/* 324 */           this.offsetValue = 0;
/*     */         } else {
/* 326 */           this.offsetValue = offsetObject.intValue();
/*     */         } 
/*     */       } 
/*     */     } 
/* 330 */     if (this.offsetValue < 0) {
/* 331 */       this.offsetValue = 0;
/*     */     }
/*     */ 
/*     */     
/* 335 */     if (this.length == null) {
/* 336 */       this.lengthValue = 0;
/*     */     } else {
/*     */       try {
/* 339 */         this.lengthValue = Integer.parseInt(this.length);
/*     */       } catch (NumberFormatException e) {
/* 341 */         Integer lengthObject = (Integer)RequestUtils.lookup(this.pageContext, this.length, null);
/* 342 */         if (lengthObject == null) {
/* 343 */           this.lengthValue = 0;
/*     */         } else {
/* 345 */           this.lengthValue = lengthObject.intValue();
/*     */         } 
/*     */       } 
/*     */     } 
/* 349 */     if (this.lengthValue < 0) {
/* 350 */       this.lengthValue = 0;
/*     */     }
/* 352 */     this.lengthCount = 0;
/*     */ 
/*     */     
/* 355 */     for (int i = 0; i < this.offsetValue; i++) {
/* 356 */       if (this.iterator.hasNext()) {
/* 357 */         this.iterator.next();
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 362 */     if (this.iterator.hasNext()) {
/* 363 */       Object element = this.iterator.next();
/* 364 */       if (element == null) {
/* 365 */         this.pageContext.removeAttribute(this.id);
/*     */       } else {
/* 367 */         this.pageContext.setAttribute(this.id, element);
/*     */       } 
/* 369 */       this.lengthCount++;
/* 370 */       this.started = true;
/* 371 */       if (this.indexId != null) {
/* 372 */         this.pageContext.setAttribute(this.indexId, new Integer(getIndex()));
/*     */       }
/* 374 */       return 2;
/*     */     } 
/* 376 */     return 0;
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
/*     */   public int doAfterBody() throws JspException {
/* 390 */     if (this.bodyContent != null) {
/* 391 */       ResponseUtils.writePrevious(this.pageContext, this.bodyContent.getString());
/* 392 */       this.bodyContent.clearBody();
/*     */     } 
/*     */ 
/*     */     
/* 396 */     if (this.lengthValue > 0 && this.lengthCount >= this.lengthValue) {
/* 397 */       return 0;
/*     */     }
/*     */     
/* 400 */     if (this.iterator.hasNext()) {
/* 401 */       Object element = this.iterator.next();
/* 402 */       if (element == null) {
/* 403 */         this.pageContext.removeAttribute(this.id);
/*     */       } else {
/* 405 */         this.pageContext.setAttribute(this.id, element);
/*     */       } 
/* 407 */       this.lengthCount++;
/* 408 */       if (this.indexId != null) {
/* 409 */         this.pageContext.setAttribute(this.indexId, new Integer(getIndex()));
/*     */       }
/* 411 */       return 2;
/*     */     } 
/* 413 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 426 */     this.started = false;
/* 427 */     this.iterator = null;
/*     */ 
/*     */     
/* 430 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 439 */     super.release();
/*     */     
/* 441 */     this.iterator = null;
/* 442 */     this.lengthCount = 0;
/* 443 */     this.lengthValue = 0;
/* 444 */     this.offsetValue = 0;
/*     */     
/* 446 */     this.id = null;
/* 447 */     this.collection = null;
/* 448 */     this.length = null;
/* 449 */     this.name = null;
/* 450 */     this.offset = null;
/* 451 */     this.property = null;
/* 452 */     this.scope = null;
/* 453 */     this.started = false;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/logic/IterateTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */