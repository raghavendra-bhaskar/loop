/*     */ package org.apache.commons.lang;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CharSetUtils
/*     */ {
/*     */   public static CharSet evaluateSet(String[] set) {
/*  90 */     return new CharSet(set);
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
/*     */   public static String squeeze(String str, String set) {
/* 103 */     String[] strs = new String[1];
/* 104 */     strs[0] = set;
/* 105 */     return squeeze(str, strs);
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
/*     */   public static String squeeze(String str, String[] set) {
/* 119 */     CharSet chars = evaluateSet(set);
/* 120 */     StringBuffer buffer = new StringBuffer(str.length());
/* 121 */     char[] chrs = str.toCharArray();
/* 122 */     int sz = chrs.length;
/* 123 */     char lastChar = ' ';
/* 124 */     char ch = ' ';
/* 125 */     for (int i = 0; i < sz; i++) {
/* 126 */       ch = chrs[i];
/* 127 */       if (!chars.contains(ch) || 
/* 128 */         ch != lastChar || i == 0) {
/*     */ 
/*     */ 
/*     */         
/* 132 */         buffer.append(ch);
/* 133 */         lastChar = ch;
/*     */       } 
/* 135 */     }  return buffer.toString();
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
/*     */   public static int count(String str, String set) {
/* 147 */     String[] strs = new String[1];
/* 148 */     strs[0] = set;
/* 149 */     return count(str, strs);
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
/*     */   public static int count(String str, String[] set) {
/* 161 */     CharSet chars = evaluateSet(set);
/* 162 */     int count = 0;
/* 163 */     char[] chrs = str.toCharArray();
/* 164 */     int sz = chrs.length;
/* 165 */     for (int i = 0; i < sz; i++) {
/* 166 */       if (chars.contains(chrs[i])) {
/* 167 */         count++;
/*     */       }
/*     */     } 
/* 170 */     return count;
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
/*     */   public static String delete(String str, String set) {
/* 182 */     String[] strs = new String[1];
/* 183 */     strs[0] = set;
/* 184 */     return delete(str, strs);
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
/*     */   public static String delete(String str, String[] set) {
/* 197 */     CharSet chars = evaluateSet(set);
/* 198 */     StringBuffer buffer = new StringBuffer(str.length());
/* 199 */     char[] chrs = str.toCharArray();
/* 200 */     int sz = chrs.length;
/* 201 */     for (int i = 0; i < sz; i++) {
/* 202 */       if (!chars.contains(chrs[i])) {
/* 203 */         buffer.append(chrs[i]);
/*     */       }
/*     */     } 
/* 206 */     return buffer.toString();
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
/*     */   public static String translate(String target, String repl, String with) {
/* 222 */     StringBuffer buffer = new StringBuffer(target.length());
/* 223 */     char[] chrs = target.toCharArray();
/* 224 */     char[] withChrs = with.toCharArray();
/* 225 */     int sz = chrs.length;
/* 226 */     int withMax = with.length() - 1;
/* 227 */     for (int i = 0; i < sz; i++) {
/* 228 */       int idx = repl.indexOf(chrs[i]);
/* 229 */       if (idx != -1) {
/* 230 */         if (idx > withMax) {
/* 231 */           idx = withMax;
/*     */         }
/* 233 */         buffer.append(withChrs[idx]);
/*     */       } else {
/* 235 */         buffer.append(chrs[i]);
/*     */       } 
/*     */     } 
/* 238 */     return buffer.toString();
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/CharSetUtils.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */