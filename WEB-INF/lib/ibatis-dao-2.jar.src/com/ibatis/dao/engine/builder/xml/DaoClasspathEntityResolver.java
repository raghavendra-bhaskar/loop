/*    */ package com.ibatis.dao.engine.builder.xml;
/*    */ 
/*    */ import com.ibatis.common.resources.Resources;
/*    */ import java.io.InputStream;
/*    */ import org.xml.sax.EntityResolver;
/*    */ import org.xml.sax.InputSource;
/*    */ import org.xml.sax.SAXException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DaoClasspathEntityResolver
/*    */   implements EntityResolver
/*    */ {
/*    */   private static final String SYSTEM_ID_DAO = "http://www.ibatis.com/dtd/dao-2.dtd";
/*    */   private static final String DTD_PATH_DAO = "com/ibatis/dao/engine/builder/xml/dao-2.dtd";
/*    */   
/*    */   public InputSource resolveEntity(String publicId, String systemId) throws SAXException {
/* 30 */     InputSource source = null;
/*    */     
/*    */     try {
/* 33 */       if (systemId.equals("http://www.ibatis.com/dtd/dao-2.dtd")) {
/* 34 */         InputStream in = Resources.getResourceAsStream("com/ibatis/dao/engine/builder/xml/dao-2.dtd");
/* 35 */         source = new InputSource(in);
/*    */       } else {
/* 37 */         source = null;
/*    */       } 
/* 39 */     } catch (Exception e) {
/* 40 */       throw new SAXException(e.toString());
/*    */     } 
/*    */     
/* 43 */     return source;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/builder/xml/DaoClasspathEntityResolver.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */