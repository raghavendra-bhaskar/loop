/*     */ package org.apache.commons.validator;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
/*     */ import org.apache.commons.collections.FastHashMap;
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
/*     */ public class Field
/*     */   implements Cloneable, Serializable
/*     */ {
/*     */   public static final String ARG_DEFAULT = "org.apache.commons.validator.Field.DEFAULT";
/*     */   public static final String TOKEN_INDEXED = "[]";
/*     */   protected static final String TOKEN_START = "${";
/*     */   protected static final String TOKEN_END = "}";
/*     */   protected static final String TOKEN_VAR = "var:";
/* 100 */   protected String property = null;
/* 101 */   protected String indexedProperty = null;
/* 102 */   protected String indexedListProperty = null;
/* 103 */   protected String key = null;
/* 104 */   protected String depends = null;
/* 105 */   protected int page = 0;
/* 106 */   protected int fieldOrder = 0;
/*     */   
/* 108 */   protected FastHashMap hDependencies = new FastHashMap();
/* 109 */   protected FastHashMap hVars = new FastHashMap();
/* 110 */   protected FastHashMap hMsgs = new FastHashMap();
/* 111 */   protected FastHashMap hArg0 = new FastHashMap();
/* 112 */   protected FastHashMap hArg1 = new FastHashMap();
/* 113 */   protected FastHashMap hArg2 = new FastHashMap();
/* 114 */   protected FastHashMap hArg3 = new FastHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPage() {
/* 122 */     return this.page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPage(int page) {
/* 130 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFieldOrder() {
/* 137 */     return this.fieldOrder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFieldOrder(int fieldOrder) {
/* 145 */     this.fieldOrder = fieldOrder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProperty() {
/* 153 */     return this.property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String property) {
/* 161 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIndexedProperty() {
/* 170 */     return this.indexedProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIndexedProperty(String indexedProperty) {
/* 178 */     this.indexedProperty = indexedProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIndexedListProperty() {
/* 189 */     return this.indexedListProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIndexedListProperty(String indexedListProperty) {
/* 197 */     this.indexedListProperty = indexedListProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDepends() {
/* 204 */     return this.depends;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDepends(String depends) {
/* 211 */     this.depends = depends;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMsg(Msg msg) {
/* 218 */     if (msg != null && msg.getKey() != null && msg.getKey().length() > 0 && msg.getName() != null && msg.getName().length() > 0)
/*     */     {
/* 220 */       this.hMsgs.put(msg.getName(), msg.getKey());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMsg(String key) {
/* 228 */     return (String)this.hMsgs.get(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addArg0(Arg arg) {
/* 235 */     if (arg != null && arg.getKey() != null && arg.getKey().length() > 0) {
/* 236 */       if (arg.getName() != null && arg.getName().length() > 0) {
/* 237 */         this.hArg0.put(arg.getName(), arg);
/*     */       } else {
/* 239 */         this.hArg0.put("org.apache.commons.validator.Field.DEFAULT", arg);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg0() {
/* 248 */     return (Arg)this.hArg0.get("org.apache.commons.validator.Field.DEFAULT");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg0(String key) {
/* 256 */     Object o = this.hArg0.get(key);
/*     */     
/* 258 */     return (o != null) ? (Arg)o : getArg0();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addArg1(Arg arg) {
/* 265 */     if (arg != null && arg.getKey() != null && arg.getKey().length() > 0) {
/* 266 */       if (arg.getName() != null && arg.getName().length() > 0) {
/* 267 */         this.hArg1.put(arg.getName(), arg);
/*     */       } else {
/* 269 */         this.hArg1.put("org.apache.commons.validator.Field.DEFAULT", arg);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg1() {
/* 278 */     return (Arg)this.hArg1.get("org.apache.commons.validator.Field.DEFAULT");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg1(String key) {
/* 286 */     Object o = this.hArg1.get(key);
/*     */     
/* 288 */     return (o != null) ? (Arg)o : getArg1();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addArg2(Arg arg) {
/* 295 */     if (arg != null && arg.getKey() != null && arg.getKey().length() > 0) {
/* 296 */       if (arg.getName() != null && arg.getName().length() > 0) {
/* 297 */         this.hArg2.put(arg.getName(), arg);
/*     */       } else {
/* 299 */         this.hArg2.put("org.apache.commons.validator.Field.DEFAULT", arg);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg2() {
/* 308 */     return (Arg)this.hArg2.get("org.apache.commons.validator.Field.DEFAULT");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg2(String key) {
/* 316 */     Object o = this.hArg2.get(key);
/*     */     
/* 318 */     return (o != null) ? (Arg)o : getArg2();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addArg3(Arg arg) {
/* 325 */     if (arg != null && arg.getKey() != null && arg.getKey().length() > 0) {
/* 326 */       if (arg.getName() != null && arg.getName().length() > 0) {
/* 327 */         this.hArg3.put(arg.getName(), arg);
/*     */       } else {
/* 329 */         this.hArg3.put("org.apache.commons.validator.Field.DEFAULT", arg);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg3() {
/* 338 */     return (Arg)this.hArg3.get("org.apache.commons.validator.Field.DEFAULT");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Arg getArg3(String key) {
/* 346 */     Object o = this.hArg3.get(key);
/*     */     
/* 348 */     return (o != null) ? (Arg)o : getArg3();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addVar(Var v) {
/* 355 */     if (v != null && v.getName() != null && v.getName().length() > 0 && v.getValue() != null) {
/* 356 */       this.hVars.put(v.getName(), v);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addVarParam(String name, String value, String jsType) {
/* 364 */     if (name != null && name.length() > 0 && value != null) {
/* 365 */       this.hVars.put(name, new Var(name, value, jsType));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Var getVar(String mainKey) {
/* 373 */     return (Var)this.hVars.get(mainKey);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVarValue(String mainKey) {
/* 380 */     String value = null;
/*     */     
/* 382 */     Object o = this.hVars.get(mainKey);
/* 383 */     if (o != null && o instanceof Var) {
/* 384 */       Var v = (Var)o;
/* 385 */       value = v.getValue();
/*     */     } 
/*     */     
/* 388 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getVars() {
/* 396 */     return Collections.unmodifiableMap((Map)this.hVars);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getKey() {
/* 403 */     if (this.key == null) {
/* 404 */       generateKey();
/*     */     }
/*     */     
/* 407 */     return this.key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setKey(String key) {
/* 415 */     this.key = key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isIndexed() {
/* 423 */     return (this.indexedListProperty != null && this.indexedListProperty.length() > 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void generateKey() {
/* 430 */     if (isIndexed()) {
/* 431 */       this.key = this.indexedListProperty + "[]" + "." + this.property;
/*     */     } else {
/* 433 */       this.key = this.property;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void process(Map globalConstants, Map constants) {
/* 442 */     this.hMsgs.setFast(false);
/* 443 */     this.hArg0.setFast(true);
/* 444 */     this.hArg1.setFast(true);
/* 445 */     this.hArg2.setFast(true);
/* 446 */     this.hArg3.setFast(true);
/* 447 */     this.hVars.setFast(true);
/*     */     
/* 449 */     generateKey();
/*     */ 
/*     */     
/* 452 */     for (Iterator i = constants.keySet().iterator(); i.hasNext(); ) {
/* 453 */       String key = i.next();
/* 454 */       String key2 = "${" + key + "}";
/* 455 */       String replaceValue = (String)constants.get(key);
/*     */       
/* 457 */       this.property = ValidatorUtil.replace(this.property, key2, replaceValue);
/*     */       
/* 459 */       processVars(key2, replaceValue);
/*     */       
/* 461 */       processMessageComponents(key2, replaceValue);
/*     */     } 
/*     */ 
/*     */     
/* 465 */     for (Iterator iterator1 = globalConstants.keySet().iterator(); iterator1.hasNext(); ) {
/* 466 */       String key = iterator1.next();
/* 467 */       String key2 = "${" + key + "}";
/* 468 */       String replaceValue = (String)globalConstants.get(key);
/*     */       
/* 470 */       this.property = ValidatorUtil.replace(this.property, key2, replaceValue);
/*     */       
/* 472 */       processVars(key2, replaceValue);
/*     */       
/* 474 */       processMessageComponents(key2, replaceValue);
/*     */     } 
/*     */ 
/*     */     
/* 478 */     for (Iterator iterator2 = this.hVars.keySet().iterator(); iterator2.hasNext(); ) {
/* 479 */       String key = iterator2.next();
/* 480 */       String key2 = "${var:" + key + "}";
/* 481 */       Var var = (Var)this.hVars.get(key);
/* 482 */       String replaceValue = var.getValue();
/*     */       
/* 484 */       processMessageComponents(key2, replaceValue);
/*     */     } 
/*     */     
/* 487 */     if (getDepends() != null) {
/* 488 */       StringTokenizer st = new StringTokenizer(getDepends(), ",");
/* 489 */       String value = "";
/* 490 */       while (st.hasMoreTokens()) {
/* 491 */         String depend = st.nextToken().trim();
/*     */         
/* 493 */         if (depend != null && depend.length() > 0) {
/* 494 */           this.hDependencies.put(depend, value);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 499 */       this.hDependencies.setFast(true);
/*     */     } 
/* 501 */     this.hMsgs.setFast(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void processVars(String key, String replaceValue) {
/* 509 */     for (Iterator i = this.hVars.keySet().iterator(); i.hasNext(); ) {
/* 510 */       String varKey = i.next();
/* 511 */       Var var = (Var)this.hVars.get(varKey);
/*     */       
/* 513 */       var.setValue(ValidatorUtil.replace(var.getValue(), key, replaceValue));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void processMessageComponents(String key, String replaceValue) {
/* 522 */     String varKey = "${var:";
/*     */     
/* 524 */     if (key != null && !key.startsWith(varKey)) {
/* 525 */       for (Iterator i = this.hMsgs.keySet().iterator(); i.hasNext(); ) {
/* 526 */         String msgKey = i.next();
/* 527 */         String value = (String)this.hMsgs.get(msgKey);
/*     */         
/* 529 */         this.hMsgs.put(msgKey, ValidatorUtil.replace(value, key, replaceValue));
/*     */       } 
/*     */     }
/*     */     
/* 533 */     processArg((Map)this.hArg0, key, replaceValue);
/* 534 */     processArg((Map)this.hArg1, key, replaceValue);
/* 535 */     processArg((Map)this.hArg2, key, replaceValue);
/* 536 */     processArg((Map)this.hArg3, key, replaceValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void processArg(Map hArgs, String key, String replaceValue) {
/* 545 */     for (Iterator i = hArgs.values().iterator(); i.hasNext(); ) {
/* 546 */       Arg arg = i.next();
/*     */       
/* 548 */       if (arg != null) {
/* 549 */         arg.setKey(ValidatorUtil.replace(arg.getKey(), key, replaceValue));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDependency(String key) {
/* 559 */     if (this.hDependencies != null) {
/* 560 */       return this.hDependencies.containsKey(key);
/*     */     }
/* 562 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection getDependencies() {
/* 570 */     return Collections.unmodifiableMap((Map)this.hDependencies).keySet();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/* 578 */       Field field = (Field)super.clone();
/*     */       
/* 580 */       if (this.key != null) {
/* 581 */         field.setKey(new String(this.key));
/*     */       }
/*     */       
/* 584 */       if (this.property != null) {
/* 585 */         field.setProperty(new String(this.property));
/*     */       }
/*     */       
/* 588 */       if (this.indexedProperty != null) {
/* 589 */         field.setIndexedProperty(new String(this.indexedProperty));
/*     */       }
/*     */       
/* 592 */       if (this.indexedListProperty != null) {
/* 593 */         field.setIndexedListProperty(new String(this.indexedListProperty));
/*     */       }
/*     */       
/* 596 */       if (this.depends != null) {
/* 597 */         field.setDepends(new String(this.depends));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 602 */       field.hDependencies = ValidatorUtil.copyFastHashMap(this.hDependencies);
/* 603 */       field.hVars = ValidatorUtil.copyFastHashMap(this.hVars);
/* 604 */       field.hMsgs = ValidatorUtil.copyFastHashMap(this.hMsgs);
/* 605 */       field.hArg0 = ValidatorUtil.copyFastHashMap(this.hArg0);
/* 606 */       field.hArg1 = ValidatorUtil.copyFastHashMap(this.hArg1);
/* 607 */       field.hArg2 = ValidatorUtil.copyFastHashMap(this.hArg2);
/* 608 */       field.hArg3 = ValidatorUtil.copyFastHashMap(this.hArg3);
/*     */       
/* 610 */       return field;
/*     */     } catch (CloneNotSupportedException e) {
/* 612 */       throw new InternalError(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 620 */     StringBuffer results = new StringBuffer();
/*     */     
/* 622 */     results.append("\t\tkey=                 " + this.key + "\n");
/* 623 */     results.append("\t\tproperty=            " + this.property + "\n");
/* 624 */     results.append("\t\tindexedProperty=     " + this.indexedProperty + "\n");
/* 625 */     results.append("\t\tindexedListProperty= " + this.indexedListProperty + "\n");
/* 626 */     results.append("\t\tdepends=             " + this.depends + "\n");
/* 627 */     results.append("\t\tpage=                " + this.page + "\n");
/* 628 */     results.append("\t\tfieldOrder=          " + this.fieldOrder + "\n");
/*     */     
/* 630 */     if (this.hVars != null) {
/* 631 */       results.append("\t\tVars:\n");
/* 632 */       for (Iterator i = this.hVars.keySet().iterator(); i.hasNext(); ) {
/* 633 */         Object key = i.next();
/* 634 */         results.append("\t\t\t");
/* 635 */         results.append(key);
/* 636 */         results.append("=");
/* 637 */         results.append(this.hVars.get(key));
/* 638 */         results.append("\n");
/*     */       } 
/*     */     } 
/*     */     
/* 642 */     return results.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-validator.jar!/org/apache/commons/validator/Field.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */