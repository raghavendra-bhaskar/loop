/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import org.apache.commons.digester.Digester;
/*     */ import org.apache.commons.digester.ObjectCreationFactory;
/*     */ import org.apache.commons.digester.RuleSetBase;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConfigRuleSet
/*     */   extends RuleSetBase
/*     */ {
/*     */   public void addRuleInstances(Digester digester) {
/* 102 */     digester.addObjectCreate("struts-config/data-sources/data-source", "org.apache.struts.config.DataSourceConfig", "className");
/*     */ 
/*     */ 
/*     */     
/* 106 */     digester.addSetProperties("struts-config/data-sources/data-source");
/*     */     
/* 108 */     digester.addSetNext("struts-config/data-sources/data-source", "addDataSourceConfig", "org.apache.struts.config.DataSourceConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     digester.addRule("struts-config/data-sources/data-source/set-property", new AddDataSourcePropertyRule());
/*     */ 
/*     */ 
/*     */     
/* 117 */     digester.addRule("struts-config/action-mappings", new SetActionMappingClassRule());
/*     */ 
/*     */ 
/*     */     
/* 121 */     digester.addFactoryCreate("struts-config/action-mappings/action", (ObjectCreationFactory)new ActionMappingFactory());
/*     */ 
/*     */     
/* 124 */     digester.addSetProperties("struts-config/action-mappings/action");
/*     */     
/* 126 */     digester.addSetNext("struts-config/action-mappings/action", "addActionConfig", "org.apache.struts.config.ActionConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 131 */     digester.addSetProperty("struts-config/action-mappings/action/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 135 */     digester.addObjectCreate("struts-config/action-mappings/action/exception", "org.apache.struts.config.ExceptionConfig", "className");
/*     */ 
/*     */ 
/*     */     
/* 139 */     digester.addSetProperties("struts-config/action-mappings/action/exception");
/*     */     
/* 141 */     digester.addSetNext("struts-config/action-mappings/action/exception", "addExceptionConfig", "org.apache.struts.config.ExceptionConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     digester.addSetProperty("struts-config/action-mappings/action/exception/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 150 */     digester.addObjectCreate("struts-config/action-mappings/action/forward", "org.apache.struts.action.ActionForward", "className");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 155 */     digester.addSetProperties("struts-config/action-mappings/action/forward");
/*     */     
/* 157 */     digester.addSetNext("struts-config/action-mappings/action/forward", "addForwardConfig", "org.apache.struts.config.ForwardConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 162 */     digester.addSetProperty("struts-config/action-mappings/action/forward/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 166 */     digester.addObjectCreate("struts-config/controller", "org.apache.struts.config.ControllerConfig", "className");
/*     */ 
/*     */ 
/*     */     
/* 170 */     digester.addSetProperties("struts-config/controller");
/*     */     
/* 172 */     digester.addSetNext("struts-config/controller", "setControllerConfig", "org.apache.struts.config.ControllerConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 177 */     digester.addSetProperty("struts-config/controller/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 181 */     digester.addObjectCreate("struts-config/form-beans/form-bean", "org.apache.struts.action.ActionFormBean", "className");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 186 */     digester.addSetProperties("struts-config/form-beans/form-bean");
/*     */     
/* 188 */     digester.addSetNext("struts-config/form-beans/form-bean", "addFormBeanConfig", "org.apache.struts.config.FormBeanConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 193 */     digester.addObjectCreate("struts-config/form-beans/form-bean/form-property", "org.apache.struts.config.FormPropertyConfig", "className");
/*     */ 
/*     */ 
/*     */     
/* 197 */     digester.addSetProperties("struts-config/form-beans/form-bean/form-property");
/*     */     
/* 199 */     digester.addSetNext("struts-config/form-beans/form-bean/form-property", "addFormPropertyConfig", "org.apache.struts.config.FormPropertyConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     digester.addSetProperty("struts-config/form-beans/form-bean/form-property/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 208 */     digester.addSetProperty("struts-config/form-beans/form-bean/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 212 */     digester.addObjectCreate("struts-config/global-exceptions/exception", "org.apache.struts.config.ExceptionConfig", "className");
/*     */ 
/*     */ 
/*     */     
/* 216 */     digester.addSetProperties("struts-config/global-exceptions/exception");
/*     */     
/* 218 */     digester.addSetNext("struts-config/global-exceptions/exception", "addExceptionConfig", "org.apache.struts.config.ExceptionConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 223 */     digester.addSetProperty("struts-config/global-exceptions/exception/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 227 */     digester.addObjectCreate("struts-config/global-forwards/forward", "org.apache.struts.action.ActionForward", "className");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     digester.addSetProperties("struts-config/global-forwards/forward");
/*     */     
/* 234 */     digester.addSetNext("struts-config/global-forwards/forward", "addForwardConfig", "org.apache.struts.config.ForwardConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 239 */     digester.addSetProperty("struts-config/global-forwards/forward/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 243 */     digester.addObjectCreate("struts-config/message-resources", "org.apache.struts.config.MessageResourcesConfig", "className");
/*     */ 
/*     */ 
/*     */     
/* 247 */     digester.addSetProperties("struts-config/message-resources");
/*     */     
/* 249 */     digester.addSetNext("struts-config/message-resources", "addMessageResourcesConfig", "org.apache.struts.config.MessageResourcesConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 254 */     digester.addSetProperty("struts-config/message-resources/set-property", "property", "value");
/*     */ 
/*     */ 
/*     */     
/* 258 */     digester.addObjectCreate("struts-config/plug-in", "org.apache.struts.config.PlugInConfig");
/*     */ 
/*     */     
/* 261 */     digester.addSetProperties("struts-config/plug-in");
/*     */     
/* 263 */     digester.addSetNext("struts-config/plug-in", "addPlugInConfig", "org.apache.struts.config.PlugInConfig");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 268 */     digester.addRule("struts-config/plug-in/set-property", new PlugInSetPropertyRule());
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ConfigRuleSet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */