/*     */ package org.apache.struts.tiles.actions;
/*     */ 
/*     */ import java.io.PrintWriter;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.struts.action.Action;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.apache.struts.tiles.DefinitionsFactory;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.DefinitionsUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReloadDefinitionsAction
/*     */   extends Action
/*     */ {
/*     */   public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 113 */     response.setContentType("text/plain");
/* 114 */     PrintWriter writer = response.getWriter();
/*     */     
/*     */     try {
/* 117 */       ServletContext context = getServlet().getServletContext();
/* 118 */       DefinitionsFactory factory = DefinitionsUtil.getDefinitionsFactory(context);
/* 119 */       factory.setConfig(factory.getConfig(), context);
/* 120 */       writer.println("OK");
/*     */     } catch (ClassCastException e) {
/* 122 */       writer.println("FAIL - " + e.toString());
/* 123 */       getServlet().log("ReloadAction", e);
/*     */     } catch (DefinitionsFactoryException e) {
/* 125 */       writer.println("FAIL - " + e.toString());
/* 126 */       getServlet().log("ReloadAction", (Throwable)e);
/*     */     } 
/*     */     
/* 129 */     writer.flush();
/* 130 */     writer.close();
/*     */     
/* 132 */     return null;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/actions/ReloadDefinitionsAction.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */