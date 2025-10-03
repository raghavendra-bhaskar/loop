/*     */ package org.apache.struts.config;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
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
/*     */ public class DataSourceConfig
/*     */   implements Serializable
/*     */ {
/*     */   protected boolean configured = false;
/* 107 */   protected String key = "org.apache.struts.action.DATA_SOURCE";
/*     */   
/*     */   public String getKey() {
/* 110 */     return this.key;
/*     */   }
/*     */   
/*     */   public void setKey(String key) {
/* 114 */     if (this.configured) {
/* 115 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 117 */     this.key = key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 124 */   protected HashMap properties = new HashMap();
/*     */   
/*     */   public Map getProperties() {
/* 127 */     return this.properties;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 135 */   protected String type = "org.apache.struts.util.GenericDataSource";
/*     */   
/*     */   public String getType() {
/* 138 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 142 */     if (this.configured) {
/* 143 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 145 */     this.type = type;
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
/*     */   public void addProperty(String name, String value) {
/* 160 */     if (this.configured) {
/* 161 */       throw new IllegalStateException("Configuration is frozen");
/*     */     }
/* 163 */     this.properties.put(name, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void freeze() {
/* 173 */     this.configured = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 183 */     StringBuffer sb = new StringBuffer("DataSourceConfig[");
/* 184 */     sb.append("key=");
/* 185 */     sb.append(this.key);
/* 186 */     sb.append(",type=");
/* 187 */     sb.append(this.type);
/* 188 */     Iterator names = this.properties.keySet().iterator();
/* 189 */     while (names.hasNext()) {
/* 190 */       String name = names.next();
/* 191 */       String value = (String)this.properties.get(name);
/* 192 */       sb.append(',');
/* 193 */       sb.append(name);
/* 194 */       sb.append('=');
/* 195 */       sb.append(value);
/*     */     } 
/* 197 */     sb.append("]");
/* 198 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/DataSourceConfig.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */