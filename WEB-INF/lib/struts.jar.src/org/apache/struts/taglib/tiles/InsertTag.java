/*      */ package org.apache.struts.taglib.tiles;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.io.PrintWriter;
/*      */ import java.io.Writer;
/*      */ import java.util.Map;
/*      */ import java.util.StringTokenizer;
/*      */ import javax.servlet.ServletException;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import javax.servlet.http.HttpServletResponse;
/*      */ import javax.servlet.jsp.JspException;
/*      */ import javax.servlet.jsp.PageContext;
/*      */ import org.apache.commons.logging.Log;
/*      */ import org.apache.commons.logging.LogFactory;
/*      */ import org.apache.struts.taglib.tiles.util.TagUtils;
/*      */ import org.apache.struts.tiles.AttributeDefinition;
/*      */ import org.apache.struts.tiles.ComponentContext;
/*      */ import org.apache.struts.tiles.ComponentDefinition;
/*      */ import org.apache.struts.tiles.Controller;
/*      */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*      */ import org.apache.struts.tiles.FactoryNotFoundException;
/*      */ import org.apache.struts.tiles.NoSuchDefinitionException;
/*      */ import org.apache.struts.tiles.TilesUtil;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InsertTag
/*      */   extends DefinitionTagSupport
/*      */   implements PutTagParent, ComponentConstants, PutListTagParent
/*      */ {
/*  105 */   protected static Log log = LogFactory.getLog(InsertTag.class);
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean flush = true;
/*      */ 
/*      */   
/*  112 */   protected String name = null;
/*      */ 
/*      */   
/*  115 */   protected String attribute = null;
/*      */ 
/*      */   
/*  118 */   protected String beanName = null;
/*      */ 
/*      */   
/*  121 */   protected String beanProperty = null;
/*      */ 
/*      */   
/*  124 */   protected String beanScope = null;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isErrorIgnored = false;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  134 */   protected String definitionName = null;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean processEndTag = true;
/*      */ 
/*      */ 
/*      */   
/*      */   protected ComponentContext cachedCurrentContext;
/*      */ 
/*      */ 
/*      */   
/*  147 */   protected TagHandler tagHandler = null;
/*      */ 
/*      */   
/*  150 */   protected PageContext pageContext = null;
/*      */ 
/*      */   
/*      */   public static final String ROLE_DELIMITER = ",";
/*      */ 
/*      */ 
/*      */   
/*      */   public void release() {
/*  158 */     super.release();
/*  159 */     this.attribute = null;
/*  160 */     this.beanName = null;
/*  161 */     this.beanProperty = null;
/*  162 */     this.beanScope = null;
/*      */     
/*  164 */     this.definitionName = null;
/*  165 */     this.flush = true;
/*  166 */     this.name = null;
/*  167 */     this.page = null;
/*  168 */     this.role = null;
/*  169 */     this.isErrorIgnored = false;
/*      */     
/*  171 */     releaseInternal();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void releaseInternal() {
/*  178 */     this.cachedCurrentContext = null;
/*  179 */     this.processEndTag = true;
/*      */     
/*  181 */     this.tagHandler = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPageContext(PageContext pc) {
/*  191 */     this.pageContext = pc;
/*  192 */     super.setPageContext(pc);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PageContext getPageContext() {
/*  199 */     return this.pageContext;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setName(String value) {
/*  206 */     this.name = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getName() {
/*  213 */     return this.name;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setComponent(String name) {
/*  220 */     this.page = name;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setInstance(String name) {
/*  228 */     this.definitionName = name;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDefinition(String name) {
/*  235 */     this.definitionName = name;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDefinitionName() {
/*  242 */     return this.definitionName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAttribute(String value) {
/*  249 */     this.attribute = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBeanName(String value) {
/*  256 */     this.beanName = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBeanName() {
/*  263 */     return this.beanName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBeanProperty(String value) {
/*  270 */     this.beanProperty = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBeanProperty() {
/*  277 */     return this.beanProperty;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBeanScope(String value) {
/*  284 */     this.beanScope = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBeanScope() {
/*  291 */     return this.beanScope;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFlush(boolean flush) {
/*  298 */     this.flush = flush;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getFlush() {
/*  305 */     return this.flush;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFlush(String flush) {
/*  313 */     this.flush = Boolean.valueOf(flush).booleanValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setIgnore(boolean ignore) {
/*  320 */     this.isErrorIgnored = ignore;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getIgnore() {
/*  327 */     return this.isErrorIgnored;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void putAttribute(String name, Object value) {
/*  337 */     this.tagHandler.putAttribute(name, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void processNestedTag(PutTag nestedTag) throws JspException {
/*  348 */     String role = nestedTag.getRole();
/*  349 */     if (role != null && !((HttpServletRequest)this.pageContext.getRequest()).isUserInRole(role)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  355 */     putAttribute(nestedTag.getName(), nestedTag.getRealValue());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void processNestedTag(PutListTag nestedTag) throws JspException {
/*  366 */     String role = nestedTag.getRole();
/*  367 */     if (role != null && !((HttpServletRequest)this.pageContext.getRequest()).isUserInRole(role)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  374 */     if (nestedTag.getName() == null) {
/*  375 */       throw new JspException("Error - PutList : attribute name is not defined. It is mandatory as the list is added as attribute of 'insert'.");
/*      */     }
/*      */     
/*  378 */     putAttribute(nestedTag.getName(), nestedTag.getList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void putAttribute(PutListTag nestedTag) throws JspException {
/*  387 */     String role = nestedTag.getRole();
/*  388 */     if (role != null && !((HttpServletRequest)this.pageContext.getRequest()).isUserInRole(role)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  394 */     putAttribute(nestedTag.getName(), nestedTag.getList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ComponentContext getCurrentContext() {
/*  401 */     if (this.cachedCurrentContext == null) {
/*  402 */       this.cachedCurrentContext = (ComponentContext)this.pageContext.getAttribute("org.apache.struts.taglib.tiles.CompContext", 2);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  407 */     return this.cachedCurrentContext;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Controller getController() throws JspException {
/*  417 */     if (this.controllerType == null) {
/*  418 */       return null;
/*      */     }
/*      */     try {
/*  421 */       return ComponentDefinition.createController(this.controllerName, this.controllerType);
/*      */     }
/*      */     catch (InstantiationException ex) {
/*      */       
/*  425 */       throw new JspException(ex.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int doStartTag() throws JspException {
/*  443 */     if (this.role != null && !((HttpServletRequest)this.pageContext.getRequest()).isUserInRole(this.role)) {
/*      */       
/*  445 */       this.processEndTag = false;
/*  446 */       return 0;
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/*  451 */       this.tagHandler = createTagHandler();
/*      */     } catch (JspException ex) {
/*  453 */       if (this.isErrorIgnored) {
/*  454 */         this.processEndTag = false;
/*  455 */         return 0;
/*      */       } 
/*      */       
/*  458 */       throw ex;
/*      */     } 
/*  460 */     return this.tagHandler.doStartTag();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int doEndTag() throws JspException {
/*  468 */     if (!this.processEndTag) {
/*  469 */       releaseInternal();
/*  470 */       return 6;
/*      */     } 
/*      */     
/*  473 */     int res = this.tagHandler.doEndTag();
/*      */     
/*  475 */     releaseInternal();
/*  476 */     return res;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TagHandler createTagHandler() throws JspException {
/*  486 */     if (this.definitionName != null)
/*  487 */       return processDefinitionName(this.definitionName); 
/*  488 */     if (this.attribute != null)
/*  489 */       return processAttribute(this.attribute); 
/*  490 */     if (this.beanName != null)
/*  491 */       return processBean(this.beanName, this.beanProperty, this.beanScope); 
/*  492 */     if (this.name != null)
/*  493 */       return processName(this.name); 
/*  494 */     if (this.page != null) {
/*  495 */       return processUrl(this.page);
/*      */     }
/*  497 */     throw new JspException("Error - Tag Insert : At least one of the following attribute must be defined : template|page|attribute|definition|name|beanName. Check tag syntax");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TagHandler processObjectValue(Object value) throws JspException {
/*  510 */     if (value instanceof AttributeDefinition)
/*      */     {
/*  512 */       return processTypedAttribute((AttributeDefinition)value);
/*      */     }
/*  514 */     if (value instanceof ComponentDefinition) {
/*  515 */       return processDefinition((ComponentDefinition)value);
/*      */     }
/*      */ 
/*      */     
/*  519 */     return processAsDefinitionOrURL(value.toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TagHandler processName(String name) throws JspException {
/*  536 */     Object attrValue = getCurrentContext().getAttribute(name);
/*      */     
/*  538 */     if (attrValue != null) {
/*  539 */       return processObjectValue(attrValue);
/*      */     }
/*      */     
/*  542 */     return processAsDefinitionOrURL(name);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TagHandler processUrl(String url) throws JspException {
/*  550 */     return new InsertHandler(this, url, this.role, getController());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected TagHandler processDefinitionName(String name) throws JspException {
/*      */     try {
/*  566 */       ComponentDefinition definition = TilesUtil.getDefinition(name, this.pageContext.getRequest(), this.pageContext.getServletContext());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  572 */       if (definition == null) {
/*  573 */         throw new NoSuchDefinitionException();
/*      */       }
/*  575 */       return processDefinition(definition);
/*      */     } catch (NoSuchDefinitionException ex) {
/*      */       
/*  578 */       throw new JspException("Error -  Tag Insert : Can't get definition '" + this.definitionName + "'. Check if this name exist in definitions factory.");
/*      */     
/*      */     }
/*      */     catch (FactoryNotFoundException ex) {
/*      */       
/*  583 */       throw new JspException(ex.getMessage());
/*      */     } catch (DefinitionsFactoryException ex) {
/*      */       
/*  586 */       if (log.isDebugEnabled()) {
/*  587 */         ex.printStackTrace();
/*      */       }
/*      */       
/*  590 */       this.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", ex, 2);
/*      */ 
/*      */ 
/*      */       
/*  594 */       throw new JspException(ex.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected TagHandler processDefinition(ComponentDefinition definition) throws JspException {
/*  609 */     String role = this.role;
/*  610 */     String page = this.page;
/*  611 */     Controller controller = null;
/*      */     
/*      */     try {
/*  614 */       controller = definition.getOrCreateController();
/*      */ 
/*      */       
/*  617 */       if (role == null) {
/*  618 */         role = definition.getRole();
/*      */       }
/*  620 */       if (page == null) {
/*  621 */         page = definition.getTemplate();
/*      */       }
/*  623 */       if (this.controllerName != null) {
/*  624 */         controller = ComponentDefinition.createController(this.controllerName, this.controllerType);
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  631 */       return new InsertHandler(this, definition.getAttributes(), page, role, controller);
/*      */     
/*      */     }
/*      */     catch (InstantiationException ex) {
/*      */ 
/*      */       
/*  637 */       throw new JspException(ex.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected TagHandler processBean(String beanName, String beanProperty, String beanScope) throws JspException {
/*  658 */     Object beanValue = TagUtils.getRealValueFromBean(beanName, beanProperty, beanScope, this.pageContext);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  665 */     if (beanValue == null)
/*      */     {
/*  667 */       throw new JspException("Error - Tag Insert : No value defined for bean '" + beanName + "' with property '" + beanProperty + "' in scope '" + beanScope + "'.");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  676 */     return processObjectValue(beanValue);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TagHandler processAttribute(String name) throws JspException {
/*  689 */     Object attrValue = getCurrentContext().getAttribute(name);
/*      */     
/*  691 */     if (attrValue == null) {
/*  692 */       throw new JspException("Error - Tag Insert : No value found for attribute '" + name + "'.");
/*      */     }
/*      */     
/*  695 */     return processObjectValue(attrValue);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TagHandler processAsDefinitionOrURL(String name) throws JspException {
/*      */     try {
/*  706 */       ComponentDefinition definition = TilesUtil.getDefinition(name, this.pageContext.getRequest(), this.pageContext.getServletContext());
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  711 */       if (definition != null) {
/*  712 */         return processDefinition(definition);
/*      */       }
/*  714 */     } catch (DefinitionsFactoryException ex) {}
/*      */ 
/*      */ 
/*      */     
/*  718 */     return processUrl(name);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TagHandler processTypedAttribute(AttributeDefinition value) throws JspException {
/*  729 */     if (value instanceof org.apache.struts.tiles.DirectStringAttribute) {
/*  730 */       return new DirectStringHandler(this, value.getValue());
/*      */     }
/*  732 */     if (value instanceof org.apache.struts.tiles.DefinitionAttribute) {
/*  733 */       return processDefinition((ComponentDefinition)value.getValue());
/*      */     }
/*  735 */     if (value instanceof org.apache.struts.tiles.DefinitionNameAttribute) {
/*  736 */       return processDefinitionName((String)value.getValue());
/*      */     }
/*      */     
/*  739 */     return new InsertHandler(this, (String)value.getValue(), this.role, getController());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void doInclude(String page) throws ServletException, IOException {
/*  756 */     TilesUtil.doInclude(page, this.pageContext);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static interface TagHandler
/*      */   {
/*      */     int doStartTag() throws JspException;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     int doEndTag() throws JspException;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     void putAttribute(String param1String, Object param1Object);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected class InsertHandler
/*      */     implements TagHandler
/*      */   {
/*      */     protected String page;
/*      */ 
/*      */     
/*      */     protected ComponentContext currentContext;
/*      */ 
/*      */     
/*      */     protected ComponentContext subCompContext;
/*      */ 
/*      */     
/*      */     protected String role;
/*      */ 
/*      */     
/*      */     protected Controller controller;
/*      */ 
/*      */     
/*      */     private final InsertTag this$0;
/*      */ 
/*      */ 
/*      */     
/*      */     public InsertHandler(InsertTag this$0, Map attributes, String page, String role, Controller controller) {
/*  802 */       this.this$0 = this$0;
/*      */       
/*  804 */       this.page = page;
/*  805 */       this.role = role;
/*  806 */       this.controller = controller;
/*  807 */       this.subCompContext = new ComponentContext(attributes);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public InsertHandler(InsertTag this$0, String page, String role, Controller controller) {
/*  814 */       this.this$0 = this$0;
/*  815 */       this.page = page;
/*  816 */       this.role = role;
/*  817 */       this.controller = controller;
/*  818 */       this.subCompContext = new ComponentContext();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int doStartTag() throws JspException {
/*  826 */       if (this.role != null && !((HttpServletRequest)this.this$0.pageContext.getRequest()).isUserInRole(this.role))
/*      */       {
/*      */         
/*  829 */         return 0;
/*      */       }
/*      */ 
/*      */       
/*  833 */       this.currentContext = this.this$0.getCurrentContext();
/*  834 */       return 1;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void putAttribute(String name, Object value) {
/*  842 */       this.subCompContext.putAttribute(name, value);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int doEndTag() throws JspException {
/*  850 */       if (this.role != null && !((HttpServletRequest)this.this$0.pageContext.getRequest()).isUserInRole(this.role))
/*      */       {
/*      */         
/*  853 */         return 6;
/*      */       }
/*      */       
/*      */       try {
/*  857 */         if (InsertTag.log.isDebugEnabled()) {
/*  858 */           InsertTag.log.debug("insert page='" + this.page + "'.");
/*      */         }
/*      */ 
/*      */         
/*  862 */         this.this$0.pageContext.setAttribute("org.apache.struts.taglib.tiles.CompContext", this.subCompContext, 2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  868 */         if (this.controller != null) {
/*  869 */           this.controller.perform(this.subCompContext, (HttpServletRequest)this.this$0.pageContext.getRequest(), (HttpServletResponse)this.this$0.pageContext.getResponse(), this.this$0.pageContext.getServletContext());
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  877 */         if (this.this$0.flush) {
/*  878 */           this.this$0.pageContext.getOut().flush();
/*      */         }
/*      */         
/*  881 */         this.this$0.doInclude(this.page);
/*      */       } catch (IOException ex) {
/*      */         
/*  884 */         processException(ex, "Can't insert page '" + this.page + "' : " + ex.getMessage());
/*      */       
/*      */       }
/*      */       catch (IllegalArgumentException ex) {
/*      */ 
/*      */         
/*  890 */         if (this.page != null || !this.this$0.isErrorIgnored)
/*      */         {
/*  892 */           processException(ex, "Tag 'insert' can't insert page '" + this.page + "'. Check if it exists.\n" + ex.getMessage());
/*      */         }
/*      */       } catch (ServletException ex) {
/*      */         Throwable throwable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  901 */         ServletException servletException1 = ex = null;
/*  902 */         if (ex.getRootCause() != null) {
/*  903 */           throwable = ex.getRootCause();
/*      */         }
/*  905 */         processException(throwable, "[ServletException in:" + this.page + "] " + throwable.getMessage() + "'");
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*      */       catch (Exception ex) {
/*      */ 
/*      */ 
/*      */         
/*  914 */         processException(ex, "[Exception in:" + this.page + "] " + ex.getMessage());
/*      */ 
/*      */       
/*      */       }
/*      */       finally {
/*      */ 
/*      */         
/*  921 */         if (this.currentContext != null) {
/*  922 */           this.this$0.pageContext.setAttribute("org.apache.struts.taglib.tiles.CompContext", this.currentContext, 2);
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  928 */       return 6;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected void processException(Throwable ex, String msg) throws JspException {
/*      */       try {
/*  941 */         if (msg == null) {
/*  942 */           msg = ex.getMessage();
/*      */         }
/*  944 */         if (InsertTag.log.isDebugEnabled()) {
/*  945 */           InsertTag.log.debug(msg, ex);
/*  946 */           this.this$0.pageContext.getOut().println(msg);
/*  947 */           ex.printStackTrace(new PrintWriter((Writer)this.this$0.pageContext.getOut(), true));
/*      */         } else {
/*  949 */           this.this$0.pageContext.getOut().println(msg);
/*      */         } 
/*      */       } catch (IOException ioex) {
/*  952 */         this.this$0.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", ex, 2);
/*      */ 
/*      */ 
/*      */         
/*  956 */         throw new JspException(msg);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean userHasRole(HttpServletRequest request, String role) {
/*  968 */     StringTokenizer st = new StringTokenizer(role, ",", false);
/*  969 */     while (st.hasMoreTokens()) {
/*  970 */       if (request.isUserInRole(st.nextToken()))
/*  971 */         return true; 
/*      */     } 
/*  973 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected class DirectStringHandler
/*      */     implements TagHandler
/*      */   {
/*      */     private Object value;
/*      */ 
/*      */     
/*      */     private final InsertTag this$0;
/*      */ 
/*      */ 
/*      */     
/*      */     public DirectStringHandler(InsertTag this$0, Object value) {
/*  990 */       this.this$0 = this$0;
/*  991 */       this.value = value;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int doStartTag() throws JspException {
/*  998 */       return 0;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void putAttribute(String name, Object value) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int doEndTag() throws JspException {
/*      */       try {
/* 1013 */         if (this.this$0.flush) {
/* 1014 */           this.this$0.pageContext.getOut().flush();
/*      */         }
/* 1016 */         this.this$0.pageContext.getOut().print(this.value);
/*      */       } catch (IOException ex) {
/*      */         
/* 1019 */         if (InsertTag.log.isDebugEnabled()) {
/* 1020 */           InsertTag.log.debug("Can't write string '" + this.value + "' : ", ex);
/*      */         }
/* 1022 */         this.this$0.pageContext.setAttribute("org.apache.struts.action.EXCEPTION", ex, 2);
/*      */ 
/*      */ 
/*      */         
/* 1026 */         throw new JspException("Can't write string '" + this.value + "' : " + ex.getMessage());
/*      */       } 
/*      */       
/* 1029 */       return 6;
/*      */     }
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/InsertTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */