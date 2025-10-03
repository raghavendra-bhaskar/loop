/*     */ package org.apache.struts.action;
/*     */ 
/*     */ import java.lang.reflect.Array;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.beanutils.ConversionException;
/*     */ import org.apache.commons.beanutils.DynaBean;
/*     */ import org.apache.commons.beanutils.DynaClass;
/*     */ import org.apache.commons.beanutils.DynaProperty;
/*     */ import org.apache.struts.config.FormBeanConfig;
/*     */ import org.apache.struts.config.FormPropertyConfig;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DynaActionForm
/*     */   extends ActionForm
/*     */   implements DynaBean
/*     */ {
/* 107 */   protected DynaActionFormClass dynaClass = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected HashMap dynaValues = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initialize(ActionMapping mapping) {
/* 131 */     String name = mapping.getName();
/* 132 */     if (name == null) {
/*     */       return;
/*     */     }
/* 135 */     FormBeanConfig config = mapping.getModuleConfig().findFormBeanConfig(name);
/*     */     
/* 137 */     if (config == null) {
/*     */       return;
/*     */     }
/* 140 */     FormPropertyConfig[] props = config.findFormPropertyConfigs();
/* 141 */     for (int i = 0; i < props.length; i++) {
/* 142 */       set(props[i].getName(), props[i].initial());
/*     */     }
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
/*     */ 
/*     */   
/*     */   public void reset(ActionMapping mapping, ServletRequest request) {
/*     */     try {
/* 163 */       reset(mapping, (HttpServletRequest)request);
/*     */     }
/* 165 */     catch (ClassCastException e) {}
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset(ActionMapping mapping, HttpServletRequest request) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(String name, String key) {
/* 208 */     Object value = this.dynaValues.get(name);
/* 209 */     if (value == null) {
/* 210 */       throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
/*     */     }
/* 212 */     if (value instanceof Map) {
/* 213 */       return ((Map)value).containsKey(key);
/*     */     }
/* 215 */     throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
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
/*     */ 
/*     */ 
/*     */   
/*     */   public Object get(String name) {
/* 235 */     Object value = this.dynaValues.get(name);
/* 236 */     if (value != null) {
/* 237 */       return value;
/*     */     }
/*     */ 
/*     */     
/* 241 */     Class type = getDynaProperty(name).getType();
/* 242 */     if (type == null) {
/* 243 */       throw new NullPointerException("The type for property " + name + " is invalid");
/*     */     }
/*     */     
/* 246 */     if (!type.isPrimitive()) {
/* 247 */       return value;
/*     */     }
/*     */ 
/*     */     
/* 251 */     if (type == boolean.class)
/* 252 */       return Boolean.FALSE; 
/* 253 */     if (type == byte.class)
/* 254 */       return new Byte((byte)0); 
/* 255 */     if (type == char.class)
/* 256 */       return new Character(false); 
/* 257 */     if (type == double.class)
/* 258 */       return new Double(0.0D); 
/* 259 */     if (type == float.class)
/* 260 */       return new Float(0.0F); 
/* 261 */     if (type == int.class)
/* 262 */       return new Integer(0); 
/* 263 */     if (type == long.class)
/* 264 */       return new Long(0L); 
/* 265 */     if (type == short.class) {
/* 266 */       return new Short((short)0);
/*     */     }
/* 268 */     return null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object get(String name, int index) {
/* 291 */     Object value = this.dynaValues.get(name);
/* 292 */     if (value == null) {
/* 293 */       throw new NullPointerException("No indexed value for '" + name + "[" + index + "]'");
/*     */     }
/* 295 */     if (value.getClass().isArray())
/* 296 */       return Array.get(value, index); 
/* 297 */     if (value instanceof List) {
/* 298 */       return ((List)value).get(index);
/*     */     }
/* 300 */     throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]'");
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object get(String name, String key) {
/* 321 */     Object value = this.dynaValues.get(name);
/* 322 */     if (value == null) {
/* 323 */       throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
/*     */     }
/* 325 */     if (value instanceof Map) {
/* 326 */       return ((Map)value).get(key);
/*     */     }
/* 328 */     throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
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
/*     */   public DynaClass getDynaClass() {
/* 341 */     return this.dynaClass;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getMap() {
/* 363 */     return this.dynaValues;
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
/*     */   
/*     */   public void remove(String name, String key) {
/* 381 */     Object value = this.dynaValues.get(name);
/* 382 */     if (value == null) {
/* 383 */       throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
/*     */     }
/* 385 */     if (value instanceof Map) {
/* 386 */       ((Map)value).remove(key);
/*     */     } else {
/* 388 */       throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(String name, Object value) {
/* 412 */     DynaProperty descriptor = getDynaProperty(name);
/* 413 */     if (descriptor.getType() == null) {
/* 414 */       throw new NullPointerException("The type for property " + name + " is invalid");
/*     */     }
/*     */     
/* 417 */     if (value == null) {
/* 418 */       if (descriptor.getType().isPrimitive()) {
/* 419 */         throw new NullPointerException("Primitive value for '" + name + "'");
/*     */       }
/*     */     }
/* 422 */     else if (!isDynaAssignable(descriptor.getType(), value.getClass())) {
/* 423 */       throw new ConversionException("Cannot assign value of type '" + value.getClass().getName() + "' to property '" + name + "' of type '" + descriptor.getType().getName() + "'");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 429 */     this.dynaValues.put(name, value);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(String name, int index, Object value) {
/* 452 */     Object prop = this.dynaValues.get(name);
/* 453 */     if (prop == null) {
/* 454 */       throw new NullPointerException("No indexed value for '" + name + "[" + index + "]'");
/*     */     }
/* 456 */     if (prop.getClass().isArray()) {
/* 457 */       Array.set(prop, index, value);
/* 458 */     } else if (prop instanceof List) {
/*     */       try {
/* 460 */         ((List)prop).set(index, value);
/*     */       } catch (ClassCastException e) {
/* 462 */         throw new ConversionException(e.getMessage());
/*     */       } 
/*     */     } else {
/* 465 */       throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]'");
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(String name, String key, Object value) {
/* 488 */     Object prop = this.dynaValues.get(name);
/* 489 */     if (prop == null) {
/* 490 */       throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
/*     */     }
/* 492 */     if (prop instanceof Map) {
/* 493 */       ((Map)prop).put(key, value);
/*     */     } else {
/* 495 */       throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
/*     */     } 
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
/*     */   public String toString() {
/* 510 */     StringBuffer sb = new StringBuffer("DynaActionForm[dynaClass=");
/* 511 */     sb.append(getDynaClass().getName());
/* 512 */     DynaProperty[] props = getDynaClass().getDynaProperties();
/* 513 */     if (props == null) {
/* 514 */       props = new DynaProperty[0];
/*     */     }
/* 516 */     for (int i = 0; i < props.length; i++) {
/* 517 */       sb.append(',');
/* 518 */       sb.append(props[i].getName());
/* 519 */       sb.append('=');
/* 520 */       Object value = get(props[i].getName());
/* 521 */       if (value == null) {
/* 522 */         sb.append("<NULL>");
/* 523 */       } else if (value.getClass().isArray()) {
/* 524 */         int n = Array.getLength(value);
/* 525 */         sb.append("{");
/* 526 */         for (int j = 0; j < n; j++) {
/* 527 */           if (j > 0) {
/* 528 */             sb.append(',');
/*     */           }
/* 530 */           sb.append(Array.get(value, j));
/*     */         } 
/* 532 */         sb.append("}");
/* 533 */       } else if (value instanceof List) {
/* 534 */         int n = ((List)value).size();
/* 535 */         sb.append("{");
/* 536 */         for (int j = 0; j < n; j++) {
/* 537 */           if (j > 0) {
/* 538 */             sb.append(',');
/*     */           }
/* 540 */           sb.append(((List)value).get(j));
/*     */         } 
/* 542 */         sb.append("}");
/* 543 */       } else if (value instanceof Map) {
/* 544 */         int n = 0;
/* 545 */         Iterator keys = ((Map)value).keySet().iterator();
/* 546 */         sb.append("{");
/* 547 */         while (keys.hasNext()) {
/* 548 */           if (n > 0) {
/* 549 */             sb.append(',');
/*     */           }
/* 551 */           n++;
/* 552 */           String key = keys.next();
/* 553 */           sb.append(key);
/* 554 */           sb.append('=');
/* 555 */           sb.append(((Map)value).get(key));
/*     */         } 
/* 557 */         sb.append("}");
/*     */       } else {
/* 559 */         sb.append(value);
/*     */       } 
/*     */     } 
/* 562 */     sb.append("]");
/* 563 */     return sb.toString();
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
/*     */   void setDynaActionFormClass(DynaActionFormClass dynaClass) {
/* 578 */     this.dynaClass = dynaClass;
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
/*     */   
/*     */   protected DynaProperty getDynaProperty(String name) {
/* 596 */     DynaProperty descriptor = getDynaClass().getDynaProperty(name);
/* 597 */     if (descriptor == null) {
/* 598 */       throw new IllegalArgumentException("Invalid property name '" + name + "'");
/*     */     }
/*     */     
/* 601 */     return descriptor;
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
/*     */   protected boolean isDynaAssignable(Class dest, Class source) {
/* 614 */     if (dest.isAssignableFrom(source) || (dest == boolean.class && source == Boolean.class) || (dest == byte.class && source == Byte.class) || (dest == char.class && source == Character.class) || (dest == double.class && source == Double.class) || (dest == float.class && source == Float.class) || (dest == int.class && source == Integer.class) || (dest == long.class && source == Long.class) || (dest == short.class && source == Short.class))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 623 */       return true;
/*     */     }
/* 625 */     return false;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/DynaActionForm.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */