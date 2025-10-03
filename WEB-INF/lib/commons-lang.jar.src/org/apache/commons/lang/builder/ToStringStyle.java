/*      */ package org.apache.commons.lang.builder;
/*      */ 
/*      */ import java.io.Serializable;
/*      */ import java.util.Collection;
/*      */ import java.util.Map;
/*      */ import org.apache.commons.lang.SystemUtils;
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
/*      */ public abstract class ToStringStyle
/*      */   implements Serializable
/*      */ {
/*   85 */   public static final ToStringStyle DEFAULT_STYLE = new DefaultToStringStyle();
/*      */ 
/*      */ 
/*      */   
/*   89 */   public static final ToStringStyle MULTI_LINE_STYLE = new MultiLineToStringStyle();
/*      */ 
/*      */ 
/*      */   
/*   93 */   public static final ToStringStyle NO_FIELD_NAMES_STYLE = new NoFieldNameToStringStyle();
/*      */ 
/*      */ 
/*      */   
/*   97 */   public static final ToStringStyle SIMPLE_STYLE = new SimpleToStringStyle();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean useFieldNames = true;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean useClassName = true;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean useShortClassName = false;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean useIdentityHashCode = true;
/*      */ 
/*      */ 
/*      */   
/*  119 */   private String contentStart = "[";
/*      */ 
/*      */ 
/*      */   
/*  123 */   private String contentEnd = "]";
/*      */ 
/*      */ 
/*      */   
/*  127 */   private String fieldNameValueSeparator = "=";
/*      */ 
/*      */ 
/*      */   
/*  131 */   private String fieldSeparator = ",";
/*      */ 
/*      */ 
/*      */   
/*  135 */   private String arrayStart = "{";
/*      */ 
/*      */ 
/*      */   
/*  139 */   private String arraySeparator = ",";
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean arrayContentDetail = true;
/*      */ 
/*      */ 
/*      */   
/*  147 */   private String arrayEnd = "}";
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean defaultFullDetail = true;
/*      */ 
/*      */ 
/*      */   
/*  155 */   private String nullText = "<null>";
/*      */ 
/*      */ 
/*      */   
/*  159 */   private String sizeStartText = "<size=";
/*      */ 
/*      */ 
/*      */   
/*  163 */   private String sizeEndText = ">";
/*      */ 
/*      */ 
/*      */   
/*  167 */   private String summaryObjectStartText = "<";
/*      */ 
/*      */ 
/*      */   
/*  171 */   private String summaryObjectEndText = ">";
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
/*      */   public void appendStart(StringBuffer buffer, Object object) {
/*  191 */     appendClassName(buffer, object);
/*  192 */     appendIdentityHashCode(buffer, object);
/*  193 */     appendContentStart(buffer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void appendEnd(StringBuffer buffer, Object object) {
/*  203 */     appendContentEnd(buffer);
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
/*      */   public void append(StringBuffer buffer, String fieldName, Object value, Boolean fullDetail) {
/*  218 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  220 */     if (value == null) {
/*  221 */       appendNullText(buffer, fieldName);
/*      */     } else {
/*      */       
/*  224 */       appendInternal(buffer, fieldName, value, isFullDetail(fullDetail));
/*      */     } 
/*      */     
/*  227 */     appendFieldEnd(buffer, fieldName);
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
/*      */   protected void appendInternal(StringBuffer buffer, String fieldName, Object value, boolean detail) {
/*  243 */     if (value instanceof Collection) {
/*  244 */       if (detail) {
/*  245 */         appendDetail(buffer, fieldName, (Collection)value);
/*      */       } else {
/*  247 */         appendSummarySize(buffer, fieldName, ((Collection)value).size());
/*      */       }
/*      */     
/*  250 */     } else if (value instanceof Map) {
/*  251 */       if (detail) {
/*  252 */         appendDetail(buffer, fieldName, (Map)value);
/*      */       } else {
/*  254 */         appendSummarySize(buffer, fieldName, ((Map)value).size());
/*      */       }
/*      */     
/*  257 */     } else if (value instanceof long[]) {
/*  258 */       if (detail) {
/*  259 */         appendDetail(buffer, fieldName, (long[])value);
/*      */       } else {
/*  261 */         appendSummary(buffer, fieldName, (long[])value);
/*      */       }
/*      */     
/*  264 */     } else if (value instanceof int[]) {
/*  265 */       if (detail) {
/*  266 */         appendDetail(buffer, fieldName, (int[])value);
/*      */       } else {
/*  268 */         appendSummary(buffer, fieldName, (int[])value);
/*      */       }
/*      */     
/*  271 */     } else if (value instanceof short[]) {
/*  272 */       if (detail) {
/*  273 */         appendDetail(buffer, fieldName, (short[])value);
/*      */       } else {
/*  275 */         appendSummary(buffer, fieldName, (short[])value);
/*      */       }
/*      */     
/*  278 */     } else if (value instanceof byte[]) {
/*  279 */       if (detail) {
/*  280 */         appendDetail(buffer, fieldName, (byte[])value);
/*      */       } else {
/*  282 */         appendSummary(buffer, fieldName, (byte[])value);
/*      */       }
/*      */     
/*  285 */     } else if (value instanceof char[]) {
/*  286 */       if (detail) {
/*  287 */         appendDetail(buffer, fieldName, (char[])value);
/*      */       } else {
/*  289 */         appendSummary(buffer, fieldName, (char[])value);
/*      */       }
/*      */     
/*  292 */     } else if (value instanceof double[]) {
/*  293 */       if (detail) {
/*  294 */         appendDetail(buffer, fieldName, (double[])value);
/*      */       } else {
/*  296 */         appendSummary(buffer, fieldName, (double[])value);
/*      */       }
/*      */     
/*  299 */     } else if (value instanceof float[]) {
/*  300 */       if (detail) {
/*  301 */         appendDetail(buffer, fieldName, (float[])value);
/*      */       } else {
/*  303 */         appendSummary(buffer, fieldName, (float[])value);
/*      */       }
/*      */     
/*  306 */     } else if (value instanceof boolean[]) {
/*  307 */       if (detail) {
/*  308 */         appendDetail(buffer, fieldName, (boolean[])value);
/*      */       } else {
/*  310 */         appendSummary(buffer, fieldName, (boolean[])value);
/*      */       }
/*      */     
/*  313 */     } else if (value.getClass().isArray()) {
/*  314 */       if (detail) {
/*  315 */         appendDetail(buffer, fieldName, (Object[])value);
/*      */       } else {
/*  317 */         appendSummary(buffer, fieldName, (Object[])value);
/*      */       }
/*      */     
/*      */     }
/*  321 */     else if (detail) {
/*  322 */       appendDetail(buffer, fieldName, value);
/*      */     } else {
/*  324 */       appendSummary(buffer, fieldName, value);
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
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, Object value) {
/*  337 */     buffer.append(value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, Collection coll) {
/*  348 */     buffer.append(coll);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, Map map) {
/*  359 */     buffer.append(map);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, Object value) {
/*  370 */     buffer.append(this.summaryObjectStartText);
/*  371 */     buffer.append(getShortClassName(value.getClass()));
/*  372 */     buffer.append(this.summaryObjectEndText);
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
/*      */   public void append(StringBuffer buffer, String fieldName, long value) {
/*  385 */     appendFieldStart(buffer, fieldName);
/*  386 */     appendDetail(buffer, fieldName, value);
/*  387 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, long value) {
/*  398 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, int value) {
/*  411 */     appendFieldStart(buffer, fieldName);
/*  412 */     appendDetail(buffer, fieldName, value);
/*  413 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, int value) {
/*  424 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, short value) {
/*  437 */     appendFieldStart(buffer, fieldName);
/*  438 */     appendDetail(buffer, fieldName, value);
/*  439 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, short value) {
/*  450 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, byte value) {
/*  463 */     appendFieldStart(buffer, fieldName);
/*  464 */     appendDetail(buffer, fieldName, value);
/*  465 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, byte value) {
/*  476 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, char value) {
/*  489 */     appendFieldStart(buffer, fieldName);
/*  490 */     appendDetail(buffer, fieldName, value);
/*  491 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, char value) {
/*  502 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, double value) {
/*  515 */     appendFieldStart(buffer, fieldName);
/*  516 */     appendDetail(buffer, fieldName, value);
/*  517 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, double value) {
/*  528 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, float value) {
/*  541 */     appendFieldStart(buffer, fieldName);
/*  542 */     appendDetail(buffer, fieldName, value);
/*  543 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, float value) {
/*  554 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, boolean value) {
/*  567 */     appendFieldStart(buffer, fieldName);
/*  568 */     appendDetail(buffer, fieldName, value);
/*  569 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, boolean value) {
/*  580 */     buffer.append(value);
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
/*      */   public void append(StringBuffer buffer, String fieldName, Object[] array, Boolean fullDetail) {
/*  592 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  594 */     if (array == null) {
/*  595 */       appendNullText(buffer, fieldName);
/*      */     }
/*  597 */     else if (isFullDetail(fullDetail)) {
/*  598 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  601 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  604 */     appendFieldEnd(buffer, fieldName);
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
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, Object[] array) {
/*  617 */     buffer.append(this.arrayStart);
/*  618 */     for (int i = 0; i < array.length; i++) {
/*  619 */       Object item = array[i];
/*  620 */       if (i > 0) {
/*  621 */         buffer.append(this.arraySeparator);
/*      */       }
/*  623 */       if (item == null) {
/*  624 */         appendNullText(buffer, fieldName);
/*      */       } else {
/*      */         
/*  627 */         appendInternal(buffer, fieldName, item, this.arrayContentDetail);
/*      */       } 
/*      */     } 
/*  630 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, Object[] array) {
/*  641 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, long[] array, Boolean fullDetail) {
/*  655 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  657 */     if (array == null) {
/*  658 */       appendNullText(buffer, fieldName);
/*      */     }
/*  660 */     else if (isFullDetail(fullDetail)) {
/*  661 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  664 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  667 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, long[] array) {
/*  678 */     buffer.append(this.arrayStart);
/*  679 */     for (int i = 0; i < array.length; i++) {
/*  680 */       if (i > 0) {
/*  681 */         buffer.append(this.arraySeparator);
/*      */       }
/*  683 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/*  685 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, long[] array) {
/*  696 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, int[] array, Boolean fullDetail) {
/*  710 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  712 */     if (array == null) {
/*  713 */       appendNullText(buffer, fieldName);
/*      */     }
/*  715 */     else if (isFullDetail(fullDetail)) {
/*  716 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  719 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  722 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, int[] array) {
/*  733 */     buffer.append(this.arrayStart);
/*  734 */     for (int i = 0; i < array.length; i++) {
/*  735 */       if (i > 0) {
/*  736 */         buffer.append(this.arraySeparator);
/*      */       }
/*  738 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/*  740 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, int[] array) {
/*  751 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, short[] array, Boolean fullDetail) {
/*  765 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  767 */     if (array == null) {
/*  768 */       appendNullText(buffer, fieldName);
/*      */     }
/*  770 */     else if (isFullDetail(fullDetail)) {
/*  771 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  774 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  777 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, short[] array) {
/*  788 */     buffer.append(this.arrayStart);
/*  789 */     for (int i = 0; i < array.length; i++) {
/*  790 */       if (i > 0) {
/*  791 */         buffer.append(this.arraySeparator);
/*      */       }
/*  793 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/*  795 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, short[] array) {
/*  806 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, byte[] array, Boolean fullDetail) {
/*  820 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  822 */     if (array == null) {
/*  823 */       appendNullText(buffer, fieldName);
/*      */     }
/*  825 */     else if (isFullDetail(fullDetail)) {
/*  826 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  829 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  832 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, byte[] array) {
/*  843 */     buffer.append(this.arrayStart);
/*  844 */     for (int i = 0; i < array.length; i++) {
/*  845 */       if (i > 0) {
/*  846 */         buffer.append(this.arraySeparator);
/*      */       }
/*  848 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/*  850 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, byte[] array) {
/*  861 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, char[] array, Boolean fullDetail) {
/*  875 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  877 */     if (array == null) {
/*  878 */       appendNullText(buffer, fieldName);
/*      */     }
/*  880 */     else if (isFullDetail(fullDetail)) {
/*  881 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  884 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  887 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, char[] array) {
/*  898 */     buffer.append(this.arrayStart);
/*  899 */     for (int i = 0; i < array.length; i++) {
/*  900 */       if (i > 0) {
/*  901 */         buffer.append(this.arraySeparator);
/*      */       }
/*  903 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/*  905 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, char[] array) {
/*  916 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, double[] array, Boolean fullDetail) {
/*  930 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  932 */     if (array == null) {
/*  933 */       appendNullText(buffer, fieldName);
/*      */     }
/*  935 */     else if (isFullDetail(fullDetail)) {
/*  936 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  939 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  942 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, double[] array) {
/*  953 */     buffer.append(this.arrayStart);
/*  954 */     for (int i = 0; i < array.length; i++) {
/*  955 */       if (i > 0) {
/*  956 */         buffer.append(this.arraySeparator);
/*      */       }
/*  958 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/*  960 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, double[] array) {
/*  971 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, float[] array, Boolean fullDetail) {
/*  985 */     appendFieldStart(buffer, fieldName);
/*      */     
/*  987 */     if (array == null) {
/*  988 */       appendNullText(buffer, fieldName);
/*      */     }
/*  990 */     else if (isFullDetail(fullDetail)) {
/*  991 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/*  994 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/*  997 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, float[] array) {
/* 1008 */     buffer.append(this.arrayStart);
/* 1009 */     for (int i = 0; i < array.length; i++) {
/* 1010 */       if (i > 0) {
/* 1011 */         buffer.append(this.arraySeparator);
/*      */       }
/* 1013 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/* 1015 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, float[] array) {
/* 1026 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   public void append(StringBuffer buffer, String fieldName, boolean[] array, Boolean fullDetail) {
/* 1040 */     appendFieldStart(buffer, fieldName);
/*      */     
/* 1042 */     if (array == null) {
/* 1043 */       appendNullText(buffer, fieldName);
/*      */     }
/* 1045 */     else if (isFullDetail(fullDetail)) {
/* 1046 */       appendDetail(buffer, fieldName, array);
/*      */     } else {
/*      */       
/* 1049 */       appendSummary(buffer, fieldName, array);
/*      */     } 
/*      */     
/* 1052 */     appendFieldEnd(buffer, fieldName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendDetail(StringBuffer buffer, String fieldName, boolean[] array) {
/* 1063 */     buffer.append(this.arrayStart);
/* 1064 */     for (int i = 0; i < array.length; i++) {
/* 1065 */       if (i > 0) {
/* 1066 */         buffer.append(this.arraySeparator);
/*      */       }
/* 1068 */       appendDetail(buffer, fieldName, array[i]);
/*      */     } 
/* 1070 */     buffer.append(this.arrayEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendSummary(StringBuffer buffer, String fieldName, boolean[] array) {
/* 1081 */     appendSummarySize(buffer, fieldName, array.length);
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
/*      */   protected void appendClassName(StringBuffer buffer, Object object) {
/* 1093 */     if (this.useClassName) {
/* 1094 */       if (this.useShortClassName) {
/* 1095 */         buffer.append(getShortClassName(object.getClass()));
/*      */       } else {
/* 1097 */         buffer.append(object.getClass().getName());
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
/*      */   protected void appendIdentityHashCode(StringBuffer buffer, Object object) {
/* 1109 */     if (this.useIdentityHashCode) {
/* 1110 */       buffer.append('@');
/* 1111 */       buffer.append(Integer.toHexString(System.identityHashCode(object)));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendContentStart(StringBuffer buffer) {
/* 1121 */     buffer.append(this.contentStart);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendContentEnd(StringBuffer buffer) {
/* 1130 */     int len = buffer.length();
/* 1131 */     int sepLen = this.fieldSeparator.length();
/* 1132 */     if (len > 0 && sepLen > 0 && len >= sepLen && buffer.charAt(len - 1) == this.fieldSeparator.charAt(sepLen - 1)) {
/* 1133 */       buffer.setLength(len - sepLen);
/*      */     }
/* 1135 */     buffer.append(this.contentEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendNullText(StringBuffer buffer, String fieldName) {
/* 1146 */     buffer.append(this.nullText);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendFieldSeparator(StringBuffer buffer) {
/* 1155 */     buffer.append(this.fieldSeparator);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendFieldStart(StringBuffer buffer, String fieldName) {
/* 1165 */     if (this.useFieldNames && fieldName != null) {
/* 1166 */       buffer.append(fieldName);
/* 1167 */       buffer.append(this.fieldNameValueSeparator);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void appendFieldEnd(StringBuffer buffer, String fieldName) {
/* 1178 */     appendFieldSeparator(buffer);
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
/*      */   protected void appendSummarySize(StringBuffer buffer, String fieldName, int size) {
/* 1193 */     buffer.append(this.sizeStartText);
/* 1194 */     buffer.append(size);
/* 1195 */     buffer.append(this.sizeEndText);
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
/*      */   protected boolean isFullDetail(Boolean fullDetailRequest) {
/* 1210 */     if (fullDetailRequest == null) {
/* 1211 */       return this.defaultFullDetail;
/*      */     }
/* 1213 */     return fullDetailRequest.booleanValue();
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
/*      */   protected String getShortClassName(Class cls) {
/* 1225 */     String name = cls.getName();
/* 1226 */     int pos = name.lastIndexOf('.');
/* 1227 */     if (pos == -1) {
/* 1228 */       return name;
/*      */     }
/* 1230 */     return name.substring(pos + 1);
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
/*      */   protected boolean isUseClassName() {
/* 1243 */     return this.useClassName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setUseClassName(boolean useClassName) {
/* 1251 */     this.useClassName = useClassName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isShortClassName() {
/* 1261 */     return this.useShortClassName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setShortClassName(boolean shortClassName) {
/* 1269 */     this.useShortClassName = shortClassName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isUseIdentityHashCode() {
/* 1279 */     return this.useIdentityHashCode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setUseIdentityHashCode(boolean useIdentityHashCode) {
/* 1287 */     this.useIdentityHashCode = useIdentityHashCode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isUseFieldNames() {
/* 1297 */     return this.useFieldNames;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setUseFieldNames(boolean useFieldNames) {
/* 1305 */     this.useFieldNames = useFieldNames;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isDefaultFullDetail() {
/* 1315 */     return this.defaultFullDetail;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setDefaultFullDetail(boolean defaultFullDetail) {
/* 1323 */     this.defaultFullDetail = defaultFullDetail;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isArrayContentDetail() {
/* 1333 */     return this.arrayContentDetail;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setArrayContentDetail(boolean arrayContentDetail) {
/* 1341 */     this.arrayContentDetail = arrayContentDetail;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getArrayStart() {
/* 1351 */     return this.arrayStart;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setArrayStart(String arrayStart) {
/* 1360 */     if (arrayStart == null) {
/* 1361 */       arrayStart = "";
/*      */     }
/* 1363 */     this.arrayStart = arrayStart;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getArrayEnd() {
/* 1373 */     return this.arrayEnd;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setArrayEnd(String arrayEnd) {
/* 1382 */     if (this.arrayStart == null) {
/* 1383 */       this.arrayStart = "";
/*      */     }
/* 1385 */     this.arrayEnd = arrayEnd;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getArraySeparator() {
/* 1395 */     return this.arraySeparator;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setArraySeparator(String arraySeparator) {
/* 1404 */     if (arraySeparator == null) {
/* 1405 */       arraySeparator = "";
/*      */     }
/* 1407 */     this.arraySeparator = arraySeparator;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getContentStart() {
/* 1417 */     return this.contentStart;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setContentStart(String contentStart) {
/* 1426 */     if (contentStart == null) {
/* 1427 */       contentStart = "";
/*      */     }
/* 1429 */     this.contentStart = contentStart;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getContentEnd() {
/* 1439 */     return this.contentEnd;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setContentEnd(String contentEnd) {
/* 1448 */     if (contentEnd == null) {
/* 1449 */       contentEnd = "";
/*      */     }
/* 1451 */     this.contentEnd = contentEnd;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getFieldNameValueSeparator() {
/* 1461 */     return this.fieldNameValueSeparator;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setFieldNameValueSeparator(String fieldNameValueSeparator) {
/* 1470 */     if (fieldNameValueSeparator == null) {
/* 1471 */       fieldNameValueSeparator = "";
/*      */     }
/* 1473 */     this.fieldNameValueSeparator = fieldNameValueSeparator;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getFieldSeparator() {
/* 1483 */     return this.fieldSeparator;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setFieldSeparator(String fieldSeparator) {
/* 1492 */     if (fieldSeparator == null) {
/* 1493 */       fieldSeparator = "";
/*      */     }
/* 1495 */     this.fieldSeparator = fieldSeparator;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getNullText() {
/* 1505 */     return this.nullText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setNullText(String nullText) {
/* 1514 */     if (nullText == null) {
/* 1515 */       nullText = "";
/*      */     }
/* 1517 */     this.nullText = nullText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getSizeStartText() {
/* 1528 */     return this.sizeStartText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setSizeStartText(String sizeStartText) {
/* 1538 */     if (sizeStartText == null) {
/* 1539 */       sizeStartText = "";
/*      */     }
/* 1541 */     this.sizeStartText = sizeStartText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getSizeEndText() {
/* 1552 */     return this.sizeEndText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setSizeEndText(String sizeEndText) {
/* 1562 */     if (sizeEndText == null) {
/* 1563 */       sizeEndText = "";
/*      */     }
/* 1565 */     this.sizeEndText = sizeEndText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getSummaryObjectStartText() {
/* 1576 */     return this.summaryObjectStartText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setSummaryObjectStartText(String summaryObjectStartText) {
/* 1586 */     if (summaryObjectStartText == null) {
/* 1587 */       summaryObjectStartText = "";
/*      */     }
/* 1589 */     this.summaryObjectStartText = summaryObjectStartText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getSummaryObjectEndText() {
/* 1600 */     return this.summaryObjectEndText;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setSummaryObjectEndText(String summaryObjectEndText) {
/* 1610 */     if (summaryObjectEndText == null) {
/* 1611 */       summaryObjectEndText = "";
/*      */     }
/* 1613 */     this.summaryObjectEndText = summaryObjectEndText;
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
/*      */   private static final class DefaultToStringStyle
/*      */     extends ToStringStyle
/*      */   {
/*      */     private DefaultToStringStyle() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private Object readResolve() {
/* 1639 */       return ToStringStyle.DEFAULT_STYLE;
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
/*      */   private static final class NoFieldNameToStringStyle
/*      */     extends ToStringStyle
/*      */   {
/*      */     private NoFieldNameToStringStyle() {
/* 1658 */       setUseFieldNames(false);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private Object readResolve() {
/* 1666 */       return ToStringStyle.NO_FIELD_NAMES_STYLE;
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
/*      */   private static final class SimpleToStringStyle
/*      */     extends ToStringStyle
/*      */   {
/*      */     private SimpleToStringStyle() {
/* 1686 */       setUseClassName(false);
/* 1687 */       setUseIdentityHashCode(false);
/* 1688 */       setUseFieldNames(false);
/* 1689 */       setContentStart("");
/* 1690 */       setContentEnd("");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private Object readResolve() {
/* 1698 */       return ToStringStyle.SIMPLE_STYLE;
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
/*      */   private static final class MultiLineToStringStyle
/*      */     extends ToStringStyle
/*      */   {
/*      */     private MultiLineToStringStyle() {
/* 1717 */       setContentStart("[" + SystemUtils.LINE_SEPARATOR + "  ");
/* 1718 */       setFieldSeparator(SystemUtils.LINE_SEPARATOR + "  ");
/* 1719 */       setContentEnd(SystemUtils.LINE_SEPARATOR + "]");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private Object readResolve() {
/* 1727 */       return ToStringStyle.MULTI_LINE_STYLE;
/*      */     }
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/commons-lang.jar!/org/apache/commons/lang/builder/ToStringStyle.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */