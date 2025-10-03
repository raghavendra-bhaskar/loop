/*     */ package org.apache.struts.taglib.html;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.JspWriter;
/*     */ import javax.servlet.jsp.tagext.BodyTagSupport;
/*     */ import org.apache.commons.validator.Field;
/*     */ import org.apache.commons.validator.Form;
/*     */ import org.apache.commons.validator.ValidatorAction;
/*     */ import org.apache.commons.validator.ValidatorResources;
/*     */ import org.apache.commons.validator.ValidatorUtil;
/*     */ import org.apache.commons.validator.Var;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ import org.apache.struts.validator.Resources;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JavascriptValidatorTag
/*     */   extends BodyTagSupport
/*     */ {
/* 106 */   protected String bundle = "org.apache.struts.action.MESSAGE";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 112 */   protected static Locale defaultLocale = Locale.getDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 119 */   protected String formName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 124 */   protected static String lineEnd = System.getProperty("line.separator");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 130 */   protected int page = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 136 */   protected String methodName = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 141 */   protected String staticJavascript = "true";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 146 */   protected String dynamicJavascript = "true";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 153 */   protected String src = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 158 */   protected String htmlComment = "true";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 163 */   protected String cdata = "true";
/*     */   
/* 165 */   private String htmlBeginComment = "\n<!-- Begin \n";
/*     */   
/* 167 */   private String htmlEndComment = "//End --> \n";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFormName() {
/* 175 */     return this.formName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFormName(String formName) {
/* 186 */     this.formName = formName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPage() {
/* 196 */     return this.page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPage(int page) {
/* 206 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMethod() {
/* 216 */     return this.methodName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMethod(String methodName) {
/* 226 */     this.methodName = methodName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStaticJavascript() {
/* 235 */     return this.staticJavascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStaticJavascript(String staticJavascript) {
/* 244 */     this.staticJavascript = staticJavascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDynamicJavascript() {
/* 253 */     return this.dynamicJavascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDynamicJavascript(String dynamicJavascript) {
/* 262 */     this.dynamicJavascript = dynamicJavascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHtmlComment() {
/* 271 */     return this.htmlComment;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHtmlComment(String htmlComment) {
/* 280 */     this.htmlComment = htmlComment;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSrc() {
/* 288 */     return this.src;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSrc(String src) {
/* 297 */     this.src = src;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 306 */     StringBuffer results = new StringBuffer();
/*     */     
/* 308 */     ModuleConfig config = RequestUtils.getModuleConfig(this.pageContext);
/* 309 */     ValidatorResources resources = (ValidatorResources)this.pageContext.getAttribute("org.apache.commons.validator.VALIDATOR_RESOURCES" + config.getPrefix(), 4);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 314 */     Locale locale = RequestUtils.retrieveUserLocale(this.pageContext, null);
/*     */     
/* 316 */     Form form = resources.get(locale, this.formName);
/* 317 */     if (form != null) {
/* 318 */       if ("true".equalsIgnoreCase(this.dynamicJavascript)) {
/* 319 */         MessageResources messages = (MessageResources)this.pageContext.getAttribute(this.bundle + config.getPrefix(), 4);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 324 */         List lActions = new ArrayList();
/* 325 */         List lActionMethods = new ArrayList();
/*     */ 
/*     */         
/* 328 */         for (Iterator i = form.getFields().iterator(); i.hasNext(); ) {
/* 329 */           Field field = i.next();
/*     */           
/* 331 */           for (Iterator x = field.getDependencies().iterator(); x.hasNext(); ) {
/* 332 */             Object o = x.next();
/*     */             
/* 334 */             if (o != null && !lActionMethods.contains(o)) {
/* 335 */               lActionMethods.add(o);
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 342 */         for (Iterator iterator = lActionMethods.iterator(); iterator.hasNext(); ) {
/* 343 */           String depends = iterator.next();
/* 344 */           ValidatorAction va = resources.getValidatorAction(depends);
/*     */ 
/*     */           
/* 347 */           if (va == null) {
/* 348 */             throw new NullPointerException("Depends string \"" + depends + "\" was not found in validator-rules.xml.");
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 354 */           String javascript = va.getJavascript();
/* 355 */           if (javascript != null && javascript.length() > 0) {
/* 356 */             lActions.add(va); continue;
/*     */           } 
/* 358 */           iterator.remove();
/*     */         } 
/*     */ 
/*     */         
/* 362 */         Collections.sort(lActions, new Comparator(this) {
/*     */               public int compare(Object o1, Object o2) {
/* 364 */                 ValidatorAction va1 = (ValidatorAction)o1;
/* 365 */                 ValidatorAction va2 = (ValidatorAction)o2;
/*     */                 
/* 367 */                 if ((va1.getDepends() == null || va1.getDepends().length() == 0) && (va2.getDepends() == null || va2.getDepends().length() == 0))
/*     */                 {
/* 369 */                   return 0; } 
/* 370 */                 if (va1.getDepends() != null && va1.getDepends().length() > 0 && (va2.getDepends() == null || va2.getDepends().length() == 0))
/*     */                 {
/*     */                   
/* 373 */                   return 1; } 
/* 374 */                 if ((va1.getDepends() == null || va1.getDepends().length() == 0) && va2.getDepends() != null && va2.getDepends().length() > 0)
/*     */                 {
/*     */                   
/* 377 */                   return -1;
/*     */                 }
/* 379 */                 return va1.getDependencies().size() - va2.getDependencies().size();
/*     */               }
/*     */               
/*     */               private final JavascriptValidatorTag this$0;
/*     */             });
/* 384 */         String methods = null;
/* 385 */         for (Iterator iterator1 = lActions.iterator(); iterator1.hasNext(); ) {
/* 386 */           ValidatorAction va = iterator1.next();
/*     */           
/* 388 */           if (methods == null) {
/* 389 */             methods = va.getMethod() + "(form)"; continue;
/*     */           } 
/* 391 */           methods = methods + " && " + va.getMethod() + "(form)";
/*     */         } 
/*     */ 
/*     */         
/* 395 */         results.append(getJavascriptBegin(methods));
/*     */         
/* 397 */         for (Iterator iterator2 = lActions.iterator(); iterator2.hasNext(); ) {
/* 398 */           ValidatorAction va = iterator2.next();
/* 399 */           String jscriptVar = null;
/* 400 */           String functionName = null;
/*     */           
/* 402 */           if (va.getJsFunctionName() != null && va.getJsFunctionName().length() > 0) {
/* 403 */             functionName = va.getJsFunctionName();
/*     */           } else {
/* 405 */             functionName = va.getName();
/*     */           } 
/*     */           
/* 408 */           results.append("    function " + functionName + " () { \n");
/* 409 */           for (Iterator x = form.getFields().iterator(); x.hasNext(); ) {
/* 410 */             Field field = x.next();
/*     */ 
/*     */ 
/*     */             
/* 414 */             if (field.isIndexed() || field.getPage() != this.page || !field.isDependency(va.getName())) {
/*     */               continue;
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 421 */             String message = Resources.getMessage(messages, locale, va, field);
/*     */ 
/*     */             
/* 424 */             message = (message != null) ? message : "";
/*     */             
/* 426 */             jscriptVar = getNextVar(jscriptVar);
/*     */             
/* 428 */             results.append("     this." + jscriptVar + " = new Array(\"" + field.getKey() + "\", \"" + message + "\", ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 437 */             results.append("new Function (\"varName\", \"");
/*     */             
/* 439 */             Map vars = field.getVars();
/*     */             
/* 441 */             Iterator varsIterator = vars.keySet().iterator();
/* 442 */             while (varsIterator.hasNext()) {
/* 443 */               String varName = varsIterator.next();
/* 444 */               Var var = (Var)vars.get(varName);
/* 445 */               String varValue = var.getValue();
/* 446 */               String jsType = var.getJsType();
/*     */ 
/*     */               
/* 449 */               if (varName.startsWith("field")) {
/*     */                 continue;
/*     */               }
/*     */               
/* 453 */               if ("int".equalsIgnoreCase(jsType)) {
/* 454 */                 results.append("this." + varName + "=" + ValidatorUtil.replace(varValue, "\\", "\\\\") + "; ");
/*     */ 
/*     */ 
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 463 */               if ("regexp".equalsIgnoreCase(jsType)) {
/* 464 */                 results.append("this." + varName + "=/" + ValidatorUtil.replace(varValue, "\\", "\\\\") + "/; ");
/*     */ 
/*     */ 
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 473 */               if ("string".equalsIgnoreCase(jsType)) {
/* 474 */                 results.append("this." + varName + "='" + ValidatorUtil.replace(varValue, "\\", "\\\\") + "'; ");
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 484 */               if ("mask".equalsIgnoreCase(varName)) {
/* 485 */                 results.append("this." + varName + "=/" + ValidatorUtil.replace(varValue, "\\", "\\\\") + "/; ");
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 495 */               results.append("this." + varName + "='" + ValidatorUtil.replace(varValue, "\\", "\\\\") + "'; ");
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 507 */             results.append(" return this[varName];\"));\n");
/*     */           } 
/* 509 */           results.append("    } \n\n");
/*     */         } 
/* 511 */       } else if ("true".equalsIgnoreCase(this.staticJavascript)) {
/* 512 */         results.append(getStartElement());
/* 513 */         if ("true".equalsIgnoreCase(this.htmlComment)) {
/* 514 */           results.append(this.htmlBeginComment);
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 519 */     if ("true".equalsIgnoreCase(this.staticJavascript)) {
/* 520 */       results.append(getJavascriptStaticMethods(resources));
/*     */     }
/*     */     
/* 523 */     if (form != null && ("true".equalsIgnoreCase(this.dynamicJavascript) || "true".equalsIgnoreCase(this.staticJavascript)))
/*     */     {
/*     */ 
/*     */       
/* 527 */       results.append(getJavascriptEnd());
/*     */     }
/*     */ 
/*     */     
/* 531 */     JspWriter writer = this.pageContext.getOut();
/*     */     try {
/* 533 */       writer.print(results.toString());
/*     */     } catch (IOException e) {
/* 535 */       throw new JspException(e.getMessage());
/*     */     } 
/*     */     
/* 538 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 546 */     super.release();
/* 547 */     this.bundle = "org.apache.struts.action.MESSAGE";
/* 548 */     this.formName = null;
/* 549 */     this.page = 0;
/* 550 */     this.methodName = null;
/* 551 */     this.staticJavascript = "true";
/* 552 */     this.dynamicJavascript = "true";
/* 553 */     this.htmlComment = "true";
/* 554 */     this.cdata = "true";
/* 555 */     this.src = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String getJavascriptBegin(String methods) {
/* 562 */     StringBuffer sb = new StringBuffer();
/* 563 */     String name = this.formName.substring(0, 1).toUpperCase() + this.formName.substring(1, this.formName.length());
/*     */ 
/*     */ 
/*     */     
/* 567 */     sb.append(getStartElement());
/*     */     
/* 569 */     if (isXhtml() && "true".equalsIgnoreCase(this.cdata)) {
/* 570 */       sb.append("<![CDATA[\r\n");
/*     */     }
/*     */     
/* 573 */     if (!isXhtml() && "true".equals(this.htmlComment)) {
/* 574 */       sb.append(this.htmlBeginComment);
/*     */     }
/* 576 */     sb.append("\n     var bCancel = false; \n\n");
/*     */     
/* 578 */     if (this.methodName == null || this.methodName.length() == 0) {
/* 579 */       sb.append("    function validate" + name + "(form) {                                                                   \n");
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 584 */       sb.append("    function " + this.methodName + "(form) {                                                                   \n");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 589 */     sb.append("        if (bCancel) \n");
/* 590 */     sb.append("      return true; \n");
/* 591 */     sb.append("        else \n");
/*     */ 
/*     */     
/* 594 */     if (methods == null || methods.length() == 0) {
/* 595 */       sb.append("       return true; \n");
/*     */     } else {
/* 597 */       sb.append("       return " + methods + "; \n");
/*     */     } 
/*     */     
/* 600 */     sb.append("   } \n\n");
/*     */     
/* 602 */     return sb.toString();
/*     */   }
/*     */   
/*     */   protected String getJavascriptStaticMethods(ValidatorResources resources) {
/* 606 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 608 */     sb.append("\n\n");
/*     */     
/* 610 */     Iterator actions = resources.getValidatorActions().values().iterator();
/* 611 */     while (actions.hasNext()) {
/* 612 */       ValidatorAction va = actions.next();
/* 613 */       if (va != null) {
/* 614 */         String javascript = va.getJavascript();
/* 615 */         if (javascript != null && javascript.length() > 0) {
/* 616 */           sb.append(javascript + "\n");
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 621 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String getJavascriptEnd() {
/* 628 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 630 */     sb.append("\n");
/* 631 */     if (!isXhtml() && "true".equals(this.htmlComment)) {
/* 632 */       sb.append(this.htmlEndComment);
/*     */     }
/*     */     
/* 635 */     if (isXhtml() && "true".equalsIgnoreCase(this.cdata)) {
/* 636 */       sb.append("]]>\r\n");
/*     */     }
/*     */     
/* 639 */     sb.append("</script>\n\n");
/*     */     
/* 641 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getNextVar(String input) {
/* 649 */     if (input == null) {
/* 650 */       return "aa";
/*     */     }
/*     */     
/* 653 */     input = input.toLowerCase();
/*     */     
/* 655 */     for (int i = input.length(); i > 0; i--) {
/* 656 */       int pos = i - 1;
/*     */       
/* 658 */       char c = input.charAt(pos);
/* 659 */       c = (char)(c + 1);
/*     */       
/* 661 */       if (c <= 'z') {
/* 662 */         if (i == 0)
/* 663 */           return c + input.substring(pos, input.length()); 
/* 664 */         if (i == input.length()) {
/* 665 */           return input.substring(0, pos) + c;
/*     */         }
/* 667 */         return input.substring(0, pos) + c + input.substring(pos, input.length() - 1);
/*     */       } 
/*     */       
/* 670 */       input = replaceChar(input, pos, 'a');
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 675 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String replaceChar(String input, int pos, char c) {
/* 683 */     if (pos == 0)
/* 684 */       return c + input.substring(pos, input.length()); 
/* 685 */     if (pos == input.length()) {
/* 686 */       return input.substring(0, pos) + c;
/*     */     }
/* 688 */     return input.substring(0, pos) + c + input.substring(pos, input.length() - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getStartElement() {
/* 696 */     StringBuffer start = new StringBuffer("<script type=\"text/javascript\"");
/*     */ 
/*     */     
/* 699 */     if (!isXhtml()) {
/* 700 */       start.append(" language=\"Javascript1.1\"");
/*     */     }
/*     */     
/* 703 */     if (this.src != null) {
/* 704 */       start.append(" src=\"" + this.src + "\"");
/*     */     }
/*     */     
/* 707 */     start.append("> \n");
/* 708 */     return start.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isXhtml() {
/* 715 */     return RequestUtils.isXhtml(this.pageContext);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCdata() {
/* 723 */     return this.cdata;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCdata(String cdata) {
/* 731 */     this.cdata = cdata;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/html/JavascriptValidatorTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */