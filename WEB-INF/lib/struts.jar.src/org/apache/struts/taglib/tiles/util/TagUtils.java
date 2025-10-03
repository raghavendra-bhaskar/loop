/*     */ package org.apache.struts.taglib.tiles.util;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.PageContext;
/*     */ import org.apache.commons.beanutils.PropertyUtils;
/*     */ import org.apache.struts.tiles.ComponentContext;
/*     */ import org.apache.struts.tiles.ComponentDefinition;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.FactoryNotFoundException;
/*     */ import org.apache.struts.tiles.NoSuchDefinitionException;
/*     */ import org.apache.struts.tiles.TilesUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TagUtils
/*     */ {
/*     */   public static final boolean debug = true;
/*     */   
/*     */   public static int getScope(String scopeName, int defaultValue) throws JspException {
/* 102 */     if (scopeName == null) {
/* 103 */       return defaultValue;
/*     */     }
/*     */     
/* 106 */     if (scopeName.equalsIgnoreCase("component"))
/* 107 */       return 8; 
/* 108 */     if (scopeName.equalsIgnoreCase("template"))
/* 109 */       return 8; 
/* 110 */     if (scopeName.equalsIgnoreCase("tile")) {
/* 111 */       return 8;
/*     */     }
/* 113 */     return RequestUtils.getScope(scopeName);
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
/*     */   
/*     */   public static Object getProperty(Object bean, String name) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
/* 139 */     return PropertyUtils.getProperty(bean, name);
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
/*     */   public static Object retrieveBean(String beanName, String scopeName, PageContext pageContext) throws JspException {
/* 156 */     if (scopeName == null) {
/* 157 */       return findAttribute(beanName, pageContext);
/*     */     }
/*     */ 
/*     */     
/* 161 */     int scope = getScope(scopeName, 1);
/*     */ 
/*     */     
/* 164 */     return getAttribute(beanName, scope, pageContext);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object findAttribute(String beanName, PageContext pageContext) {
/* 175 */     ComponentContext compContext = ComponentContext.getContext(pageContext.getRequest());
/*     */     
/* 177 */     if (compContext != null) {
/* 178 */       Object attribute = compContext.findAttribute(beanName, pageContext);
/* 179 */       if (attribute != null) {
/* 180 */         return attribute;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 185 */     return pageContext.findAttribute(beanName);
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
/*     */   public static Object getAttribute(String beanName, int scope, PageContext pageContext) {
/* 197 */     if (scope == 8) {
/* 198 */       ComponentContext compContext = ComponentContext.getContext(pageContext.getRequest());
/* 199 */       return compContext.getAttribute(beanName);
/*     */     } 
/* 201 */     return pageContext.getAttribute(beanName, scope);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object getRealValueFromBean(String beanName, String beanProperty, String beanScope, PageContext pageContext) throws JspException {
/*     */     try {
/* 230 */       Object object1, bean = retrieveBean(beanName, beanScope, pageContext);
/* 231 */       if (bean != null && beanProperty != null) {
/* 232 */         object1 = getProperty(bean, beanProperty);
/*     */       } else {
/* 234 */         object1 = bean;
/*     */       } 
/* 236 */       return object1;
/*     */     } catch (NoSuchMethodException ex) {
/*     */       
/* 239 */       throw new JspException("Error - component.PutAttributeTag : Error while retrieving value from bean '" + beanName + "' with property '" + beanProperty + "' in scope '" + beanScope + "'. (exception : " + ex.getMessage());
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     catch (InvocationTargetException ex) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 249 */       throw new JspException("Error - component.PutAttributeTag : Error while retrieving value from bean '" + beanName + "' with property '" + beanProperty + "' in scope '" + beanScope + "'. (exception : " + ex.getMessage());
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     catch (IllegalAccessException ex) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 259 */       throw new JspException("Error - component.PutAttributeTag : Error while retrieving value from bean '" + beanName + "' with property '" + beanProperty + "' in scope '" + beanScope + "'. (exception : " + ex.getMessage());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setAttribute(PageContext pageContext, String name, Object value, String scope) throws JspException {
/* 290 */     if (scope == null) {
/* 291 */       pageContext.setAttribute(name, value, 2);
/* 292 */     } else if (scope.equalsIgnoreCase("page")) {
/* 293 */       pageContext.setAttribute(name, value, 1);
/* 294 */     } else if (scope.equalsIgnoreCase("request")) {
/* 295 */       pageContext.setAttribute(name, value, 2);
/* 296 */     } else if (scope.equalsIgnoreCase("session")) {
/* 297 */       pageContext.setAttribute(name, value, 3);
/* 298 */     } else if (scope.equalsIgnoreCase("application")) {
/* 299 */       pageContext.setAttribute(name, value, 4);
/*     */     } else {
/* 301 */       throw new JspException("Error - bad scope name '" + scope + "'");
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
/*     */   public static void setAttribute(PageContext pageContext, String name, Object beanValue) throws JspException {
/* 316 */     pageContext.setAttribute(name, beanValue, 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void saveException(PageContext pageContext, Throwable exception) {
/* 326 */     pageContext.setAttribute("org.apache.struts.action.EXCEPTION", exception, 2);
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
/*     */   public static ComponentDefinition getComponentDefinition(String name, PageContext pageContext) throws JspException {
/*     */     try {
/* 339 */       return TilesUtil.getDefinition(name, pageContext.getRequest(), pageContext.getServletContext());
/*     */     
/*     */     }
/*     */     catch (NoSuchDefinitionException ex) {
/*     */ 
/*     */       
/* 345 */       throw new JspException("Error : Can't get component definition for '" + name + "'. Check if this name exist in component definitions.");
/*     */     
/*     */     }
/*     */     catch (FactoryNotFoundException ex) {
/*     */       
/* 350 */       throw new JspException(ex.getMessage());
/*     */     }
/*     */     catch (DefinitionsFactoryException ex) {
/*     */       
/* 354 */       ex.printStackTrace();
/*     */       
/* 356 */       saveException(pageContext, (Throwable)ex);
/* 357 */       throw new JspException(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/util/TagUtils.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */