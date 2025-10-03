/*      */ package com.ibatis.sqlmap.engine.builder.xml;
/*      */ import com.ibatis.common.beans.Probe;
/*      */ import com.ibatis.common.io.ReaderInputStream;
/*      */ import com.ibatis.common.resources.Resources;
/*      */ import com.ibatis.sqlmap.client.SqlMapClient;
/*      */ import com.ibatis.sqlmap.client.SqlMapException;
/*      */ import com.ibatis.sqlmap.engine.cache.CacheModel;
/*      */ import com.ibatis.sqlmap.engine.cache.fifo.FifoCacheController;
/*      */ import com.ibatis.sqlmap.engine.datasource.DataSourceFactory;
/*      */ import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
/*      */ import com.ibatis.sqlmap.engine.impl.SqlMapClientImpl;
/*      */ import com.ibatis.sqlmap.engine.impl.SqlMapExecutorDelegate;
/*      */ import com.ibatis.sqlmap.engine.mapping.parameter.BasicParameterMap;
/*      */ import com.ibatis.sqlmap.engine.mapping.parameter.BasicParameterMapping;
/*      */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*      */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*      */ import com.ibatis.sqlmap.engine.mapping.result.AutoResultMap;
/*      */ import com.ibatis.sqlmap.engine.mapping.result.BasicResultMap;
/*      */ import com.ibatis.sqlmap.engine.mapping.result.BasicResultMapping;
/*      */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*      */ import com.ibatis.sqlmap.engine.mapping.result.ResultMapping;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.SqlChild;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.SqlText;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.dynamic.DynamicSql;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements.DynamicParent;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements.SqlTag;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements.SqlTagHandler;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.simple.SimpleDynamicSql;
/*      */ import com.ibatis.sqlmap.engine.mapping.sql.stat.StaticSql;
/*      */ import com.ibatis.sqlmap.engine.mapping.statement.ExecuteListener;
/*      */ import com.ibatis.sqlmap.engine.mapping.statement.GeneralStatement;
/*      */ import com.ibatis.sqlmap.engine.mapping.statement.InsertStatement;
/*      */ import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;
/*      */ import com.ibatis.sqlmap.engine.mapping.statement.SelectKeyStatement;
/*      */ import com.ibatis.sqlmap.engine.mapping.statement.SelectStatement;
/*      */ import com.ibatis.sqlmap.engine.scope.ErrorContext;
/*      */ import com.ibatis.sqlmap.engine.transaction.TransactionConfig;
/*      */ import com.ibatis.sqlmap.engine.transaction.TransactionManager;
/*      */ import com.ibatis.sqlmap.engine.transaction.external.ExternalTransactionConfig;
/*      */ import com.ibatis.sqlmap.engine.type.DomCollectionTypeMarker;
/*      */ import com.ibatis.sqlmap.engine.type.DomTypeMarker;
/*      */ import com.ibatis.sqlmap.engine.type.TypeHandler;
/*      */ import com.ibatis.sqlmap.engine.type.TypeHandlerFactory;
/*      */ import com.ibatis.sqlmap.engine.type.XmlTypeMarker;
/*      */ import java.io.IOException;
/*      */ import java.io.OutputStreamWriter;
/*      */ import java.io.PrintWriter;
/*      */ import java.io.Reader;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Collection;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Properties;
/*      */ import java.util.StringTokenizer;
/*      */ import javax.sql.DataSource;
/*      */ import javax.xml.parsers.DocumentBuilder;
/*      */ import javax.xml.parsers.DocumentBuilderFactory;
/*      */ import org.w3c.dom.CharacterData;
/*      */ import org.w3c.dom.Document;
/*      */ import org.w3c.dom.Element;
/*      */ import org.w3c.dom.NamedNodeMap;
/*      */ import org.w3c.dom.Node;
/*      */ import org.w3c.dom.NodeList;
/*      */ import org.xml.sax.SAXException;
/*      */ import org.xml.sax.SAXParseException;
/*      */ 
/*      */ public class XmlSqlMapClientBuilder {
/*   72 */   private static final Log log = LogFactory.getLog(XmlSqlMapClientBuilder.class);
/*      */   
/*   74 */   private static final Probe PROBE = ProbeFactory.getProbe();
/*      */   
/*      */   private static final String NODE_PROPERTIES = "properties";
/*      */   
/*      */   private static final String NODE_SETTINGS = "settings";
/*      */   
/*      */   private static final String NODE_TX_MANAGER = "transactionManager";
/*      */   
/*      */   private static final String NODE_DATA_SOURCE = "dataSource";
/*      */   
/*      */   private static final String NODE_PROPERTY = "property";
/*      */   
/*      */   private static final String NODE_SQL_MAP = "sqlMap";
/*      */   private static final String NODE_CACHE_MODEL = "cacheModel";
/*      */   private static final String NODE_FLUSH_INTERVAL = "flushInterval";
/*      */   private static final String NODE_FLUSH_ON_EXECUTE = "flushOnExecute";
/*      */   private static final String NODE_RESULT_MAP = "resultMap";
/*      */   private static final String NODE_PARAMETER_MAP = "parameterMap";
/*      */   private static final String NODE_SELECT = "select";
/*      */   private static final String NODE_INSERT = "insert";
/*      */   private static final String NODE_UPDATE = "update";
/*      */   private static final String NODE_DELETE = "delete";
/*      */   private static final String NODE_STATEMENT = "statement";
/*      */   private static final String NODE_PROCEDURE = "procedure";
/*      */   private static final String NODE_SELECT_KEY = "selectKey";
/*      */   private static final String NODE_TYPE_ALIAS = "typeAlias";
/*      */   private static final String PARAMETER_TOKEN = "#";
/*      */   private boolean validationEnabled = true;
/*  102 */   private ErrorContext errorCtx = new ErrorContext();
/*      */   private ExtendedSqlMapClient client;
/*      */   private XmlConverter sqlMapConv;
/*      */   private XmlConverter sqlMapConfigConv;
/*      */   private Properties globalProps;
/*      */   private boolean useStatementNamespaces;
/*      */   private String currentNamespace;
/*  109 */   private HashMap typeAliases = new HashMap();
/*      */ 
/*      */   
/*      */   public XmlSqlMapClientBuilder() {
/*  113 */     putTypeAlias("JDBC", JdbcTransactionConfig.class.getName());
/*  114 */     putTypeAlias("JTA", JtaTransactionConfig.class.getName());
/*  115 */     putTypeAlias("EXTERNAL", ExternalTransactionConfig.class.getName());
/*      */ 
/*      */     
/*  118 */     putTypeAlias("SIMPLE", SimpleDataSourceFactory.class.getName());
/*  119 */     putTypeAlias("DBCP", DbcpDataSourceFactory.class.getName());
/*  120 */     putTypeAlias("JNDI", JndiDataSourceFactory.class.getName());
/*      */ 
/*      */     
/*  123 */     putTypeAlias("FIFO", FifoCacheController.class.getName());
/*  124 */     putTypeAlias("LRU", LruCacheController.class.getName());
/*  125 */     putTypeAlias("MEMORY", MemoryCacheController.class.getName());
/*      */     
/*  127 */     putTypeAlias("OSCACHE", "com.ibatis.sqlmap.engine.cache.oscache.OSCacheController");
/*      */ 
/*      */     
/*  130 */     putTypeAlias("dom", DomTypeMarker.class.getName());
/*  131 */     putTypeAlias("domCollection", DomCollectionTypeMarker.class.getName());
/*  132 */     putTypeAlias("xml", XmlTypeMarker.class.getName());
/*  133 */     putTypeAlias("xmlCollection", XmlCollectionTypeMarker.class.getName());
/*  134 */     putTypeAlias("string", String.class.getName());
/*  135 */     putTypeAlias("byte", Byte.class.getName());
/*  136 */     putTypeAlias("long", Long.class.getName());
/*  137 */     putTypeAlias("short", Short.class.getName());
/*  138 */     putTypeAlias("int", Integer.class.getName());
/*  139 */     putTypeAlias("integer", Integer.class.getName());
/*  140 */     putTypeAlias("double", Double.class.getName());
/*  141 */     putTypeAlias("float", Float.class.getName());
/*  142 */     putTypeAlias("boolean", Boolean.class.getName());
/*  143 */     putTypeAlias("date", Date.class.getName());
/*  144 */     putTypeAlias("decimal", BigDecimal.class.getName());
/*  145 */     putTypeAlias("object", Object.class.getName());
/*  146 */     putTypeAlias("map", Map.class.getName());
/*  147 */     putTypeAlias("hashmap", HashMap.class.getName());
/*  148 */     putTypeAlias("list", List.class.getName());
/*  149 */     putTypeAlias("arraylist", ArrayList.class.getName());
/*  150 */     putTypeAlias("collection", Collection.class.getName());
/*  151 */     putTypeAlias("iterator", Iterator.class.getName());
/*      */   }
/*      */   
/*      */   public boolean isValidationEnabled() {
/*  155 */     return this.validationEnabled;
/*      */   }
/*      */   
/*      */   public void setValidationEnabled(boolean validationEnabled) {
/*  159 */     this.validationEnabled = validationEnabled;
/*      */   }
/*      */   
/*      */   public SqlMapClient buildSqlMap(Reader reader, Properties props, XmlConverter sqlMapConfigConverter, XmlConverter sqlMapConverter) {
/*  163 */     this.globalProps = props;
/*  164 */     this.sqlMapConv = sqlMapConverter;
/*  165 */     this.sqlMapConfigConv = sqlMapConfigConverter;
/*  166 */     return buildSqlMap(reader);
/*      */   }
/*      */   
/*      */   public SqlMapClient buildSqlMap(Reader reader, XmlConverter sqlMapConfigConverter, XmlConverter sqlMapConverter) {
/*  170 */     this.sqlMapConv = sqlMapConverter;
/*  171 */     this.sqlMapConfigConv = sqlMapConfigConverter;
/*  172 */     return buildSqlMap(reader);
/*      */   }
/*      */   
/*      */   public SqlMapClient buildSqlMap(Reader reader, Properties props) {
/*  176 */     this.globalProps = props;
/*  177 */     return buildSqlMap(reader);
/*      */   }
/*      */ 
/*      */   
/*      */   public SqlMapClient buildSqlMap(Reader reader) {
/*  182 */     this.errorCtx.setResource("the SQL Map Configuration file");
/*      */ 
/*      */     
/*  185 */     if (reader == null) {
/*  186 */       throw new SqlMapException("The reader passed to SqlMapClientBuilder was null.");
/*      */     }
/*      */ 
/*      */     
/*      */     try {
/*  191 */       if (this.sqlMapConfigConv != null) {
/*  192 */         reader = this.sqlMapConfigConv.convertXml(reader);
/*      */       }
/*      */       
/*  195 */       Document doc = getDoc(reader);
/*      */       
/*  197 */       Element rootElement = (Element)doc.getLastChild();
/*      */       
/*  199 */       return parseSqlMapConfig(rootElement);
/*      */     }
/*  201 */     catch (Exception e) {
/*  202 */       this.errorCtx.setCause(e);
/*  203 */       throw new SqlMapException("There was an error while building the SqlMap instance." + this.errorCtx, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private SqlMapClient parseSqlMapConfig(Node n) throws IOException {
/*  209 */     this.errorCtx.setActivity("creating the SqlMapClient instance");
/*      */     
/*  211 */     SqlMapExecutorDelegate delegate = new SqlMapExecutorDelegate();
/*  212 */     this.client = (ExtendedSqlMapClient)new SqlMapClientImpl(delegate);
/*      */     
/*  214 */     NodeList children = n.getChildNodes();
/*  215 */     for (int i = 0; i < children.getLength(); i++) {
/*  216 */       Node child = children.item(i);
/*  217 */       if (child.getNodeType() == 1) {
/*  218 */         if ("properties".equals(child.getNodeName())) {
/*  219 */           parseGlobalProperties(child);
/*  220 */         } else if ("typeAlias".equals(child.getNodeName())) {
/*  221 */           parseTypeAliasNode(child);
/*  222 */         } else if ("settings".equals(child.getNodeName())) {
/*  223 */           parseSettings(child);
/*  224 */         } else if ("transactionManager".equals(child.getNodeName())) {
/*  225 */           parseTransactionManager(child);
/*  226 */         } else if ("sqlMap".equals(child.getNodeName())) {
/*  227 */           parseSqlMapRef(child);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  232 */     wireUpCacheModelListeners();
/*      */     
/*  234 */     return (SqlMapClient)new SqlMapClientImpl(delegate);
/*      */   }
/*      */   
/*      */   private void parseGlobalProperties(Node n) {
/*  238 */     this.errorCtx.setActivity("loading global properties");
/*      */     
/*  240 */     Properties attributes = parseAttributes(n);
/*  241 */     String resource = attributes.getProperty("resource");
/*  242 */     String url = attributes.getProperty("url");
/*      */     
/*      */     try {
/*  245 */       Properties props = null;
/*  246 */       if (resource != null) {
/*  247 */         this.errorCtx.setResource(resource);
/*  248 */         props = Resources.getResourceAsProperties(resource);
/*  249 */       } else if (url != null) {
/*  250 */         this.errorCtx.setResource(url);
/*  251 */         props = Resources.getUrlAsProperties(resource);
/*      */       } else {
/*  253 */         throw new SqlMapException("The properties element requires either a resource or a url attribute.");
/*      */       } 
/*      */       
/*  256 */       if (this.globalProps == null) {
/*  257 */         this.globalProps = props;
/*      */       } else {
/*  259 */         props.putAll(this.globalProps);
/*  260 */         this.globalProps = props;
/*      */       } 
/*  262 */     } catch (IOException e) {
/*  263 */       throw new SqlMapException("Error loading properties.  Cause: " + e);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void parseSettings(Node n) {
/*  268 */     this.errorCtx.setActivity("loading settings properties");
/*      */     
/*  270 */     Properties attributes = parseAttributes(n);
/*      */     
/*  272 */     String lazyLoadingEnabledAttr = attributes.getProperty("lazyLoadingEnabled");
/*  273 */     boolean lazyLoadingEnabled = (lazyLoadingEnabledAttr == null || "true".equals(lazyLoadingEnabledAttr));
/*  274 */     this.client.getDelegate().setLazyLoadingEnabled(lazyLoadingEnabled);
/*      */     
/*  276 */     String cacheModelsEnabledAttr = attributes.getProperty("cacheModelsEnabled");
/*  277 */     boolean cacheModelsEnabled = (cacheModelsEnabledAttr == null || "true".equals(cacheModelsEnabledAttr));
/*  278 */     this.client.getDelegate().setCacheModelsEnabled(cacheModelsEnabled);
/*      */     
/*  280 */     String enhancementEnabledAttr = attributes.getProperty("enhancementEnabled");
/*  281 */     boolean enhancementEnabled = (enhancementEnabledAttr == null || "true".equals(enhancementEnabledAttr));
/*      */     try {
/*  283 */       enhancementEnabled = (enhancementEnabled && Class.forName("net.sf.cglib.proxy.InvocationHandler") != null);
/*  284 */     } catch (ClassNotFoundException e) {
/*  285 */       enhancementEnabled = false;
/*      */     } 
/*  287 */     this.client.getDelegate().setEnhancementEnabled(enhancementEnabled);
/*      */     
/*  289 */     String useStatementNamespacesAttr = attributes.getProperty("useStatementNamespaces");
/*  290 */     this.useStatementNamespaces = "true".equals(useStatementNamespacesAttr);
/*      */     
/*  292 */     String maxTransactions = attributes.getProperty("maxTransactions");
/*  293 */     if (maxTransactions != null && Integer.parseInt(maxTransactions) > 0) {
/*  294 */       this.client.getDelegate().setMaxTransactions(Integer.parseInt(maxTransactions));
/*      */     }
/*      */     
/*  297 */     String maxRequests = attributes.getProperty("maxRequests");
/*  298 */     if (maxRequests != null && Integer.parseInt(maxRequests) > 0) {
/*  299 */       this.client.getDelegate().setMaxRequests(Integer.parseInt(maxRequests));
/*      */     }
/*      */     
/*  302 */     String maxSessions = attributes.getProperty("maxSessions");
/*  303 */     if (maxSessions != null && Integer.parseInt(maxSessions) > 0) {
/*  304 */       this.client.getDelegate().setMaxSessions(Integer.parseInt(maxSessions));
/*      */     }
/*      */     
/*  307 */     AccessPlanFactory.setBytecodeEnhancementEnabled(this.client.getDelegate().isEnhancementEnabled());
/*      */   }
/*      */   
/*      */   private void parseTransactionManager(Node n) {
/*  311 */     this.errorCtx.setActivity("configuring the transaction manager");
/*      */     
/*  313 */     Properties attributes = parseAttributes(n);
/*      */     
/*  315 */     Properties initProperties = new Properties();
/*  316 */     String type = attributes.getProperty("type");
/*  317 */     type = resolveAlias(type);
/*      */     
/*  319 */     DataSource dataSource = null;
/*      */     
/*  321 */     NodeList children = n.getChildNodes();
/*  322 */     for (int i = 0; i < children.getLength(); i++) {
/*  323 */       Node child = children.item(i);
/*  324 */       if (child.getNodeType() == 1) {
/*  325 */         if ("property".equals(child.getNodeName())) {
/*  326 */           addNameValuePairProperty(child, initProperties);
/*  327 */         } else if ("dataSource".equals(child.getNodeName())) {
/*  328 */           dataSource = parseDataSource(child);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  333 */     TransactionManager txManager = null;
/*      */     try {
/*  335 */       this.errorCtx.setMoreInfo("Check the transaction manager type or class.");
/*  336 */       TransactionConfig config = (TransactionConfig)Resources.instantiate(type);
/*  337 */       config.setDataSource(dataSource);
/*  338 */       config.setMaximumConcurrentTransactions(this.client.getDelegate().getMaxTransactions());
/*  339 */       this.errorCtx.setMoreInfo("Check the transactio nmanager properties or configuration.");
/*  340 */       config.initialize(initProperties);
/*  341 */       this.errorCtx.setMoreInfo(null);
/*  342 */       txManager = new TransactionManager(config);
/*  343 */     } catch (Exception e) {
/*  344 */       if (e instanceof SqlMapException) {
/*  345 */         throw (SqlMapException)e;
/*      */       }
/*  347 */       throw new SqlMapException("Error initializing TransactionManager.  Could not instantiate TransactionConfig.  Cause: " + e, e);
/*      */     } 
/*      */ 
/*      */     
/*  351 */     this.client.getDelegate().setTxManager(txManager);
/*      */   }
/*      */ 
/*      */   
/*      */   private DataSource parseDataSource(Node n) {
/*  356 */     this.errorCtx.setActivity("configuring the data source");
/*      */     
/*  358 */     Properties attributes = parseAttributes(n);
/*      */     
/*  360 */     Properties initProperties = new Properties();
/*  361 */     String type = attributes.getProperty("type");
/*  362 */     type = resolveAlias(type);
/*      */     
/*  364 */     NodeList children = n.getChildNodes();
/*  365 */     for (int i = 0; i < children.getLength(); i++) {
/*  366 */       Node child = children.item(i);
/*  367 */       if (child.getNodeType() == 1 && 
/*  368 */         "property".equals(child.getNodeName())) {
/*  369 */         addNameValuePairProperty(child, initProperties);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  374 */     DataSource dataSource = null;
/*      */     try {
/*  376 */       this.errorCtx.setMoreInfo("Check the data source type or class.");
/*  377 */       DataSourceFactory dsFactory = (DataSourceFactory)Resources.instantiate(type);
/*  378 */       this.errorCtx.setMoreInfo("Check the data source properties or configuration.");
/*  379 */       dsFactory.initialize(initProperties);
/*  380 */       dataSource = dsFactory.getDataSource();
/*  381 */       this.errorCtx.setMoreInfo(null);
/*  382 */     } catch (Exception e) {
/*  383 */       if (e instanceof SqlMapException) {
/*  384 */         throw (SqlMapException)e;
/*      */       }
/*  386 */       throw new SqlMapException("Error initializing DataSource.  Could not instantiate DataSourceFactory.  Cause: " + e, e);
/*      */     } 
/*      */ 
/*      */     
/*  390 */     return dataSource;
/*      */   }
/*      */   
/*      */   private void parseSqlMapRef(Node n) throws IOException {
/*  394 */     this.errorCtx.setActivity("loading the SQL Map resource");
/*      */     
/*  396 */     Properties attributes = parseAttributes(n);
/*      */     
/*  398 */     String resource = attributes.getProperty("resource");
/*  399 */     String url = attributes.getProperty("url");
/*      */     
/*  401 */     Reader reader = null;
/*  402 */     if (resource != null) {
/*  403 */       this.errorCtx.setResource(resource);
/*  404 */       reader = Resources.getResourceAsReader(resource);
/*  405 */     } else if (url != null) {
/*  406 */       this.errorCtx.setResource(url);
/*  407 */       reader = Resources.getUrlAsReader(url);
/*      */     } else {
/*  409 */       throw new SqlMapException("The sqlMap element requires either a resource or a url attribute.");
/*      */     } 
/*      */     
/*  412 */     if (this.sqlMapConv != null) {
/*  413 */       reader = this.sqlMapConv.convertXml(reader);
/*      */     }
/*      */     
/*  416 */     Document doc = getDoc(reader);
/*  417 */     parseSqlMap(doc.getLastChild());
/*      */     
/*  419 */     reader.close();
/*      */   }
/*      */   
/*      */   private void parseSqlMap(Node n) {
/*  423 */     this.errorCtx.setActivity("building an SQL Map instance");
/*      */     
/*  425 */     Properties attributes = parseAttributes(n);
/*  426 */     this.currentNamespace = attributes.getProperty("namespace");
/*      */ 
/*      */     
/*  429 */     NodeList children = n.getChildNodes();
/*  430 */     for (int i = 0; i < children.getLength(); i++) {
/*  431 */       Node child = children.item(i);
/*  432 */       if (child.getNodeType() == 1) {
/*  433 */         if ("select".equals(child.getNodeName())) {
/*  434 */           parseSelect(child);
/*  435 */         } else if ("insert".equals(child.getNodeName())) {
/*  436 */           parseInsert(child);
/*  437 */         } else if ("update".equals(child.getNodeName())) {
/*  438 */           parseUpdate(child);
/*  439 */         } else if ("delete".equals(child.getNodeName())) {
/*  440 */           parseDelete(child);
/*  441 */         } else if ("statement".equals(child.getNodeName())) {
/*  442 */           parseStatement(child);
/*  443 */         } else if ("procedure".equals(child.getNodeName())) {
/*  444 */           parseProcedure(child);
/*  445 */         } else if ("resultMap".equals(child.getNodeName())) {
/*  446 */           parseResultMap(child);
/*  447 */         } else if ("parameterMap".equals(child.getNodeName())) {
/*  448 */           parseParameterMap(child);
/*  449 */         } else if ("cacheModel".equals(child.getNodeName())) {
/*  450 */           parseCacheModel(child);
/*  451 */         } else if ("typeAlias".equals(child.getNodeName())) {
/*  452 */           parseTypeAliasNode(child);
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void parseProcedure(Node n) {
/*  459 */     MappedStatement statement = parseGeneralStatement(n, (GeneralStatement)new ProcedureStatement());
/*  460 */     this.client.getDelegate().addMappedStatement(statement);
/*      */   }
/*      */   
/*      */   private void parseSelect(Node n) {
/*  464 */     MappedStatement statement = parseGeneralStatement(n, (GeneralStatement)new SelectStatement());
/*  465 */     this.client.getDelegate().addMappedStatement(statement);
/*      */   }
/*      */   
/*      */   private void parseInsert(Node n) {
/*  469 */     MappedStatement statement = parseGeneralStatement(n, (GeneralStatement)new InsertStatement());
/*  470 */     this.client.getDelegate().addMappedStatement(statement);
/*      */   }
/*      */   
/*      */   private void parseUpdate(Node n) {
/*  474 */     MappedStatement statement = parseGeneralStatement(n, (GeneralStatement)new UpdateStatement());
/*  475 */     this.client.getDelegate().addMappedStatement(statement);
/*      */   }
/*      */   
/*      */   private void parseDelete(Node n) {
/*  479 */     MappedStatement statement = parseGeneralStatement(n, (GeneralStatement)new DeleteStatement());
/*  480 */     this.client.getDelegate().addMappedStatement(statement);
/*      */   }
/*      */   
/*      */   private void parseStatement(Node n) {
/*  484 */     MappedStatement statement = parseGeneralStatement(n, new GeneralStatement());
/*  485 */     this.client.getDelegate().addMappedStatement(statement);
/*      */   }
/*      */   
/*      */   private MappedStatement parseGeneralStatement(Node n, GeneralStatement statement) {
/*  489 */     this.errorCtx.setActivity("parsing a mapped statement");
/*      */ 
/*      */     
/*  492 */     Properties attributes = parseAttributes(n);
/*  493 */     String id = attributes.getProperty("id");
/*      */     
/*  495 */     if (this.useStatementNamespaces) {
/*  496 */       id = applyNamespace(id);
/*      */     }
/*      */     
/*  499 */     String parameterMapName = applyNamespace(attributes.getProperty("parameterMap"));
/*  500 */     String parameterClassName = attributes.getProperty("parameterClass");
/*  501 */     String resultMapName = applyNamespace(attributes.getProperty("resultMap"));
/*  502 */     String resultClassName = attributes.getProperty("resultClass");
/*  503 */     String cacheModelName = applyNamespace(attributes.getProperty("cacheModel"));
/*  504 */     String xmlResultName = attributes.getProperty("xmlResultName");
/*      */     
/*  506 */     this.errorCtx.setObjectId(id + " statement");
/*      */     
/*  508 */     parameterClassName = resolveAlias(parameterClassName);
/*  509 */     resultClassName = resolveAlias(resultClassName);
/*      */     
/*  511 */     Class parameterClass = null;
/*  512 */     Class resultClass = null;
/*      */ 
/*      */ 
/*      */     
/*  516 */     this.errorCtx.setMoreInfo("Check the result map name.");
/*  517 */     BasicResultMap resultMap = null;
/*  518 */     if (resultMapName != null) {
/*  519 */       resultMap = (BasicResultMap)this.client.getDelegate().getResultMap(resultMapName);
/*      */     }
/*      */     
/*  522 */     this.errorCtx.setMoreInfo("Check the parameter map name.");
/*  523 */     BasicParameterMap parameterMap = null;
/*  524 */     if (parameterMapName != null) {
/*  525 */       parameterMap = (BasicParameterMap)this.client.getDelegate().getParameterMap(parameterMapName);
/*      */     }
/*      */     
/*  528 */     statement.setId(id);
/*  529 */     statement.setParameterMap((ParameterMap)parameterMap);
/*  530 */     statement.setResultMap((ResultMap)resultMap);
/*  531 */     statement.setResource(this.errorCtx.getResource());
/*      */ 
/*      */     
/*  534 */     if (parameterMap == null) {
/*      */       try {
/*  536 */         if (parameterClassName != null) {
/*  537 */           this.errorCtx.setMoreInfo("Check the parameter class.");
/*  538 */           parameterClass = Resources.classForName(parameterClassName);
/*  539 */           statement.setParameterClass(parameterClass);
/*      */         } 
/*  541 */       } catch (ClassNotFoundException e) {
/*  542 */         throw new SqlMapException("Error.  Could not set parameter class.  Cause: " + e, e);
/*      */       } 
/*      */     } else {
/*  545 */       statement.setParameterClass(parameterMap.getParameterClass());
/*      */     } 
/*      */     
/*      */     try {
/*  549 */       if (resultClassName != null) {
/*  550 */         this.errorCtx.setMoreInfo("Check the result class.");
/*  551 */         resultClass = Resources.classForName(resultClassName);
/*      */       } 
/*  553 */     } catch (ClassNotFoundException e) {
/*  554 */       throw new SqlMapException("Error.  Could not set result class.  Cause: " + e, e);
/*      */     } 
/*      */ 
/*      */     
/*  558 */     this.errorCtx.setMoreInfo("Check the SQL statement.");
/*  559 */     processSqlStatement(n, statement);
/*      */ 
/*      */     
/*  562 */     if (resultMap == null && resultClass == null) {
/*  563 */       statement.setResultMap(null);
/*  564 */     } else if (resultMap == null) {
/*  565 */       AutoResultMap autoResultMap = new AutoResultMap();
/*  566 */       autoResultMap.setId(statement.getId() + "-AutoResultMap");
/*  567 */       autoResultMap.setResultClass(resultClass);
/*  568 */       autoResultMap.setXmlName(xmlResultName);
/*  569 */       autoResultMap.setResource(statement.getResource());
/*  570 */       statement.setResultMap((ResultMap)autoResultMap);
/*      */     } 
/*      */ 
/*      */     
/*  574 */     this.errorCtx.setMoreInfo(null);
/*  575 */     this.errorCtx.setObjectId(null);
/*      */     
/*  577 */     statement.setSqlMapClient((SqlMapClient)this.client);
/*  578 */     if (cacheModelName != null && cacheModelName.length() > 0 && this.client.getDelegate().isCacheModelsEnabled()) {
/*  579 */       CacheModel cacheModel = this.client.getDelegate().getCacheModel(cacheModelName);
/*  580 */       return (MappedStatement)new CachingStatement((MappedStatement)statement, cacheModel);
/*      */     } 
/*  582 */     return (MappedStatement)statement;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private SelectKeyStatement parseSelectKey(Node n, GeneralStatement insertStatement) {
/*  588 */     this.errorCtx.setActivity("parsing a select key");
/*      */ 
/*      */     
/*  591 */     Properties attributes = parseAttributes(n);
/*  592 */     String keyPropName = attributes.getProperty("keyProperty");
/*  593 */     String resultClassName = attributes.getProperty("resultClass");
/*  594 */     resultClassName = resolveAlias(resultClassName);
/*  595 */     Class resultClass = null;
/*      */ 
/*      */     
/*  598 */     SelectKeyStatement selectKeyStatement = new SelectKeyStatement();
/*  599 */     selectKeyStatement.setSqlMapClient((SqlMapClient)this.client);
/*      */     
/*  601 */     selectKeyStatement.setId(insertStatement.getId() + "-SelectKey");
/*  602 */     selectKeyStatement.setResource(this.errorCtx.getResource());
/*  603 */     selectKeyStatement.setKeyProperty(keyPropName);
/*      */     
/*      */     try {
/*  606 */       if (resultClassName != null) {
/*  607 */         this.errorCtx.setMoreInfo("Check the select key result class.");
/*  608 */         resultClass = Resources.classForName(resultClassName);
/*      */       } else {
/*  610 */         Class parameterClass = insertStatement.getParameterClass();
/*  611 */         if (keyPropName != null && parameterClass != null) {
/*  612 */           resultClass = PROBE.getPropertyTypeForSetter(parameterClass, selectKeyStatement.getKeyProperty());
/*      */         }
/*      */       } 
/*  615 */     } catch (ClassNotFoundException e) {
/*  616 */       throw new SqlMapException("Error.  Could not set result class.  Cause: " + e, e);
/*      */     } 
/*      */     
/*  619 */     if (resultClass == null) {
/*  620 */       resultClass = Object.class;
/*      */     }
/*      */ 
/*      */     
/*  624 */     this.errorCtx.setMoreInfo("Check the select key SQL statement.");
/*  625 */     processSqlStatement(n, (GeneralStatement)selectKeyStatement);
/*      */ 
/*      */     
/*  628 */     AutoResultMap autoResultMap = new AutoResultMap();
/*  629 */     autoResultMap.setId(selectKeyStatement.getId() + "-AutoResultMap");
/*  630 */     autoResultMap.setResultClass(resultClass);
/*  631 */     autoResultMap.setResource(selectKeyStatement.getResource());
/*  632 */     selectKeyStatement.setResultMap((ResultMap)autoResultMap);
/*      */     
/*  634 */     this.errorCtx.setMoreInfo(null);
/*  635 */     return selectKeyStatement;
/*      */   }
/*      */ 
/*      */   
/*      */   private void processSqlStatement(Node n, GeneralStatement statement) {
/*  640 */     this.errorCtx.setActivity("processing an SQL statement");
/*      */     
/*  642 */     boolean isDynamic = false;
/*  643 */     DynamicSql dynamic = new DynamicSql();
/*  644 */     StringBuffer sqlBuffer = new StringBuffer();
/*      */     
/*  646 */     isDynamic = parseDynamicTags(n, (DynamicParent)dynamic, sqlBuffer, isDynamic, false);
/*  647 */     if (statement instanceof InsertStatement) {
/*  648 */       InsertStatement insertStatement = (InsertStatement)statement;
/*  649 */       SelectKeyStatement selectKeyStatement = findAndParseSelectKeyStatement(n, statement);
/*  650 */       insertStatement.setSelectKeyStatement(selectKeyStatement);
/*      */     } 
/*      */     
/*  653 */     String sqlStatement = sqlBuffer.toString();
/*  654 */     if (isDynamic) {
/*  655 */       statement.setSql((Sql)dynamic);
/*      */     } else {
/*  657 */       applyInlineParameterMap(statement, sqlStatement);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean parseDynamicTags(Node n, DynamicParent dynamic, StringBuffer sqlBuffer, boolean isDynamic, boolean postParseRequired) {
/*  663 */     this.errorCtx.setActivity("parsing dynamic SQL tags");
/*      */     
/*  665 */     NodeList children = n.getChildNodes();
/*  666 */     for (int i = 0; i < children.getLength(); i++) {
/*  667 */       Node child = children.item(i);
/*  668 */       if (child.getNodeType() == 4 || child.getNodeType() == 3) {
/*      */         SqlText sqlText;
/*      */         
/*  671 */         String data = ((CharacterData)child).getData();
/*  672 */         data = parsePropertyTokens(data);
/*      */ 
/*      */         
/*  675 */         if (postParseRequired) {
/*  676 */           sqlText = new SqlText();
/*  677 */           sqlText.setText(data.toString());
/*      */         } else {
/*  679 */           sqlText = parseInlineParameterMap(data.toString());
/*      */         } 
/*      */         
/*  682 */         dynamic.addChild((SqlChild)sqlText);
/*      */         
/*  684 */         sqlBuffer.append(data);
/*      */       } else {
/*      */         
/*  687 */         this.errorCtx.setMoreInfo("Check the dynamic tags.");
/*  688 */         String nodeName = child.getNodeName();
/*  689 */         SqlTagHandler handler = SqlTagHandlerFactory.getSqlTagHandler(nodeName);
/*  690 */         if (handler != null) {
/*  691 */           isDynamic = true;
/*      */           
/*  693 */           SqlTag tag = new SqlTag();
/*  694 */           tag.setName(nodeName);
/*  695 */           tag.setHandler(handler);
/*      */           
/*  697 */           Properties attributes = parseAttributes(child);
/*      */           
/*  699 */           tag.setPrependAttr(attributes.getProperty("prepend"));
/*  700 */           tag.setPropertyAttr(attributes.getProperty("property"));
/*      */           
/*  702 */           tag.setOpenAttr(attributes.getProperty("open"));
/*  703 */           tag.setCloseAttr(attributes.getProperty("close"));
/*      */           
/*  705 */           tag.setComparePropertyAttr(attributes.getProperty("compareProperty"));
/*  706 */           tag.setCompareValueAttr(attributes.getProperty("compareValue"));
/*  707 */           tag.setConjunctionAttr(attributes.getProperty("conjunction"));
/*      */           
/*  709 */           dynamic.addChild((SqlChild)tag);
/*      */           
/*  711 */           if (child.hasChildNodes()) {
/*  712 */             isDynamic = parseDynamicTags(child, (DynamicParent)tag, sqlBuffer, isDynamic, handler.isPostParseRequired());
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*  717 */     this.errorCtx.setMoreInfo(null);
/*  718 */     return isDynamic;
/*      */   }
/*      */   
/*      */   private SelectKeyStatement findAndParseSelectKeyStatement(Node n, GeneralStatement insertStatement) {
/*  722 */     this.errorCtx.setActivity("parsing select key tags");
/*      */     
/*  724 */     SelectKeyStatement selectKeyStatement = null;
/*      */     
/*  726 */     boolean foundTextFirst = false;
/*      */     
/*  728 */     NodeList children = n.getChildNodes();
/*  729 */     for (int i = 0; i < children.getLength(); i++) {
/*  730 */       Node child = children.item(i);
/*  731 */       if (child.getNodeType() == 4 || child.getNodeType() == 3) {
/*      */         
/*  733 */         String data = ((CharacterData)child).getData();
/*  734 */         if (data.trim().length() > 0) {
/*  735 */           foundTextFirst = true;
/*      */         }
/*  737 */       } else if (child.getNodeType() == 1 && "selectKey".equals(child.getNodeName())) {
/*      */         
/*  739 */         selectKeyStatement = parseSelectKey(child, insertStatement);
/*      */         break;
/*      */       } 
/*      */     } 
/*  743 */     if (selectKeyStatement != null) {
/*  744 */       selectKeyStatement.setAfter(foundTextFirst);
/*      */     }
/*  746 */     this.errorCtx.setMoreInfo(null);
/*  747 */     return selectKeyStatement;
/*      */   }
/*      */   private void applyInlineParameterMap(GeneralStatement statement, String sqlStatement) {
/*      */     StaticSql staticSql;
/*  751 */     String newSql = sqlStatement;
/*      */     
/*  753 */     this.errorCtx.setActivity("building an inline parameter map");
/*      */     
/*  755 */     ParameterMap parameterMap = statement.getParameterMap();
/*      */     
/*  757 */     this.errorCtx.setMoreInfo("Check the inline parameters.");
/*  758 */     if (parameterMap == null) {
/*      */ 
/*      */       
/*  761 */       BasicParameterMap map = new BasicParameterMap();
/*      */       
/*  763 */       map.setId(statement.getId() + "-InlineParameterMap");
/*  764 */       map.setParameterClass(statement.getParameterClass());
/*  765 */       map.setResource(statement.getResource());
/*  766 */       statement.setParameterMap((ParameterMap)map);
/*      */       
/*  768 */       SqlText sqlText = parseInlineParameterMap(statement.getParameterClass(), newSql);
/*  769 */       newSql = sqlText.getText();
/*  770 */       List mappingList = Arrays.asList(sqlText.getParameterMappings());
/*      */       
/*  772 */       map.setParameterMappingList(mappingList);
/*      */     } 
/*      */ 
/*      */     
/*  776 */     Sql sql = null;
/*  777 */     if (SimpleDynamicSql.isSimpleDynamicSql(newSql)) {
/*  778 */       SimpleDynamicSql simpleDynamicSql = new SimpleDynamicSql(newSql);
/*      */     } else {
/*  780 */       staticSql = new StaticSql(newSql);
/*      */     } 
/*  782 */     statement.setSql((Sql)staticSql);
/*      */   }
/*      */   
/*      */   public static SqlText parseInlineParameterMap(String sqlStatement) {
/*  786 */     return parseInlineParameterMap(null, sqlStatement);
/*      */   }
/*      */ 
/*      */   
/*      */   private static SqlText parseInlineParameterMap(Class parameterClass, String sqlStatement) {
/*  791 */     String newSql = sqlStatement;
/*      */     
/*  793 */     List mappingList = new ArrayList();
/*      */     
/*  795 */     StringTokenizer parser = new StringTokenizer(sqlStatement, "#", true);
/*  796 */     StringBuffer newSqlBuffer = new StringBuffer();
/*      */     
/*  798 */     String token = null;
/*  799 */     String lastToken = null;
/*  800 */     while (parser.hasMoreTokens()) {
/*  801 */       token = parser.nextToken();
/*  802 */       if ("#".equals(lastToken)) {
/*  803 */         if ("#".equals(token)) {
/*  804 */           newSqlBuffer.append("#");
/*  805 */           token = null;
/*      */         } else {
/*  807 */           if (token.indexOf(':') > -1) {
/*  808 */             StringTokenizer paramParser = new StringTokenizer(token, ":", true);
/*  809 */             int n1 = paramParser.countTokens();
/*  810 */             if (n1 == 3) {
/*  811 */               TypeHandler handler; String name = paramParser.nextToken();
/*  812 */               paramParser.nextToken();
/*  813 */               String type = paramParser.nextToken();
/*  814 */               BasicParameterMapping mapping = new BasicParameterMapping();
/*  815 */               mapping.setPropertyName(name);
/*  816 */               mapping.setJdbcTypeName(type);
/*      */               
/*  818 */               if (parameterClass == null) {
/*  819 */                 handler = TypeHandlerFactory.getUnkownTypeHandler();
/*      */               } else {
/*  821 */                 handler = resolveTypeHandler(parameterClass, name, null, type);
/*      */               } 
/*  823 */               mapping.setTypeHandler(handler);
/*  824 */               mappingList.add(mapping);
/*  825 */             } else if (n1 >= 5) {
/*  826 */               TypeHandler handler; String name = paramParser.nextToken();
/*  827 */               paramParser.nextToken();
/*  828 */               String type = paramParser.nextToken();
/*  829 */               paramParser.nextToken();
/*  830 */               String nullValue = paramParser.nextToken();
/*  831 */               while (paramParser.hasMoreTokens()) {
/*  832 */                 nullValue = nullValue + paramParser.nextToken();
/*      */               }
/*  834 */               BasicParameterMapping mapping = new BasicParameterMapping();
/*  835 */               mapping.setPropertyName(name);
/*  836 */               mapping.setJdbcTypeName(type);
/*  837 */               mapping.setNullValue(nullValue);
/*      */               
/*  839 */               if (parameterClass == null) {
/*  840 */                 handler = TypeHandlerFactory.getUnkownTypeHandler();
/*      */               } else {
/*  842 */                 handler = resolveTypeHandler(parameterClass, name, null, type);
/*      */               } 
/*  844 */               mapping.setTypeHandler(handler);
/*  845 */               mappingList.add(mapping);
/*      */             } else {
/*  847 */               throw new SqlMapException("Incorrect inline parameter map format: " + token);
/*      */             } 
/*      */           } else {
/*  850 */             TypeHandler handler; BasicParameterMapping mapping = new BasicParameterMapping();
/*  851 */             mapping.setPropertyName(token);
/*      */             
/*  853 */             if (parameterClass == null) {
/*  854 */               handler = TypeHandlerFactory.getUnkownTypeHandler();
/*      */             } else {
/*  856 */               handler = resolveTypeHandler(parameterClass, token, null, null);
/*      */             } 
/*  858 */             mapping.setTypeHandler(handler);
/*  859 */             mappingList.add(mapping);
/*      */           } 
/*  861 */           newSqlBuffer.append("?");
/*  862 */           token = parser.nextToken();
/*  863 */           if (!"#".equals(token)) {
/*  864 */             throw new SqlMapException("Unterminated inline parameter in mapped statement (statement.getId()).");
/*      */           }
/*  866 */           token = null;
/*      */         }
/*      */       
/*  869 */       } else if (!"#".equals(token)) {
/*  870 */         newSqlBuffer.append(token);
/*      */       } 
/*      */ 
/*      */       
/*  874 */       lastToken = token;
/*      */     } 
/*      */     
/*  877 */     newSql = newSqlBuffer.toString();
/*      */     
/*  879 */     ParameterMapping[] mappingArray = mappingList.<ParameterMapping>toArray(new ParameterMapping[mappingList.size()]);
/*      */     
/*  881 */     SqlText sqlText = new SqlText();
/*  882 */     sqlText.setText(newSql);
/*  883 */     sqlText.setParameterMappings(mappingArray);
/*  884 */     return sqlText;
/*      */   }
/*      */   
/*      */   private void parseResultMap(Node n) {
/*  888 */     this.errorCtx.setActivity("building a result map");
/*      */ 
/*      */     
/*  891 */     BasicResultMap map = new BasicResultMap();
/*      */     
/*  893 */     Properties attributes = parseAttributes(n);
/*  894 */     String id = applyNamespace(attributes.getProperty("id"));
/*  895 */     String resultClassName = attributes.getProperty("class");
/*  896 */     String extended = applyNamespace(attributes.getProperty("extends"));
/*  897 */     String xmlName = attributes.getProperty("xmlName");
/*  898 */     resultClassName = resolveAlias(resultClassName);
/*      */     
/*  900 */     this.errorCtx.setObjectId(id + " result map");
/*      */     
/*  902 */     map.setId(id);
/*  903 */     map.setXmlName(xmlName);
/*  904 */     map.setResource(this.errorCtx.getResource());
/*      */     
/*  906 */     Class resultClass = null;
/*      */     try {
/*  908 */       this.errorCtx.setMoreInfo("Check the result class.");
/*  909 */       resultClass = Resources.classForName(resultClassName);
/*  910 */     } catch (Exception e) {
/*  911 */       if (e instanceof SqlMapException) {
/*  912 */         throw (SqlMapException)e;
/*      */       }
/*  914 */       throw new SqlMapException("Error configuring Result.  Could not set ResultClass.  Cause: " + e, e);
/*      */     } 
/*      */ 
/*      */     
/*  918 */     map.setResultClass(resultClass);
/*      */     
/*  920 */     List resultMappingList = new ArrayList();
/*      */     
/*  922 */     this.errorCtx.setMoreInfo("Check the extended result map.");
/*  923 */     if (extended != null) {
/*  924 */       BasicResultMap extendedResultMap = (BasicResultMap)this.client.getDelegate().getResultMap(extended);
/*  925 */       ResultMapping[] resultMappings = extendedResultMap.getResultMappings();
/*  926 */       for (int j = 0; j < resultMappings.length; j++) {
/*  927 */         resultMappingList.add(resultMappings[j]);
/*      */       }
/*      */     } 
/*      */     
/*  931 */     this.errorCtx.setMoreInfo("Check the result mappings.");
/*  932 */     NodeList children = n.getChildNodes();
/*  933 */     int index = resultMappingList.size();
/*  934 */     for (int i = 0; i < children.getLength(); i++) {
/*  935 */       Node child = children.item(i);
/*  936 */       if (child.getNodeType() == 1) {
/*  937 */         Properties childAttributes = parseAttributes(child);
/*  938 */         String propertyName = childAttributes.getProperty("property");
/*  939 */         String nullValue = childAttributes.getProperty("nullValue");
/*  940 */         String jdbcType = childAttributes.getProperty("jdbcType");
/*  941 */         String javaType = childAttributes.getProperty("javaType");
/*  942 */         String columnName = childAttributes.getProperty("column");
/*  943 */         String columnIndex = childAttributes.getProperty("columnIndex");
/*  944 */         String statementName = childAttributes.getProperty("select");
/*      */         
/*  946 */         javaType = resolveAlias(javaType);
/*      */         
/*  948 */         this.errorCtx.setObjectId(propertyName + " mapping of the " + id + " result map");
/*      */         
/*  950 */         this.errorCtx.setMoreInfo("Check the result mapping property type or name.");
/*  951 */         TypeHandler handler = resolveTypeHandler(resultClass, propertyName, javaType, jdbcType, true);
/*      */         
/*  953 */         BasicResultMapping mapping = new BasicResultMapping();
/*  954 */         mapping.setPropertyName(propertyName);
/*  955 */         mapping.setColumnName(columnName);
/*  956 */         mapping.setJdbcTypeName(jdbcType);
/*  957 */         mapping.setTypeHandler(handler);
/*  958 */         mapping.setNullValue(nullValue);
/*  959 */         mapping.setStatementName(statementName);
/*      */         try {
/*  961 */           if (javaType != null && javaType.length() > 0) {
/*  962 */             mapping.setJavaType(Class.forName(javaType));
/*      */           }
/*  964 */         } catch (ClassNotFoundException e) {
/*  965 */           throw new RuntimeException("Error setting javaType on result mapping.  Cause: " + e);
/*      */         } 
/*      */         
/*  968 */         if (columnIndex != null && columnIndex.length() > 0) {
/*  969 */           mapping.setColumnIndex(Integer.parseInt(columnIndex));
/*      */         } else {
/*  971 */           index++;
/*  972 */           mapping.setColumnIndex(index);
/*      */         } 
/*      */         
/*  975 */         resultMappingList.add(mapping);
/*      */       } 
/*      */     } 
/*  978 */     map.setResultMappingList(resultMappingList);
/*      */     
/*  980 */     this.client.getDelegate().addResultMap((ResultMap)map);
/*      */     
/*  982 */     this.errorCtx.setMoreInfo(null);
/*      */     
/*  984 */     this.errorCtx.setObjectId(null);
/*      */   }
/*      */   
/*      */   private void parseParameterMap(Node n) {
/*  988 */     this.errorCtx.setActivity("building a parameter map");
/*      */ 
/*      */     
/*  991 */     BasicParameterMap map = new BasicParameterMap();
/*      */     
/*  993 */     Properties attributes = parseAttributes(n);
/*  994 */     String id = applyNamespace(attributes.getProperty("id"));
/*  995 */     String parameterClassName = attributes.getProperty("class");
/*  996 */     parameterClassName = resolveAlias(parameterClassName);
/*      */     
/*  998 */     map.setId(id);
/*  999 */     map.setResource(this.errorCtx.getResource());
/*      */     
/* 1001 */     this.errorCtx.setObjectId(id + " parameter map");
/*      */     
/* 1003 */     Class parameterClass = null;
/*      */     try {
/* 1005 */       this.errorCtx.setMoreInfo("Check the parameter class.");
/* 1006 */       parameterClass = Resources.classForName(parameterClassName);
/* 1007 */     } catch (Exception e) {}
/*      */ 
/*      */ 
/*      */     
/* 1011 */     map.setParameterClass(parameterClass);
/*      */     
/* 1013 */     List parameterMappingList = new ArrayList();
/*      */     
/* 1015 */     this.errorCtx.setMoreInfo("Check the parameter mappings.");
/* 1016 */     NodeList children = n.getChildNodes();
/* 1017 */     for (int i = 0; i < children.getLength(); i++) {
/* 1018 */       Node child = children.item(i);
/* 1019 */       if (child.getNodeType() == 1) {
/* 1020 */         Properties childAttributes = parseAttributes(child);
/* 1021 */         String propertyName = childAttributes.getProperty("property");
/* 1022 */         String jdbcType = childAttributes.getProperty("jdbcType");
/* 1023 */         String javaType = childAttributes.getProperty("javaType");
/* 1024 */         String nullValue = childAttributes.getProperty("nullValue");
/* 1025 */         String mode = childAttributes.getProperty("mode");
/*      */         
/* 1027 */         javaType = resolveAlias(javaType);
/*      */         
/* 1029 */         this.errorCtx.setObjectId(propertyName + " mapping of the " + id + " parameter map");
/*      */         
/* 1031 */         this.errorCtx.setMoreInfo("Check the parameter mapping property type or name.");
/* 1032 */         TypeHandler handler = resolveTypeHandler(parameterClass, propertyName, javaType, jdbcType);
/*      */         
/* 1034 */         BasicParameterMapping mapping = new BasicParameterMapping();
/* 1035 */         mapping.setPropertyName(propertyName);
/* 1036 */         mapping.setJdbcTypeName(jdbcType);
/* 1037 */         mapping.setNullValue(nullValue);
/* 1038 */         if (mode != null && mode.length() > 0) {
/* 1039 */           mapping.setMode(mode);
/*      */         }
/* 1041 */         mapping.setTypeHandler(handler);
/*      */         try {
/* 1043 */           if (javaType != null && javaType.length() > 0) {
/* 1044 */             mapping.setJavaType(Class.forName(javaType));
/*      */           }
/* 1046 */         } catch (ClassNotFoundException e) {
/* 1047 */           throw new RuntimeException("Error setting javaType on parameter mapping.  Cause: " + e);
/*      */         } 
/*      */ 
/*      */         
/* 1051 */         parameterMappingList.add(mapping);
/*      */       } 
/*      */     } 
/* 1054 */     map.setParameterMappingList(parameterMappingList);
/*      */     
/* 1056 */     this.client.getDelegate().addParameterMap((ParameterMap)map);
/*      */     
/* 1058 */     this.errorCtx.setMoreInfo(null);
/* 1059 */     this.errorCtx.setObjectId(null);
/*      */   }
/*      */   
/*      */   private void parseCacheModel(Node n) {
/* 1063 */     this.errorCtx.setActivity("building a cache model");
/*      */     
/* 1065 */     CacheModel model = new CacheModel();
/*      */     
/* 1067 */     Properties attributes = parseAttributes(n);
/* 1068 */     String id = applyNamespace(attributes.getProperty("id"));
/* 1069 */     String type = attributes.getProperty("type");
/* 1070 */     type = resolveAlias(type);
/*      */     
/* 1072 */     String readOnly = attributes.getProperty("readOnly");
/* 1073 */     if (readOnly != null && readOnly.length() > 0) {
/* 1074 */       model.setReadOnly("true".equals(readOnly));
/*      */     } else {
/* 1076 */       model.setReadOnly(true);
/*      */     } 
/*      */     
/* 1079 */     String serialize = attributes.getProperty("serialize");
/* 1080 */     if (serialize != null && serialize.length() > 0) {
/* 1081 */       model.setSerialize("true".equals(serialize));
/*      */     } else {
/* 1083 */       model.setSerialize(false);
/*      */     } 
/*      */     
/* 1086 */     this.errorCtx.setObjectId(id + " cache model");
/*      */     
/* 1088 */     this.errorCtx.setMoreInfo("Check the cache model type.");
/* 1089 */     model.setId(id);
/* 1090 */     model.setResource(this.errorCtx.getResource());
/*      */     
/*      */     try {
/* 1093 */       model.setControllerClassName(type);
/* 1094 */     } catch (Exception e) {
/* 1095 */       throw new SqlMapException("Error setting Cache Controller Class.  Cause: " + e, e);
/*      */     } 
/*      */     
/* 1098 */     Properties modelProperties = new Properties();
/*      */     
/* 1100 */     NodeList children = n.getChildNodes();
/* 1101 */     for (int i = 0; i < children.getLength(); i++) {
/* 1102 */       Node child = children.item(i);
/* 1103 */       if (child.getNodeType() == 1) {
/* 1104 */         if ("flushInterval".equals(child.getNodeName())) {
/* 1105 */           Properties childAttributes = parseAttributes(child);
/* 1106 */           long t = 0L;
/*      */           try {
/* 1108 */             this.errorCtx.setMoreInfo("Check the cache model flush interval.");
/* 1109 */             String milliseconds = childAttributes.getProperty("milliseconds");
/* 1110 */             String seconds = childAttributes.getProperty("seconds");
/* 1111 */             String minutes = childAttributes.getProperty("minutes");
/* 1112 */             String hours = childAttributes.getProperty("hours");
/* 1113 */             if (milliseconds != null) t += Integer.parseInt(milliseconds); 
/* 1114 */             if (seconds != null) t += (Integer.parseInt(seconds) * 1000); 
/* 1115 */             if (minutes != null) t += (Integer.parseInt(minutes) * 60 * 1000); 
/* 1116 */             if (hours != null) t += (Integer.parseInt(hours) * 60 * 60 * 1000); 
/* 1117 */             if (t < 1L) throw new SqlMapException("A flush interval must specify one or more of milliseconds, seconds, minutes or hours."); 
/* 1118 */             model.setFlushInterval(t);
/* 1119 */           } catch (NumberFormatException e) {
/* 1120 */             throw new SqlMapException("Error building cache '" + model.getId() + "' in '" + "resourceNAME" + "'.  Flush interval milliseconds must be a valid long integer value.  Cause: " + e, e);
/*      */           } 
/* 1122 */         } else if ("flushOnExecute".equals(child.getNodeName())) {
/* 1123 */           this.errorCtx.setMoreInfo("Check the cache model flush on statement elements.");
/* 1124 */           Properties childAttributes = parseAttributes(child);
/* 1125 */           model.addFlushTriggerStatement(childAttributes.getProperty("statement"));
/* 1126 */         } else if ("property".equals(child.getNodeName())) {
/* 1127 */           this.errorCtx.setMoreInfo("Check the cache model properties.");
/* 1128 */           addNameValuePairProperty(child, modelProperties);
/*      */         } 
/*      */       }
/*      */     } 
/* 1132 */     this.errorCtx.setMoreInfo("Check the cache model configuration.");
/* 1133 */     model.configure(modelProperties);
/*      */     
/* 1135 */     if (this.client.getDelegate().isCacheModelsEnabled()) {
/* 1136 */       this.client.getDelegate().addCacheModel(model);
/*      */     }
/*      */     
/* 1139 */     this.errorCtx.setMoreInfo(null);
/* 1140 */     this.errorCtx.setObjectId(null);
/*      */   }
/*      */   
/*      */   private String applyNamespace(String id) {
/* 1144 */     String newId = id;
/*      */     
/* 1146 */     if (this.currentNamespace != null && this.currentNamespace.length() > 0 && id != null && id.indexOf(".") < 0) {
/* 1147 */       newId = this.currentNamespace + "." + id;
/*      */     }
/* 1149 */     return newId;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void wireUpCacheModelListeners() {
/* 1155 */     Iterator cacheNames = this.client.getDelegate().getCacheModelNames();
/*      */     
/* 1157 */     while (cacheNames.hasNext()) {
/* 1158 */       String cacheName = cacheNames.next();
/* 1159 */       CacheModel cacheModel = this.client.getDelegate().getCacheModel(cacheName);
/* 1160 */       Iterator statementNames = cacheModel.getFlushTriggerStatementNames();
/* 1161 */       while (statementNames.hasNext()) {
/* 1162 */         String statementName = statementNames.next();
/* 1163 */         MappedStatement statement = this.client.getDelegate().getMappedStatement(statementName);
/* 1164 */         if (statement != null) {
/* 1165 */           statement.addExecuteListener((ExecuteListener)cacheModel); continue;
/*      */         } 
/* 1167 */         throw new SqlMapException("Could not find statement named '" + statementName + "' for use as a flush trigger for the cache model named '" + cacheName + "'.");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Document getDoc(Reader reader) {
/*      */     try {
/* 1181 */       DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
/* 1182 */       dbf.setNamespaceAware(false);
/* 1183 */       dbf.setValidating(this.validationEnabled);
/* 1184 */       dbf.setIgnoringComments(true);
/* 1185 */       dbf.setIgnoringElementContentWhitespace(true);
/* 1186 */       dbf.setCoalescing(false);
/* 1187 */       dbf.setExpandEntityReferences(false);
/*      */       
/* 1189 */       OutputStreamWriter errorWriter = new OutputStreamWriter(System.err);
/*      */       
/* 1191 */       DocumentBuilder db = dbf.newDocumentBuilder();
/* 1192 */       db.setErrorHandler(new SimpleErrorHandler(new PrintWriter(errorWriter, true)));
/* 1193 */       db.setEntityResolver(new SqlMapClasspathEntityResolver());
/*      */       
/* 1195 */       Document doc = db.parse((InputStream)new ReaderInputStream(reader));
/* 1196 */       return doc;
/* 1197 */     } catch (Exception e) {
/* 1198 */       throw new SqlMapException("XML Parser Error.  Cause: " + e, e);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static TypeHandler resolveTypeHandler(Class clazz, String propertyName, String javaType, String jdbcType) {
/* 1203 */     return resolveTypeHandler(clazz, propertyName, javaType, jdbcType, false);
/*      */   }
/*      */   
/*      */   private static TypeHandler resolveTypeHandler(Class clazz, String propertyName, String javaType, String jdbcType, boolean useSetterToResolve) {
/* 1207 */     TypeHandler handler = null;
/* 1208 */     if (clazz == null) {
/*      */       
/* 1210 */       handler = TypeHandlerFactory.getUnkownTypeHandler();
/* 1211 */     } else if (DomTypeMarker.class.isAssignableFrom(clazz)) {
/*      */       
/* 1213 */       handler = TypeHandlerFactory.getTypeHandler(String.class, jdbcType);
/* 1214 */     } else if (XmlTypeMarker.class.isAssignableFrom(clazz)) {
/*      */       
/* 1216 */       handler = TypeHandlerFactory.getTypeHandler(String.class, jdbcType);
/* 1217 */     } else if (Map.class.isAssignableFrom(clazz)) {
/*      */       
/* 1219 */       if (javaType == null) {
/* 1220 */         handler = TypeHandlerFactory.getTypeHandler(Object.class, jdbcType);
/*      */       } else {
/*      */         try {
/* 1223 */           Class javaClass = Resources.classForName(javaType);
/* 1224 */           handler = TypeHandlerFactory.getTypeHandler(javaClass, jdbcType);
/* 1225 */         } catch (Exception e) {
/* 1226 */           throw new SqlMapException("Error.  Could not set TypeHandler.  Cause: " + e, e);
/*      */         } 
/*      */       } 
/* 1229 */     } else if (TypeHandlerFactory.getTypeHandler(clazz, jdbcType) != null) {
/*      */       
/* 1231 */       handler = TypeHandlerFactory.getTypeHandler(clazz, jdbcType);
/*      */     
/*      */     }
/* 1234 */     else if (javaType == null) {
/* 1235 */       if (useSetterToResolve) {
/* 1236 */         Class type = PROBE.getPropertyTypeForSetter(clazz, propertyName);
/* 1237 */         handler = TypeHandlerFactory.getTypeHandler(type, jdbcType);
/*      */       } else {
/* 1239 */         Class type = PROBE.getPropertyTypeForGetter(clazz, propertyName);
/* 1240 */         handler = TypeHandlerFactory.getTypeHandler(type, jdbcType);
/*      */       } 
/*      */     } else {
/*      */       try {
/* 1244 */         Class javaClass = Resources.classForName(javaType);
/* 1245 */         handler = TypeHandlerFactory.getTypeHandler(javaClass, jdbcType);
/* 1246 */       } catch (Exception e) {
/* 1247 */         throw new SqlMapException("Error.  Could not set TypeHandler.  Cause: " + e, e);
/*      */       } 
/*      */     } 
/*      */     
/* 1251 */     return handler;
/*      */   }
/*      */   
/*      */   private String resolveAlias(String string) {
/* 1255 */     String newString = null;
/* 1256 */     if (this.typeAliases.containsKey(string)) {
/* 1257 */       newString = (String)this.typeAliases.get(string);
/*      */     }
/* 1259 */     if (newString != null) {
/* 1260 */       string = newString;
/*      */     }
/* 1262 */     return string;
/*      */   }
/*      */   
/*      */   private void parseTypeAliasNode(Node child) {
/* 1266 */     Properties prop = parseAttributes(child);
/* 1267 */     String alias = prop.getProperty("alias");
/* 1268 */     String type = prop.getProperty("type");
/* 1269 */     putTypeAlias(alias, type);
/*      */   }
/*      */   
/*      */   private void putTypeAlias(String alias, String value) {
/* 1273 */     if (this.typeAliases.containsKey(alias)) {
/* 1274 */       throw new SqlMapException("Error in XmlSqlMapClientBuilder.  Alias name conflict occurred.  The alias '" + alias + "' is already mapped to the value '" + this.typeAliases.get(alias) + "'.");
/*      */     }
/* 1276 */     this.typeAliases.put(alias, value);
/*      */   }
/*      */   
/*      */   private void addNameValuePairProperty(Node child, Properties modelProperties) {
/* 1280 */     Properties prop = parseAttributes(child);
/* 1281 */     String name = prop.getProperty("name");
/* 1282 */     String value = prop.getProperty("value");
/* 1283 */     modelProperties.setProperty(name, value);
/*      */   }
/*      */   
/*      */   private Properties parseAttributes(Node n) {
/* 1287 */     Properties attributes = new Properties();
/* 1288 */     NamedNodeMap attributeNodes = n.getAttributes();
/* 1289 */     for (int i = 0; i < attributeNodes.getLength(); i++) {
/* 1290 */       Node attribute = attributeNodes.item(i);
/* 1291 */       String value = parsePropertyTokens(attribute.getNodeValue());
/* 1292 */       attributes.put(attribute.getNodeName(), value);
/*      */     } 
/* 1294 */     return attributes;
/*      */   }
/*      */   
/*      */   private String parsePropertyTokens(String string) {
/* 1298 */     String OPEN = "${";
/* 1299 */     String CLOSE = "}";
/*      */     
/* 1301 */     Properties props = this.globalProps;
/*      */     
/* 1303 */     String newString = string;
/* 1304 */     if (newString != null && props != null) {
/* 1305 */       int start = newString.indexOf("${");
/* 1306 */       int end = newString.indexOf("}");
/*      */       
/* 1308 */       while (start > -1 && end > start) {
/* 1309 */         String prepend = newString.substring(0, start);
/* 1310 */         String append = newString.substring(end + "}".length());
/* 1311 */         String propName = newString.substring(start + "${".length(), end);
/* 1312 */         String propValue = props.getProperty(propName);
/* 1313 */         if (propValue == null) {
/* 1314 */           newString = prepend + propName + append;
/*      */         } else {
/* 1316 */           newString = prepend + propValue + append;
/*      */         } 
/* 1318 */         start = newString.indexOf("${");
/* 1319 */         end = newString.indexOf("}");
/*      */       } 
/*      */     } 
/* 1322 */     return newString;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static class SimpleErrorHandler
/*      */     implements ErrorHandler
/*      */   {
/*      */     private PrintWriter out;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     SimpleErrorHandler(PrintWriter out) {
/* 1339 */       this.out = out;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private String getParseExceptionInfo(SAXParseException spe) {
/* 1346 */       String systemId = spe.getSystemId();
/* 1347 */       if (systemId == null) {
/* 1348 */         systemId = "null";
/*      */       }
/* 1350 */       String info = "URI=" + systemId + " Line=" + spe.getLineNumber() + ": " + spe.getMessage();
/*      */ 
/*      */       
/* 1353 */       return info;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void warning(SAXParseException spe) throws SAXException {
/* 1360 */       this.out.println("Warning: " + getParseExceptionInfo(spe));
/*      */     }
/*      */     
/*      */     public void error(SAXParseException spe) throws SAXException {
/* 1364 */       String message = "Error: " + getParseExceptionInfo(spe);
/* 1365 */       throw new SAXException(message);
/*      */     }
/*      */     
/*      */     public void fatalError(SAXParseException spe) throws SAXException {
/* 1369 */       String message = "Fatal Error: " + getParseExceptionInfo(spe);
/* 1370 */       throw new SAXException(message);
/*      */     }
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/builder/xml/XmlSqlMapClientBuilder.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */