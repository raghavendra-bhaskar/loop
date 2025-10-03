/*     */ package com.ibatis.common.resources;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.net.URL;
/*     */ import java.net.URLConnection;
/*     */ import java.util.Properties;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Resources
/*     */ {
/*     */   private static ClassLoader defaultClassLoader;
/*     */   
/*     */   public static ClassLoader getDefaultClassLoader() {
/*  24 */     return defaultClassLoader;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setDefaultClassLoader(ClassLoader defaultClassLoader) {
/*  31 */     Resources.defaultClassLoader = defaultClassLoader;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static URL getResourceURL(String resource) throws IOException {
/*  42 */     return getResourceURL(getClassLoader(), resource);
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
/*     */   public static URL getResourceURL(ClassLoader loader, String resource) throws IOException {
/*  54 */     URL url = null;
/*  55 */     if (loader != null) url = loader.getResource(resource); 
/*  56 */     if (url == null) url = ClassLoader.getSystemResource(resource); 
/*  57 */     if (url == null) throw new IOException("Could not find resource " + resource); 
/*  58 */     return url;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static InputStream getResourceAsStream(String resource) throws IOException {
/*  69 */     return getResourceAsStream(getClassLoader(), resource);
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
/*     */   public static InputStream getResourceAsStream(ClassLoader loader, String resource) throws IOException {
/*  81 */     InputStream in = null;
/*  82 */     if (loader != null) in = loader.getResourceAsStream(resource); 
/*  83 */     if (in == null) in = ClassLoader.getSystemResourceAsStream(resource); 
/*  84 */     if (in == null) throw new IOException("Could not find resource " + resource); 
/*  85 */     return in;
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
/*     */   public static Properties getResourceAsProperties(String resource) throws IOException {
/*  97 */     Properties props = new Properties();
/*  98 */     InputStream in = null;
/*  99 */     String propfile = resource;
/* 100 */     in = getResourceAsStream(propfile);
/* 101 */     props.load(in);
/* 102 */     in.close();
/* 103 */     return props;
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
/*     */   public static Properties getResourceAsProperties(ClassLoader loader, String resource) throws IOException {
/* 116 */     Properties props = new Properties();
/* 117 */     InputStream in = null;
/* 118 */     String propfile = resource;
/* 119 */     in = getResourceAsStream(loader, propfile);
/* 120 */     props.load(in);
/* 121 */     in.close();
/* 122 */     return props;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Reader getResourceAsReader(String resource) throws IOException {
/* 133 */     return new InputStreamReader(getResourceAsStream(resource));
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
/*     */   public static Reader getResourceAsReader(ClassLoader loader, String resource) throws IOException {
/* 145 */     return new InputStreamReader(getResourceAsStream(loader, resource));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static File getResourceAsFile(String resource) throws IOException {
/* 156 */     return new File(getResourceURL(resource).getFile());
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
/*     */   public static File getResourceAsFile(ClassLoader loader, String resource) throws IOException {
/* 168 */     return new File(getResourceURL(loader, resource).getFile());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static InputStream getUrlAsStream(String urlString) throws IOException {
/* 177 */     URL url = new URL(urlString);
/* 178 */     URLConnection conn = url.openConnection();
/* 179 */     return conn.getInputStream();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Reader getUrlAsReader(String urlString) throws IOException {
/* 188 */     return new InputStreamReader(getUrlAsStream(urlString));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Properties getUrlAsProperties(String urlString) throws IOException {
/* 197 */     Properties props = new Properties();
/* 198 */     InputStream in = null;
/* 199 */     String propfile = urlString;
/* 200 */     in = getUrlAsStream(propfile);
/* 201 */     props.load(in);
/* 202 */     in.close();
/* 203 */     return props;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Class classForName(String className) throws ClassNotFoundException {
/* 212 */     Class clazz = null;
/*     */     try {
/* 214 */       clazz = getClassLoader().loadClass(className);
/* 215 */     } catch (Exception e) {}
/*     */ 
/*     */     
/* 218 */     if (clazz == null) {
/* 219 */       clazz = Class.forName(className);
/*     */     }
/* 221 */     return clazz;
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
/*     */   public static Object instantiate(String className) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
/* 233 */     return instantiate(classForName(className));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object instantiate(Class clazz) throws InstantiationException, IllegalAccessException {
/* 244 */     return clazz.newInstance();
/*     */   }
/*     */   
/*     */   private static ClassLoader getClassLoader() {
/* 248 */     if (defaultClassLoader != null) {
/* 249 */       return defaultClassLoader;
/*     */     }
/* 251 */     return Thread.currentThread().getContextClassLoader();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/resources/Resources.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */