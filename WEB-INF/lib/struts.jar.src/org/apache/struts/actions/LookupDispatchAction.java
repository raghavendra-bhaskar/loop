/*     */ package org.apache.struts.actions;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.config.MessageResourcesConfig;
/*     */ import org.apache.struts.config.ModuleConfig;
/*     */ import org.apache.struts.util.MessageResources;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class LookupDispatchAction
/*     */   extends DispatchAction
/*     */ {
/* 157 */   protected Map localeMap = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 162 */   protected Map keyMethodMap = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 188 */     String parameter = mapping.getParameter();
/* 189 */     if (parameter == null) {
/* 190 */       String message = DispatchAction.messages.getMessage("dispatch.handler", mapping.getPath());
/* 191 */       throw new ServletException(message);
/*     */     } 
/*     */ 
/*     */     
/* 195 */     String name = request.getParameter(parameter);
/* 196 */     if (name == null) {
/* 197 */       String message = DispatchAction.messages.getMessage("dispatch.parameter", mapping.getPath(), parameter);
/*     */       
/* 199 */       throw new ServletException(message);
/*     */     } 
/*     */ 
/*     */     
/* 203 */     Map lookupMap = null;
/* 204 */     Locale userLocale = getLocale(request);
/* 205 */     boolean newLookupMap = false;
/* 206 */     synchronized (this.localeMap) {
/* 207 */       lookupMap = (Map)this.localeMap.get(userLocale);
/* 208 */       if (lookupMap == null) {
/* 209 */         newLookupMap = true;
/* 210 */         lookupMap = new HashMap();
/* 211 */         this.localeMap.put(userLocale, lookupMap);
/*     */       } 
/*     */     } 
/*     */     
/* 215 */     synchronized (lookupMap) {
/* 216 */       if (newLookupMap) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 222 */         this.keyMethodMap = getKeyMethodMap();
/*     */         
/* 224 */         ModuleConfig moduleConfig = (ModuleConfig)request.getAttribute("org.apache.struts.action.MODULE");
/* 225 */         MessageResourcesConfig[] mrc = moduleConfig.findMessageResourcesConfigs();
/*     */ 
/*     */         
/* 228 */         for (int i = 0; i < mrc.length; i++) {
/* 229 */           MessageResources resources = getResources(request, mrc[i].getKey());
/*     */ 
/*     */ 
/*     */           
/* 233 */           Iterator iter = this.keyMethodMap.keySet().iterator();
/* 234 */           while (iter.hasNext()) {
/* 235 */             String str1 = iter.next();
/* 236 */             String text = resources.getMessage(userLocale, str1);
/*     */ 
/*     */             
/* 239 */             if (text != null && !lookupMap.containsKey(text)) {
/* 240 */               lookupMap.put(text, str1);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 248 */     String key = (String)lookupMap.get(name);
/*     */     
/* 250 */     String methodName = (String)this.keyMethodMap.get(key);
/*     */     
/* 252 */     return dispatchMethod(mapping, form, request, response, methodName);
/*     */   }
/*     */   
/*     */   protected abstract Map getKeyMethodMap();
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/actions/LookupDispatchAction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */