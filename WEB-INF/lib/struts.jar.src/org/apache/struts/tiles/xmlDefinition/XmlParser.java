/*     */ package org.apache.struts.tiles.xmlDefinition;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ import org.apache.commons.digester.Digester;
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
/*     */ 
/*     */ public class XmlParser
/*     */ {
/*     */   protected Digester digester;
/*     */   protected boolean validating = false;
/*  92 */   protected String[] registrations = new String[] { "-//Apache Software Foundation//DTD Tiles Configuration//EN", "/org/apache/struts/resources/tiles-config_1_1.dtd", "-//Apache Software Foundation//DTD Components Configuration//EN", "/org/apache/struts/resources/tiles-config.dtd", "-//Apache Software Foundation//DTD Tiles Configuration 1.1//EN", "/org/apache/struts/resources/tiles-config_1_1.dtd" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XmlParser() {
/* 109 */     this.digester = new Digester();
/* 110 */     this.digester.setValidating(this.validating);
/* 111 */     this.digester.setNamespaceAware(true);
/* 112 */     this.digester.setUseContextClassLoader(true);
/*     */     
/* 114 */     for (int i = 0; i < this.registrations.length; i += 2) {
/* 115 */       URL url = getClass().getResource(this.registrations[i + 1]);
/* 116 */       if (url != null)
/*     */       {
/* 118 */         this.digester.register(this.registrations[i], url.toString());
/*     */       }
/*     */     } 
/*     */     
/* 122 */     initDigester(this.digester);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValidating(boolean validating) {
/* 130 */     this.digester.setValidating(validating);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDetailLevel(int detailLevel) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initDigesterForComponentsDefinitionsSyntax(Digester digester) {
/* 150 */     String PACKAGE_NAME = "org.apache.struts.tiles.xmlDefinition";
/* 151 */     String DEFINITION_TAG = "component-definitions/definition";
/* 152 */     String definitionHandlerClass = PACKAGE_NAME + ".XmlDefinition";
/*     */     
/* 154 */     String PUT_TAG = DEFINITION_TAG + "/put";
/* 155 */     String putAttributeHandlerClass = PACKAGE_NAME + ".XmlAttribute";
/*     */     
/* 157 */     String LIST_TAG = DEFINITION_TAG + "/putList";
/* 158 */     String listHandlerClass = PACKAGE_NAME + ".XmlListAttribute";
/*     */     
/* 160 */     String ADD_LIST_ELE_TAG = LIST_TAG + "/add";
/*     */ 
/*     */     
/* 163 */     digester.addObjectCreate(DEFINITION_TAG, definitionHandlerClass);
/* 164 */     digester.addSetProperties(DEFINITION_TAG);
/* 165 */     digester.addSetNext(DEFINITION_TAG, "putDefinition", definitionHandlerClass);
/*     */     
/* 167 */     digester.addObjectCreate(PUT_TAG, putAttributeHandlerClass);
/* 168 */     digester.addSetNext(PUT_TAG, "addAttribute", putAttributeHandlerClass);
/* 169 */     digester.addSetProperties(PUT_TAG);
/* 170 */     digester.addCallMethod(PUT_TAG, "setBody", 0);
/*     */     
/* 172 */     digester.addObjectCreate(LIST_TAG, listHandlerClass);
/* 173 */     digester.addSetProperties(LIST_TAG);
/* 174 */     digester.addSetNext(LIST_TAG, "addAttribute", putAttributeHandlerClass);
/*     */ 
/*     */ 
/*     */     
/* 178 */     digester.addObjectCreate(ADD_LIST_ELE_TAG, putAttributeHandlerClass);
/* 179 */     digester.addSetNext(ADD_LIST_ELE_TAG, "add", putAttributeHandlerClass);
/* 180 */     digester.addSetProperties(ADD_LIST_ELE_TAG);
/* 181 */     digester.addCallMethod(ADD_LIST_ELE_TAG, "setBody", 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initDigesterForTilesDefinitionsSyntax(Digester digester) {
/* 192 */     String PACKAGE_NAME = "org.apache.struts.tiles.xmlDefinition";
/* 193 */     String DEFINITION_TAG = "tiles-definitions/definition";
/* 194 */     String definitionHandlerClass = PACKAGE_NAME + ".XmlDefinition";
/*     */     
/* 196 */     String PUT_TAG = DEFINITION_TAG + "/put";
/* 197 */     String putAttributeHandlerClass = PACKAGE_NAME + ".XmlAttribute";
/*     */ 
/*     */ 
/*     */     
/* 201 */     String LIST_TAG = "putList";
/* 202 */     String DEF_LIST_TAG = DEFINITION_TAG + "/" + LIST_TAG;
/* 203 */     String listHandlerClass = PACKAGE_NAME + ".XmlListAttribute";
/*     */     
/* 205 */     String ADD_LIST_ELE_TAG = "*/" + LIST_TAG + "/add";
/*     */ 
/*     */     
/* 208 */     digester.addObjectCreate(DEFINITION_TAG, definitionHandlerClass);
/* 209 */     digester.addSetProperties(DEFINITION_TAG);
/* 210 */     digester.addSetNext(DEFINITION_TAG, "putDefinition", definitionHandlerClass);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 216 */     digester.addObjectCreate(PUT_TAG, putAttributeHandlerClass);
/* 217 */     digester.addSetNext(PUT_TAG, "addAttribute", putAttributeHandlerClass);
/* 218 */     digester.addSetProperties(PUT_TAG);
/* 219 */     digester.addCallMethod(PUT_TAG, "setBody", 0);
/*     */ 
/*     */     
/* 222 */     digester.addObjectCreate(DEF_LIST_TAG, listHandlerClass);
/* 223 */     digester.addSetProperties(DEF_LIST_TAG);
/* 224 */     digester.addSetNext(DEF_LIST_TAG, "addAttribute", putAttributeHandlerClass);
/*     */ 
/*     */ 
/*     */     
/* 228 */     digester.addObjectCreate(ADD_LIST_ELE_TAG, putAttributeHandlerClass);
/* 229 */     digester.addSetNext(ADD_LIST_ELE_TAG, "add", putAttributeHandlerClass);
/* 230 */     digester.addSetProperties(ADD_LIST_ELE_TAG);
/* 231 */     digester.addCallMethod(ADD_LIST_ELE_TAG, "setBody", 0);
/*     */ 
/*     */ 
/*     */     
/* 235 */     String NESTED_LIST = "*/" + LIST_TAG + "/" + LIST_TAG;
/* 236 */     digester.addObjectCreate(NESTED_LIST, listHandlerClass);
/* 237 */     digester.addSetProperties(NESTED_LIST);
/* 238 */     digester.addSetNext(NESTED_LIST, "add", putAttributeHandlerClass);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 245 */     String ADD_WILDCARD = "*/item";
/* 246 */     String menuItemDefaultClass = "org.apache.struts.tiles.beans.SimpleMenuItem";
/* 247 */     digester.addObjectCreate(ADD_WILDCARD, menuItemDefaultClass, "classtype");
/* 248 */     digester.addSetNext(ADD_WILDCARD, "add", "java.lang.Object");
/* 249 */     digester.addSetProperties(ADD_WILDCARD);
/*     */ 
/*     */     
/* 252 */     String BEAN_TAG = "*/bean";
/* 253 */     String beanDefaultClass = "org.apache.struts.tiles.beans.SimpleMenuItem";
/* 254 */     digester.addObjectCreate(BEAN_TAG, beanDefaultClass, "classtype");
/* 255 */     digester.addSetNext(BEAN_TAG, "add", "java.lang.Object");
/* 256 */     digester.addSetProperties(BEAN_TAG);
/*     */ 
/*     */     
/* 259 */     digester.addSetProperty(BEAN_TAG + "/set-property", "property", "value");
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
/*     */   private void initDigesterForInstancesSyntax(Digester digester) {
/* 271 */     String PACKAGE_NAME = "org.apache.struts.tiles.xmlDefinition";
/* 272 */     String INSTANCE_TAG = "component-instances/instance";
/* 273 */     String instanceHandlerClass = PACKAGE_NAME + ".XmlDefinition";
/*     */     
/* 275 */     String PUT_TAG = INSTANCE_TAG + "/put";
/* 276 */     String PUTATTRIBUTE_TAG = INSTANCE_TAG + "/putAttribute";
/* 277 */     String putAttributeHandlerClass = PACKAGE_NAME + ".XmlAttribute";
/*     */     
/* 279 */     String LIST_TAG = INSTANCE_TAG + "/putList";
/* 280 */     String listHandlerClass = PACKAGE_NAME + ".XmlListAttribute";
/*     */     
/* 282 */     String ADD_LIST_ELE_TAG = LIST_TAG + "/add";
/*     */ 
/*     */     
/* 285 */     digester.addObjectCreate(INSTANCE_TAG, instanceHandlerClass);
/* 286 */     digester.addSetProperties(INSTANCE_TAG);
/* 287 */     digester.addSetNext(INSTANCE_TAG, "putDefinition", instanceHandlerClass);
/*     */     
/* 289 */     digester.addObjectCreate(PUTATTRIBUTE_TAG, putAttributeHandlerClass);
/* 290 */     digester.addSetProperties(PUTATTRIBUTE_TAG);
/* 291 */     digester.addSetNext(PUTATTRIBUTE_TAG, "addAttribute", putAttributeHandlerClass);
/*     */     
/* 293 */     digester.addObjectCreate(PUT_TAG, putAttributeHandlerClass);
/* 294 */     digester.addSetProperties(PUT_TAG);
/* 295 */     digester.addSetNext(PUT_TAG, "addAttribute", putAttributeHandlerClass);
/*     */     
/* 297 */     digester.addObjectCreate(LIST_TAG, listHandlerClass);
/* 298 */     digester.addSetProperties(LIST_TAG);
/* 299 */     digester.addSetNext(LIST_TAG, "addAttribute", putAttributeHandlerClass);
/*     */ 
/*     */ 
/*     */     
/* 303 */     digester.addObjectCreate(ADD_LIST_ELE_TAG, putAttributeHandlerClass);
/* 304 */     digester.addSetProperties(ADD_LIST_ELE_TAG);
/* 305 */     digester.addSetNext(ADD_LIST_ELE_TAG, "add", putAttributeHandlerClass);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDigester(Digester digester) {
/* 314 */     initDigesterForTilesDefinitionsSyntax(digester);
/* 315 */     initDigesterForComponentsDefinitionsSyntax(digester);
/* 316 */     initDigesterForInstancesSyntax(digester);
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
/*     */   public void parse(InputStream in, XmlDefinitionsSet definitions) throws IOException, SAXException {
/*     */     try {
/* 332 */       this.digester.push(definitions);
/*     */       
/* 334 */       this.digester.parse(in);
/* 335 */       in.close();
/*     */     
/*     */     }
/*     */     catch (SAXException e) {
/*     */       
/* 340 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) {
/* 351 */     String filename = "E:/programs/jakarta-tomcat-4.0.3/webapps/wtiles-struts/WEB-INF/tiles-examples-defs.xml";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 357 */     if (args.length > 1)
/*     */     {
/* 359 */       filename = args[1];
/*     */     }
/*     */     
/* 362 */     System.out.println("Read file '" + filename + "'");
/*     */     
/* 364 */     InputStream input = null;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 369 */       input = new BufferedInputStream(new FileInputStream(filename));
/*     */ 
/*     */     
/*     */     }
/*     */     catch (IOException ex) {
/*     */ 
/*     */       
/* 376 */       System.out.println("can't open file '" + filename + "' : " + ex.getMessage());
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 381 */       XmlParser parser = new XmlParser();
/* 382 */       parser.setValidating(true);
/* 383 */       parser.setDetailLevel(2);
/* 384 */       XmlDefinitionsSet definitions = new XmlDefinitionsSet();
/* 385 */       System.out.println("  Parse file");
/* 386 */       parser.parse(input, definitions);
/*     */ 
/*     */       
/* 389 */       System.out.println("  done.");
/* 390 */       System.out.println("  Result : " + definitions.toString());
/*     */     }
/*     */     catch (Exception ex) {
/*     */       
/* 394 */       System.out.println("Error during parsing '" + filename + "' : " + ex.getMessage());
/* 395 */       ex.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/xmlDefinition/XmlParser.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */