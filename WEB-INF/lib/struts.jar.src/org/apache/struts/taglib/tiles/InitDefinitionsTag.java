/*     */ package org.apache.struts.taglib.tiles;
/*     */ 
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
/*     */ import org.apache.struts.tiles.DefinitionsFactory;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryConfig;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.TilesUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InitDefinitionsTag
/*     */   extends TagSupport
/*     */   implements ComponentConstants
/*     */ {
/*  79 */   private String filename = null;
/*  80 */   private String classname = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/*  94 */     super.release();
/*  95 */     this.filename = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFile(String name) {
/* 102 */     this.filename = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClassname(String classname) {
/* 109 */     this.classname = classname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doStartTag() throws JspException {
/* 117 */     DefinitionsFactory factory = TilesUtil.getDefinitionsFactory(this.pageContext.getRequest(), this.pageContext.getServletContext());
/* 118 */     if (factory != null) {
/* 119 */       return 0;
/*     */     }
/* 121 */     DefinitionsFactoryConfig factoryConfig = new DefinitionsFactoryConfig();
/* 122 */     factoryConfig.setFactoryClassname(this.classname);
/* 123 */     factoryConfig.setDefinitionConfigFiles(this.filename);
/*     */ 
/*     */     
/*     */     try {
/* 127 */       factory = TilesUtil.createDefinitionsFactory(this.pageContext.getServletContext(), factoryConfig);
/*     */     }
/*     */     catch (DefinitionsFactoryException ex) {
/*     */       
/* 131 */       ex.printStackTrace();
/* 132 */       throw new JspException(ex.getMessage() + " See console for details");
/*     */     } 
/* 134 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int doEndTag() throws JspException {
/* 141 */     return 6;
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/taglib/tiles/InitDefinitionsTag.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */