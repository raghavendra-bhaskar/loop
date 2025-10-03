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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OptionsCollectionTag
/*     */   extends TagSupport
/*     */ {
/* 104 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean filter = true;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getFilter() {
/* 115 */     return this.filter;
/*     */   }
/*     */   
/*     */   public void setFilter(boolean filter) {
/* 119 */     this.filter = filter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected String label = "label";
/*     */   
/*     */   public String getLabel() {
/* 128 */     return this.label;
/*     */   }
/*     */   
/*     */   public void setLabel(String label) {
/* 132 */     this.label = label;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 138 */   protected String name = "org.apache.struts.taglib.html.BEAN";
/*     */   
/*     */   public String getName() {
/* 141 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 145 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 151 */   protected String property = null;
/*     */   
/*     */   public String getProperty() {
/* 154 */     return this.property;
/*     */   }
/*     */   
/*     */   public void setProperty(String property) {
/* 158 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   private String style = null;
/*     */   
/*     */   public String getStyle() {
/* 167 */     return this.style;
/*     */   }
/*     */   
/*     */   public void setStyle(String style) {
/* 171 */     this.style = style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 177 */   private String styleClass = null;
/*     */   
/*     */   public String getStyleClass() {
/* 180 */     return this.styleClass;
/*     */   }
/*     */   
/*     */   public void setStyleClass(String styleClass) {
/* 184 */     this.styleClass = styleClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 190 */   protected String value = "value";
/*     */   
/*     */   public String getValue() {
/* 193 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/* 197 */     this.value = value;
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
/*     */   public int doStartTag() throws JspException {
/* 210 */     SelectTag selectTag = (SelectTag)this.pageContext.getAttribute("org.apache.struts.taglib.html.SELECT");
/*     */     
/* 212 */     if (selectTag == null) {
/* 213 */       JspException e = new JspException(messages.getMessage("optionsCollectionTag.select"));
/* 214 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 215 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 219 */     Object collection = RequestUtils.lookup(this.pageContext, this.name, this.property, null);
/*     */     
/* 221 */     if (collection == null) {
/* 222 */       JspException e = new JspException(messages.getMessage("optionsCollectionTag.collection"));
/*     */       
/* 224 */       RequestUtils.saveException(this.pageContext, (Throwable)e);
/* 225 */       throw e;
/*     */     } 
/*     */ 
/*     */     
/* 229 */     Iterator iter = getIterator(collection);
/*     */     
/* 231 */     StringBuffer sb = new StringBuffer();
/*     */ 
/*     */     
/* 234 */     while (iter.hasNext()) {
/*     */       
/* 236 */       Object bean = iter.next();
/* 237 */       Object beanLabel = null;
/* 238 */       Object beanValue = null;
/*     */ 
/*     */       
/*     */       try {
/* 242 */         beanLabel = PropertyUtils.getProperty(bean, this.label);
/* 243 */         if (beanLabel == null) {
/* 244 */           beanLabel = "";
/*     */         }
/*     */       } catch (IllegalAccessException e) {
/* 247 */         JspException jspe = new JspException(messages.getMessage("getter.access", this.label, bean));
/*     */         
/* 249 */         RequestUtils.saveException(this.pageContext, (Throwable)jspe);
/* 250 */         throw jspe;
/*     */       } catch (InvocationTargetException e) {
/* 252 */         Throwable t = e.getTargetException();
/* 253 */         JspException jspe = new JspException(messages.getMessage("getter.result", this.label, t.toString()));
/*     */         
/* 255 */         RequestUtils.saveException(this.pageContext, (Throwable)jspe);
/* 256 */         throw jspe;
/*     */       } catch (NoSuchMethodException e) {
/* 258 */         JspException jspe = new JspException(messages.getMessage("getter.method", this.label, bean));
/*     */         
/* 260 */         RequestUtils.saveException(this.pageContext, (Throwable)jspe);
/* 261 */         throw jspe;
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 266 */         beanValue = PropertyUtils.getProperty(bean, this.value);
/* 267 */         if (beanValue == null) {
/* 268 */           beanValue = "";
/*     */         }
/*     */       } catch (IllegalAccessException e) {
/* 271 */         JspException jspe = new JspException(messages.getMessage("getter.access", this.value, bean));
/*     */         
/* 273 */         RequestUtils.saveException(this.pageContext, (Throwable)jspe);
/* 274 */         throw jspe;
/*     */       } catch (InvocationTargetException e) {
/* 276 */         Throwable t = e.getTargetException();
/* 277 */         JspException jspe = new JspException(messages.getMessage("getter.result", this.value, t.toString()));
/*     */         
/* 279 */         RequestUtils.saveException(this.pageContext, (Throwable)jspe);
/* 280 */         throw jspe;
/*     */       } catch (NoSuchMethodException e) {
/* 282 */         JspException jspe = new JspException(messages.getMessage("getter.method", this.value, bean));
/*     */         
/* 284 */         RequestUtils.saveException(this.pageContext, (Throwable)jspe);
/* 285 */         throw jspe;
/*     */       } 
/*     */       
/* 288 */       String stringLabel = beanLabel.toString();
/* 289 */       String stringValue = beanValue.toString();
/*     */ 
/*     */       
/* 292 */       addOption(sb, stringLabel, stringValue, selectTag.isMatched(stringValue));
/*     */     } 
/*     */ 
/*     */     
/* 296 */     ResponseUtils.write(this.pageContext, sb.toString());
/*     */     
/* 298 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 305 */     super.release();
/* 306 */     this.filter = true;
/* 307 */     this.label = "label";
/* 308 */     this.name = "org.apache.struts.taglib.html.BEAN";
/* 309 */     this.property = null;
/* 310 */     this.style = null;
/* 311 */     this.styleClass = null;
/* 312 */     this.value = "value";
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
/*     */   protected void addOption(StringBuffer sb, String label, String value, boolean matched) {
/* 337 */     sb.append("<option value=\"");
/* 338 */     sb.append(value);
/* 339 */     sb.append("\"");
/* 340 */     if (matched) {
/* 341 */       sb.append(" selected=\"selected\"");
/*     */     }
/* 343 */     if (this.style != null) {
/* 344 */       sb.append(" style=\"");
/* 345 */       sb.append(this.style);
/* 346 */       sb.append("\"");
/*     */     } 
/* 348 */     if (this.styleClass != null) {
/* 349 */       sb.append(" class=\"");
/* 350 */       sb.append(this.styleClass);
/* 351 */       sb.append("\"");
/*     */     } 
/* 353 */     sb.append(">");
/* 354 */     if (this.filter) {
/* 355 */       sb.append(ResponseUtils.filter(label));
/*     */     } else {
/* 357 */       sb.append(label);
/*     */     } 
/* 359 */     sb.append("</option>\r\n");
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
/*     */   protected Iterator getIterator(Object collection) throws JspException {
/* 372 */     if (collection.getClass().isArray()) {
/* 373 */       collection = Arrays.asList((Object[])collection);
/*     */     }
/*     */     
/* 376 */     if (collection instanceof Collection) {
/* 377 */       return ((Collection)collection).iterator();
/*     */     }
/* 379 */     if (collection instanceof Iterator) {
/* 380 */       return (Iterator)collection;
/*     */     }
/* 382 */     if (collection instanceof Map) {
/* 383 */       return ((Map)collection).entrySet().iterator();
/*     */     }
/* 385 */     if (collection instanceof Enumeration) {
/* 386 */       return IteratorUtils.asIterator((Enumeration)collection);
/*     */     }
/*     */     
/* 389 */     throw new JspException(messages.getMessage("optionsCollectionTag.iterator", collection.toString()));
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/OptionsCollectionTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */