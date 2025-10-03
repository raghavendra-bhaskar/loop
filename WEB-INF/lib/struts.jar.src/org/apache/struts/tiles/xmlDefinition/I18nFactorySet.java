/*     */ package org.apache.struts.tiles.xmlDefinition;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
/*     */ import javax.servlet.ServletContext;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpSession;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.struts.tiles.DefinitionsFactoryException;
/*     */ import org.apache.struts.tiles.FactoryNotFoundException;
/*     */ import org.xml.sax.SAXException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class I18nFactorySet
/*     */   extends FactorySet
/*     */ {
/* 104 */   protected static Log log = LogFactory.getLog(I18nFactorySet.class);
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String INSTANCES_CONFIG_PARAMETER_NAME = "instances-config";
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String DEFINITIONS_CONFIG_PARAMETER_NAME = "definitions-config";
/*     */ 
/*     */   
/*     */   public static final String PARSER_DETAILS_PARAMETER_NAME = "definitions-parser-details";
/*     */ 
/*     */   
/*     */   public static final String PARSER_VALIDATE_PARAMETER_NAME = "definitions-parser-validate";
/*     */ 
/*     */   
/* 121 */   public static final String[] DEFAULT_DEFINITION_FILENAMES = new String[] { "/WEB-INF/tileDefinitions.xml", "/WEB-INF/componentDefinitions.xml", "/WEB-INF/instanceDefinitions.xml" };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefinitionsFactory defaultFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected transient XmlParser xmlParser;
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isValidatingParser = false;
/*     */ 
/*     */ 
/*     */   
/* 139 */   protected int parserDetailLevel = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int MAX_BUNDLES_SEARCHED = 2;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String FILENAME_EXTENSION = ".xml";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List filenames;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Map loaded;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public I18nFactorySet(ServletContext servletContext, Map properties) throws DefinitionsFactoryException {
/* 173 */     initFactory(servletContext, properties);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initFactory(ServletContext servletContext, Map properties) throws DefinitionsFactoryException {
/* 190 */     String value = (String)properties.get("definitions-parser-validate");
/* 191 */     if (value != null)
/*     */     {
/* 193 */       this.isValidatingParser = Boolean.valueOf(value).booleanValue();
/*     */     }
/* 195 */     value = (String)properties.get("definitions-parser-details");
/* 196 */     if (value != null) {
/*     */       
/*     */       try {
/* 199 */         this.parserDetailLevel = Integer.valueOf(value).intValue();
/*     */       }
/*     */       catch (NumberFormatException ex) {
/*     */         
/* 203 */         log.error("Bad format for parameter 'definitions-parser-details'. Integer expected.");
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 212 */     String filename = (String)properties.get("definitions-config");
/* 213 */     if (filename != null) {
/*     */ 
/*     */       
/*     */       try {
/* 217 */         initFactory(servletContext, filename);
/* 218 */         if (log.isDebugEnabled()) {
/* 219 */           log.debug("Factory initialized from file '" + filename + "'.");
/*     */         }
/*     */       } catch (FileNotFoundException ex) {
/*     */         
/* 223 */         log.error(ex.getMessage() + " : Can't find file '" + filename + "'");
/* 224 */         throw new FactoryNotFoundException(ex.getMessage() + " : Can't find file '" + filename + "'");
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 229 */       for (int i = 0; i < DEFAULT_DEFINITION_FILENAMES.length; i++) {
/*     */         
/* 231 */         filename = DEFAULT_DEFINITION_FILENAMES[i];
/*     */         
/*     */         try {
/* 234 */           initFactory(servletContext, filename);
/* 235 */           if (log.isInfoEnabled())
/*     */           {
/* 237 */             log.info("Factory initialized from file '" + filename + "'.");
/*     */           
/*     */           }
/*     */         }
/* 241 */         catch (FileNotFoundException ex) {}
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFactory(ServletContext servletContext, String proposedFilename) throws DefinitionsFactoryException, FileNotFoundException {
/* 261 */     StringTokenizer tokenizer = new StringTokenizer(proposedFilename, ",");
/* 262 */     this.filenames = new ArrayList(tokenizer.countTokens());
/* 263 */     while (tokenizer.hasMoreTokens())
/*     */     {
/* 265 */       this.filenames.add(tokenizer.nextToken().trim());
/*     */     }
/*     */     
/* 268 */     this.loaded = new HashMap();
/* 269 */     this.defaultFactory = createDefaultFactory(servletContext);
/* 270 */     if (log.isDebugEnabled()) {
/* 271 */       log.debug("default factory:" + this.defaultFactory);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefinitionsFactory getDefaultFactory() {
/* 280 */     return this.defaultFactory;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefinitionsFactory createDefaultFactory(ServletContext servletContext) throws DefinitionsFactoryException, FileNotFoundException {
/* 295 */     XmlDefinitionsSet rootXmlConfig = parseXmlFiles(servletContext, "", null);
/* 296 */     if (rootXmlConfig == null) {
/* 297 */       throw new FileNotFoundException();
/*     */     }
/* 299 */     rootXmlConfig.resolveInheritances();
/*     */     
/* 301 */     if (log.isDebugEnabled()) {
/* 302 */       log.debug(rootXmlConfig);
/*     */     }
/* 304 */     DefinitionsFactory factory = new DefinitionsFactory(rootXmlConfig);
/* 305 */     if (log.isDebugEnabled()) {
/* 306 */       log.debug("factory loaded : " + factory);
/*     */     }
/* 308 */     return factory;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Object getDefinitionsFactoryKey(String name, ServletRequest request, ServletContext servletContext) {
/* 320 */     Locale locale = null;
/*     */     
/*     */     try {
/* 323 */       HttpSession session = ((HttpServletRequest)request).getSession(false);
/* 324 */       if (session != null) {
/* 325 */         locale = (Locale)session.getAttribute("org.apache.struts.action.LOCALE");
/*     */       }
/*     */     } catch (ClassCastException ex) {
/*     */       
/* 329 */       log.error("I18nFactorySet.getDefinitionsFactoryKey");
/* 330 */       ex.printStackTrace();
/*     */     } 
/*     */     
/* 333 */     return locale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefinitionsFactory createFactory(Object key, ServletRequest request, ServletContext servletContext) throws DefinitionsFactoryException {
/* 348 */     if (key == null) {
/* 349 */       return getDefaultFactory();
/*     */     }
/*     */ 
/*     */     
/* 353 */     List possiblePostfixes = calculatePostixes("", (Locale)key);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 359 */     XmlDefinitionsSet lastXmlFile = null;
/* 360 */     DefinitionsFactory factory = null;
/* 361 */     String curPostfix = null;
/*     */     
/*     */     int i;
/* 364 */     for (i = possiblePostfixes.size() - 1; i >= 0; i--) {
/*     */       
/* 366 */       curPostfix = possiblePostfixes.get(i);
/*     */       
/* 368 */       factory = (DefinitionsFactory)this.loaded.get(curPostfix);
/* 369 */       if (factory != null)
/*     */       {
/* 371 */         return factory;
/*     */       }
/*     */       
/* 374 */       lastXmlFile = parseXmlFiles(servletContext, curPostfix, null);
/* 375 */       if (lastXmlFile != null) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 381 */     if (lastXmlFile == null)
/*     */     {
/* 383 */       return getDefaultFactory();
/*     */     }
/*     */ 
/*     */     
/* 387 */     String lastPostfix = curPostfix;
/* 388 */     XmlDefinitionsSet rootXmlConfig = parseXmlFiles(servletContext, "", null);
/* 389 */     for (int j = 0; j < i; j++) {
/*     */       
/* 391 */       curPostfix = possiblePostfixes.get(j);
/* 392 */       parseXmlFiles(servletContext, curPostfix, rootXmlConfig);
/*     */     } 
/*     */     
/* 395 */     rootXmlConfig.extend(lastXmlFile);
/* 396 */     rootXmlConfig.resolveInheritances();
/*     */     
/* 398 */     factory = new DefinitionsFactory(rootXmlConfig);
/* 399 */     this.loaded.put(lastPostfix, factory);
/*     */     
/* 401 */     if (log.isDebugEnabled()) {
/* 402 */       log.debug("factory loaded : " + factory);
/*     */     }
/* 404 */     return factory;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static List calculatePostixes(String baseName, Locale locale) {
/* 415 */     List result = new ArrayList(2);
/* 416 */     String language = locale.getLanguage();
/* 417 */     int languageLength = language.length();
/* 418 */     String country = locale.getCountry();
/* 419 */     int countryLength = country.length();
/* 420 */     String variant = locale.getVariant();
/* 421 */     int variantLength = variant.length();
/*     */     
/* 423 */     if (languageLength + countryLength + variantLength == 0)
/*     */     {
/* 425 */       return result;
/*     */     }
/* 427 */     StringBuffer temp = new StringBuffer(baseName);
/* 428 */     temp.append('_');
/* 429 */     temp.append(language);
/*     */     
/* 431 */     if (languageLength > 0) {
/* 432 */       result.add(temp.toString());
/*     */     }
/* 434 */     if (countryLength + variantLength == 0) {
/* 435 */       return result;
/*     */     }
/* 437 */     temp.append('_');
/* 438 */     temp.append(country);
/*     */     
/* 440 */     if (countryLength > 0) {
/* 441 */       result.add(temp.toString());
/*     */     }
/* 443 */     if (variantLength == 0) {
/* 444 */       return result;
/*     */     }
/* 446 */     temp.append('_');
/* 447 */     temp.append(variant);
/* 448 */     result.add(temp.toString());
/* 449 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private XmlDefinitionsSet parseXmlFiles(ServletContext servletContext, String postfix, XmlDefinitionsSet xmlDefinitions) throws DefinitionsFactoryException {
/* 471 */     if (postfix != null && postfix.length() == 0) {
/* 472 */       postfix = null;
/*     */     }
/*     */     
/* 475 */     Iterator i = this.filenames.iterator();
/* 476 */     while (i.hasNext()) {
/*     */       
/* 478 */       String filename = concatPostfix(i.next(), postfix);
/* 479 */       xmlDefinitions = parseXmlFile(servletContext, filename, xmlDefinitions);
/*     */     } 
/* 481 */     return xmlDefinitions;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private XmlDefinitionsSet parseXmlFile(ServletContext servletContext, String filename, XmlDefinitionsSet xmlDefinitions) throws DefinitionsFactoryException {
/*     */     try {
/* 501 */       InputStream input = servletContext.getResourceAsStream(filename);
/*     */ 
/*     */ 
/*     */       
/* 505 */       if (null == input) {
/*     */         
/*     */         try {
/*     */           
/* 509 */           input = new FileInputStream(servletContext.getRealPath(filename));
/*     */         
/*     */         }
/* 512 */         catch (Exception e) {}
/*     */       }
/*     */ 
/*     */       
/* 516 */       if (input == null) {
/*     */         
/* 518 */         if (log.isDebugEnabled())
/* 519 */           log.debug("Can't open file '" + filename + "'"); 
/* 520 */         return xmlDefinitions;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 530 */       this.xmlParser = new XmlParser();
/* 531 */       this.xmlParser.setValidating(this.isValidatingParser);
/* 532 */       this.xmlParser.setDetailLevel(this.parserDetailLevel);
/*     */ 
/*     */       
/* 535 */       if (xmlDefinitions == null)
/*     */       {
/*     */ 
/*     */         
/* 539 */         xmlDefinitions = new XmlDefinitionsSet();
/*     */       }
/*     */       
/* 542 */       this.xmlParser.parse(input, xmlDefinitions);
/*     */     }
/*     */     catch (SAXException ex) {
/*     */       
/* 546 */       if (log.isDebugEnabled()) {
/*     */         
/* 548 */         log.debug("Error while parsing file '" + filename + "'.");
/* 549 */         ex.printStackTrace();
/*     */       } 
/* 551 */       throw new DefinitionsFactoryException("Error while parsing file '" + filename + "'. " + ex.getMessage(), ex);
/*     */     }
/*     */     catch (IOException ex) {
/*     */       
/* 555 */       throw new DefinitionsFactoryException("IO Error while parsing file '" + filename + "'. " + ex.getMessage(), ex);
/*     */     } 
/*     */     
/* 558 */     return xmlDefinitions;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String concatPostfix(String name, String postfix) {
/* 571 */     if (postfix == null) {
/* 572 */       return name;
/*     */     }
/*     */ 
/*     */     
/* 576 */     int dotIndex = name.lastIndexOf(".");
/* 577 */     int lastNameStart = name.lastIndexOf(File.pathSeparator);
/* 578 */     if (dotIndex < 1 || dotIndex < lastNameStart) {
/* 579 */       return name + postfix;
/*     */     }
/* 581 */     String ext = name.substring(dotIndex);
/* 582 */     name = name.substring(0, dotIndex);
/* 583 */     return name + postfix + ext;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 592 */     StringBuffer buff = new StringBuffer("I18nFactorySet : \n");
/* 593 */     buff.append("--- default factory ---\n");
/* 594 */     buff.append(this.defaultFactory.toString());
/* 595 */     buff.append("\n--- other factories ---\n");
/* 596 */     Iterator i = this.factories.values().iterator();
/* 597 */     while (i.hasNext())
/*     */     {
/* 599 */       buff.append(i.next().toString()).append("---------- \n");
/*     */     }
/* 601 */     return buff.toString();
/*     */   }
/*     */   
/*     */   public I18nFactorySet() {}
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/xmlDefinition/I18nFactorySet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */