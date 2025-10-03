/*     */ package org.apache.struts.tiles;
/*     */ 
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.http.HttpServlet;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TilesServlet
/*     */   extends HttpServlet
/*     */ {
/*  83 */   protected static Log log = LogFactory.getLog(TilesServlet.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() throws ServletException {
/*  92 */     if (log.isInfoEnabled())
/*  93 */       log.info("Start Tiles initialization"); 
/*  94 */     super.init();
/*     */ 
/*     */     
/*  97 */     DefinitionsFactoryConfig factoryConfig = new DefinitionsFactoryConfig();
/*     */ 
/*     */     
/*     */     try {
/* 101 */       DefinitionsUtil.populateDefinitionsFactoryConfig(factoryConfig, getServletConfig());
/*     */     }
/*     */     catch (Exception ex) {
/*     */       
/* 105 */       String msg = "Can't populate DefinitionsFactoryConfig class from 'web.xml'";
/* 106 */       if (log.isErrorEnabled())
/* 107 */         log.error(msg, ex); 
/* 108 */       throw new ServletException(msg + ex.getMessage());
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 113 */       if (log.isInfoEnabled())
/* 114 */         log.info("Try to load Tiles factory"); 
/* 115 */       DefinitionsUtil.createDefinitionsFactory(getServletContext(), factoryConfig);
/* 116 */       if (log.isInfoEnabled()) {
/* 117 */         log.info("Tiles Factory successfully loaded");
/*     */       }
/*     */     } catch (DefinitionsFactoryException ex) {
/*     */       
/* 121 */       if (log.isErrorEnabled())
/* 122 */         log.error("Tiles Factory load fail !", ex); 
/* 123 */       throw new ServletException(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/TilesServlet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */