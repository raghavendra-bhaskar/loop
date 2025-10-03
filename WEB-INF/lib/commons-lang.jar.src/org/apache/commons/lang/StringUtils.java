/*      */ package org.apache.commons.lang;
/*      */ 
/*      */ import java.util.Iterator;
/*      */ import java.util.StringTokenizer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class StringUtils
/*      */ {
/*      */   public static String clean(String str) {
/*  101 */     return (str == null) ? "" : str.trim();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String trim(String str) {
/*  113 */     return (str == null) ? null : str.trim();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String deleteSpaces(String str) {
/*  126 */     return CharSetUtils.delete(str, " \t\r\n\b");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String deleteWhitespace(String str) {
/*  138 */     StringBuffer buffer = new StringBuffer();
/*  139 */     int sz = str.length();
/*  140 */     for (int i = 0; i < sz; i++) {
/*  141 */       if (!Character.isWhitespace(str.charAt(i))) {
/*  142 */         buffer.append(str.charAt(i));
/*      */       }
/*      */     } 
/*  145 */     return buffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isNotEmpty(String str) {
/*  155 */     return (str != null && str.length() > 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isEmpty(String str) {
/*  165 */     return (str == null || str.trim().length() == 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean equals(String str1, String str2) {
/*  182 */     return (str1 == null) ? ((str2 == null)) : str1.equals(str2);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean equalsIgnoreCase(String str1, String str2) {
/*  195 */     return (str1 == null) ? ((str2 == null)) : str1.equalsIgnoreCase(str2);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int indexOfAny(String str, String[] searchStrs) {
/*  208 */     if (str == null || searchStrs == null) {
/*  209 */       return -1;
/*      */     }
/*  211 */     int sz = searchStrs.length;
/*      */ 
/*      */     
/*  214 */     int ret = Integer.MAX_VALUE;
/*      */     
/*  216 */     int tmp = 0;
/*  217 */     for (int i = 0; i < sz; i++) {
/*  218 */       tmp = str.indexOf(searchStrs[i]);
/*  219 */       if (tmp != -1)
/*      */       {
/*      */ 
/*      */         
/*  223 */         if (tmp < ret) {
/*  224 */           ret = tmp;
/*      */         }
/*      */       }
/*      */     } 
/*  228 */     return (ret == Integer.MAX_VALUE) ? -1 : ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int lastIndexOfAny(String str, String[] searchStrs) {
/*  241 */     if (str == null || searchStrs == null) {
/*  242 */       return -1;
/*      */     }
/*  244 */     int sz = searchStrs.length;
/*  245 */     int ret = -1;
/*  246 */     int tmp = 0;
/*  247 */     for (int i = 0; i < sz; i++) {
/*  248 */       tmp = str.lastIndexOf(searchStrs[i]);
/*  249 */       if (tmp > ret) {
/*  250 */         ret = tmp;
/*      */       }
/*      */     } 
/*  253 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String substring(String str, int start) {
/*  270 */     if (str == null) {
/*  271 */       return null;
/*      */     }
/*      */ 
/*      */     
/*  275 */     if (start < 0) {
/*  276 */       start = str.length() + start;
/*      */     }
/*      */     
/*  279 */     if (start < 0) {
/*  280 */       start = 0;
/*      */     }
/*  282 */     if (start > str.length()) {
/*  283 */       return "";
/*      */     }
/*      */     
/*  286 */     return str.substring(start);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String substring(String str, int start, int end) {
/*  302 */     if (str == null) {
/*  303 */       return null;
/*      */     }
/*      */ 
/*      */     
/*  307 */     if (end < 0) {
/*  308 */       end = str.length() + end;
/*      */     }
/*  310 */     if (start < 0) {
/*  311 */       start = str.length() + start;
/*      */     }
/*      */ 
/*      */     
/*  315 */     if (end > str.length())
/*      */     {
/*  317 */       end = str.length();
/*      */     }
/*      */ 
/*      */     
/*  321 */     if (start > end) {
/*  322 */       return "";
/*      */     }
/*      */     
/*  325 */     if (start < 0) {
/*  326 */       start = 0;
/*      */     }
/*  328 */     if (end < 0) {
/*  329 */       end = 0;
/*      */     }
/*      */     
/*  332 */     return str.substring(start, end);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String left(String str, int len) {
/*  346 */     if (len < 0) {
/*  347 */       throw new IllegalArgumentException("Requested String length " + len + " is less than zero");
/*      */     }
/*  349 */     if (str == null || str.length() <= len) {
/*  350 */       return str;
/*      */     }
/*  352 */     return str.substring(0, len);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String right(String str, int len) {
/*  367 */     if (len < 0) {
/*  368 */       throw new IllegalArgumentException("Requested String length " + len + " is less than zero");
/*      */     }
/*  370 */     if (str == null || str.length() <= len) {
/*  371 */       return str;
/*      */     }
/*  373 */     return str.substring(str.length() - len);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String mid(String str, int pos, int len) {
/*  390 */     if (pos < 0 || (str != null && pos > str.length()))
/*      */     {
/*  392 */       throw new StringIndexOutOfBoundsException("String index " + pos + " is out of bounds");
/*      */     }
/*  394 */     if (len < 0) {
/*  395 */       throw new IllegalArgumentException("Requested String length " + len + " is less than zero");
/*      */     }
/*  397 */     if (str == null) {
/*  398 */       return null;
/*      */     }
/*  400 */     if (str.length() <= pos + len) {
/*  401 */       return str.substring(pos);
/*      */     }
/*  403 */     return str.substring(pos, pos + len);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] split(String str) {
/*  418 */     return split(str, null, -1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] split(String text, String separator) {
/*  425 */     return split(text, separator, -1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] split(String str, String separator, int max) {
/*  446 */     StringTokenizer tok = null;
/*  447 */     if (separator == null) {
/*      */ 
/*      */       
/*  450 */       tok = new StringTokenizer(str);
/*      */     } else {
/*  452 */       tok = new StringTokenizer(str, separator);
/*      */     } 
/*      */     
/*  455 */     int listSize = tok.countTokens();
/*  456 */     if (max > 0 && listSize > max) {
/*  457 */       listSize = max;
/*      */     }
/*      */     
/*  460 */     String[] list = new String[listSize];
/*  461 */     int i = 0;
/*  462 */     int lastTokenBegin = 0;
/*  463 */     int lastTokenEnd = 0;
/*  464 */     while (tok.hasMoreTokens()) {
/*  465 */       if (max > 0 && i == listSize - 1) {
/*      */ 
/*      */ 
/*      */         
/*  469 */         String endToken = tok.nextToken();
/*  470 */         lastTokenBegin = str.indexOf(endToken, lastTokenEnd);
/*  471 */         list[i] = str.substring(lastTokenBegin);
/*      */         break;
/*      */       } 
/*  474 */       list[i] = tok.nextToken();
/*  475 */       lastTokenBegin = str.indexOf(list[i], lastTokenEnd);
/*  476 */       lastTokenEnd = lastTokenBegin + list[i].length();
/*      */       
/*  478 */       i++;
/*      */     } 
/*  480 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String concatenate(Object[] array) {
/*  493 */     return join(array, "");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String join(Object[] array, String separator) {
/*  507 */     if (separator == null) {
/*  508 */       separator = "";
/*      */     }
/*  510 */     int arraySize = array.length;
/*  511 */     int bufSize = (arraySize == 0) ? 0 : ((array[0].toString().length() + separator.length()) * arraySize);
/*      */     
/*  513 */     StringBuffer buf = new StringBuffer(bufSize);
/*      */     
/*  515 */     for (int i = 0; i < arraySize; i++) {
/*  516 */       if (i > 0) {
/*  517 */         buf.append(separator);
/*      */       }
/*  519 */       buf.append(array[i]);
/*      */     } 
/*  521 */     return buf.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String join(Iterator iterator, String separator) {
/*  535 */     if (separator == null) {
/*  536 */       separator = "";
/*      */     }
/*  538 */     StringBuffer buf = new StringBuffer(256);
/*  539 */     while (iterator.hasNext()) {
/*  540 */       buf.append(iterator.next());
/*  541 */       if (iterator.hasNext()) {
/*  542 */         buf.append(separator);
/*      */       }
/*      */     } 
/*  545 */     return buf.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replaceOnce(String text, String repl, String with) {
/*  563 */     return replace(text, repl, with, 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replace(String text, String repl, String with) {
/*  576 */     return replace(text, repl, with, -1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replace(String text, String repl, String with, int max) {
/*  595 */     if (text == null) {
/*  596 */       return null;
/*      */     }
/*      */     
/*  599 */     StringBuffer buf = new StringBuffer(text.length());
/*  600 */     int start = 0, end = 0;
/*  601 */     while ((end = text.indexOf(repl, start)) != -1) {
/*  602 */       buf.append(text.substring(start, end)).append(with);
/*  603 */       start = end + repl.length();
/*      */       
/*  605 */       if (--max == 0) {
/*      */         break;
/*      */       }
/*      */     } 
/*  609 */     buf.append(text.substring(start));
/*  610 */     return buf.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String overlayString(String text, String overlay, int start, int end) {
/*  624 */     return (new StringBuffer(start + overlay.length() + text.length() - end + 1)).append(text.substring(0, start)).append(overlay).append(text.substring(end)).toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String center(String str, int size) {
/*  645 */     return center(str, size, " ");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String center(String str, int size, String delim) {
/*  660 */     int sz = str.length();
/*  661 */     int p = size - sz;
/*  662 */     if (p < 1) {
/*  663 */       return str;
/*      */     }
/*  665 */     str = leftPad(str, sz + p / 2, delim);
/*  666 */     str = rightPad(str, size, delim);
/*  667 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String chomp(String str) {
/*  681 */     return chomp(str, "\n");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String chomp(String str, String sep) {
/*  694 */     int idx = str.lastIndexOf(sep);
/*  695 */     if (idx != -1) {
/*  696 */       return str.substring(0, idx);
/*      */     }
/*  698 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String chompLast(String str) {
/*  711 */     return chompLast(str, "\n");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String chompLast(String str, String sep) {
/*  723 */     if (str.length() == 0) {
/*  724 */       return str;
/*      */     }
/*  726 */     String sub = str.substring(str.length() - sep.length());
/*  727 */     if (sep.equals(sub)) {
/*  728 */       return str.substring(0, str.length() - sep.length());
/*      */     }
/*  730 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getChomp(String str, String sep) {
/*  744 */     int idx = str.lastIndexOf(sep);
/*  745 */     if (idx == str.length() - sep.length())
/*  746 */       return sep; 
/*  747 */     if (idx != -1) {
/*  748 */       return str.substring(idx);
/*      */     }
/*  750 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String prechomp(String str, String sep) {
/*  764 */     int idx = str.indexOf(sep);
/*  765 */     if (idx != -1) {
/*  766 */       return str.substring(idx + sep.length());
/*      */     }
/*  768 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getPrechomp(String str, String sep) {
/*  782 */     int idx = str.indexOf(sep);
/*  783 */     if (idx != -1) {
/*  784 */       return str.substring(0, idx + sep.length());
/*      */     }
/*  786 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String chop(String str) {
/*  802 */     if ("".equals(str)) {
/*  803 */       return "";
/*      */     }
/*  805 */     if (str.length() == 1) {
/*  806 */       return "";
/*      */     }
/*  808 */     int lastIdx = str.length() - 1;
/*  809 */     String ret = str.substring(0, lastIdx);
/*  810 */     char last = str.charAt(lastIdx);
/*  811 */     if (last == '\n' && 
/*  812 */       ret.charAt(lastIdx - 1) == '\r') {
/*  813 */       return ret.substring(0, lastIdx - 1);
/*      */     }
/*      */     
/*  816 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String chopNewline(String str) {
/*  828 */     int lastIdx = str.length() - 1;
/*  829 */     char last = str.charAt(lastIdx);
/*  830 */     if (last == '\n') {
/*  831 */       if (str.charAt(lastIdx - 1) == '\r') {
/*  832 */         lastIdx--;
/*      */       }
/*      */     } else {
/*  835 */       lastIdx++;
/*      */     } 
/*  837 */     return str.substring(0, lastIdx);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String escape(String str) {
/*  857 */     int sz = str.length();
/*  858 */     StringBuffer buffer = new StringBuffer(2 * sz);
/*  859 */     for (int i = 0; i < sz; i++) {
/*  860 */       char ch = str.charAt(i);
/*      */ 
/*      */       
/*  863 */       if (ch > '࿿') {
/*  864 */         buffer.append("\\u" + Integer.toHexString(ch));
/*  865 */       } else if (ch > 'ÿ') {
/*  866 */         buffer.append("\\u0" + Integer.toHexString(ch));
/*  867 */       } else if (ch > '') {
/*  868 */         buffer.append("\\u00" + Integer.toHexString(ch));
/*  869 */       } else if (ch < ' ') {
/*  870 */         switch (ch) {
/*      */           case '\b':
/*  872 */             buffer.append('\\');
/*  873 */             buffer.append('b');
/*      */             break;
/*      */           case '\n':
/*  876 */             buffer.append('\\');
/*  877 */             buffer.append('n');
/*      */             break;
/*      */           case '\t':
/*  880 */             buffer.append('\\');
/*  881 */             buffer.append('t');
/*      */             break;
/*      */           case '\f':
/*  884 */             buffer.append('\\');
/*  885 */             buffer.append('f');
/*      */             break;
/*      */           case '\r':
/*  888 */             buffer.append('\\');
/*  889 */             buffer.append('r');
/*      */             break;
/*      */           default:
/*  892 */             if (ch > '\017') {
/*  893 */               buffer.append("\\u00" + Integer.toHexString(ch)); break;
/*      */             } 
/*  895 */             buffer.append("\\u000" + Integer.toHexString(ch));
/*      */             break;
/*      */         } 
/*      */       
/*      */       } else {
/*  900 */         switch (ch) {
/*      */           case '\'':
/*  902 */             buffer.append('\\');
/*  903 */             buffer.append('\'');
/*      */             break;
/*      */           case '"':
/*  906 */             buffer.append('\\');
/*  907 */             buffer.append('"');
/*      */             break;
/*      */           case '\\':
/*  910 */             buffer.append('\\');
/*  911 */             buffer.append('\\');
/*      */             break;
/*      */           default:
/*  914 */             buffer.append(ch);
/*      */             break;
/*      */         } 
/*      */       } 
/*      */     } 
/*  919 */     return buffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String repeat(String str, int repeat) {
/*  935 */     StringBuffer buffer = new StringBuffer(repeat * str.length());
/*  936 */     for (int i = 0; i < repeat; i++) {
/*  937 */       buffer.append(str);
/*      */     }
/*  939 */     return buffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String rightPad(String str, int size) {
/*  951 */     return rightPad(str, size, " ");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String rightPad(String str, int size, String delim) {
/*  965 */     size = (size - str.length()) / delim.length();
/*  966 */     if (size > 0) {
/*  967 */       str = str + repeat(delim, size);
/*      */     }
/*  969 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String leftPad(String str, int size) {
/*  981 */     return leftPad(str, size, " ");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String leftPad(String str, int size, String delim) {
/*  994 */     size = (size - str.length()) / delim.length();
/*  995 */     if (size > 0) {
/*  996 */       str = repeat(delim, size) + str;
/*      */     }
/*  998 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String strip(String str) {
/* 1011 */     return strip(str, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String strip(String str, String delim) {
/* 1023 */     str = stripStart(str, delim);
/* 1024 */     return stripEnd(str, delim);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] stripAll(String[] strs) {
/* 1035 */     return stripAll(strs, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] stripAll(String[] strs, String delimiter) {
/* 1047 */     if (strs == null || strs.length == 0) {
/* 1048 */       return strs;
/*      */     }
/* 1050 */     int sz = strs.length;
/* 1051 */     String[] newArr = new String[sz];
/* 1052 */     for (int i = 0; i < sz; i++) {
/* 1053 */       newArr[i] = strip(strs[i], delimiter);
/*      */     }
/* 1055 */     return newArr;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String stripEnd(String str, String strip) {
/* 1067 */     if (str == null) {
/* 1068 */       return null;
/*      */     }
/* 1070 */     int end = str.length();
/*      */     
/* 1072 */     if (strip == null) {
/* 1073 */       while (end != 0 && Character.isWhitespace(str.charAt(end - 1))) {
/* 1074 */         end--;
/*      */       }
/*      */     } else {
/* 1077 */       while (end != 0 && strip.indexOf(str.charAt(end - 1)) != -1) {
/* 1078 */         end--;
/*      */       }
/*      */     } 
/* 1081 */     return str.substring(0, end);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String stripStart(String str, String strip) {
/* 1093 */     if (str == null) {
/* 1094 */       return null;
/*      */     }
/*      */     
/* 1097 */     int start = 0;
/*      */     
/* 1099 */     int sz = str.length();
/*      */     
/* 1101 */     if (strip == null) {
/* 1102 */       while (start != sz && Character.isWhitespace(str.charAt(start))) {
/* 1103 */         start++;
/*      */       }
/*      */     } else {
/* 1106 */       while (start != sz && strip.indexOf(str.charAt(start)) != -1) {
/* 1107 */         start++;
/*      */       }
/*      */     } 
/* 1110 */     return str.substring(start);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String upperCase(String str) {
/* 1123 */     if (str == null) {
/* 1124 */       return null;
/*      */     }
/* 1126 */     return str.toUpperCase();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String lowerCase(String str) {
/* 1136 */     if (str == null) {
/* 1137 */       return null;
/*      */     }
/* 1139 */     return str.toLowerCase();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String uncapitalise(String str) {
/* 1150 */     if (str == null) {
/* 1151 */       return null;
/*      */     }
/* 1153 */     if (str.length() == 0) {
/* 1154 */       return "";
/*      */     }
/* 1156 */     return (new StringBuffer(str.length())).append(Character.toLowerCase(str.charAt(0))).append(str.substring(1)).toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String capitalise(String str) {
/* 1170 */     if (str == null) {
/* 1171 */       return null;
/*      */     }
/* 1173 */     if (str.length() == 0) {
/* 1174 */       return "";
/*      */     }
/* 1176 */     return (new StringBuffer(str.length())).append(Character.toTitleCase(str.charAt(0))).append(str.substring(1)).toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String swapCase(String str) {
/* 1191 */     if (str == null) {
/* 1192 */       return null;
/*      */     }
/* 1194 */     int sz = str.length();
/* 1195 */     StringBuffer buffer = new StringBuffer(sz);
/*      */     
/* 1197 */     boolean whitespace = false;
/* 1198 */     char ch = Character.MIN_VALUE;
/* 1199 */     char tmp = Character.MIN_VALUE;
/*      */     
/* 1201 */     for (int i = 0; i < sz; i++) {
/* 1202 */       ch = str.charAt(i);
/* 1203 */       if (Character.isUpperCase(ch)) {
/* 1204 */         tmp = Character.toLowerCase(ch);
/* 1205 */       } else if (Character.isTitleCase(ch)) {
/* 1206 */         tmp = Character.toLowerCase(ch);
/* 1207 */       } else if (Character.isLowerCase(ch)) {
/* 1208 */         if (whitespace) {
/* 1209 */           tmp = Character.toTitleCase(ch);
/*      */         } else {
/* 1211 */           tmp = Character.toUpperCase(ch);
/*      */         } 
/*      */       } else {
/* 1214 */         tmp = ch;
/*      */       } 
/* 1216 */       buffer.append(tmp);
/* 1217 */       whitespace = Character.isWhitespace(ch);
/*      */     } 
/* 1219 */     return buffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String capitaliseAllWords(String str) {
/* 1231 */     if (str == null) {
/* 1232 */       return null;
/*      */     }
/* 1234 */     int sz = str.length();
/* 1235 */     StringBuffer buffer = new StringBuffer(sz);
/* 1236 */     boolean space = true;
/* 1237 */     for (int i = 0; i < sz; i++) {
/* 1238 */       char ch = str.charAt(i);
/* 1239 */       if (Character.isWhitespace(ch)) {
/* 1240 */         buffer.append(ch);
/* 1241 */         space = true;
/* 1242 */       } else if (space) {
/* 1243 */         buffer.append(Character.toTitleCase(ch));
/* 1244 */         space = false;
/*      */       } else {
/* 1246 */         buffer.append(ch);
/*      */       } 
/*      */     } 
/* 1249 */     return buffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getNestedString(String str, String tag) {
/* 1265 */     return getNestedString(str, tag, tag);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getNestedString(String str, String open, String close) {
/* 1278 */     if (str == null) {
/* 1279 */       return null;
/*      */     }
/* 1281 */     int start = str.indexOf(open);
/* 1282 */     if (start != -1) {
/* 1283 */       int end = str.indexOf(close, start + open.length());
/* 1284 */       if (end != -1) {
/* 1285 */         return str.substring(start + open.length(), end);
/*      */       }
/*      */     } 
/* 1288 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int countMatches(String str, String sub) {
/* 1301 */     if (str == null) {
/* 1302 */       return 0;
/*      */     }
/* 1304 */     int count = 0;
/* 1305 */     int idx = 0;
/* 1306 */     while ((idx = str.indexOf(sub, idx)) != -1) {
/* 1307 */       count++;
/* 1308 */       idx += sub.length();
/*      */     } 
/* 1310 */     return count;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isAlpha(String str) {
/* 1324 */     if (str == null) {
/* 1325 */       return false;
/*      */     }
/* 1327 */     int sz = str.length();
/* 1328 */     for (int i = 0; i < sz; i++) {
/* 1329 */       if (!Character.isLetter(str.charAt(i))) {
/* 1330 */         return false;
/*      */       }
/*      */     } 
/* 1333 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isAlphaSpace(String str) {
/* 1344 */     if (str == null) {
/* 1345 */       return false;
/*      */     }
/* 1347 */     int sz = str.length();
/* 1348 */     for (int i = 0; i < sz; i++) {
/* 1349 */       if (!Character.isLetter(str.charAt(i)) && str.charAt(i) != ' ')
/*      */       {
/* 1351 */         return false;
/*      */       }
/*      */     } 
/* 1354 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isAlphanumeric(String str) {
/* 1365 */     if (str == null) {
/* 1366 */       return false;
/*      */     }
/* 1368 */     int sz = str.length();
/* 1369 */     for (int i = 0; i < sz; i++) {
/* 1370 */       if (!Character.isLetterOrDigit(str.charAt(i))) {
/* 1371 */         return false;
/*      */       }
/*      */     } 
/* 1374 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isAlphanumericSpace(String str) {
/* 1385 */     if (str == null) {
/* 1386 */       return false;
/*      */     }
/* 1388 */     int sz = str.length();
/* 1389 */     for (int i = 0; i < sz; i++) {
/* 1390 */       if (!Character.isLetterOrDigit(str.charAt(i)) && str.charAt(i) != ' ')
/*      */       {
/* 1392 */         return false;
/*      */       }
/*      */     } 
/* 1395 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isNumeric(String str) {
/* 1406 */     if (str == null) {
/* 1407 */       return false;
/*      */     }
/* 1409 */     int sz = str.length();
/* 1410 */     for (int i = 0; i < sz; i++) {
/* 1411 */       if (!Character.isDigit(str.charAt(i))) {
/* 1412 */         return false;
/*      */       }
/*      */     } 
/* 1415 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isNumericSpace(String str) {
/* 1426 */     if (str == null) {
/* 1427 */       return false;
/*      */     }
/* 1429 */     int sz = str.length();
/* 1430 */     for (int i = 0; i < sz; i++) {
/* 1431 */       if (!Character.isDigit(str.charAt(i)) && str.charAt(i) != ' ')
/*      */       {
/* 1433 */         return false;
/*      */       }
/*      */     } 
/* 1436 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String defaultString(String str) {
/* 1450 */     return defaultString(str, "");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String defaultString(String str, String defaultString) {
/* 1462 */     return (str == null) ? defaultString : str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String reverse(String str) {
/* 1475 */     if (str == null) {
/* 1476 */       return null;
/*      */     }
/* 1478 */     return (new StringBuffer(str)).reverse().toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String reverseDelimitedString(String str, String delimiter) {
/* 1493 */     String[] strs = split(str, delimiter);
/* 1494 */     reverseArray((Object[])strs);
/* 1495 */     return join((Object[])strs, delimiter);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void reverseArray(Object[] array) {
/* 1504 */     int i = 0;
/* 1505 */     int j = array.length - 1;
/*      */ 
/*      */     
/* 1508 */     while (j > i) {
/* 1509 */       Object tmp = array[j];
/* 1510 */       array[j] = array[i];
/* 1511 */       array[i] = tmp;
/* 1512 */       j--;
/* 1513 */       i++;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getLevenshteinDistance(String s, String t) {
/* 1545 */     int n = s.length();
/* 1546 */     int m = t.length();
/* 1547 */     if (n == 0) {
/* 1548 */       return m;
/*      */     }
/* 1550 */     if (m == 0) {
/* 1551 */       return n;
/*      */     }
/* 1553 */     int[][] d = new int[n + 1][m + 1];
/*      */     
/*      */     int i;
/* 1556 */     for (i = 0; i <= n; i++) {
/* 1557 */       d[i][0] = i;
/*      */     }
/*      */     int j;
/* 1560 */     for (j = 0; j <= m; j++) {
/* 1561 */       d[0][j] = j;
/*      */     }
/*      */ 
/*      */     
/* 1565 */     for (i = 1; i <= n; i++) {
/* 1566 */       char s_i = s.charAt(i - 1);
/*      */ 
/*      */       
/* 1569 */       for (j = 1; j <= m; j++) {
/* 1570 */         byte b; char t_j = t.charAt(j - 1);
/*      */ 
/*      */         
/* 1573 */         if (s_i == t_j) {
/* 1574 */           b = 0;
/*      */         } else {
/* 1576 */           b = 1;
/*      */         } 
/*      */ 
/*      */         
/* 1580 */         d[i][j] = NumberUtils.minimum(d[i - 1][j] + 1, d[i][j - 1] + 1, d[i - 1][j - 1] + b);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1585 */     return d[n][m];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean containsOnly(String str, char[] valid) {
/* 1596 */     if (str == null || valid == null) {
/* 1597 */       return false;
/*      */     }
/*      */     
/* 1600 */     int strSize = str.length();
/* 1601 */     int validSize = valid.length;
/*      */     
/* 1603 */     for (int i = 0; i < strSize; i++) {
/* 1604 */       boolean contains = false;
/* 1605 */       for (int j = 0; j < validSize; j++) {
/* 1606 */         if (valid[j] == str.charAt(i)) {
/* 1607 */           contains = true;
/*      */           break;
/*      */         } 
/*      */       } 
/* 1611 */       if (!contains) {
/* 1612 */         return false;
/*      */       }
/*      */     } 
/*      */     
/* 1616 */     return true;
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/StringUtils.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */