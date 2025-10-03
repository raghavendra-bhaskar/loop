/*    */ package com.ibatis.sqlmap.engine.builder.xml;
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
/*    */ public class SqlMapClasspathEntityResolver
/*    */   implements EntityResolver
/*    */ {
/*    */   private static final String SYSTEM_ID_SQL_MAP_CONFIG = "http://www.ibatis.com/dtd/sql-map-config-2.dtd";
/*    */   private static final String SYSTEM_ID_SQL_MAP = "http://www.ibatis.com/dtd/sql-map-2.dtd";
/*    */   private static final String DTD_PATH_SQL_MAP_CONFIG = "com/ibatis/sqlmap/engine/builder/xml/sql-map-config-2.dtd";
/*    */   private static final String DTD_PATH_SQL_MAP = "com/ibatis/sqlmap/engine/builder/xml/sql-map-2.dtd";
/*    */   
/*    */   public InputSource resolveEntity(String publicId, String systemId) throws SAXException {
/* 29 */     InputSource source = null;
/*    */     
/*    */     try {
/* 32 */       if (systemId.equals("http://www.ibatis.com/dtd/sql-map-config-2.dtd")) {
/* 33 */         InputStream in = Resources.getResourceAsStream("com/ibatis/sqlmap/engine/builder/xml/sql-map-config-2.dtd");
/* 34 */         source = new InputSource(in);
/* 35 */       } else if (systemId.equals("http://www.ibatis.com/dtd/sql-map-2.dtd")) {
/* 36 */         InputStream in = Resources.getResourceAsStream("com/ibatis/sqlmap/engine/builder/xml/sql-map-2.dtd");
/* 37 */         source = new InputSource(in);
/*    */       } else {
/* 39 */         source = null;
/*    */       } 
/* 41 */     } catch (Exception e) {
/* 42 */       throw new SAXException(e.toString());
/*    */     } 
/*    */     
/* 45 */     return source;
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/builder/xml/SqlMapClasspathEntityResolver.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */