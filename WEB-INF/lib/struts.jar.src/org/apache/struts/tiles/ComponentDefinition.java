/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.tiles.xmlDefinition.XmlDefinition;
/*     */ import org.apache.struts.util.RequestUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComponentDefinition
/*     */   implements Serializable
/*     */ {
/*  81 */   protected static Log log = LogFactory.getLog(ComponentDefinition.class);
/*     */ 
/*     */ 
/*     */   
/*     */   protected String name;
/*     */ 
/*     */ 
/*     */   
/*     */   protected String path;
/*     */ 
/*     */ 
/*     */   
/*     */   protected Map attributes;
/*     */ 
/*     */ 
/*     */   
/*     */   protected String role;
/*     */ 
/*     */ 
/*     */   
/*     */   protected String controller;
/*     */ 
/*     */ 
/*     */   
/*     */   protected String controllerType;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String URL = "url";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String CONTROLLER = "controller";
/*     */ 
/*     */   
/*     */   public static final String ACTION = "action";
/*     */ 
/*     */   
/*     */   private Controller controllerInstance;
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentDefinition() {
/* 124 */     this.attributes = new HashMap();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentDefinition(ComponentDefinition definition) {
/* 135 */     this.attributes = new HashMap(definition.getAttributes());
/* 136 */     this.name = definition.getName();
/* 137 */     this.path = definition.getPath();
/* 138 */     this.role = definition.getRole();
/* 139 */     this.controllerInstance = definition.getControllerInstance();
/* 140 */     this.controller = definition.getController();
/* 141 */     this.controllerType = definition.getControllerType();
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
/*     */   public ComponentDefinition(XmlDefinition definition) {
/* 160 */     this((ComponentDefinition)definition);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentDefinition(String name, String path, Map attributes) {
/* 169 */     this.name = name;
/* 170 */     this.path = path;
/* 171 */     this.attributes = attributes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 180 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String aName) {
/* 188 */     this.name = aName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPage() {
/* 197 */     return this.path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPage(String page) {
/* 207 */     this.path = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPath() {
/* 217 */     return this.path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPath(String aPath) {
/* 227 */     this.path = aPath;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTemplate() {
/* 237 */     return this.path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTemplate(String template) {
/* 248 */     this.path = template;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRole() {
/* 257 */     return this.role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRole(String role) {
/* 267 */     this.role = role;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map getAttributes() {
/* 277 */     return this.attributes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getAttribute(String key) {
/* 288 */     return this.attributes.get(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putAttribute(String key, Object value) {
/* 299 */     this.attributes.put(key, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void put(String name, Object content) {
/* 310 */     put(name, content, false, (String)null);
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
/*     */   public void put(String name, Object content, boolean direct) {
/* 322 */     put(name, content, direct, (String)null);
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
/*     */   public void put(String name, Object content, boolean direct, String role) {
/* 335 */     if (direct == true) {
/*     */       
/* 337 */       put(name, content, "string", role);
/*     */     }
/*     */     else {
/*     */       
/* 341 */       put(name, content, "template", role);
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
/*     */   public void put(String name, Object content, String type, String role) {
/* 359 */     AttributeDefinition attribute = null;
/*     */     
/* 361 */     if (content != null && type != null && !(content instanceof AttributeDefinition)) {
/*     */       
/* 363 */       String strValue = content.toString();
/* 364 */       if (type.equalsIgnoreCase("string")) {
/*     */         
/* 366 */         attribute = new DirectStringAttribute(strValue);
/*     */       }
/* 368 */       else if (type.equalsIgnoreCase("page")) {
/*     */         
/* 370 */         attribute = new PathAttribute(strValue);
/*     */       }
/* 372 */       else if (type.equalsIgnoreCase("template")) {
/*     */         
/* 374 */         attribute = new PathAttribute(strValue);
/*     */       }
/* 376 */       else if (type.equalsIgnoreCase("instance")) {
/*     */         
/* 378 */         attribute = new DefinitionNameAttribute(strValue);
/*     */       }
/* 380 */       else if (type.equalsIgnoreCase("definition")) {
/*     */         
/* 382 */         attribute = new DefinitionNameAttribute(strValue);
/*     */       } 
/*     */     } 
/* 385 */     putAttribute(name, attribute);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 393 */     return "{name=" + this.name + ", path=" + this.path + ", role=" + this.role + ", controller=" + this.controller + ", controllerType=" + this.controllerType + ", controllerInstance=" + this.controllerInstance + ", attributes=" + this.attributes + "}\n";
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
/*     */   public String getControllerType() {
/* 408 */     return this.controllerType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setControllerType(String controllerType) {
/* 418 */     this.controllerType = controllerType;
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
/*     */   public void setControllerUrl(String controller) {
/* 430 */     setController(controller);
/* 431 */     setControllerType("url");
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
/*     */   public void setControllerClass(String controller) {
/* 443 */     setController(controller);
/* 444 */     setControllerType("classname");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getController() {
/* 454 */     return this.controller;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setController(String url) {
/* 465 */     this.controller = url;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Controller getControllerInstance() {
/* 474 */     return this.controllerInstance;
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
/*     */   public Controller getOrCreateController() throws InstantiationException {
/* 488 */     if (this.controllerInstance != null) {
/* 489 */       return this.controllerInstance;
/*     */     }
/*     */     
/* 492 */     if (this.controller == null && this.controllerType == null) {
/* 493 */       return null;
/*     */     }
/*     */     
/* 496 */     if (this.controllerType != null && this.controller == null) {
/* 497 */       throw new InstantiationException("Controller name should be defined if controllerType is set");
/*     */     }
/* 499 */     this.controllerInstance = createController(this.controller, this.controllerType);
/*     */     
/* 501 */     return this.controllerInstance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setControllerInstance(Controller controller) {
/* 509 */     this.controllerInstance = controller;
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
/*     */   public static Controller createController(String name, String controllerType) throws InstantiationException {
/* 529 */     if (log.isDebugEnabled())
/* 530 */       log.debug("Create controller name=" + name + ", type=" + controllerType); 
/* 531 */     Controller controller = null;
/*     */     
/* 533 */     if (controllerType == null) {
/*     */       
/*     */       try {
/* 536 */         return createControllerFromClassname(name);
/*     */       }
/*     */       catch (InstantiationException ex) {
/*     */         
/* 540 */         controller = new UrlController(name);
/*     */       }
/*     */     
/* 543 */     } else if ("url".equalsIgnoreCase(controllerType)) {
/* 544 */       controller = new UrlController(name);
/* 545 */     } else if ("classname".equalsIgnoreCase(controllerType)) {
/* 546 */       controller = createControllerFromClassname(name);
/*     */     } 
/* 548 */     return controller;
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
/*     */   public static Controller createControllerFromClassname(String classname) throws InstantiationException {
/*     */     try {
/* 565 */       Class requestedClass = RequestUtils.applicationClass(classname);
/* 566 */       Object instance = requestedClass.newInstance();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 573 */       if (log.isDebugEnabled())
/* 574 */         log.debug("Controller created : " + instance); 
/* 575 */       return (Controller)instance;
/*     */     }
/*     */     catch (ClassNotFoundException ex) {
/*     */       
/* 579 */       throw new InstantiationException("Error - Class not found :" + ex.getMessage());
/*     */     }
/*     */     catch (IllegalAccessException ex) {
/*     */       
/* 583 */       throw new InstantiationException("Error - Illegal class access :" + ex.getMessage());
/*     */     }
/*     */     catch (InstantiationException ex) {
/*     */       
/* 587 */       throw ex;
/*     */     }
/*     */     catch (ClassCastException ex) {
/*     */       
/* 591 */       throw new InstantiationException("Controller of class '" + classname + "' should implements 'Controller' or extends 'Action'");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/ComponentDefinition.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */