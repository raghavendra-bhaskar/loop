/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import org.apache.struts.util.MessageResources;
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
/*     */ public class RadioTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  86 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  93 */   protected String name = "org.apache.struts.taglib.html.BEAN";
/*     */   
/*     */   public String getName() {
/*  96 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 100 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 107 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 113 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 119 */   protected String value = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 132 */   protected String idName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProperty() {
/* 143 */     return this.property;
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
/* 154 */     this.property = property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValue() {
/* 163 */     return this.value;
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
/* 174 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdName() {
/* 184 */     return this.idName;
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
/*     */   public void setIdName(String idName) {
/* 196 */     this.idName = idName;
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
/*     */   public int doStartTag() throws JspException {
/* 212 */     String radioTag = renderRadioElement(serverValue(), currentValue());
/*     */     
/* 214 */     ResponseUtils.write(this.pageContext, radioTag);
/*     */     
/* 216 */     this.text = null;
/* 217 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String serverValue() throws JspException {
/* 228 */     if (this.idName == null) {
/* 229 */       return this.value;
/*     */     }
/*     */     
/* 232 */     String serverValue = lookupProperty(this.idName, this.value);
/*     */     
/* 234 */     return (serverValue == null) ? "" : serverValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String currentValue() throws JspException {
/* 244 */     String current = lookupProperty(this.name, this.property);
/*     */     
/* 246 */     return (current == null) ? "" : current;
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
/*     */   protected String renderRadioElement(String serverValue, String checkedValue) throws JspException {
/* 262 */     StringBuffer results = new StringBuffer("<input type=\"radio\"");
/* 263 */     results.append(" name=\"");
/*     */     
/* 265 */     if (this.indexed) {
/* 266 */       prepareIndex(results, this.name);
/*     */     }
/* 268 */     results.append(this.property);
/* 269 */     results.append("\"");
/* 270 */     if (this.accesskey != null) {
/* 271 */       results.append(" accesskey=\"");
/* 272 */       results.append(this.accesskey);
/* 273 */       results.append("\"");
/*     */     } 
/* 275 */     if (this.tabindex != null) {
/* 276 */       results.append(" tabindex=\"");
/* 277 */       results.append(this.tabindex);
/* 278 */       results.append("\"");
/*     */     } 
/* 280 */     results.append(" value=\"");
/* 281 */     results.append(serverValue);
/* 282 */     results.append("\"");
/* 283 */     if (serverValue.equals(checkedValue)) {
/* 284 */       results.append(" checked=\"checked\"");
/*     */     }
/* 286 */     results.append(prepareEventHandlers());
/* 287 */     results.append(prepareStyles());
/* 288 */     results.append(getElementClose());
/* 289 */     return results.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doAfterBody() throws JspException {
/* 299 */     if (this.bodyContent != null) {
/* 300 */       String value = this.bodyContent.getString().trim();
/* 301 */       if (value.length() > 0) {
/* 302 */         this.text = value;
/*     */       }
/*     */     } 
/*     */     
/* 306 */     return 0;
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
/* 317 */     if (this.text != null) {
/* 318 */       ResponseUtils.write(this.pageContext, this.text);
/*     */     }
/*     */     
/* 321 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 330 */     super.release();
/* 331 */     this.name = "org.apache.struts.taglib.html.BEAN";
/* 332 */     this.property = null;
/* 333 */     this.text = null;
/* 334 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/RadioTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */