/*     */ package org.apache.struts.actions;
/*     */ 
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.action.Action;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.util.MessageResources;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SwitchAction
/*     */   extends Action
/*     */ {
/* 109 */   protected static Log log = LogFactory.getLog(SwitchAction.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   protected static MessageResources messages = MessageResources.getMessageResources("org.apache.struts.actions.LocalStrings");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 143 */     String page = request.getParameter("page");
/* 144 */     String prefix = request.getParameter("prefix");
/* 145 */     if (page == null || prefix == null) {
/* 146 */       String message = messages.getMessage("switch.required");
/* 147 */       log.error(message);
/* 148 */       response.sendError(400, message);
/*     */       
/* 150 */       return null;
/*     */     } 
/*     */ 
/*     */     
/* 154 */     RequestUtils.selectModule(prefix, request, getServlet().getServletContext());
/*     */     
/* 156 */     if (request.getAttribute("org.apache.struts.action.MODULE") == null) {
/* 157 */       String message = messages.getMessage("switch.prefix", prefix);
/* 158 */       log.error(message);
/* 159 */       response.sendError(400, message);
/*     */       
/* 161 */       return null;
/*     */     } 
/*     */ 
/*     */     
/* 165 */     return new ActionForward(page);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/actions/SwitchAction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */