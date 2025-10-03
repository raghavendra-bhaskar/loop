/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ActionConfig
/*     */   implements Serializable
/*     */ {
/*     */   protected boolean configured = false;
/*  97 */   protected HashMap exceptions = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   protected HashMap forwards = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 113 */   protected ModuleConfig moduleConfig = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleConfig getApplicationConfig() {
/* 120 */     return getModuleConfig();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleConfig getModuleConfig() {
/* 127 */     return this.moduleConfig;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setApplicationConfig(ModuleConfig moduleConfig) {
/* 135 */     setModuleConfig(moduleConfig);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setModuleConfig(ModuleConfig moduleConfig) {
/* 142 */     if (this.configured) {
/* 143 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 145 */     this.moduleConfig = moduleConfig;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 154 */   protected String attribute = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAttribute() {
/* 163 */     if (this.attribute == null) {
/* 164 */       return this.name;
/*     */     }
/* 166 */     return this.attribute;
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
/*     */   public void setAttribute(String attribute) {
/* 178 */     if (this.configured) {
/* 179 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 181 */     this.attribute = attribute;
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
/* 192 */   protected String forward = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getForward() {
/* 201 */     return this.forward;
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
/*     */   public void setForward(String forward) {
/* 213 */     if (this.configured) {
/* 214 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 216 */     this.forward = forward;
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
/* 227 */   protected String include = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getInclude() {
/* 236 */     return this.include;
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
/*     */   public void setInclude(String include) {
/* 248 */     if (this.configured) {
/* 249 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 251 */     this.include = include;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 260 */   protected String input = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getInput() {
/* 269 */     return this.input;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInput(String input) {
/* 280 */     if (this.configured) {
/* 281 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 283 */     this.input = input;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 292 */   protected String multipartClass = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMultipartClass() {
/* 300 */     return this.multipartClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMultipartClass(String multipartClass) {
/* 311 */     if (this.configured) {
/* 312 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 314 */     this.multipartClass = multipartClass;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 321 */   protected String name = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 327 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 334 */     if (this.configured) {
/* 335 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 337 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 346 */   protected String parameter = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParameter() {
/* 354 */     return this.parameter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParameter(String parameter) {
/* 364 */     if (this.configured) {
/* 365 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 367 */     this.parameter = parameter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 376 */   protected String path = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPath() {
/* 384 */     return this.path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPath(String path) {
/* 394 */     if (this.configured) {
/* 395 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 397 */     this.path = path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 405 */   protected String prefix = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPrefix() {
/* 412 */     return this.prefix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrefix(String prefix) {
/* 420 */     if (this.configured) {
/* 421 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 423 */     this.prefix = prefix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 431 */   protected String roles = null;
/*     */   
/*     */   public String getRoles() {
/* 434 */     return this.roles;
/*     */   }
/*     */   
/*     */   public void setRoles(String roles) {
/* 438 */     if (this.configured) {
/* 439 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 441 */     this.roles = roles;
/* 442 */     if (roles == null) {
/* 443 */       this.roleNames = new String[0];
/*     */       return;
/*     */     } 
/* 446 */     ArrayList list = new ArrayList();
/*     */     while (true) {
/* 448 */       int comma = roles.indexOf(',');
/* 449 */       if (comma < 0)
/*     */         break; 
/* 451 */       list.add(roles.substring(0, comma).trim());
/* 452 */       roles = roles.substring(comma + 1);
/*     */     } 
/* 454 */     roles = roles.trim();
/* 455 */     if (roles.length() > 0)
/* 456 */       list.add(roles); 
/* 457 */     this.roleNames = list.<String>toArray(new String[list.size()]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 465 */   protected String[] roleNames = new String[0];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getRoleNames() {
/* 472 */     return this.roleNames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 480 */   protected String scope = "session";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getScope() {
/* 487 */     return this.scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScope(String scope) {
/* 495 */     if (this.configured) {
/* 496 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 498 */     this.scope = scope;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 506 */   protected String suffix = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSuffix() {
/* 513 */     return this.suffix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSuffix(String suffix) {
/* 521 */     if (this.configured) {
/* 522 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 524 */     this.suffix = suffix;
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
/* 535 */   protected String type = null;
/*     */   
/*     */   public String getType() {
/* 538 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 542 */     if (this.configured) {
/* 543 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 545 */     this.type = type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean unknown = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getUnknown() {
/* 560 */     return this.unknown;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUnknown(boolean unknown) {
/* 568 */     if (this.configured) {
/* 569 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 571 */     this.unknown = unknown;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean validate = true;
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getValidate() {
/* 581 */     return this.validate;
/*     */   }
/*     */   
/*     */   public void setValidate(boolean validate) {
/* 585 */     if (this.configured) {
/* 586 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 588 */     this.validate = validate;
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
/*     */   public void addExceptionConfig(ExceptionConfig config) {
/* 606 */     if (this.configured) {
/* 607 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 609 */     this.exceptions.put(config.getType(), config);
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
/*     */   public void addForwardConfig(ForwardConfig config) {
/* 625 */     if (this.configured) {
/* 626 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 628 */     this.forwards.put(config.getName(), config);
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
/*     */   public ExceptionConfig findExceptionConfig(String type) {
/* 641 */     return (ExceptionConfig)this.exceptions.get(type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExceptionConfig[] findExceptionConfigs() {
/* 652 */     ExceptionConfig[] results = new ExceptionConfig[this.exceptions.size()];
/* 653 */     return (ExceptionConfig[])this.exceptions.values().toArray((Object[])results);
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
/*     */   public ForwardConfig findForwardConfig(String name) {
/* 666 */     return (ForwardConfig)this.forwards.get(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ForwardConfig[] findForwardConfigs() {
/* 677 */     ForwardConfig[] results = new ForwardConfig[this.forwards.size()];
/* 678 */     return (ForwardConfig[])this.forwards.values().toArray((Object[])results);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void freeze() {
/* 688 */     this.configured = true;
/*     */     
/* 690 */     ExceptionConfig[] econfigs = findExceptionConfigs();
/* 691 */     for (int i = 0; i < econfigs.length; i++) {
/* 692 */       econfigs[i].freeze();
/*     */     }
/*     */     
/* 695 */     ForwardConfig[] fconfigs = findForwardConfigs();
/* 696 */     for (int j = 0; j < fconfigs.length; j++) {
/* 697 */       fconfigs[j].freeze();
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
/*     */   public void removeExceptionConfig(ExceptionConfig config) {
/* 713 */     if (this.configured) {
/* 714 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 716 */     this.exceptions.remove(config.getType());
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
/*     */   public void removeForwardConfig(ForwardConfig config) {
/* 731 */     if (this.configured) {
/* 732 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 734 */     this.forwards.remove(config.getName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 744 */     StringBuffer sb = new StringBuffer("ActionConfig[");
/* 745 */     sb.append("path=");
/* 746 */     sb.append(this.path);
/* 747 */     if (this.attribute != null) {
/* 748 */       sb.append(",attribute=");
/* 749 */       sb.append(this.attribute);
/*     */     } 
/* 751 */     if (this.forward != null) {
/* 752 */       sb.append(",forward=");
/* 753 */       sb.append(this.forward);
/*     */     } 
/* 755 */     if (this.include != null) {
/* 756 */       sb.append(",include=");
/* 757 */       sb.append(this.include);
/*     */     } 
/* 759 */     if (this.input != null) {
/* 760 */       sb.append(",input=");
/* 761 */       sb.append(this.input);
/*     */     } 
/* 763 */     if (this.multipartClass != null) {
/* 764 */       sb.append(",multipartClass=");
/* 765 */       sb.append(this.multipartClass);
/*     */     } 
/* 767 */     if (this.name != null) {
/* 768 */       sb.append(",name=");
/* 769 */       sb.append(this.name);
/*     */     } 
/* 771 */     if (this.parameter != null) {
/* 772 */       sb.append(",parameter=");
/* 773 */       sb.append(this.parameter);
/*     */     } 
/* 775 */     if (this.prefix != null) {
/* 776 */       sb.append(",prefix=");
/* 777 */       sb.append(this.prefix);
/*     */     } 
/* 779 */     if (this.roles != null) {
/* 780 */       sb.append(",roles=");
/* 781 */       sb.append(this.roles);
/*     */     } 
/* 783 */     if (this.scope != null) {
/* 784 */       sb.append(",scope=");
/* 785 */       sb.append(this.scope);
/*     */     } 
/* 787 */     if (this.suffix != null) {
/* 788 */       sb.append(",suffix=");
/* 789 */       sb.append(this.suffix);
/*     */     } 
/* 791 */     if (this.type != null) {
/* 792 */       sb.append(",type=");
/* 793 */       sb.append(this.type);
/*     */     } 
/* 795 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ActionConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */