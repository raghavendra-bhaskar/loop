/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Enumeration;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.commons.beanutils.PropertyUtils;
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
/*     */ public class OptionsTag
/*     */   extends TagSupport
/*     */ {
/*  97 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   protected String collection = null;
/*     */   
/*     */   public String getCollection() {
/* 108 */     return this.collection;
/*     */   }
/*     */   
/*     */   public void setCollection(String collection) {
/* 112 */     this.collection = collection;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean filter = true;
/*     */ 
/*     */   
/*     */   public boolean getFilter() {
/* 121 */     return this.filter;
/*     */   }
/*     */   
/*     */   public void setFilter(boolean filter) {
/* 125 */     this.filter = filter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 131 */   protected String labelName = null;
/*     */   
/*     */   public String getLabelName() {
/* 134 */     return this.labelName;
/*     */   }
/*     */   
/*     */   public void setLabelName(String labelName) {
/* 138 */     this.labelName = labelName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 144 */   protected String labelProperty = null;
/*     */   
/*     */   public String getLabelProperty() {
/* 147 */     return this.labelProperty;
/*     */   }
/*     */   
/*     */   public void setLabelProperty(String labelProperty) {
/* 151 */     this.labelProperty = labelProperty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 157 */   protected String name = null;
/*     */   
/*     */   public String getName() {
/* 160 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 164 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 170 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 173 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 177 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 183 */   private String style = null;
/*     */   
/*     */   public String getStyle() {
/* 186 */     return this.style;
/*     */   }
/*     */   
/*     */   public void setStyle(String style) {
/* 190 */     this.style = style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 196 */   private String styleClass = null;
/*     */   
/*     */   public String getStyleClass() {
/* 199 */     return this.styleClass;
/*     */   }
/*     */   
/*     */   public void setStyleClass(String styleClass) {
/* 203 */     this.styleClass = styleClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 213 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 224 */     SelectTag selectTag = (SelectTag)this.pageContext.getAttribute("org.apache.struts.taglib.html.SELECT");
/* 225 */     if (selectTag == null) {
/* 226 */       throw new JspException(messages.getMessage("optionsTag.select"));
/*     */     }
/* 228 */     StringBuffer sb = new StringBuffer();
/*     */ 
/*     */     
/* 231 */     if (this.collection != null) {
/* 232 */       Iterator collIterator = getIterator(this.collection, null);
/* 233 */       while (collIterator.hasNext())
/*     */       {
/* 235 */         Object bean = collIterator.next();
/* 236 */         Object value = null;
/* 237 */         Object label = null;
/*     */         
/*     */         try {
/* 240 */           value = PropertyUtils.getProperty(bean, this.property);
/* 241 */           if (value == null) {
/* 242 */             value = "";
/*     */           }
/*     */         } catch (IllegalAccessException e) {
/* 245 */           throw new JspException(messages.getMessage("getter.access", this.property, this.collection));
/*     */         } catch (InvocationTargetException e) {
/*     */           
/* 248 */           Throwable t = e.getTargetException();
/* 249 */           throw new JspException(messages.getMessage("getter.result", this.property, t.toString()));
/*     */         } catch (NoSuchMethodException e) {
/*     */           
/* 252 */           throw new JspException(messages.getMessage("getter.method", this.property, this.collection));
/*     */         } 
/*     */ 
/*     */         
/*     */         try {
/* 257 */           if (this.labelProperty != null) {
/* 258 */             label = PropertyUtils.getProperty(bean, this.labelProperty);
/*     */           } else {
/* 260 */             label = value;
/*     */           } 
/*     */           
/* 263 */           if (label == null) {
/* 264 */             label = "";
/*     */           }
/*     */         } catch (IllegalAccessException e) {
/* 267 */           throw new JspException(messages.getMessage("getter.access", this.labelProperty, this.collection));
/*     */         } catch (InvocationTargetException e) {
/*     */           
/* 270 */           Throwable t = e.getTargetException();
/* 271 */           throw new JspException(messages.getMessage("getter.result", this.labelProperty, t.toString()));
/*     */         } catch (NoSuchMethodException e) {
/*     */           
/* 274 */           throw new JspException(messages.getMessage("getter.method", this.labelProperty, this.collection));
/*     */         } 
/*     */ 
/*     */         
/* 278 */         String stringValue = value.toString();
/* 279 */         addOption(sb, stringValue, label.toString(), selectTag.isMatched(stringValue));
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 289 */       Iterator valuesIterator = getIterator(this.name, this.property);
/* 290 */       Iterator labelsIterator = null;
/* 291 */       if (this.labelName == null && this.labelProperty == null) {
/* 292 */         labelsIterator = getIterator(this.name, this.property);
/*     */       } else {
/* 294 */         labelsIterator = getIterator(this.labelName, this.labelProperty);
/*     */       } 
/*     */ 
/*     */       
/* 298 */       while (valuesIterator.hasNext()) {
/* 299 */         Object valueObject = valuesIterator.next();
/* 300 */         if (valueObject == null) {
/* 301 */           valueObject = "";
/*     */         }
/* 303 */         String value = valueObject.toString();
/* 304 */         String label = value;
/* 305 */         if (labelsIterator.hasNext()) {
/* 306 */           Object labelObject = labelsIterator.next();
/* 307 */           if (labelObject == null) {
/* 308 */             labelObject = "";
/*     */           }
/* 310 */           label = labelObject.toString();
/*     */         } 
/* 312 */         addOption(sb, value, label, selectTag.isMatched(value));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 317 */     ResponseUtils.write(this.pageContext, sb.toString());
/*     */ 
/*     */     
/* 320 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 329 */     super.release();
/* 330 */     this.collection = null;
/* 331 */     this.filter = true;
/* 332 */     this.labelName = null;
/* 333 */     this.labelProperty = null;
/* 334 */     this.name = null;
/* 335 */     this.property = null;
/* 336 */     this.style = null;
/* 337 */     this.styleClass = null;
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
/*     */ 
/*     */   
/*     */   protected void addOption(StringBuffer sb, String value, String label, boolean matched) {
/* 362 */     sb.append("<option value=\"");
/* 363 */     sb.append(value);
/* 364 */     sb.append("\"");
/* 365 */     if (matched) {
/* 366 */       sb.append(" selected=\"selected\"");
/*     */     }
/* 368 */     if (this.style != null) {
/* 369 */       sb.append(" style=\"");
/* 370 */       sb.append(this.style);
/* 371 */       sb.append("\"");
/*     */     } 
/* 373 */     if (this.styleClass != null) {
/* 374 */       sb.append(" class=\"");
/* 375 */       sb.append(this.styleClass);
/* 376 */       sb.append("\"");
/*     */     } 
/* 378 */     sb.append(">");
/* 379 */     if (this.filter) {
/* 380 */       sb.append(ResponseUtils.filter(label));
/*     */     } else {
/* 382 */       sb.append(label);
/*     */     } 
/* 384 */     sb.append("</option>\r\n");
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
/*     */   protected Iterator getIterator(String name, String property) throws JspException {
/* 400 */     String beanName = name;
/* 401 */     if (beanName == null) {
/* 402 */       beanName = "org.apache.struts.taglib.html.BEAN";
/*     */     }
/*     */     
/* 405 */     Object bean = RequestUtils.lookup(this.pageContext, beanName, null);
/* 406 */     if (bean == null) {
/* 407 */       throw new JspException(messages.getMessage("getter.bean", beanName));
/*     */     }
/*     */ 
/*     */     
/* 411 */     Object collection = bean;
/* 412 */     if (property != null) {
/*     */       try {
/* 414 */         collection = PropertyUtils.getProperty(bean, property);
/* 415 */         if (collection == null) {
/* 416 */           throw new JspException(messages.getMessage("getter.property", property));
/*     */         }
/*     */       } catch (IllegalAccessException e) {
/* 419 */         throw new JspException(messages.getMessage("getter.access", property, name));
/*     */       } catch (InvocationTargetException e) {
/* 421 */         Throwable t = e.getTargetException();
/* 422 */         throw new JspException(messages.getMessage("getter.result", property, t.toString()));
/*     */       } catch (NoSuchMethodException e) {
/*     */         
/* 425 */         throw new JspException(messages.getMessage("getter.method", property, name));
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 430 */     if (collection.getClass().isArray()) {
/* 431 */       collection = Arrays.asList((Object[])collection);
/*     */     }
/*     */     
/* 434 */     if (collection instanceof Collection) {
/* 435 */       return ((Collection)collection).iterator();
/*     */     }
/* 437 */     if (collection instanceof Iterator) {
/* 438 */       return (Iterator)collection;
/*     */     }
/* 440 */     if (collection instanceof Map) {
/* 441 */       return ((Map)collection).entrySet().iterator();
/*     */     }
/* 443 */     if (collection instanceof Enumeration) {
/* 444 */       return IteratorUtils.asIterator((Enumeration)collection);
/*     */     }
/*     */     
/* 447 */     throw new JspException(messages.getMessage("optionsTag.iterator", collection.toString()));
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/OptionsTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */