/*    */ package com.ibatis.common.minixml;
/*    */ 
/*    */ import com.ibatis.common.exception.NestedRuntimeException;
/*    */ import com.ibatis.common.io.ReaderInputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.Reader;
/*    */ import java.io.StringReader;
/*    */ import javax.xml.parsers.ParserConfigurationException;
/*    */ import javax.xml.parsers.SAXParser;
/*    */ import javax.xml.parsers.SAXParserFactory;
/*    */ import org.xml.sax.Attributes;
/*    */ import org.xml.sax.SAXException;
/*    */ import org.xml.sax.SAXParseException;
/*    */ import org.xml.sax.helpers.DefaultHandler;
/*    */ 
/*    */ public class MiniParser
/*    */   extends DefaultHandler {
/*    */   private MiniDom dom;
/*    */   private MiniElement currentElement;
/*    */   
/*    */   public MiniParser(String string) {
/*    */     try {
/* 24 */       StringReader reader = new StringReader(string);
/* 25 */       parse(reader);
/* 26 */     } catch (Exception e) {
/* 27 */       throw new NestedRuntimeException("XmlDataExchange error parsing XML.  Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public MiniParser(Reader reader) {
/*    */     try {
/* 33 */       parse(reader);
/* 34 */     } catch (Exception e) {
/* 35 */       throw new NestedRuntimeException("XmlDataExchange error parsing XML.  Cause: " + e, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public MiniDom getDom() {
/* 40 */     return this.dom;
/*    */   }
/*    */   
/*    */   public void startDocument() {
/* 44 */     this.dom = new MiniDom();
/*    */   }
/*    */ 
/*    */   
/*    */   public void endDocument() {}
/*    */   
/*    */   public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
/* 51 */     MiniElement element = new MiniElement(qName);
/* 52 */     if (attributes != null) {
/* 53 */       for (int i = 0, n = attributes.getLength(); i < n; i++) {
/* 54 */         element.addAttribute(new MiniAttribute(attributes.getQName(i), attributes.getValue(i)));
/*    */       }
/*    */     }
/* 57 */     if (this.currentElement == null && this.dom.getRootElement() == null) {
/* 58 */       this.dom.setRootElement(element);
/*    */     } else {
/* 60 */       this.currentElement.addElement(element);
/*    */     } 
/* 62 */     this.currentElement = element;
/*    */   }
/*    */   
/*    */   public void endElement(String uri, String localName, String qName) throws SAXException {
/* 66 */     if (this.currentElement != null && this.currentElement != this.dom.getRootElement()) {
/* 67 */       this.currentElement = this.currentElement.getParent();
/*    */     }
/*    */   }
/*    */   
/*    */   public void characters(char[] ch, int start, int length) {
/* 72 */     if (this.currentElement != null) {
/*    */       StringBuffer buffer;
/* 74 */       String current = this.currentElement.getBodyContent();
/* 75 */       if (current == null) {
/* 76 */         buffer = new StringBuffer();
/*    */       } else {
/* 78 */         buffer = new StringBuffer(current);
/*    */       } 
/* 80 */       buffer.append(ch, start, length);
/* 81 */       this.currentElement.setBodyContent(buffer.toString());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void fatalError(SAXParseException e) throws SAXException {
/* 88 */     throw new NestedRuntimeException("MiniXmlParser error parsing XML.  Cause: " + e, e);
/*    */   }
/*    */   
/*    */   private void parse(Reader reader) throws ParserConfigurationException, SAXException, IOException {
/* 92 */     SAXParserFactory factory = SAXParserFactory.newInstance();
/* 93 */     factory.setValidating(false);
/* 94 */     factory.setNamespaceAware(false);
/* 95 */     SAXParser parser = factory.newSAXParser();
/* 96 */     parser.parse((InputStream)new ReaderInputStream(reader), this);
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/minixml/MiniParser.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */