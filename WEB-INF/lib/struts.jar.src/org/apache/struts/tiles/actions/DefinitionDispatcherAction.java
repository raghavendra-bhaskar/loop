/*     */ package org.apache.struts.tiles.actions;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.action.Action;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.tiles.ComponentDefinition;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.DefinitionsUtil;
/*     */ import org.apache.struts.tiles.FactoryNotFoundException;
/*     */ import org.apache.struts.tiles.NoSuchDefinitionException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DefinitionDispatcherAction
/*     */   extends Action
/*     */ {
/* 117 */   protected static Log log = LogFactory.getLog(DefinitionDispatcherAction.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 141 */     String parameter = mapping.getParameter();
/* 142 */     if (parameter == null) {
/* 143 */       parameter = "def";
/*     */     }
/*     */ 
/*     */     
/* 147 */     String name = request.getParameter(parameter);
/* 148 */     if (name == null) {
/*     */       
/* 150 */       String msg = "Definition dispatcher action : can't get parameter '" + parameter + "'.";
/*     */       
/* 152 */       printError(response, msg);
/* 153 */       return null;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 160 */       ComponentDefinition definition = DefinitionsUtil.getDefinition(name, (ServletRequest)request, getServlet().getServletContext());
/* 161 */       if (log.isDebugEnabled())
/* 162 */         log.debug("get Definition " + definition); 
/* 163 */       DefinitionsUtil.setActionDefinition((ServletRequest)request, definition);
/*     */     }
/*     */     catch (FactoryNotFoundException ex) {
/*     */       
/* 167 */       printError(response, "Error - DefinitionDispatcherAction : Can't get definition factory.");
/* 168 */       return mapping.findForward("error");
/*     */     }
/*     */     catch (NoSuchDefinitionException ex) {
/*     */       
/* 172 */       printError(response, "Error - DefinitionDispatcherAction : Can't get definition '" + name + "'.");
/* 173 */       return mapping.findForward("error");
/*     */     }
/*     */     catch (DefinitionsFactoryException ex) {
/*     */       
/* 177 */       printError(response, "Error - DefinitionDispatcherAction : General Factory error '" + ex.getMessage() + "'.");
/* 178 */       return mapping.findForward("error");
/*     */     }
/*     */     catch (Exception ex) {
/*     */       
/* 182 */       printError(response, "Error - DefinitionDispatcherAction : General error '" + ex.getMessage() + "'.");
/* 183 */       return mapping.findForward("error");
/*     */     } 
/*     */     
/* 186 */     return mapping.findForward("success");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void printError(HttpServletResponse response, String msg) throws IOException {
/* 193 */     response.setContentType("text/plain");
/* 194 */     PrintWriter writer = response.getWriter();
/* 195 */     writer.println(msg);
/* 196 */     writer.flush();
/* 197 */     writer.close();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/actions/DefinitionDispatcherAction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */