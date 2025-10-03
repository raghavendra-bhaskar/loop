/*     */ package org.apache.struts.actions;
/*     */ 
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.HashMap;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.action.Action;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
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
/*     */ public abstract class DispatchAction
/*     */   extends Action
/*     */ {
/* 141 */   protected Class clazz = getClass();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 147 */   protected static Log log = LogFactory.getLog(DispatchAction.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 153 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.actions.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 164 */   protected HashMap methods = new HashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 171 */   protected Class[] types = new Class[] { ActionMapping.class, ActionForm.class, HttpServletRequest.class, HttpServletResponse.class };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 201 */     String parameter = mapping.getParameter();
/* 202 */     if (parameter == null) {
/* 203 */       String message = messages.getMessage("dispatch.handler", mapping.getPath());
/*     */       
/* 205 */       log.error(message);
/* 206 */       response.sendError(500, message);
/*     */       
/* 208 */       return null;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 213 */     String name = request.getParameter(parameter);
/*     */ 
/*     */     
/* 216 */     return dispatchMethod(mapping, form, request, response, name);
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
/*     */   protected ActionForward unspecified(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 234 */     String message = messages.getMessage("dispatch.parameter", mapping.getPath(), mapping.getParameter());
/*     */ 
/*     */     
/* 237 */     log.error(message);
/* 238 */     response.sendError(400, message);
/* 239 */     return null;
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
/*     */   protected ActionForward dispatchMethod(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response, String name) throws Exception {
/* 259 */     if (name == null) {
/* 260 */       return unspecified(mapping, form, request, response);
/*     */     }
/*     */ 
/*     */     
/* 264 */     Method method = null;
/*     */     try {
/* 266 */       method = getMethod(name);
/*     */     } catch (NoSuchMethodException e) {
/* 268 */       String message = messages.getMessage("dispatch.method", mapping.getPath(), name);
/*     */ 
/*     */       
/* 271 */       log.error(message, e);
/* 272 */       response.sendError(500, message);
/*     */       
/* 274 */       return null;
/*     */     } 
/*     */     
/* 277 */     ActionForward forward = null;
/*     */     try {
/* 279 */       Object[] args = { mapping, form, request, response };
/* 280 */       forward = (ActionForward)method.invoke(this, args);
/*     */     } catch (ClassCastException e) {
/* 282 */       String message = messages.getMessage("dispatch.return", mapping.getPath(), name);
/*     */ 
/*     */       
/* 285 */       log.error(message, e);
/* 286 */       response.sendError(500, message);
/*     */       
/* 288 */       return null;
/*     */     } catch (IllegalAccessException e) {
/* 290 */       String message = messages.getMessage("dispatch.error", mapping.getPath(), name);
/*     */ 
/*     */       
/* 293 */       log.error(message, e);
/* 294 */       response.sendError(500, message);
/*     */       
/* 296 */       return null;
/*     */     }
/*     */     catch (InvocationTargetException e) {
/*     */       
/* 300 */       Throwable t = e.getTargetException();
/* 301 */       if (t instanceof Exception) {
/* 302 */         throw (Exception)t;
/*     */       }
/* 304 */       String message = messages.getMessage("dispatch.error", mapping.getPath(), name);
/*     */ 
/*     */       
/* 307 */       log.error(message, e);
/* 308 */       response.sendError(500, message);
/*     */       
/* 310 */       return null;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 315 */     return forward;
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
/*     */   protected Method getMethod(String name) throws NoSuchMethodException {
/* 331 */     synchronized (this.methods) {
/* 332 */       Method method = (Method)this.methods.get(name);
/* 333 */       if (method == null) {
/* 334 */         method = this.clazz.getMethod(name, this.types);
/* 335 */         this.methods.put(name, method);
/*     */       } 
/* 337 */       return method;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/actions/DispatchAction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */