/*     */ package org.apache.struts.taglib.nested;
/*     */ 
/*     */ import java.util.StringTokenizer;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.jsp.tagext.Tag;
/*     */ import org.apache.struts.taglib.html.FormTag;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NestedPropertyHelper
/*     */ {
/*     */   public static final String NESTED_INCLUDES_KEY = "<nested-includes-key/>";
/*     */   
/*     */   public static final String getCurrentProperty(HttpServletRequest request) {
/* 102 */     NestedReference nr = (NestedReference)request.getAttribute("<nested-includes-key/>");
/*     */     
/* 104 */     return (nr == null) ? null : nr.getNestedProperty();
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
/*     */   public static final String getCurrentName(HttpServletRequest request, NestedNameSupport nested) {
/* 121 */     NestedReference nr = (NestedReference)request.getAttribute("<nested-includes-key/>");
/*     */     
/* 123 */     if (nr != null) {
/* 124 */       return nr.getBeanName();
/*     */     }
/*     */ 
/*     */     
/* 128 */     Tag tag = (Tag)nested;
/* 129 */     Tag formTag = null;
/*     */ 
/*     */     
/*     */     do {
/* 133 */       tag = tag.getParent();
/* 134 */       if (tag == null || !(tag instanceof FormTag))
/* 135 */         continue;  formTag = tag;
/*     */     }
/* 137 */     while (formTag == null && tag != null);
/*     */     
/* 139 */     if (formTag == null) {
/* 140 */       return "";
/*     */     }
/*     */     
/* 143 */     return ((FormTag)formTag).getBeanName();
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
/*     */   public static final String getAdjustedProperty(HttpServletRequest request, String property) {
/* 158 */     String parent = getCurrentProperty(request);
/* 159 */     return calculateRelativeProperty(property, parent);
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
/*     */   public static final void setProperty(HttpServletRequest request, String property) {
/* 171 */     NestedReference nr = referenceInstance(request);
/* 172 */     nr.setNestedProperty(property);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void setName(HttpServletRequest request, String name) {
/* 183 */     NestedReference nr = referenceInstance(request);
/* 184 */     nr.setBeanName(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void deleteReference(HttpServletRequest request) {
/* 193 */     request.removeAttribute("<nested-includes-key/>");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setNestedProperties(HttpServletRequest request, NestedPropertySupport tag) {
/* 204 */     boolean adjustProperty = true;
/*     */     
/* 206 */     if (tag instanceof NestedNameSupport) {
/* 207 */       NestedNameSupport nameTag = (NestedNameSupport)tag;
/* 208 */       if (nameTag.getName() == null || "org.apache.struts.taglib.html.BEAN".equals(nameTag.getName())) {
/* 209 */         nameTag.setName(getCurrentName(request, (NestedNameSupport)tag));
/*     */       } else {
/* 211 */         adjustProperty = false;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 216 */     String property = tag.getProperty();
/* 217 */     if (adjustProperty) {
/* 218 */       property = getAdjustedProperty(request, property);
/*     */     }
/* 220 */     tag.setProperty(property);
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
/*     */   private static final NestedReference referenceInstance(HttpServletRequest request) {
/* 232 */     NestedReference nr = (NestedReference)request.getAttribute("<nested-includes-key/>");
/*     */     
/* 234 */     if (nr == null) {
/* 235 */       nr = new NestedReference();
/* 236 */       request.setAttribute("<nested-includes-key/>", nr);
/*     */     } 
/*     */     
/* 239 */     return nr;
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
/*     */   private static String calculateRelativeProperty(String property, String parent) {
/*     */     String str;
/* 252 */     if (parent == null) parent = ""; 
/* 253 */     if (property == null) property = "";
/*     */ 
/*     */ 
/*     */     
/* 257 */     if ("./".equals(property) || "this/".equals(property)) {
/* 258 */       return parent;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 265 */     if (property.endsWith("/")) {
/* 266 */       str = property;
/* 267 */       property = "";
/*     */     } else {
/* 269 */       str = property.substring(0, property.lastIndexOf('/') + 1);
/*     */       
/* 271 */       property = property.substring(property.lastIndexOf('/') + 1, property.length());
/*     */     } 
/*     */     
/* 274 */     if (str.startsWith("/"))
/*     */     {
/* 276 */       return property;
/*     */     }
/*     */     
/* 279 */     StringTokenizer proT = new StringTokenizer(parent, ".");
/* 280 */     int propCount = proT.countTokens();
/*     */ 
/*     */     
/* 283 */     StringTokenizer strT = new StringTokenizer(str, "/");
/* 284 */     int count = strT.countTokens();
/*     */     
/* 286 */     if (count >= propCount)
/*     */     {
/* 288 */       return property;
/*     */     }
/*     */ 
/*     */     
/* 292 */     count = propCount - count;
/* 293 */     StringBuffer result = new StringBuffer();
/* 294 */     for (int i = 0; i < count; i++) {
/* 295 */       result.append(proT.nextToken());
/* 296 */       result.append('.');
/*     */     } 
/* 298 */     result.append(property);
/*     */ 
/*     */     
/* 301 */     if (result.charAt(result.length() - 1) == '.') {
/* 302 */       return result.substring(0, result.length() - 1);
/*     */     }
/* 304 */     return result.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/nested/NestedPropertyHelper.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */