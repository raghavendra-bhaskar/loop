/*     */ package com.ibatis.dao.engine.builder.xml;
/*     */ 
/*     */ import com.ibatis.common.io.ReaderInputStream;
/*     */ import com.ibatis.common.resources.Resources;
/*     */ import com.ibatis.dao.client.Dao;
/*     */ import com.ibatis.dao.client.DaoException;
/*     */ import com.ibatis.dao.client.DaoManager;
/*     */ import com.ibatis.dao.engine.impl.DaoContext;
/*     */ import com.ibatis.dao.engine.impl.DaoImpl;
/*     */ import com.ibatis.dao.engine.impl.StandardDaoManager;
/*     */ import com.ibatis.dao.engine.transaction.DaoTransactionManager;
/*     */ import com.ibatis.dao.engine.transaction.external.ExternalDaoTransactionManager;
/*     */ import com.ibatis.dao.engine.transaction.hibernate.HibernateDaoTransactionManager;
/*     */ import com.ibatis.dao.engine.transaction.jdbc.JdbcDaoTransactionManager;
/*     */ import com.ibatis.dao.engine.transaction.jta.JtaDaoTransactionManager;
/*     */ import com.ibatis.dao.engine.transaction.sqlmap.SqlMapDaoTransactionManager;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.Reader;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Properties;
/*     */ import javax.xml.parsers.DocumentBuilder;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.Element;
/*     */ import org.w3c.dom.NamedNodeMap;
/*     */ import org.w3c.dom.Node;
/*     */ import org.w3c.dom.NodeList;
/*     */ import org.xml.sax.ErrorHandler;
/*     */ import org.xml.sax.SAXException;
/*     */ import org.xml.sax.SAXParseException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XmlDaoManagerBuilder
/*     */ {
/*     */   private static final String DAO_CONFIG_ELEMENT = "daoConfig";
/*     */   private static final String PROPERTIES_ELEMENT = "properties";
/*     */   private static final String CONTEXT_ELEMENT = "context";
/*     */   private static final String TRANS_MGR_ELEMENT = "transactionManager";
/*     */   private static final String PROPERTY_ELEMENT = "property";
/*     */   private static final String DAO_ELEMENT = "dao";
/*  51 */   private Properties properties = null;
/*     */   private boolean validationEnabled = true;
/*  53 */   private Map typeAliases = new HashMap();
/*     */   
/*     */   public XmlDaoManagerBuilder() {
/*  56 */     this.typeAliases.put("JDBC", JdbcDaoTransactionManager.class.getName());
/*  57 */     this.typeAliases.put("JTA", JtaDaoTransactionManager.class.getName());
/*  58 */     this.typeAliases.put("EXTERNAL", ExternalDaoTransactionManager.class.getName());
/*  59 */     this.typeAliases.put("HIBERNATE", HibernateDaoTransactionManager.class.getName());
/*  60 */     this.typeAliases.put("SQLMAP", SqlMapDaoTransactionManager.class.getName());
/*     */   }
/*     */ 
/*     */   
/*     */   public DaoManager buildDaoManager(Reader reader, Properties props) throws DaoException {
/*  65 */     this.properties = props;
/*  66 */     return buildDaoManager(reader);
/*     */   }
/*     */ 
/*     */   
/*     */   public DaoManager buildDaoManager(Reader reader) throws DaoException {
/*  71 */     StandardDaoManager daoManager = new StandardDaoManager();
/*     */ 
/*     */     
/*     */     try {
/*  75 */       Document doc = getDoc(reader);
/*  76 */       Element root = (Element)doc.getLastChild();
/*     */       
/*  78 */       String rootname = root.getNodeName();
/*  79 */       if (!"daoConfig".equals(rootname)) {
/*  80 */         throw new IOException("Error while configuring DaoManager.  The root tag of the DAO configuration XML document must be 'daoConfig'.");
/*     */       }
/*     */ 
/*     */       
/*  84 */       NodeList children = root.getChildNodes();
/*  85 */       for (int i = 0; i < children.getLength(); i++) {
/*  86 */         Node child = children.item(i);
/*  87 */         if (child.getNodeType() == 1) {
/*  88 */           if ("context".equals(child.getNodeName())) {
/*  89 */             DaoContext daoContext = parseContext((Element)child, daoManager);
/*  90 */             daoManager.addContext(daoContext);
/*  91 */           } else if ("properties".equals(child.getNodeName())) {
/*  92 */             Properties attributes = parseAttributes(child);
/*  93 */             if (attributes.containsKey("resource")) {
/*  94 */               String resource = attributes.getProperty("resource");
/*  95 */               if (this.properties == null) {
/*  96 */                 this.properties = Resources.getResourceAsProperties(resource);
/*     */               } else {
/*  98 */                 this.properties.putAll(Resources.getResourceAsProperties(resource));
/*     */               } 
/* 100 */             } else if (attributes.containsKey("url")) {
/* 101 */               String url = attributes.getProperty("url");
/* 102 */               if (this.properties == null) {
/* 103 */                 this.properties = Resources.getUrlAsProperties(url);
/*     */               } else {
/* 105 */                 this.properties.putAll(Resources.getUrlAsProperties(url));
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 111 */     } catch (Exception e) {
/* 112 */       throw new DaoException("Error while configuring DaoManager.  Cause: " + e.toString(), e);
/*     */     } 
/* 114 */     return (DaoManager)daoManager;
/*     */   }
/*     */   
/*     */   public boolean isValidationEnabled() {
/* 118 */     return this.validationEnabled;
/*     */   }
/*     */   
/*     */   public void setValidationEnabled(boolean validationEnabled) {
/* 122 */     this.validationEnabled = validationEnabled;
/*     */   }
/*     */ 
/*     */   
/*     */   private DaoContext parseContext(Element contextElement, StandardDaoManager daoManager) throws DaoException {
/* 127 */     DaoContext daoContext = new DaoContext();
/*     */     
/* 129 */     daoContext.setDaoManager(daoManager);
/* 130 */     String id = contextElement.getAttribute("id");
/* 131 */     if (id != null && id.length() > 0) {
/* 132 */       daoContext.setId(id);
/*     */     }
/*     */     
/* 135 */     NodeList children = contextElement.getChildNodes();
/* 136 */     for (int i = 0; i < children.getLength(); i++) {
/* 137 */       Element child = (Element)children.item(i);
/* 138 */       if (child.getNodeType() == 1) {
/* 139 */         if ("transactionManager".equals(child.getNodeName())) {
/* 140 */           DaoTransactionManager txMgr = parseTransactionManager(child);
/* 141 */           daoContext.setTransactionManager(txMgr);
/* 142 */         } else if ("dao".equals(child.getNodeName())) {
/* 143 */           DaoImpl daoImpl = parseDao(child, daoManager, daoContext);
/* 144 */           daoContext.addDao(daoImpl);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 149 */     return daoContext;
/*     */   }
/*     */ 
/*     */   
/*     */   private DaoTransactionManager parseTransactionManager(Element transPoolElement) throws DaoException {
/* 154 */     DaoTransactionManager txMgr = null;
/*     */     
/* 156 */     Properties attributes = parseAttributes(transPoolElement);
/*     */     
/* 158 */     String implementation = attributes.getProperty("type");
/* 159 */     implementation = resolveAlias(implementation);
/*     */ 
/*     */     
/*     */     try {
/* 163 */       txMgr = (DaoTransactionManager)Class.forName(implementation).newInstance();
/* 164 */     } catch (Exception e) {
/* 165 */       throw new DaoException("Error while configuring DaoManager.  Cause: " + e.toString(), e);
/*     */     } 
/*     */     
/* 168 */     Properties props = this.properties;
/*     */     
/* 170 */     if (props == null) {
/* 171 */       props = parsePropertyElements(transPoolElement);
/*     */     } else {
/* 173 */       props.putAll(parsePropertyElements(transPoolElement));
/*     */     } 
/*     */     
/* 176 */     txMgr.configure(props);
/*     */     
/* 178 */     if (txMgr == null) {
/* 179 */       throw new DaoException("Error while configuring DaoManager.  Some unknown condition caused the DAO Transaction Manager to be null after configuration.");
/*     */     }
/*     */ 
/*     */     
/* 183 */     return txMgr;
/*     */   }
/*     */   
/*     */   private DaoImpl parseDao(Element element, StandardDaoManager daoManager, DaoContext daoContext) {
/* 187 */     DaoImpl daoImpl = new DaoImpl();
/* 188 */     if (element.getNodeType() == 1 && 
/* 189 */       "dao".equals(element.getNodeName())) {
/*     */       
/* 191 */       Properties attributes = parseAttributes(element);
/*     */       
/*     */       try {
/* 194 */         String iface = attributes.getProperty("interface");
/* 195 */         String impl = attributes.getProperty("implementation");
/* 196 */         daoImpl.setDaoManager(daoManager);
/* 197 */         daoImpl.setDaoContext(daoContext);
/* 198 */         daoImpl.setDaoInterface(Resources.classForName(iface));
/* 199 */         daoImpl.setDaoImplementation(Resources.classForName(impl));
/*     */         
/* 201 */         Class daoClass = daoImpl.getDaoImplementation();
/* 202 */         Dao dao = null;
/*     */         
/*     */         try {
/* 205 */           Constructor constructor = daoClass.getConstructor(new Class[] { DaoManager.class });
/* 206 */           dao = constructor.newInstance(new Object[] { daoManager });
/* 207 */         } catch (Exception e) {
/* 208 */           dao = daoClass.newInstance();
/*     */         } 
/*     */         
/* 211 */         daoImpl.setDaoInstance(dao);
/* 212 */         daoImpl.initProxy();
/* 213 */       } catch (Exception e) {
/* 214 */         throw new DaoException("Error configuring DAO.  Cause: " + e, e);
/*     */       } 
/*     */     } 
/*     */     
/* 218 */     return daoImpl;
/*     */   }
/*     */ 
/*     */   
/*     */   private Properties parsePropertyElements(Element propsParentElement) {
/* 223 */     Properties props = new Properties();
/*     */     
/* 225 */     NodeList children = propsParentElement.getChildNodes();
/* 226 */     for (int i = 0; i < children.getLength(); i++) {
/* 227 */       Node child = children.item(i);
/*     */       
/* 229 */       if (child.getNodeType() == 1 && 
/* 230 */         "property".equals(child.getNodeName())) {
/*     */         
/* 232 */         Properties attributes = parseAttributes(child);
/*     */         
/* 234 */         String name = attributes.getProperty("name");
/* 235 */         String value = attributes.getProperty("value");
/*     */         
/* 237 */         props.setProperty(name, value);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 243 */     return props;
/*     */   }
/*     */   
/*     */   private Properties parseAttributes(Node n) {
/* 247 */     Properties attributes = new Properties();
/* 248 */     NamedNodeMap attributeNodes = n.getAttributes();
/* 249 */     for (int i = 0; i < attributeNodes.getLength(); i++) {
/* 250 */       Node attribute = attributeNodes.item(i);
/* 251 */       String value = parsePropertyTokens(attribute.getNodeValue());
/* 252 */       attributes.put(attribute.getNodeName(), value);
/*     */     } 
/* 254 */     return attributes;
/*     */   }
/*     */   
/*     */   private String parsePropertyTokens(String string) {
/* 258 */     String OPEN = "${";
/* 259 */     String CLOSE = "}";
/* 260 */     String newString = string;
/* 261 */     if (newString != null && this.properties != null) {
/* 262 */       int start = newString.indexOf("${");
/* 263 */       int end = newString.indexOf("}");
/*     */       
/* 265 */       while (start > -1 && end > start) {
/* 266 */         String prepend = newString.substring(0, start);
/* 267 */         String append = newString.substring(end + "}".length());
/* 268 */         String propName = newString.substring(start + "${".length(), end);
/* 269 */         String propValue = this.properties.getProperty(propName);
/* 270 */         if (propValue == null) {
/* 271 */           newString = prepend + append;
/*     */         } else {
/* 273 */           newString = prepend + propValue + append;
/*     */         } 
/* 275 */         start = newString.indexOf("${");
/* 276 */         end = newString.indexOf("}");
/*     */       } 
/*     */     } 
/* 279 */     return newString;
/*     */   }
/*     */ 
/*     */   
/*     */   private Document getDoc(Reader reader) {
/*     */     try {
/* 285 */       DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
/* 286 */       dbf.setNamespaceAware(false);
/* 287 */       dbf.setValidating(true);
/* 288 */       dbf.setIgnoringComments(true);
/* 289 */       dbf.setIgnoringElementContentWhitespace(true);
/* 290 */       dbf.setCoalescing(false);
/* 291 */       dbf.setExpandEntityReferences(false);
/*     */       
/* 293 */       OutputStreamWriter errorWriter = new OutputStreamWriter(System.err);
/*     */       
/* 295 */       DocumentBuilder db = dbf.newDocumentBuilder();
/* 296 */       db.setErrorHandler(new SimpleErrorHandler(new PrintWriter(errorWriter, true)));
/* 297 */       db.setEntityResolver(new DaoClasspathEntityResolver());
/*     */ 
/*     */       
/* 300 */       Document doc = db.parse((InputStream)new ReaderInputStream(reader));
/* 301 */       return doc;
/* 302 */     } catch (Exception e) {
/* 303 */       throw new RuntimeException("XML Parser Error.  Cause: " + e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private String resolveAlias(String string) {
/* 308 */     String newString = null;
/* 309 */     if (this.typeAliases.containsKey(string)) {
/* 310 */       newString = (String)this.typeAliases.get(string);
/*     */     }
/* 312 */     if (newString != null) {
/* 313 */       string = newString;
/*     */     }
/* 315 */     return string;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class SimpleErrorHandler
/*     */     implements ErrorHandler
/*     */   {
/*     */     private PrintWriter out;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     SimpleErrorHandler(PrintWriter out) {
/* 332 */       this.out = out;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private String getParseExceptionInfo(SAXParseException spe) {
/* 339 */       String systemId = spe.getSystemId();
/* 340 */       if (systemId == null) {
/* 341 */         systemId = "null";
/*     */       }
/* 343 */       String info = "URI=" + systemId + " Line=" + spe.getLineNumber() + ": " + spe.getMessage();
/*     */ 
/*     */       
/* 346 */       return info;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void warning(SAXParseException spe) throws SAXException {
/* 353 */       this.out.println("Warning: " + getParseExceptionInfo(spe));
/*     */     }
/*     */     
/*     */     public void error(SAXParseException spe) throws SAXException {
/* 357 */       String message = "Error: " + getParseExceptionInfo(spe);
/* 358 */       throw new SAXException(message);
/*     */     }
/*     */     
/*     */     public void fatalError(SAXParseException spe) throws SAXException {
/* 362 */       String message = "Fatal Error: " + getParseExceptionInfo(spe);
/* 363 */       throw new SAXException(message);
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/builder/xml/XmlDaoManagerBuilder.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */