/*    */ package com.ibatis.dao.client;
/*    */ 
/*    */ import com.ibatis.dao.engine.builder.xml.XmlDaoManagerBuilder;
/*    */ import java.io.Reader;
/*    */ import java.util.Properties;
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
/*    */ public class DaoManagerBuilder
/*    */ {
/*    */   public static DaoManager buildDaoManager(Reader reader, Properties props) throws DaoException {
/* 37 */     return (new XmlDaoManagerBuilder()).buildDaoManager(reader, props);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static DaoManager buildDaoManager(Reader reader) {
/* 47 */     return (new XmlDaoManagerBuilder()).buildDaoManager(reader);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/client/DaoManagerBuilder.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */