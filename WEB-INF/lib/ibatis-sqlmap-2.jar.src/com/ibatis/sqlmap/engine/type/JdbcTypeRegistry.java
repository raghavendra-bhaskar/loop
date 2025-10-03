/*    */ package com.ibatis.sqlmap.engine.type;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ public class JdbcTypeRegistry
/*    */ {
/*    */   public static final int UNKNOWN_TYPE = -99999999;
/* 10 */   private static final Map TYPE_MAP = new HashMap();
/*    */   
/*    */   public static final int JDBC_30_DATALINK = 70;
/*    */   public static final int JDBC_30_BOOLEAN = 16;
/*    */   
/*    */   static {
/* 16 */     initializeTypes();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void setType(String name, int value) {
/* 23 */     TYPE_MAP.put(name, new Integer(value));
/*    */   }
/*    */   
/*    */   public static int getType(String name) {
/* 27 */     if (name == null)
/* 28 */       return -99999999; 
/* 29 */     Integer i = (Integer)TYPE_MAP.get(name);
/* 30 */     if (i != null) {
/* 31 */       return i.intValue();
/*    */     }
/* 33 */     return -99999999;
/*    */   }
/*    */ 
/*    */   
/*    */   private static void initializeTypes() {
/* 38 */     setType("ARRAY", 2003);
/* 39 */     setType("BIGINT", -5);
/* 40 */     setType("BINARY", -2);
/* 41 */     setType("BIT", -7);
/* 42 */     setType("BLOB", 2004);
/* 43 */     setType("BOOLEAN", 16);
/* 44 */     setType("CHAR", 1);
/* 45 */     setType("CLOB", 2005);
/* 46 */     setType("DATALINK", 70);
/* 47 */     setType("DATE", 91);
/* 48 */     setType("DECIMAL", 3);
/* 49 */     setType("DISTINCT", 2001);
/* 50 */     setType("DOUBLE", 8);
/* 51 */     setType("FLOAT", 6);
/* 52 */     setType("INTEGER", 4);
/* 53 */     setType("JAVA_OBJECT", 2000);
/* 54 */     setType("LONGVARBINARY", -4);
/* 55 */     setType("LONGVARCHAR", -1);
/* 56 */     setType("NULL", 0);
/* 57 */     setType("NUMERIC", 2);
/* 58 */     setType("OTHER", 1111);
/* 59 */     setType("REAL", 7);
/* 60 */     setType("REF", 2006);
/* 61 */     setType("SMALLINT", 5);
/* 62 */     setType("STRUCT", 2002);
/* 63 */     setType("TIME", 92);
/* 64 */     setType("TIMESTAMP", 93);
/* 65 */     setType("TINYINT", -6);
/* 66 */     setType("VARBINARY", -3);
/* 67 */     setType("VARCHAR", 12);
/*    */     
/* 69 */     setType("CH", 1);
/* 70 */     setType("VC", 12);
/*    */     
/* 72 */     setType("DT", 91);
/* 73 */     setType("TM", 92);
/* 74 */     setType("TS", 93);
/*    */     
/* 76 */     setType("NM", 2);
/* 77 */     setType("II", 4);
/* 78 */     setType("BI", -5);
/* 79 */     setType("SI", 5);
/* 80 */     setType("TI", -6);
/*    */     
/* 82 */     setType("DC", 3);
/* 83 */     setType("DB", 8);
/* 84 */     setType("FL", 6);
/*    */     
/* 86 */     setType("ORACLECURSOR", -10);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/type/JdbcTypeRegistry.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */