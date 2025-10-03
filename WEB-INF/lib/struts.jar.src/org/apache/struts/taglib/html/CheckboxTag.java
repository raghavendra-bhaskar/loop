/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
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
/*     */ public class CheckboxTag
/*     */   extends BaseHandlerTag
/*     */ {
/*  88 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.taglib.html.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  95 */   protected String name = "org.apache.struts.taglib.html.BEAN";
/*     */   
/*     */   public String getName() {
/*  98 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 102 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 109 */   protected String property = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected String text = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 121 */   protected String value = null;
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
/* 132 */     return this.property;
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
/*     */   public void setProperty(String property) {
/* 144 */     this.property = property;
/*     */   }
/*     */ 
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
/*     */   
/*     */   public void setValue(String value) {
/* 166 */     this.value = value;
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
/*     */   public int doStartTag() throws JspException {
/* 184 */     StringBuffer results = new StringBuffer("<input type=\"checkbox\"");
/* 185 */     results.append(" name=\"");
/*     */     
/* 187 */     if (this.indexed)
/* 188 */       prepareIndex(results, this.name); 
/* 189 */     results.append(this.property);
/* 190 */     results.append("\"");
/* 191 */     if (this.accesskey != null) {
/* 192 */       results.append(" accesskey=\"");
/* 193 */       results.append(this.accesskey);
/* 194 */       results.append("\"");
/*     */     } 
/* 196 */     if (this.tabindex != null) {
/* 197 */       results.append(" tabindex=\"");
/* 198 */       results.append(this.tabindex);
/* 199 */       results.append("\"");
/*     */     } 
/* 201 */     results.append(" value=\"");
/* 202 */     if (this.value == null) {
/* 203 */       results.append("on");
/*     */     } else {
/* 205 */       results.append(this.value);
/* 206 */     }  results.append("\"");
/* 207 */     Object result = RequestUtils.lookup(this.pageContext, this.name, this.property, null);
/*     */     
/* 209 */     if (result == null)
/* 210 */       result = ""; 
/* 211 */     if (!(result instanceof String))
/* 212 */       result = result.toString(); 
/* 213 */     String checked = (String)result;
/* 214 */     if (checked.equalsIgnoreCase(this.value) || checked.equalsIgnoreCase("true") || checked.equalsIgnoreCase("yes") || checked.equalsIgnoreCase("on"))
/*     */     {
/*     */ 
/*     */       
/* 218 */       results.append(" checked=\"checked\""); } 
/* 219 */     results.append(prepareEventHandlers());
/* 220 */     results.append(prepareStyles());
/* 221 */     results.append(getElementClose());
/*     */ 
/*     */     
/* 224 */     ResponseUtils.write(this.pageContext, results.toString());
/*     */ 
/*     */     
/* 227 */     this.text = null;
/* 228 */     return 2;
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
/*     */   public int doAfterBody() throws JspException {
/* 241 */     if (this.bodyContent != null) {
/* 242 */       String value = this.bodyContent.getString().trim();
/* 243 */       if (value.length() > 0)
/* 244 */         this.text = value; 
/*     */     } 
/* 246 */     return 0;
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
/* 259 */     if (this.text != null) {
/* 260 */       ResponseUtils.write(this.pageContext, this.text);
/*     */     }
/*     */     
/* 263 */     return 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 273 */     super.release();
/* 274 */     this.name = "org.apache.struts.taglib.html.BEAN";
/* 275 */     this.property = null;
/* 276 */     this.text = null;
/* 277 */     this.value = null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/CheckboxTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */