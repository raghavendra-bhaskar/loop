/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.commons.beanutils.BeanUtils;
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
/*     */ public class MultiboxTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  95 */   protected String constant = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 100 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 106 */   protected String name = "org.apache.struts.taglib.html.BEAN";
/*     */   
/*     */   public String getName() {
/* 109 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 113 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 119 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 125 */   protected String value = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProperty() {
/* 134 */     return this.property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProperty(String property) {
/* 145 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 154 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(String value) {
/* 165 */     this.value = value;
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
/* 179 */     this.constant = null;
/* 180 */     return 2;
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
/*     */   public int doAfterBody() throws JspException {
/* 192 */     if (this.bodyContent != null)
/* 193 */       this.constant = this.bodyContent.getString().trim(); 
/* 194 */     if ("".equals(this.constant))
/* 195 */       this.constant = null; 
/* 196 */     return 0;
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
/*     */   public int doEndTag() throws JspException {
/* 208 */     StringBuffer results = new StringBuffer("<input type=\"checkbox\"");
/* 209 */     results.append(" name=\"");
/* 210 */     results.append(this.property);
/* 211 */     results.append("\"");
/* 212 */     if (this.accesskey != null) {
/* 213 */       results.append(" accesskey=\"");
/* 214 */       results.append(this.accesskey);
/* 215 */       results.append("\"");
/*     */     } 
/* 217 */     if (this.tabindex != null) {
/* 218 */       results.append(" tabindex=\"");
/* 219 */       results.append(this.tabindex);
/* 220 */       results.append("\"");
/*     */     } 
/* 222 */     results.append(" value=\"");
/* 223 */     String value = this.value;
/* 224 */     if (value == null)
/* 225 */       value = this.constant; 
/* 226 */     if (value == null) {
/* 227 */       JspException e = new JspException(messages.getMessage("multiboxTag.value"));
/* 228 */       this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", e, 2);
/* 229 */       throw e;
/*     */     } 
/* 231 */     results.append(ResponseUtils.filter(value));
/* 232 */     results.append("\"");
/* 233 */     Object bean = RequestUtils.lookup(this.pageContext, this.name, null);
/* 234 */     String[] values = null;
/* 235 */     if (bean == null)
/* 236 */       throw new JspException(messages.getMessage("getter.bean", this.name)); 
/*     */     try {
/* 238 */       values = BeanUtils.getArrayProperty(bean, this.property);
/* 239 */       if (values == null)
/* 240 */         values = new String[0]; 
/*     */     } catch (IllegalAccessException e) {
/* 242 */       throw new JspException(messages.getMessage("getter.access", this.property, this.name));
/*     */     } catch (InvocationTargetException e) {
/* 244 */       Throwable t = e.getTargetException();
/* 245 */       throw new JspException(messages.getMessage("getter.result", this.property, t.toString()));
/*     */     } catch (NoSuchMethodException e) {
/* 247 */       throw new JspException(messages.getMessage("getter.method", this.property, this.name));
/*     */     } 
/* 249 */     for (int i = 0; i < values.length; i++) {
/* 250 */       if (value.equals(values[i])) {
/* 251 */         results.append(" checked=\"checked\"");
/*     */         break;
/*     */       } 
/*     */     } 
/* 255 */     results.append(prepareEventHandlers());
/* 256 */     results.append(prepareStyles());
/* 257 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 260 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 263 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 272 */     super.release();
/* 273 */     this.constant = null;
/* 274 */     this.name = "org.apache.struts.taglib.html.BEAN";
/* 275 */     this.property = null;
/* 276 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/MultiboxTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */