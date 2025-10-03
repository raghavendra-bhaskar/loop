/*     */ package com.ibatis.common.beans;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.StringTokenizer;
/*     */ import org.w3c.dom.CharacterData;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.Element;
/*     */ import org.w3c.dom.NamedNodeMap;
/*     */ import org.w3c.dom.Node;
/*     */ import org.w3c.dom.NodeList;
/*     */ import org.w3c.dom.Text;
/*     */ 
/*     */ public class DomProbe extends BaseProbe {
/*     */   public String[] getReadablePropertyNames(Object object) {
/*  18 */     List props = new ArrayList();
/*  19 */     Element e = resolveElement(object);
/*  20 */     NodeList nodes = e.getChildNodes();
/*  21 */     for (int i = 0; i < nodes.getLength(); i++) {
/*  22 */       props.add(nodes.item(i).getNodeName());
/*     */     }
/*  24 */     return props.<String>toArray(new String[props.size()]);
/*     */   }
/*     */   
/*     */   public String[] getWriteablePropertyNames(Object object) {
/*  28 */     List props = new ArrayList();
/*  29 */     Element e = resolveElement(object);
/*  30 */     NodeList nodes = e.getChildNodes();
/*  31 */     for (int i = 0; i < nodes.getLength(); i++) {
/*  32 */       props.add(nodes.item(i).getNodeName());
/*     */     }
/*  34 */     return props.<String>toArray(new String[props.size()]);
/*     */   }
/*     */   
/*     */   public Class getPropertyTypeForSetter(Object object, String name) {
/*  38 */     Element e = findNestedNodeByName(resolveElement(object), name, false);
/*     */     
/*     */     try {
/*  41 */       return Class.forName(e.getAttribute("type"));
/*  42 */     } catch (ClassNotFoundException e1) {
/*  43 */       return Object.class;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Class getPropertyTypeForGetter(Object object, String name) {
/*  48 */     Element e = findNestedNodeByName(resolveElement(object), name, false);
/*     */     
/*     */     try {
/*  51 */       return Class.forName(e.getAttribute("type"));
/*  52 */     } catch (ClassNotFoundException e1) {
/*  53 */       return Object.class;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasWritableProperty(Object object, String propertyName) {
/*  58 */     return (findNestedNodeByName(resolveElement(object), propertyName, false) != null);
/*     */   }
/*     */   
/*     */   public boolean hasReadableProperty(Object object, String propertyName) {
/*  62 */     return (findNestedNodeByName(resolveElement(object), propertyName, false) != null);
/*     */   }
/*     */   
/*     */   public Object getObject(Object object, String name) {
/*  66 */     Object value = null;
/*  67 */     Element element = findNestedNodeByName(resolveElement(object), name, false);
/*  68 */     if (element != null) {
/*  69 */       value = getElementValue(element);
/*     */     }
/*  71 */     return value;
/*     */   }
/*     */   
/*     */   public void setObject(Object object, String name, Object value) {
/*  75 */     Element element = findNestedNodeByName(resolveElement(object), name, true);
/*  76 */     if (element != null) {
/*  77 */       setElementValue(element, value);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void setProperty(Object object, String property, Object value) {
/*  82 */     Element element = findNodeByName(resolveElement(object), property, 0, true);
/*  83 */     if (element != null) {
/*  84 */       setElementValue(element, value);
/*     */     }
/*     */   }
/*     */   
/*     */   protected Object getProperty(Object object, String property) {
/*  89 */     Object value = null;
/*  90 */     Element element = findNodeByName(resolveElement(object), property, 0, false);
/*  91 */     if (element != null) {
/*  92 */       value = getElementValue(element);
/*     */     }
/*  94 */     return value;
/*     */   }
/*     */   
/*     */   private Element resolveElement(Object object) {
/*  98 */     Element element = null;
/*  99 */     if (object instanceof Document) {
/* 100 */       element = (Element)((Document)object).getLastChild();
/* 101 */     } else if (object instanceof Element) {
/* 102 */       element = (Element)object;
/*     */     } else {
/* 104 */       throw new ProbeException("An unknown object type was passed to DomProbe.  Must be a Document.");
/*     */     } 
/* 106 */     return element;
/*     */   }
/*     */   
/*     */   private void setElementValue(Element element, Object value) {
/* 110 */     CharacterData data = null;
/*     */     
/* 112 */     Element prop = element;
/*     */     
/* 114 */     if (value instanceof Collection) {
/* 115 */       Iterator items = ((Collection)value).iterator();
/* 116 */       while (items.hasNext()) {
/* 117 */         Document valdoc = items.next();
/* 118 */         NodeList list = valdoc.getChildNodes();
/* 119 */         for (int i = 0; i < list.getLength(); i++) {
/* 120 */           Node newNode = element.getOwnerDocument().importNode(list.item(i), true);
/* 121 */           element.appendChild(newNode);
/*     */         } 
/*     */       } 
/* 124 */     } else if (value instanceof Document) {
/* 125 */       Document valdoc = (Document)value;
/* 126 */       NodeList list = valdoc.getChildNodes();
/* 127 */       for (int i = 0; i < list.getLength(); i++) {
/* 128 */         Node newNode = element.getOwnerDocument().importNode(list.item(i), true);
/* 129 */         element.appendChild(newNode);
/*     */       } 
/* 131 */     } else if (value instanceof Element) {
/* 132 */       Node newNode = element.getOwnerDocument().importNode((Element)value, true);
/* 133 */       element.appendChild(newNode);
/*     */     } else {
/*     */       
/* 136 */       NodeList texts = prop.getChildNodes();
/* 137 */       if (texts.getLength() == 1) {
/* 138 */         Node child = texts.item(0);
/* 139 */         if (child instanceof CharacterData) {
/*     */           
/* 141 */           data = (CharacterData)child;
/*     */         } else {
/*     */           
/* 144 */           prop.removeChild(child);
/* 145 */           Text text = prop.getOwnerDocument().createTextNode(String.valueOf(value));
/* 146 */           prop.appendChild(text);
/* 147 */           data = text;
/*     */         } 
/* 149 */       } else if (texts.getLength() > 1) {
/*     */         
/* 151 */         for (int i = texts.getLength() - 1; i >= 0; i--) {
/* 152 */           prop.removeChild(texts.item(i));
/*     */         }
/* 154 */         Text text = prop.getOwnerDocument().createTextNode(String.valueOf(value));
/* 155 */         prop.appendChild(text);
/* 156 */         data = text;
/*     */       } else {
/*     */         
/* 159 */         Text text = prop.getOwnerDocument().createTextNode(String.valueOf(value));
/* 160 */         prop.appendChild(text);
/* 161 */         data = text;
/*     */       } 
/* 163 */       data.setData(String.valueOf(value));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Object getElementValue(Element element) {
/* 172 */     StringBuffer value = null;
/*     */     
/* 174 */     Element prop = element;
/*     */     
/* 176 */     if (prop != null) {
/*     */       
/* 178 */       NodeList texts = prop.getChildNodes();
/* 179 */       if (texts.getLength() > 0) {
/* 180 */         value = new StringBuffer();
/* 181 */         for (int i = 0; i < texts.getLength(); i++) {
/* 182 */           Node text = texts.item(i);
/* 183 */           if (text instanceof CharacterData) {
/* 184 */             value.append(((CharacterData)text).getData());
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 193 */     if (value == null) {
/* 194 */       return null;
/*     */     }
/* 196 */     return String.valueOf(value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Element findNestedNodeByName(Element element, String name, boolean create) {
/* 202 */     Element child = element;
/*     */     
/* 204 */     StringTokenizer parser = new StringTokenizer(name, ".", false);
/* 205 */     while (parser.hasMoreTokens()) {
/* 206 */       String childName = parser.nextToken();
/* 207 */       if (childName.indexOf("[") > -1) {
/* 208 */         String propName = childName.substring(0, childName.indexOf("["));
/* 209 */         int i = Integer.parseInt(childName.substring(childName.indexOf("[") + 1, childName.indexOf("]")));
/* 210 */         child = findNodeByName(child, propName, i, create);
/*     */       } else {
/* 212 */         child = findNodeByName(child, childName, 0, create);
/*     */       } 
/* 214 */       if (child == null) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 219 */     return child;
/*     */   }
/*     */   
/*     */   private Element findNodeByName(Element element, String name, int index, boolean create) {
/* 223 */     Element prop = null;
/*     */ 
/*     */     
/* 226 */     NodeList propNodes = element.getElementsByTagName(name);
/* 227 */     if (propNodes.getLength() > index) {
/* 228 */       prop = (Element)propNodes.item(index);
/*     */     }
/* 230 */     else if (create) {
/* 231 */       for (int i = 0; i < index + 1; i++) {
/* 232 */         prop = element.getOwnerDocument().createElement(name);
/* 233 */         element.appendChild(prop);
/*     */       } 
/*     */     } 
/*     */     
/* 237 */     return prop; } public static String nodeToString(Node node, String indent) { NodeList nodes; String name;
/*     */     NamedNodeMap attributes;
/*     */     int i;
/*     */     NodeList children;
/* 241 */     StringWriter stringWriter = new StringWriter();
/* 242 */     PrintWriter printWriter = new PrintWriter(stringWriter);
/*     */     
/* 244 */     switch (node.getNodeType()) {
/*     */       
/*     */       case 9:
/* 247 */         printWriter.println("<xml version=\"1.0\">\n");
/*     */         
/* 249 */         nodes = node.getChildNodes();
/* 250 */         if (nodes != null) {
/* 251 */           for (int j = 0; j < nodes.getLength(); j++) {
/* 252 */             printWriter.print(nodeToString(nodes.item(j), ""));
/*     */           }
/*     */         }
/*     */         break;
/*     */       
/*     */       case 1:
/* 258 */         name = node.getNodeName();
/* 259 */         printWriter.print(indent + "<" + name);
/* 260 */         attributes = node.getAttributes();
/* 261 */         for (i = 0; i < attributes.getLength(); i++) {
/* 262 */           Node current = attributes.item(i);
/* 263 */           printWriter.print(" " + current.getNodeName() + "=\"" + current.getNodeValue() + "\"");
/*     */         } 
/*     */ 
/*     */         
/* 267 */         printWriter.print(">");
/*     */ 
/*     */         
/* 270 */         children = node.getChildNodes();
/* 271 */         if (children != null) {
/* 272 */           for (int j = 0; j < children.getLength(); j++) {
/* 273 */             printWriter.print(nodeToString(children.item(j), indent + indent));
/*     */           }
/*     */         }
/*     */         
/* 277 */         printWriter.print("</" + name + ">");
/*     */         break;
/*     */       
/*     */       case 3:
/* 281 */         printWriter.print(node.getNodeValue());
/*     */         break;
/*     */     } 
/*     */     
/* 285 */     printWriter.flush();
/* 286 */     String result = stringWriter.getBuffer().toString();
/* 287 */     printWriter.close();
/*     */     
/* 289 */     return result; }
/*     */ 
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/DomProbe.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */