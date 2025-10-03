/*      */ package com.mysql.jdbc;
/*      */ 
/*      */ import com.mysql.jdbc.profiler.ProfileEventSink;
/*      */ import com.mysql.jdbc.profiler.ProfilerEvent;
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.ObjectInputStream;
/*      */ import java.io.Reader;
/*      */ import java.io.StringReader;
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.math.BigDecimal;
/*      */ import java.math.BigInteger;
/*      */ import java.net.MalformedURLException;
/*      */ import java.net.URL;
/*      */ import java.sql.Array;
/*      */ import java.sql.Blob;
/*      */ import java.sql.Clob;
/*      */ import java.sql.Date;
/*      */ import java.sql.Ref;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.ResultSetMetaData;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.SQLWarning;
/*      */ import java.sql.Statement;
/*      */ import java.sql.Time;
/*      */ import java.sql.Timestamp;
/*      */ import java.util.Calendar;
/*      */ import java.util.GregorianCalendar;
/*      */ import java.util.HashMap;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.StringTokenizer;
/*      */ import java.util.TimeZone;
/*      */ import java.util.TreeMap;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ResultSet
/*      */   implements ResultSet
/*      */ {
/*  124 */   protected static final double MIN_DIFF_PREC = Float.parseFloat(Float.toString(Float.MIN_VALUE)) - Double.parseDouble(Float.toString(Float.MIN_VALUE));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  130 */   protected static final double MAX_DIFF_PREC = Float.parseFloat(Float.toString(Float.MAX_VALUE)) - Double.parseDouble(Float.toString(Float.MAX_VALUE));
/*      */ 
/*      */ 
/*      */   
/*  134 */   protected static int resultCounter = 1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static BigInteger convertLongToUlong(long longVal) {
/*  141 */     byte[] asBytes = new byte[8];
/*  142 */     asBytes[7] = (byte)(int)(longVal & 0xFFL);
/*  143 */     asBytes[6] = (byte)(int)(longVal >>> 8L);
/*  144 */     asBytes[5] = (byte)(int)(longVal >>> 16L);
/*  145 */     asBytes[4] = (byte)(int)(longVal >>> 24L);
/*  146 */     asBytes[3] = (byte)(int)(longVal >>> 32L);
/*  147 */     asBytes[2] = (byte)(int)(longVal >>> 40L);
/*  148 */     asBytes[1] = (byte)(int)(longVal >>> 48L);
/*  149 */     asBytes[0] = (byte)(int)(longVal >>> 56L);
/*      */     
/*  151 */     return new BigInteger(1, asBytes);
/*      */   }
/*      */ 
/*      */   
/*  155 */   protected String catalog = null;
/*      */ 
/*      */   
/*  158 */   protected Map columnNameToIndex = null;
/*      */ 
/*      */   
/*  161 */   protected boolean[] columnUsed = null;
/*      */ 
/*      */   
/*      */   protected Connection connection;
/*      */ 
/*      */   
/*  167 */   protected long connectionId = 0L;
/*      */ 
/*      */   
/*  170 */   protected int currentRow = -1;
/*      */ 
/*      */   
/*      */   private TimeZone defaultTimeZone;
/*      */   
/*      */   protected boolean doingUpdates = false;
/*      */   
/*  177 */   protected ProfileEventSink eventSink = null;
/*      */   
/*  179 */   private Calendar fastDateCal = null;
/*      */ 
/*      */   
/*  182 */   protected int fetchDirection = 1000;
/*      */ 
/*      */   
/*  185 */   protected int fetchSize = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Field[] fields;
/*      */ 
/*      */ 
/*      */   
/*      */   protected char firstCharOfQuery;
/*      */ 
/*      */ 
/*      */   
/*  198 */   protected Map fullColumnNameToIndex = null;
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean hasBuiltIndexMapping = false;
/*      */ 
/*      */   
/*      */   protected boolean isBinaryEncoded = false;
/*      */ 
/*      */   
/*      */   protected boolean isClosed = false;
/*      */ 
/*      */   
/*  211 */   protected ResultSet nextResultSet = null;
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean onInsertRow = false;
/*      */ 
/*      */ 
/*      */   
/*      */   protected Statement owningStatement;
/*      */ 
/*      */ 
/*      */   
/*      */   protected Throwable pointOfOrigin;
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean profileSql = false;
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean reallyResult = false;
/*      */ 
/*      */   
/*      */   protected int resultId;
/*      */ 
/*      */   
/*  237 */   protected int resultSetConcurrency = 0;
/*      */ 
/*      */   
/*  240 */   protected int resultSetType = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected RowData rowData;
/*      */ 
/*      */ 
/*      */   
/*  249 */   protected String serverInfo = null;
/*      */ 
/*      */   
/*      */   private PreparedStatement statementUsedForFetchingRows;
/*      */   
/*  254 */   protected Object[] thisRow = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected long updateCount;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  268 */   protected long updateId = -1L;
/*      */ 
/*      */   
/*      */   private boolean useStrictFloatingPoint = false;
/*      */   
/*      */   protected boolean useUsageAdvisor = false;
/*      */   
/*  275 */   protected SQLWarning warningChain = null;
/*      */ 
/*      */   
/*      */   protected boolean wasNullFlag = false;
/*      */   
/*      */   protected Statement wrapperStatement;
/*      */   
/*      */   protected boolean retainOwningStatement;
/*      */   
/*  284 */   protected Calendar gmtCalendar = null;
/*      */   
/*      */   protected boolean useFastDateParsing = false;
/*      */   
/*      */   private boolean padCharsWithSpace = false;
/*      */   
/*  290 */   protected static final char[] EMPTY_SPACE = new char[255];
/*      */   
/*      */   static {
/*  293 */     for (int i = 0; i < EMPTY_SPACE.length; i++) {
/*  294 */       EMPTY_SPACE[i] = ' ';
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
/*      */   public ResultSet(long updateCount, long updateID, Connection conn, Statement creatorStmt) {
/*  312 */     this.updateCount = updateCount;
/*  313 */     this.updateId = updateID;
/*  314 */     this.reallyResult = false;
/*  315 */     this.fields = new Field[0];
/*      */     
/*  317 */     this.connection = conn;
/*  318 */     this.owningStatement = creatorStmt;
/*      */     
/*  320 */     this.retainOwningStatement = false;
/*      */     
/*  322 */     if (this.connection != null) {
/*  323 */       this.retainOwningStatement = this.connection.getRetainStatementAfterResultSetClose();
/*      */ 
/*      */       
/*  326 */       this.connectionId = this.connection.getId();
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
/*      */   public ResultSet(String catalog, Field[] fields, RowData tuples, Connection conn, Statement creatorStmt) throws SQLException {
/*  349 */     this.connection = conn;
/*      */     
/*  351 */     if (this.connection != null) {
/*  352 */       this.useStrictFloatingPoint = this.connection.getStrictFloatingPoint();
/*      */       
/*  354 */       setDefaultTimeZone(this.connection.getDefaultTimeZone());
/*  355 */       this.connectionId = this.connection.getId();
/*  356 */       this.useFastDateParsing = this.connection.getUseFastDateParsing();
/*  357 */       this.padCharsWithSpace = this.connection.getPadCharsWithSpace();
/*      */     } 
/*      */     
/*  360 */     this.owningStatement = creatorStmt;
/*      */     
/*  362 */     this.catalog = catalog;
/*  363 */     this.profileSql = this.connection.getProfileSql();
/*      */     
/*  365 */     this.fields = fields;
/*  366 */     this.rowData = tuples;
/*  367 */     this.updateCount = this.rowData.size();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  374 */     this.reallyResult = true;
/*      */ 
/*      */     
/*  377 */     if (this.rowData.size() > 0) {
/*  378 */       if (this.updateCount == 1L && 
/*  379 */         this.thisRow == null) {
/*  380 */         this.rowData.close();
/*  381 */         this.updateCount = -1L;
/*      */       } 
/*      */     } else {
/*      */       
/*  385 */       this.thisRow = null;
/*      */     } 
/*      */     
/*  388 */     this.rowData.setOwner(this);
/*      */     
/*  390 */     if (this.fields != null) {
/*  391 */       initializeWithMetadata();
/*      */     }
/*      */     
/*  394 */     this.retainOwningStatement = false;
/*      */     
/*  396 */     if (this.connection != null) {
/*  397 */       this.retainOwningStatement = this.connection.getRetainStatementAfterResultSetClose();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initializeWithMetadata() throws SQLException {
/*  403 */     if (this.profileSql || this.connection.getUseUsageAdvisor()) {
/*  404 */       this.columnUsed = new boolean[this.fields.length];
/*  405 */       this.pointOfOrigin = new Throwable();
/*  406 */       this.resultId = resultCounter++;
/*  407 */       this.useUsageAdvisor = this.connection.getUseUsageAdvisor();
/*  408 */       this.eventSink = ProfileEventSink.getInstance(this.connection);
/*      */     } 
/*      */     
/*  411 */     if (this.connection.getGatherPerformanceMetrics()) {
/*  412 */       this.connection.incrementNumberOfResultSetsCreated();
/*      */       
/*  414 */       Map tableNamesMap = new HashMap();
/*      */       
/*  416 */       for (int i = 0; i < this.fields.length; i++) {
/*  417 */         Field f = this.fields[i];
/*      */         
/*  419 */         String tableName = f.getOriginalTableName();
/*      */         
/*  421 */         if (tableName == null) {
/*  422 */           tableName = f.getTableName();
/*      */         }
/*      */         
/*  425 */         if (tableName != null) {
/*  426 */           if (this.connection.lowerCaseTableNames()) {
/*  427 */             tableName = tableName.toLowerCase();
/*      */           }
/*      */ 
/*      */           
/*  431 */           tableNamesMap.put(tableName, null);
/*      */         } 
/*      */       } 
/*      */       
/*  435 */       this.connection.reportNumberOfTablesAccessed(tableNamesMap.size());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private synchronized void createCalendarIfNeeded() {
/*  442 */     if (this.fastDateCal == null) {
/*  443 */       this.fastDateCal = new GregorianCalendar(Locale.US);
/*  444 */       this.fastDateCal.setTimeZone(getDefaultTimeZone());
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean absolute(int row) throws SQLException {
/*      */     boolean b;
/*  487 */     checkClosed();
/*      */ 
/*      */ 
/*      */     
/*  491 */     if (this.rowData.size() == 0) {
/*  492 */       b = false;
/*      */     } else {
/*  494 */       if (row == 0) {
/*  495 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Cannot_absolute_position_to_row_0_110"), "S1009");
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  501 */       if (this.onInsertRow) {
/*  502 */         this.onInsertRow = false;
/*      */       }
/*      */       
/*  505 */       if (this.doingUpdates) {
/*  506 */         this.doingUpdates = false;
/*      */       }
/*      */       
/*  509 */       if (row == 1) {
/*  510 */         b = first();
/*  511 */       } else if (row == -1) {
/*  512 */         b = last();
/*  513 */       } else if (row > this.rowData.size()) {
/*  514 */         afterLast();
/*  515 */         b = false;
/*      */       }
/*  517 */       else if (row < 0) {
/*      */         
/*  519 */         int newRowPosition = this.rowData.size() + row + 1;
/*      */         
/*  521 */         if (newRowPosition <= 0) {
/*  522 */           beforeFirst();
/*  523 */           b = false;
/*      */         } else {
/*  525 */           b = absolute(newRowPosition);
/*      */         } 
/*      */       } else {
/*  528 */         row--;
/*  529 */         this.rowData.setCurrentRow(row);
/*  530 */         this.thisRow = this.rowData.getAt(row);
/*  531 */         b = true;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  536 */     return b;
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
/*      */   public void afterLast() throws SQLException {
/*  552 */     checkClosed();
/*      */     
/*  554 */     if (this.onInsertRow) {
/*  555 */       this.onInsertRow = false;
/*      */     }
/*      */     
/*  558 */     if (this.doingUpdates) {
/*  559 */       this.doingUpdates = false;
/*      */     }
/*      */     
/*  562 */     if (this.rowData.size() != 0) {
/*  563 */       this.rowData.afterLast();
/*  564 */       this.thisRow = null;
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
/*      */   public void beforeFirst() throws SQLException {
/*  581 */     checkClosed();
/*      */     
/*  583 */     if (this.onInsertRow) {
/*  584 */       this.onInsertRow = false;
/*      */     }
/*      */     
/*  587 */     if (this.doingUpdates) {
/*  588 */       this.doingUpdates = false;
/*      */     }
/*      */     
/*  591 */     if (this.rowData.size() == 0) {
/*      */       return;
/*      */     }
/*      */     
/*  595 */     this.rowData.beforeFirst();
/*  596 */     this.thisRow = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void buildIndexMapping() throws SQLException {
/*  607 */     int numFields = this.fields.length;
/*  608 */     this.columnNameToIndex = new TreeMap(String.CASE_INSENSITIVE_ORDER);
/*  609 */     this.fullColumnNameToIndex = new TreeMap(String.CASE_INSENSITIVE_ORDER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  624 */     for (int i = numFields - 1; i >= 0; i--) {
/*  625 */       Integer index = new Integer(i);
/*  626 */       String columnName = this.fields[i].getName();
/*  627 */       String fullColumnName = this.fields[i].getFullName();
/*      */       
/*  629 */       if (columnName != null) {
/*  630 */         this.columnNameToIndex.put(columnName, index);
/*      */       }
/*      */       
/*  633 */       if (fullColumnName != null) {
/*  634 */         this.fullColumnNameToIndex.put(fullColumnName, index);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  639 */     this.hasBuiltIndexMapping = true;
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
/*      */   public void cancelRowUpdates() throws SQLException {
/*  655 */     throw new NotUpdatable();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void checkClosed() throws SQLException {
/*  665 */     if (this.isClosed) {
/*  666 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Operation_not_allowed_after_ResultSet_closed_144"), "S1000");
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
/*      */   protected final void checkColumnBounds(int columnIndex) throws SQLException {
/*  683 */     if (columnIndex < 1) {
/*  684 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Column_Index_out_of_range_low", new Object[] { new Integer(columnIndex), new Integer(this.fields.length) }), "S1009");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  689 */     if (columnIndex > this.fields.length) {
/*  690 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Column_Index_out_of_range_high", new Object[] { new Integer(columnIndex), new Integer(this.fields.length) }), "S1009");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  697 */     if (this.profileSql || this.useUsageAdvisor) {
/*  698 */       this.columnUsed[columnIndex - 1] = true;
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
/*      */   protected void checkRowPos() throws SQLException {
/*  710 */     checkClosed();
/*      */     
/*  712 */     if (!this.rowData.isDynamic() && this.rowData.size() == 0) {
/*  713 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Illegal_operation_on_empty_result_set"), "S1000");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  719 */     if (this.rowData.isBeforeFirst()) {
/*  720 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Before_start_of_result_set_146"), "S1000");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  725 */     if (this.rowData.isAfterLast()) {
/*  726 */       throw SQLError.createSQLException(Messages.getString("ResultSet.After_end_of_result_set_148"), "S1000");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void clearNextResult() {
/*  737 */     this.nextResultSet = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearWarnings() throws SQLException {
/*  748 */     this.warningChain = null;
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
/*      */   public void close() throws SQLException {
/*  769 */     realClose(true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int convertToZeroWithEmptyCheck() throws SQLException {
/*  776 */     if (this.connection.getEmptyStringsConvertToZero()) {
/*  777 */       return 0;
/*      */     }
/*      */     
/*  780 */     throw SQLError.createSQLException("Can't convert empty string ('') to numeric", "22018");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String convertToZeroLiteralStringWithEmptyCheck() throws SQLException {
/*  787 */     if (this.connection.getEmptyStringsConvertToZero()) {
/*  788 */       return "0";
/*      */     }
/*      */     
/*  791 */     throw SQLError.createSQLException("Can't convert empty string ('') to numeric", "22018");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final ResultSet copy() throws SQLException {
/*  799 */     ResultSet rs = new ResultSet(this.catalog, this.fields, this.rowData, this.connection, this.owningStatement);
/*      */ 
/*      */     
/*  802 */     return rs;
/*      */   }
/*      */   
/*      */   protected void redefineFieldsForDBMD(Field[] f) {
/*  806 */     this.fields = f;
/*      */     
/*  808 */     for (int i = 0; i < this.fields.length; i++) {
/*  809 */       this.fields[i].setUseOldNameMetadata(true);
/*  810 */       this.fields[i].setConnection(this.connection);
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
/*      */   public void deleteRow() throws SQLException {
/*  825 */     throw new NotUpdatable();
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
/*      */   private String extractStringFromNativeColumn(int columnIndex, int mysqlType) throws SQLException {
/*  837 */     int columnIndexMinusOne = columnIndex - 1;
/*      */     
/*  839 */     this.wasNullFlag = false;
/*      */     
/*  841 */     if (this.thisRow[columnIndexMinusOne] instanceof String) {
/*  842 */       return (String)this.thisRow[columnIndexMinusOne];
/*      */     }
/*      */     
/*  845 */     if (this.thisRow[columnIndexMinusOne] == null) {
/*  846 */       this.wasNullFlag = true;
/*      */       
/*  848 */       return null;
/*      */     } 
/*      */     
/*  851 */     this.wasNullFlag = false;
/*      */     
/*  853 */     String stringVal = null;
/*      */     
/*  855 */     if (this.connection != null && this.connection.getUseUnicode()) {
/*      */       try {
/*  857 */         String encoding = this.fields[columnIndexMinusOne].getCharacterSet();
/*      */ 
/*      */         
/*  860 */         if (encoding == null) {
/*  861 */           stringVal = new String((byte[])this.thisRow[columnIndexMinusOne]);
/*      */         } else {
/*      */           
/*  864 */           SingleByteCharsetConverter converter = this.connection.getCharsetConverter(encoding);
/*      */ 
/*      */           
/*  867 */           if (converter != null) {
/*  868 */             stringVal = converter.toString((byte[])this.thisRow[columnIndexMinusOne]);
/*      */           } else {
/*      */             
/*  871 */             stringVal = new String((byte[])this.thisRow[columnIndexMinusOne], encoding);
/*      */           }
/*      */         
/*      */         }
/*      */       
/*  876 */       } catch (UnsupportedEncodingException E) {
/*  877 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Unsupported_character_encoding____138") + this.connection.getEncoding() + "'.", "0S100");
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  883 */       stringVal = StringUtils.toAsciiString((byte[])this.thisRow[columnIndexMinusOne]);
/*      */     } 
/*      */ 
/*      */     
/*  887 */     return stringVal;
/*      */   }
/*      */ 
/*      */   
/*      */   private synchronized Date fastDateCreate(Calendar cal, int year, int month, int day) {
/*  892 */     if (cal == null) {
/*  893 */       createCalendarIfNeeded();
/*  894 */       cal = this.fastDateCal;
/*      */     } 
/*      */     
/*  897 */     boolean useGmtMillis = this.connection.getUseGmtMillisForDatetimes();
/*      */     
/*  899 */     return TimeUtil.fastDateCreate(useGmtMillis, useGmtMillis ? getGmtCalendar() : null, cal, year, month, day);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private synchronized Time fastTimeCreate(Calendar cal, int hour, int minute, int second) throws SQLException {
/*  906 */     if (cal == null) {
/*  907 */       createCalendarIfNeeded();
/*  908 */       cal = this.fastDateCal;
/*      */     } 
/*      */     
/*  911 */     return TimeUtil.fastTimeCreate(cal, hour, minute, second);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private synchronized Timestamp fastTimestampCreate(Calendar cal, int year, int month, int day, int hour, int minute, int seconds, int secondsPart) {
/*  917 */     if (cal == null) {
/*  918 */       createCalendarIfNeeded();
/*  919 */       cal = this.fastDateCal;
/*      */     } 
/*      */     
/*  922 */     boolean useGmtMillis = this.connection.getUseGmtMillisForDatetimes();
/*      */     
/*  924 */     return TimeUtil.fastTimestampCreate(useGmtMillis, useGmtMillis ? getGmtCalendar() : null, cal, year, month, day, hour, minute, seconds, secondsPart);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized int findColumn(String columnName) throws SQLException {
/*  962 */     if (!this.hasBuiltIndexMapping) {
/*  963 */       buildIndexMapping();
/*      */     }
/*      */     
/*  966 */     Integer index = (Integer)this.columnNameToIndex.get(columnName);
/*      */     
/*  968 */     if (index == null) {
/*  969 */       index = (Integer)this.fullColumnNameToIndex.get(columnName);
/*      */     }
/*      */     
/*  972 */     if (index != null) {
/*  973 */       return index.intValue() + 1;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  978 */     for (int i = 0; i < this.fields.length; i++) {
/*  979 */       if (this.fields[i].getName().equalsIgnoreCase(columnName))
/*  980 */         return i + 1; 
/*  981 */       if (this.fields[i].getFullName().equalsIgnoreCase(columnName))
/*      */       {
/*  983 */         return i + 1;
/*      */       }
/*      */     } 
/*      */     
/*  987 */     throw SQLError.createSQLException(Messages.getString("ResultSet.Column____112") + columnName + Messages.getString("ResultSet.___not_found._113"), "S0022");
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
/*      */   public boolean first() throws SQLException {
/* 1007 */     checkClosed();
/*      */     
/* 1009 */     if (this.rowData.isEmpty()) {
/* 1010 */       return false;
/*      */     }
/*      */     
/* 1013 */     if (this.onInsertRow) {
/* 1014 */       this.onInsertRow = false;
/*      */     }
/*      */     
/* 1017 */     if (this.doingUpdates) {
/* 1018 */       this.doingUpdates = false;
/*      */     }
/*      */     
/* 1021 */     this.rowData.beforeFirst();
/* 1022 */     this.thisRow = this.rowData.next();
/*      */     
/* 1024 */     return true;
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
/*      */   public Array getArray(int i) throws SQLException {
/* 1041 */     checkColumnBounds(i);
/*      */     
/* 1043 */     throw new NotImplemented();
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
/*      */   public Array getArray(String colName) throws SQLException {
/* 1060 */     return getArray(findColumn(colName));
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
/*      */   public InputStream getAsciiStream(int columnIndex) throws SQLException {
/* 1089 */     checkRowPos();
/*      */     
/* 1091 */     if (!this.isBinaryEncoded) {
/* 1092 */       return getBinaryStream(columnIndex);
/*      */     }
/*      */     
/* 1095 */     return getNativeBinaryStream(columnIndex);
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
/*      */   public InputStream getAsciiStream(String columnName) throws SQLException {
/* 1110 */     return getAsciiStream(findColumn(columnName));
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
/*      */   public BigDecimal getBigDecimal(int columnIndex) throws SQLException {
/* 1127 */     if (!this.isBinaryEncoded) {
/* 1128 */       String stringVal = getString(columnIndex);
/*      */ 
/*      */       
/* 1131 */       if (stringVal != null) {
/* 1132 */         if (stringVal.length() == 0) {
/*      */           
/* 1134 */           BigDecimal val = new BigDecimal(convertToZeroLiteralStringWithEmptyCheck());
/*      */ 
/*      */           
/* 1137 */           return val;
/*      */         } 
/*      */         
/*      */         try {
/* 1141 */           BigDecimal val = new BigDecimal(stringVal);
/*      */           
/* 1143 */           return val;
/* 1144 */         } catch (NumberFormatException ex) {
/* 1145 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1153 */       return null;
/*      */     } 
/*      */     
/* 1156 */     return getNativeBigDecimal(columnIndex);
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
/*      */   public BigDecimal getBigDecimal(int columnIndex, int scale) throws SQLException {
/* 1177 */     if (!this.isBinaryEncoded) {
/* 1178 */       String stringVal = getString(columnIndex);
/*      */ 
/*      */       
/* 1181 */       if (stringVal != null) {
/* 1182 */         BigDecimal val; if (stringVal.length() == 0) {
/* 1183 */           val = new BigDecimal(convertToZeroLiteralStringWithEmptyCheck());
/*      */ 
/*      */           
/*      */           try {
/* 1187 */             return val.setScale(scale);
/* 1188 */           } catch (ArithmeticException ex) {
/*      */             try {
/* 1190 */               return val.setScale(scale, 4);
/*      */             }
/* 1192 */             catch (ArithmeticException arEx) {
/* 1193 */               throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal____124") + stringVal + Messages.getString("ResultSet.___in_column__125") + columnIndex + "(" + this.fields[columnIndex - 1] + ").", "S1009");
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/* 1209 */           val = new BigDecimal(stringVal);
/* 1210 */         } catch (NumberFormatException ex) {
/* 1211 */           if (this.fields[columnIndex - 1].getMysqlType() == 16) {
/* 1212 */             long valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex);
/*      */             
/* 1214 */             val = new BigDecimal(valueAsLong);
/*      */           } else {
/* 1216 */             throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { new Integer(columnIndex), stringVal }), "S1009");
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/* 1225 */           return val.setScale(scale);
/* 1226 */         } catch (ArithmeticException ex) {
/*      */           try {
/* 1228 */             return val.setScale(scale, 4);
/* 1229 */           } catch (ArithmeticException arithEx) {
/* 1230 */             throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { new Integer(columnIndex), stringVal }), "S1009");
/*      */           } 
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1239 */       return null;
/*      */     } 
/*      */     
/* 1242 */     return getNativeBigDecimal(columnIndex, scale);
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
/*      */   public BigDecimal getBigDecimal(String columnName) throws SQLException {
/* 1258 */     return getBigDecimal(findColumn(columnName));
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
/*      */   public BigDecimal getBigDecimal(String columnName, int scale) throws SQLException {
/* 1278 */     return getBigDecimal(findColumn(columnName), scale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final BigDecimal getBigDecimalFromString(String stringVal, int columnIndex, int scale) throws SQLException {
/* 1285 */     if (stringVal != null) {
/* 1286 */       if (stringVal.length() == 0) {
/* 1287 */         BigDecimal bdVal = new BigDecimal(convertToZeroLiteralStringWithEmptyCheck());
/*      */         
/*      */         try {
/* 1290 */           return bdVal.setScale(scale);
/* 1291 */         } catch (ArithmeticException ex) {
/*      */           try {
/* 1293 */             return bdVal.setScale(scale, 4);
/* 1294 */           } catch (ArithmeticException arEx) {
/* 1295 */             throw new SQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */           } 
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/* 1306 */         return (new BigDecimal(stringVal)).setScale(scale);
/* 1307 */       } catch (ArithmeticException ex) {
/*      */         try {
/* 1309 */           return (new BigDecimal(stringVal)).setScale(scale, 4);
/*      */         }
/* 1311 */         catch (ArithmeticException arEx) {
/* 1312 */           throw new SQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */ 
/*      */         
/*      */         }
/*      */ 
/*      */       
/*      */       }
/* 1319 */       catch (NumberFormatException ex) {
/* 1320 */         if (this.fields[columnIndex - 1].getMysqlType() == 16) {
/* 1321 */           long valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex);
/*      */           
/*      */           try {
/* 1324 */             return (new BigDecimal(valueAsLong)).setScale(scale);
/* 1325 */           } catch (ArithmeticException arEx1) {
/*      */             try {
/* 1327 */               return (new BigDecimal(valueAsLong)).setScale(scale, 4);
/*      */             }
/* 1329 */             catch (ArithmeticException arEx2) {
/* 1330 */               throw new SQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1339 */         if (this.fields[columnIndex - 1].getMysqlType() == 1 && this.connection.getTinyInt1isBit() && this.fields[columnIndex - 1].getLength() == 1L)
/*      */         {
/* 1341 */           return (new BigDecimal(stringVal.equalsIgnoreCase("true") ? 1.0D : 0.0D)).setScale(scale);
/*      */         }
/*      */         
/* 1344 */         throw new SQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1352 */     return null;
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
/*      */   public InputStream getBinaryStream(int columnIndex) throws SQLException {
/* 1373 */     checkRowPos();
/*      */     
/* 1375 */     if (!this.isBinaryEncoded) {
/* 1376 */       byte[] b = getBytes(columnIndex);
/*      */       
/* 1378 */       if (b != null) {
/* 1379 */         return new ByteArrayInputStream(b);
/*      */       }
/*      */       
/* 1382 */       return null;
/*      */     } 
/*      */     
/* 1385 */     return getNativeBinaryStream(columnIndex);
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
/*      */   public InputStream getBinaryStream(String columnName) throws SQLException {
/* 1400 */     return getBinaryStream(findColumn(columnName));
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
/*      */   public Blob getBlob(int columnIndex) throws SQLException {
/* 1415 */     if (!this.isBinaryEncoded) {
/* 1416 */       checkRowPos();
/*      */       
/* 1418 */       checkColumnBounds(columnIndex);
/*      */       
/* 1420 */       if (this.thisRow[columnIndex - 1] == null) {
/* 1421 */         this.wasNullFlag = true;
/*      */       } else {
/* 1423 */         this.wasNullFlag = false;
/*      */       } 
/*      */       
/* 1426 */       if (this.wasNullFlag) {
/* 1427 */         return null;
/*      */       }
/*      */       
/* 1430 */       if (!this.connection.getEmulateLocators()) {
/* 1431 */         return new Blob((byte[])this.thisRow[columnIndex - 1]);
/*      */       }
/*      */       
/* 1434 */       return new BlobFromLocator(this, columnIndex);
/*      */     } 
/*      */     
/* 1437 */     return getNativeBlob(columnIndex);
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
/*      */   public Blob getBlob(String colName) throws SQLException {
/* 1452 */     return getBlob(findColumn(colName));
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
/*      */   public boolean getBoolean(int columnIndex) throws SQLException {
/*      */     long boolVal;
/* 1468 */     checkColumnBounds(columnIndex);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1475 */     int columnIndexMinusOne = columnIndex - 1;
/*      */     
/* 1477 */     Field field = this.fields[columnIndexMinusOne];
/*      */     
/* 1479 */     if (field.getMysqlType() == 16) {
/* 1480 */       return byteArrayToBoolean(columnIndexMinusOne);
/*      */     }
/*      */     
/* 1483 */     this.wasNullFlag = false;
/*      */     
/* 1485 */     int sqlType = field.getSQLType();
/*      */     
/* 1487 */     switch (sqlType) {
/*      */       case -7:
/*      */       case -6:
/*      */       case -5:
/*      */       case 2:
/*      */       case 3:
/*      */       case 4:
/*      */       case 5:
/*      */       case 6:
/*      */       case 7:
/*      */       case 8:
/*      */       case 16:
/* 1499 */         boolVal = getLong(columnIndex, false);
/*      */         
/* 1501 */         return (boolVal == -1L || boolVal > 0L);
/*      */     } 
/* 1503 */     if (this.connection.getPedantic())
/*      */     {
/* 1505 */       switch (sqlType) {
/*      */         case -4:
/*      */         case -3:
/*      */         case -2:
/*      */         case 70:
/*      */         case 91:
/*      */         case 92:
/*      */         case 93:
/*      */         case 2000:
/*      */         case 2002:
/*      */         case 2003:
/*      */         case 2004:
/*      */         case 2005:
/*      */         case 2006:
/* 1519 */           throw SQLError.createSQLException("Required type conversion not allowed", "22018");
/*      */       } 
/*      */ 
/*      */     
/*      */     }
/* 1524 */     if (sqlType == -2 || sqlType == -3 || sqlType == -4 || sqlType == 2004)
/*      */     {
/*      */ 
/*      */       
/* 1528 */       return byteArrayToBoolean(columnIndexMinusOne);
/*      */     }
/*      */     
/* 1531 */     if (this.useUsageAdvisor) {
/* 1532 */       issueConversionViaParsingWarning("getBoolean()", columnIndex, this.thisRow[columnIndex], this.fields[columnIndex], new int[] { 16, 5, 1, 2, 3, 8, 4 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1544 */     String stringVal = getString(columnIndex);
/*      */     
/* 1546 */     return getBooleanFromString(stringVal, columnIndex);
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean byteArrayToBoolean(int columnIndexMinusOne) {
/* 1551 */     if (this.thisRow[columnIndexMinusOne] == null) {
/* 1552 */       this.wasNullFlag = true;
/*      */       
/* 1554 */       return false;
/*      */     } 
/*      */     
/* 1557 */     this.wasNullFlag = false;
/*      */     
/* 1559 */     if (((byte[])this.thisRow[columnIndexMinusOne]).length == 0) {
/* 1560 */       return false;
/*      */     }
/*      */     
/* 1563 */     byte boolVal = ((byte[])this.thisRow[columnIndexMinusOne])[0];
/*      */     
/* 1565 */     return (boolVal == -1 || boolVal > 0);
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
/*      */   public boolean getBoolean(String columnName) throws SQLException {
/* 1580 */     return getBoolean(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final boolean getBooleanFromString(String stringVal, int columnIndex) throws SQLException {
/* 1585 */     if (stringVal != null && stringVal.length() > 0) {
/* 1586 */       int c = Character.toLowerCase(stringVal.charAt(0));
/*      */       
/* 1588 */       return (c == 116 || c == 121 || c == 49 || stringVal.equals("-1"));
/*      */     } 
/*      */ 
/*      */     
/* 1592 */     return false;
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
/*      */   public byte getByte(int columnIndex) throws SQLException {
/* 1607 */     if (!this.isBinaryEncoded) {
/* 1608 */       String stringVal = getString(columnIndex);
/*      */       
/* 1610 */       if (this.wasNullFlag || stringVal == null) {
/* 1611 */         return 0;
/*      */       }
/*      */       
/* 1614 */       return getByteFromString(stringVal, columnIndex);
/*      */     } 
/*      */     
/* 1617 */     return getNativeByte(columnIndex);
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
/*      */   public byte getByte(String columnName) throws SQLException {
/* 1632 */     return getByte(findColumn(columnName));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final byte getByteFromString(String stringVal, int columnIndex) throws SQLException {
/* 1638 */     if (stringVal != null && stringVal.length() == 0) {
/* 1639 */       return (byte)convertToZeroWithEmptyCheck();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1650 */     stringVal = stringVal.trim();
/*      */     
/*      */     try {
/* 1653 */       int decimalIndex = stringVal.indexOf(".");
/*      */ 
/*      */       
/* 1656 */       if (decimalIndex != -1) {
/* 1657 */         double valueAsDouble = Double.parseDouble(stringVal);
/*      */         
/* 1659 */         if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 1660 */           valueAsDouble < -128.0D || valueAsDouble > 127.0D))
/*      */         {
/* 1662 */           throwRangeException(stringVal, columnIndex, -6);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 1667 */         return (byte)(int)valueAsDouble;
/*      */       } 
/*      */       
/* 1670 */       long valueAsLong = Long.parseLong(stringVal);
/*      */       
/* 1672 */       if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 1673 */         valueAsLong < -128L || valueAsLong > 127L))
/*      */       {
/* 1675 */         throwRangeException(String.valueOf(valueAsLong), columnIndex, -6);
/*      */       }
/*      */ 
/*      */ 
/*      */       
/* 1680 */       return (byte)(int)valueAsLong;
/* 1681 */     } catch (NumberFormatException NFE) {
/* 1682 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Value____173") + stringVal + Messages.getString("ResultSet.___is_out_of_range_[-127,127]_174"), "S1009");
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
/*      */   public byte[] getBytes(int columnIndex) throws SQLException {
/* 1707 */     return getBytes(columnIndex, false);
/*      */   }
/*      */ 
/*      */   
/*      */   protected byte[] getBytes(int columnIndex, boolean noConversion) throws SQLException {
/* 1712 */     if (!this.isBinaryEncoded) {
/* 1713 */       checkRowPos();
/*      */       
/* 1715 */       checkColumnBounds(columnIndex);
/*      */       
/* 1717 */       if (this.thisRow[columnIndex - 1] == null) {
/* 1718 */         this.wasNullFlag = true;
/*      */       } else {
/* 1720 */         this.wasNullFlag = false;
/*      */       } 
/*      */       
/* 1723 */       if (this.wasNullFlag) {
/* 1724 */         return null;
/*      */       }
/*      */       
/* 1727 */       return (byte[])this.thisRow[columnIndex - 1];
/*      */     } 
/*      */     
/* 1730 */     return getNativeBytes(columnIndex, noConversion);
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
/*      */   public byte[] getBytes(String columnName) throws SQLException {
/* 1745 */     return getBytes(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final byte[] getBytesFromString(String stringVal, int columnIndex) throws SQLException {
/* 1750 */     if (stringVal != null) {
/* 1751 */       return StringUtils.getBytes(stringVal, this.connection.getEncoding(), this.connection.getServerCharacterEncoding(), this.connection.parserKnowsUnicode(), this.connection);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1758 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Calendar getCalendarInstanceForSessionOrNew() {
/* 1766 */     if (this.connection != null) {
/* 1767 */       return this.connection.getCalendarInstanceForSessionOrNew();
/*      */     }
/*      */     
/* 1770 */     return new GregorianCalendar();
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
/*      */   public Reader getCharacterStream(int columnIndex) throws SQLException {
/* 1791 */     if (!this.isBinaryEncoded) {
/* 1792 */       String asString = getStringForClob(columnIndex);
/*      */       
/* 1794 */       if (asString == null) {
/* 1795 */         return null;
/*      */       }
/*      */       
/* 1798 */       return new StringReader(asString);
/*      */     } 
/*      */     
/* 1801 */     return getNativeCharacterStream(columnIndex);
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
/*      */   public Reader getCharacterStream(String columnName) throws SQLException {
/* 1821 */     return getCharacterStream(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final Reader getCharacterStreamFromString(String stringVal, int columnIndex) throws SQLException {
/* 1826 */     if (stringVal != null) {
/* 1827 */       return new StringReader(stringVal);
/*      */     }
/*      */     
/* 1830 */     return null;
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
/*      */   public Clob getClob(int i) throws SQLException {
/* 1845 */     if (!this.isBinaryEncoded) {
/* 1846 */       String asString = getStringForClob(i);
/*      */       
/* 1848 */       if (asString == null) {
/* 1849 */         return null;
/*      */       }
/*      */       
/* 1852 */       return new Clob(asString);
/*      */     } 
/*      */     
/* 1855 */     return getNativeClob(i);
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
/*      */   public Clob getClob(String colName) throws SQLException {
/* 1870 */     return getClob(findColumn(colName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final Clob getClobFromString(String stringVal, int columnIndex) throws SQLException {
/* 1875 */     return new Clob(stringVal);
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
/*      */   public int getConcurrency() throws SQLException {
/* 1888 */     return 1007;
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
/*      */   public String getCursorName() throws SQLException {
/* 1917 */     throw SQLError.createSQLException(Messages.getString("ResultSet.Positioned_Update_not_supported"), "S1C00");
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
/*      */   public Date getDate(int columnIndex) throws SQLException {
/* 1934 */     return getDate(columnIndex, (Calendar)null);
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
/*      */   public Date getDate(int columnIndex, Calendar cal) throws SQLException {
/* 1955 */     if (this.isBinaryEncoded) {
/* 1956 */       return getNativeDate(columnIndex, (cal != null) ? cal.getTimeZone() : getDefaultTimeZone());
/*      */     }
/*      */ 
/*      */     
/* 1960 */     if (!this.useFastDateParsing) {
/* 1961 */       String stringVal = getStringInternal(columnIndex, false);
/*      */       
/* 1963 */       if (stringVal == null) {
/* 1964 */         return null;
/*      */       }
/*      */       
/* 1967 */       return getDateFromString(stringVal, columnIndex);
/*      */     } 
/* 1969 */     checkColumnBounds(columnIndex);
/*      */     
/* 1971 */     return getDateFromBytes(((byte[][])this.thisRow)[columnIndex - 1], columnIndex);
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
/*      */   public Date getDate(String columnName) throws SQLException {
/* 1988 */     return getDate(findColumn(columnName));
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
/*      */   public Date getDate(String columnName, Calendar cal) throws SQLException {
/* 2008 */     return getDate(findColumn(columnName), cal);
/*      */   }
/*      */ 
/*      */   
/*      */   private final Date getDateFromString(String stringVal, int columnIndex) throws SQLException {
/* 2013 */     int year = 0;
/* 2014 */     int month = 0;
/* 2015 */     int day = 0;
/*      */     
/*      */     try {
/* 2018 */       this.wasNullFlag = false;
/*      */       
/* 2020 */       if (stringVal == null) {
/* 2021 */         this.wasNullFlag = true;
/*      */         
/* 2023 */         return null;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2034 */       stringVal = stringVal.trim();
/*      */       
/* 2036 */       if (stringVal.equals("0") || stringVal.equals("0000-00-00") || stringVal.equals("0000-00-00 00:00:00") || stringVal.equals("00000000000000") || stringVal.equals("0")) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2041 */         if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */           
/* 2043 */           this.wasNullFlag = true;
/*      */           
/* 2045 */           return null;
/* 2046 */         }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */         {
/* 2048 */           throw SQLError.createSQLException("Value '" + stringVal + "' can not be represented as java.sql.Date", "S1009");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2055 */         return fastDateCreate(null, 1, 1, 1);
/*      */       } 
/* 2057 */       if (this.fields[columnIndex - 1].getMysqlType() == 7) {
/*      */         
/* 2059 */         switch (stringVal.length()) {
/*      */           case 19:
/*      */           case 21:
/* 2062 */             year = Integer.parseInt(stringVal.substring(0, 4));
/* 2063 */             month = Integer.parseInt(stringVal.substring(5, 7));
/* 2064 */             day = Integer.parseInt(stringVal.substring(8, 10));
/*      */             
/* 2066 */             return fastDateCreate(null, year, month, day);
/*      */ 
/*      */           
/*      */           case 8:
/*      */           case 14:
/* 2071 */             year = Integer.parseInt(stringVal.substring(0, 4));
/* 2072 */             month = Integer.parseInt(stringVal.substring(4, 6));
/* 2073 */             day = Integer.parseInt(stringVal.substring(6, 8));
/*      */             
/* 2075 */             return fastDateCreate(null, year, month, day);
/*      */ 
/*      */           
/*      */           case 6:
/*      */           case 10:
/*      */           case 12:
/* 2081 */             year = Integer.parseInt(stringVal.substring(0, 2));
/*      */             
/* 2083 */             if (year <= 69) {
/* 2084 */               year += 100;
/*      */             }
/*      */             
/* 2087 */             month = Integer.parseInt(stringVal.substring(2, 4));
/* 2088 */             day = Integer.parseInt(stringVal.substring(4, 6));
/*      */             
/* 2090 */             return fastDateCreate(null, year + 1900, month, day);
/*      */ 
/*      */           
/*      */           case 4:
/* 2094 */             year = Integer.parseInt(stringVal.substring(0, 4));
/*      */             
/* 2096 */             if (year <= 69) {
/* 2097 */               year += 100;
/*      */             }
/*      */             
/* 2100 */             month = Integer.parseInt(stringVal.substring(2, 4));
/*      */             
/* 2102 */             return fastDateCreate(null, year + 1900, month, 1);
/*      */ 
/*      */           
/*      */           case 2:
/* 2106 */             year = Integer.parseInt(stringVal.substring(0, 2));
/*      */             
/* 2108 */             if (year <= 69) {
/* 2109 */               year += 100;
/*      */             }
/*      */             
/* 2112 */             return fastDateCreate(null, year + 1900, 1, 1);
/*      */         } 
/*      */ 
/*      */         
/* 2116 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2121 */       if (this.fields[columnIndex - 1].getMysqlType() == 13) {
/*      */         
/* 2123 */         if (stringVal.length() == 2 || stringVal.length() == 1) {
/* 2124 */           year = Integer.parseInt(stringVal);
/*      */           
/* 2126 */           if (year <= 69) {
/* 2127 */             year += 100;
/*      */           }
/*      */           
/* 2130 */           year += 1900;
/*      */         } else {
/* 2132 */           year = Integer.parseInt(stringVal.substring(0, 4));
/*      */         } 
/*      */         
/* 2135 */         return fastDateCreate(null, year, 1, 1);
/* 2136 */       }  if (this.fields[columnIndex - 1].getMysqlType() == 11) {
/* 2137 */         return fastDateCreate(null, 1970, 1, 1);
/*      */       }
/* 2139 */       if (stringVal.length() < 10) {
/* 2140 */         if (stringVal.length() == 8) {
/* 2141 */           return fastDateCreate(null, 1970, 1, 1);
/*      */         }
/*      */         
/* 2144 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2150 */       if (stringVal.length() != 18) {
/* 2151 */         year = Integer.parseInt(stringVal.substring(0, 4));
/* 2152 */         month = Integer.parseInt(stringVal.substring(5, 7));
/* 2153 */         day = Integer.parseInt(stringVal.substring(8, 10));
/*      */       } else {
/*      */         
/* 2156 */         StringTokenizer st = new StringTokenizer(stringVal, "- ");
/*      */         
/* 2158 */         year = Integer.parseInt(st.nextToken());
/* 2159 */         month = Integer.parseInt(st.nextToken());
/* 2160 */         day = Integer.parseInt(st.nextToken());
/*      */       } 
/*      */ 
/*      */       
/* 2164 */       return fastDateCreate(null, year, month, day);
/* 2165 */     } catch (SQLException sqlEx) {
/* 2166 */       throw sqlEx;
/* 2167 */     } catch (Exception e) {
/* 2168 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final Date getDateFromBytes(byte[] dateAsBytes, int columnIndex) throws SQLException {
/* 2177 */     checkColumnBounds(columnIndex);
/*      */     
/* 2179 */     int year = 0;
/* 2180 */     int month = 0;
/* 2181 */     int day = 0;
/*      */     
/*      */     try {
/* 2184 */       this.wasNullFlag = false;
/*      */       
/* 2186 */       if (dateAsBytes == null) {
/* 2187 */         this.wasNullFlag = true;
/*      */         
/* 2189 */         return null;
/*      */       } 
/*      */ 
/*      */       
/* 2193 */       boolean allZeroDate = true;
/*      */       
/* 2195 */       boolean onlyTimePresent = (StringUtils.indexOf(dateAsBytes, ':') != -1);
/*      */       
/* 2197 */       int length = dateAsBytes.length;
/*      */       
/* 2199 */       for (int i = 0; i < length; i++) {
/* 2200 */         byte b = dateAsBytes[i];
/*      */         
/* 2202 */         if (b == 32 || b == 45 || b == 47) {
/* 2203 */           onlyTimePresent = false;
/*      */         }
/*      */         
/* 2206 */         if (b != 48 && b != 32 && b != 58 && b != 45 && b != 47 && b != 46) {
/*      */           
/* 2208 */           allZeroDate = false;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */       
/* 2214 */       if (!onlyTimePresent && allZeroDate) {
/*      */         
/* 2216 */         if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */           
/* 2218 */           this.wasNullFlag = true;
/*      */           
/* 2220 */           return null;
/* 2221 */         }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */         {
/* 2223 */           throw SQLError.createSQLException("Value '" + new String(dateAsBytes) + "' can not be represented as java.sql.Date", "S1009");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2230 */         return fastDateCreate(null, 1, 1, 1);
/*      */       } 
/* 2232 */       if (this.fields[columnIndex - 1].getMysqlType() == 7) {
/*      */         
/* 2234 */         switch (length) {
/*      */           case 19:
/*      */           case 21:
/* 2237 */             year = StringUtils.getInt(dateAsBytes, 0, 4);
/* 2238 */             month = StringUtils.getInt(dateAsBytes, 5, 7);
/* 2239 */             day = StringUtils.getInt(dateAsBytes, 8, 10);
/*      */             
/* 2241 */             return fastDateCreate(null, year, month, day);
/*      */ 
/*      */           
/*      */           case 8:
/*      */           case 14:
/* 2246 */             year = StringUtils.getInt(dateAsBytes, 0, 4);
/* 2247 */             month = StringUtils.getInt(dateAsBytes, 4, 6);
/* 2248 */             day = StringUtils.getInt(dateAsBytes, 6, 8);
/*      */             
/* 2250 */             return fastDateCreate(null, year, month, day);
/*      */ 
/*      */           
/*      */           case 6:
/*      */           case 10:
/*      */           case 12:
/* 2256 */             year = StringUtils.getInt(dateAsBytes, 0, 2);
/*      */             
/* 2258 */             if (year <= 69) {
/* 2259 */               year += 100;
/*      */             }
/*      */             
/* 2262 */             month = StringUtils.getInt(dateAsBytes, 2, 4);
/* 2263 */             day = StringUtils.getInt(dateAsBytes, 4, 6);
/*      */             
/* 2265 */             return fastDateCreate(null, year + 1900, month, day);
/*      */ 
/*      */           
/*      */           case 4:
/* 2269 */             year = StringUtils.getInt(dateAsBytes, 0, 4);
/*      */             
/* 2271 */             if (year <= 69) {
/* 2272 */               year += 100;
/*      */             }
/*      */             
/* 2275 */             month = StringUtils.getInt(dateAsBytes, 2, 4);
/*      */             
/* 2277 */             return fastDateCreate(null, year + 1900, month, 1);
/*      */ 
/*      */           
/*      */           case 2:
/* 2281 */             year = StringUtils.getInt(dateAsBytes, 0, 2);
/*      */             
/* 2283 */             if (year <= 69) {
/* 2284 */               year += 100;
/*      */             }
/*      */             
/* 2287 */             return fastDateCreate(null, year + 1900, 1, 1);
/*      */         } 
/*      */ 
/*      */         
/* 2291 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", new Object[] { new String(dateAsBytes), new Integer(columnIndex) }), "S1009");
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2296 */       if (this.fields[columnIndex - 1].getMysqlType() == 13) {
/*      */         
/* 2298 */         if (length == 2 || length == 1) {
/* 2299 */           year = StringUtils.getInt(dateAsBytes);
/*      */           
/* 2301 */           if (year <= 69) {
/* 2302 */             year += 100;
/*      */           }
/*      */           
/* 2305 */           year += 1900;
/*      */         } else {
/* 2307 */           year = StringUtils.getInt(dateAsBytes, 0, 4);
/*      */         } 
/*      */         
/* 2310 */         return fastDateCreate(null, year, 1, 1);
/* 2311 */       }  if (this.fields[columnIndex - 1].getMysqlType() == 11) {
/* 2312 */         return fastDateCreate(null, 1970, 1, 1);
/*      */       }
/* 2314 */       if (length < 10) {
/* 2315 */         if (length == 8) {
/* 2316 */           return fastDateCreate(null, 1970, 1, 1);
/*      */         }
/*      */         
/* 2319 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", new Object[] { new String(dateAsBytes), new Integer(columnIndex) }), "S1009");
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2325 */       if (length != 18) {
/* 2326 */         year = StringUtils.getInt(dateAsBytes, 0, 4);
/* 2327 */         month = StringUtils.getInt(dateAsBytes, 5, 7);
/* 2328 */         day = StringUtils.getInt(dateAsBytes, 8, 10);
/*      */       } else {
/*      */         
/* 2331 */         StringTokenizer st = new StringTokenizer(new String(dateAsBytes), "- ");
/*      */         
/* 2333 */         year = Integer.parseInt(st.nextToken());
/* 2334 */         month = Integer.parseInt(st.nextToken());
/* 2335 */         day = Integer.parseInt(st.nextToken());
/*      */       } 
/*      */ 
/*      */       
/* 2339 */       return fastDateCreate(null, year, month, day);
/* 2340 */     } catch (SQLException sqlEx) {
/* 2341 */       throw sqlEx;
/* 2342 */     } catch (Exception e) {
/* 2343 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", new Object[] { new String(dateAsBytes), new Integer(columnIndex) }), "S1009");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private TimeZone getDefaultTimeZone() {
/* 2351 */     return this.connection.getDefaultTimeZone();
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
/*      */   public double getDouble(int columnIndex) throws SQLException {
/* 2366 */     if (!this.isBinaryEncoded) {
/* 2367 */       return getDoubleInternal(columnIndex);
/*      */     }
/*      */     
/* 2370 */     return getNativeDouble(columnIndex);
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
/*      */   public double getDouble(String columnName) throws SQLException {
/* 2385 */     return getDouble(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final double getDoubleFromString(String stringVal, int columnIndex) throws SQLException {
/* 2390 */     return getDoubleInternal(stringVal, columnIndex);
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
/*      */   protected double getDoubleInternal(int colIndex) throws SQLException {
/* 2406 */     return getDoubleInternal(getString(colIndex), colIndex);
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
/*      */   protected double getDoubleInternal(String stringVal, int colIndex) throws SQLException {
/*      */     try {
/* 2426 */       if (stringVal == null) {
/* 2427 */         return 0.0D;
/*      */       }
/*      */       
/* 2430 */       if (stringVal.length() == 0) {
/* 2431 */         return convertToZeroWithEmptyCheck();
/*      */       }
/*      */       
/* 2434 */       double d = Double.parseDouble(stringVal);
/*      */       
/* 2436 */       if (this.useStrictFloatingPoint)
/*      */       {
/* 2438 */         if (d == 2.147483648E9D) {
/*      */           
/* 2440 */           d = 2.147483647E9D;
/* 2441 */         } else if (d == 1.0000000036275E-15D) {
/*      */           
/* 2443 */           d = 1.0E-15D;
/* 2444 */         } else if (d == 9.999999869911E14D) {
/* 2445 */           d = 9.99999999999999E14D;
/* 2446 */         } else if (d == 1.4012984643248E-45D) {
/* 2447 */           d = 1.4E-45D;
/* 2448 */         } else if (d == 1.4013E-45D) {
/* 2449 */           d = 1.4E-45D;
/* 2450 */         } else if (d == 3.4028234663853E37D) {
/* 2451 */           d = 3.4028235E37D;
/* 2452 */         } else if (d == -2.14748E9D) {
/* 2453 */           d = -2.147483648E9D;
/* 2454 */         } else if (d == 3.40282E37D) {
/* 2455 */           d = 3.4028235E37D;
/*      */         } 
/*      */       }
/*      */       
/* 2459 */       return d;
/* 2460 */     } catch (NumberFormatException e) {
/* 2461 */       if (this.fields[colIndex - 1].getMysqlType() == 16) {
/* 2462 */         long valueAsLong = getNumericRepresentationOfSQLBitType(colIndex);
/*      */         
/* 2464 */         return valueAsLong;
/*      */       } 
/*      */       
/* 2467 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_number", new Object[] { stringVal, new Integer(colIndex) }), "S1009");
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
/*      */   public int getFetchDirection() throws SQLException {
/* 2483 */     return this.fetchDirection;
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
/*      */   public int getFetchSize() throws SQLException {
/* 2495 */     return this.fetchSize;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected char getFirstCharOfQuery() {
/* 2505 */     return this.firstCharOfQuery;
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
/*      */   public float getFloat(int columnIndex) throws SQLException {
/* 2520 */     if (!this.isBinaryEncoded) {
/* 2521 */       String val = null;
/*      */       
/* 2523 */       val = getString(columnIndex);
/*      */       
/* 2525 */       return getFloatFromString(val, columnIndex);
/*      */     } 
/*      */     
/* 2528 */     return getNativeFloat(columnIndex);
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
/*      */   public float getFloat(String columnName) throws SQLException {
/* 2543 */     return getFloat(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final float getFloatFromString(String val, int columnIndex) throws SQLException {
/*      */     try {
/* 2549 */       if (val != null) {
/* 2550 */         if (val.length() == 0) {
/* 2551 */           return convertToZeroWithEmptyCheck();
/*      */         }
/*      */         
/* 2554 */         float f = Float.parseFloat(val);
/*      */         
/* 2556 */         if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 2557 */           f == Float.MIN_VALUE || f == Float.MAX_VALUE)) {
/* 2558 */           double valAsDouble = Double.parseDouble(val);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2564 */           if (valAsDouble < 1.401298464324817E-45D - MIN_DIFF_PREC || valAsDouble > 3.4028234663852886E38D - MAX_DIFF_PREC)
/*      */           {
/* 2566 */             throwRangeException(String.valueOf(valAsDouble), columnIndex, 6);
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 2572 */         return f;
/*      */       } 
/*      */       
/* 2575 */       return 0.0F;
/* 2576 */     } catch (NumberFormatException nfe) {
/*      */       try {
/* 2578 */         Double valueAsDouble = new Double(val);
/* 2579 */         float valueAsFloat = valueAsDouble.floatValue();
/*      */         
/* 2581 */         if (this.connection.getJdbcCompliantTruncationForReads())
/*      */         {
/* 2583 */           if ((this.connection.getJdbcCompliantTruncationForReads() && valueAsFloat == Float.NEGATIVE_INFINITY) || valueAsFloat == Float.POSITIVE_INFINITY)
/*      */           {
/*      */             
/* 2586 */             throwRangeException(valueAsDouble.toString(), columnIndex, 6);
/*      */           }
/*      */         }
/*      */ 
/*      */         
/* 2591 */         return valueAsFloat;
/* 2592 */       } catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */         
/* 2596 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getFloat()_-____200") + val + Messages.getString("ResultSet.___in_column__201") + columnIndex, "S1009");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getInt(int columnIndex) throws SQLException {
/* 2617 */     checkRowPos();
/*      */     
/* 2619 */     if (!this.isBinaryEncoded) {
/* 2620 */       if (this.connection.getUseFastIntParsing()) {
/* 2621 */         checkColumnBounds(columnIndex);
/*      */         
/* 2623 */         if (this.thisRow[columnIndex - 1] == null) {
/* 2624 */           this.wasNullFlag = true;
/*      */         } else {
/* 2626 */           this.wasNullFlag = false;
/*      */         } 
/*      */         
/* 2629 */         if (this.wasNullFlag) {
/* 2630 */           return 0;
/*      */         }
/*      */         
/* 2633 */         byte[] intAsBytes = (byte[])this.thisRow[columnIndex - 1];
/*      */         
/* 2635 */         if (intAsBytes.length == 0) {
/* 2636 */           return convertToZeroWithEmptyCheck();
/*      */         }
/*      */         
/* 2639 */         boolean needsFullParse = false;
/*      */         
/* 2641 */         for (int i = 0; i < intAsBytes.length; i++) {
/* 2642 */           if ((char)intAsBytes[i] == 'e' || (char)intAsBytes[i] == 'E') {
/*      */             
/* 2644 */             needsFullParse = true;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */         
/* 2650 */         if (!needsFullParse) {
/*      */           try {
/* 2652 */             return parseIntWithOverflowCheck(columnIndex, intAsBytes, null);
/*      */           }
/* 2654 */           catch (NumberFormatException nfe) {
/*      */             
/*      */             try {
/* 2657 */               return parseIntAsDouble(columnIndex, new String(intAsBytes));
/*      */             }
/* 2659 */             catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */               
/* 2663 */               if (this.fields[columnIndex - 1].getMysqlType() == 16) {
/* 2664 */                 long valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex);
/*      */                 
/* 2666 */                 if (this.connection.getJdbcCompliantTruncationForReads() && (valueAsLong < -2147483648L || valueAsLong > 2147483647L))
/*      */                 {
/*      */                   
/* 2669 */                   throwRangeException(String.valueOf(valueAsLong), columnIndex, 4);
/*      */                 }
/*      */ 
/*      */                 
/* 2673 */                 return (int)valueAsLong;
/*      */               } 
/*      */               
/* 2676 */               throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getInt()_-____74") + new String(intAsBytes) + "'", "S1009");
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2686 */       String val = null;
/*      */       
/*      */       try {
/* 2689 */         val = getString(columnIndex);
/*      */         
/* 2691 */         if (val != null) {
/* 2692 */           if (val.length() == 0) {
/* 2693 */             return convertToZeroWithEmptyCheck();
/*      */           }
/*      */           
/* 2696 */           if (val.indexOf("e") == -1 && val.indexOf("E") == -1 && val.indexOf(".") == -1)
/*      */           {
/* 2698 */             return Integer.parseInt(val);
/*      */           }
/*      */ 
/*      */           
/* 2702 */           return parseIntAsDouble(columnIndex, val);
/*      */         } 
/*      */         
/* 2705 */         return 0;
/* 2706 */       } catch (NumberFormatException nfe) {
/*      */         try {
/* 2708 */           return parseIntAsDouble(columnIndex, val);
/* 2709 */         } catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */           
/* 2713 */           if (this.fields[columnIndex - 1].getMysqlType() == 16) {
/* 2714 */             long valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex);
/*      */             
/* 2716 */             if (this.connection.getJdbcCompliantTruncationForReads() && (valueAsLong < -2147483648L || valueAsLong > 2147483647L))
/*      */             {
/*      */               
/* 2719 */               throwRangeException(String.valueOf(valueAsLong), columnIndex, 4);
/*      */             }
/*      */ 
/*      */             
/* 2723 */             return (int)valueAsLong;
/*      */           } 
/*      */           
/* 2726 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getInt()_-____74") + val + "'", "S1009");
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2734 */     return getNativeInt(columnIndex);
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
/*      */   public int getInt(String columnName) throws SQLException {
/* 2749 */     return getInt(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final int getIntFromString(String val, int columnIndex) throws SQLException {
/*      */     try {
/* 2755 */       if (val != null) {
/*      */         
/* 2757 */         if (val.length() == 0) {
/* 2758 */           return convertToZeroWithEmptyCheck();
/*      */         }
/*      */         
/* 2761 */         if (val.indexOf("e") == -1 && val.indexOf("E") == -1 && val.indexOf(".") == -1) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2771 */           val = val.trim();
/*      */           
/* 2773 */           int valueAsInt = Integer.parseInt(val);
/*      */           
/* 2775 */           if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 2776 */             valueAsInt == Integer.MIN_VALUE || valueAsInt == Integer.MAX_VALUE)) {
/*      */             
/* 2778 */             long valueAsLong = Long.parseLong(val);
/*      */             
/* 2780 */             if (valueAsLong < -2147483648L || valueAsLong > 2147483647L)
/*      */             {
/* 2782 */               throwRangeException(String.valueOf(valueAsLong), columnIndex, 4);
/*      */             }
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2789 */           return valueAsInt;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 2794 */         double valueAsDouble = Double.parseDouble(val);
/*      */         
/* 2796 */         if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 2797 */           valueAsDouble < -2.147483648E9D || valueAsDouble > 2.147483647E9D))
/*      */         {
/* 2799 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex, 4);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 2804 */         return (int)valueAsDouble;
/*      */       } 
/*      */       
/* 2807 */       return 0;
/* 2808 */     } catch (NumberFormatException nfe) {
/*      */       try {
/* 2810 */         double valueAsDouble = Double.parseDouble(val);
/*      */         
/* 2812 */         if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 2813 */           valueAsDouble < -2.147483648E9D || valueAsDouble > 2.147483647E9D))
/*      */         {
/* 2815 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex, 4);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 2820 */         return (int)valueAsDouble;
/* 2821 */       } catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */         
/* 2825 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getInt()_-____206") + val + Messages.getString("ResultSet.___in_column__207") + columnIndex, "S1009");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long getLong(int columnIndex) throws SQLException {
/* 2845 */     return getLong(columnIndex, true);
/*      */   }
/*      */   
/*      */   private long getLong(int columnIndex, boolean overflowCheck) throws SQLException {
/* 2849 */     if (!this.isBinaryEncoded) {
/* 2850 */       checkRowPos();
/*      */       
/* 2852 */       if (this.connection.getUseFastIntParsing()) {
/*      */         
/* 2854 */         checkColumnBounds(columnIndex);
/*      */         
/* 2856 */         if (this.thisRow[columnIndex - 1] == null) {
/* 2857 */           this.wasNullFlag = true;
/*      */         } else {
/* 2859 */           this.wasNullFlag = false;
/*      */         } 
/*      */         
/* 2862 */         if (this.wasNullFlag) {
/* 2863 */           return 0L;
/*      */         }
/*      */         
/* 2866 */         byte[] longAsBytes = (byte[])this.thisRow[columnIndex - 1];
/*      */         
/* 2868 */         if (longAsBytes.length == 0) {
/* 2869 */           return convertToZeroWithEmptyCheck();
/*      */         }
/*      */         
/* 2872 */         boolean needsFullParse = false;
/*      */         
/* 2874 */         for (int i = 0; i < longAsBytes.length; i++) {
/* 2875 */           if ((char)longAsBytes[i] == 'e' || (char)longAsBytes[i] == 'E') {
/*      */             
/* 2877 */             needsFullParse = true;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */         
/* 2883 */         if (!needsFullParse) {
/*      */           try {
/* 2885 */             return parseLongWithOverflowCheck(columnIndex, longAsBytes, null, overflowCheck);
/*      */           }
/* 2887 */           catch (NumberFormatException nfe) {
/*      */             
/*      */             try {
/* 2890 */               return parseLongAsDouble(columnIndex, new String(longAsBytes));
/*      */             }
/* 2892 */             catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */               
/* 2896 */               if (this.fields[columnIndex - 1].getMysqlType() == 16) {
/* 2897 */                 return getNumericRepresentationOfSQLBitType(columnIndex);
/*      */               }
/*      */               
/* 2900 */               throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getLong()_-____79") + new String(longAsBytes) + "'", "S1009");
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2910 */       String val = null;
/*      */       
/*      */       try {
/* 2913 */         val = getString(columnIndex);
/*      */         
/* 2915 */         if (val != null) {
/* 2916 */           if (val.length() == 0) {
/* 2917 */             return convertToZeroWithEmptyCheck();
/*      */           }
/*      */           
/* 2920 */           if (val.indexOf("e") == -1 && val.indexOf("E") == -1) {
/* 2921 */             return parseLongWithOverflowCheck(columnIndex, null, val, overflowCheck);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 2926 */           return parseLongAsDouble(columnIndex, val);
/*      */         } 
/*      */         
/* 2929 */         return 0L;
/* 2930 */       } catch (NumberFormatException nfe) {
/*      */         try {
/* 2932 */           return parseLongAsDouble(columnIndex, val);
/* 2933 */         } catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */           
/* 2937 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getLong()_-____79") + val + "'", "S1009");
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2945 */     return getNativeLong(columnIndex, overflowCheck, true);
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
/*      */   public long getLong(String columnName) throws SQLException {
/* 2960 */     return getLong(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final long getLongFromString(String val, int columnIndex) throws SQLException {
/*      */     try {
/* 2966 */       if (val != null) {
/*      */         
/* 2968 */         if (val.length() == 0) {
/* 2969 */           return convertToZeroWithEmptyCheck();
/*      */         }
/*      */         
/* 2972 */         if (val.indexOf("e") == -1 && val.indexOf("E") == -1) {
/* 2973 */           return parseLongWithOverflowCheck(columnIndex, null, val, true);
/*      */         }
/*      */ 
/*      */         
/* 2977 */         return parseLongAsDouble(columnIndex, val);
/*      */       } 
/*      */       
/* 2980 */       return 0L;
/* 2981 */     } catch (NumberFormatException nfe) {
/*      */       
/*      */       try {
/* 2984 */         return parseLongAsDouble(columnIndex, val);
/* 2985 */       } catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */         
/* 2989 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getLong()_-____211") + val + Messages.getString("ResultSet.___in_column__212") + columnIndex, "S1009");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSetMetaData getMetaData() throws SQLException {
/* 3008 */     checkClosed();
/*      */     
/* 3010 */     return new ResultSetMetaData(this.fields, this.connection.getUseOldAliasMetadataBehavior());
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
/*      */   protected Array getNativeArray(int i) throws SQLException {
/* 3028 */     throw new NotImplemented();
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
/*      */   protected InputStream getNativeAsciiStream(int columnIndex) throws SQLException {
/* 3058 */     checkRowPos();
/*      */     
/* 3060 */     return getNativeBinaryStream(columnIndex);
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
/*      */   protected BigDecimal getNativeBigDecimal(int columnIndex) throws SQLException {
/* 3079 */     checkColumnBounds(columnIndex);
/*      */     
/* 3081 */     int scale = this.fields[columnIndex - 1].getDecimals();
/*      */     
/* 3083 */     return getNativeBigDecimal(columnIndex, scale);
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
/*      */   protected BigDecimal getNativeBigDecimal(int columnIndex, int scale) throws SQLException {
/* 3102 */     checkColumnBounds(columnIndex);
/*      */     
/* 3104 */     String stringVal = null;
/*      */     
/* 3106 */     Field f = this.fields[columnIndex - 1];
/*      */     
/* 3108 */     if (this.thisRow[columnIndex - 1] == null) {
/* 3109 */       this.wasNullFlag = true;
/*      */       
/* 3111 */       return null;
/*      */     } 
/*      */     
/* 3114 */     this.wasNullFlag = false;
/*      */     
/* 3116 */     switch (f.getSQLType())
/*      */     { case 2:
/*      */       case 3:
/* 3119 */         stringVal = StringUtils.toAsciiString((byte[])this.thisRow[columnIndex - 1]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3126 */         return getBigDecimalFromString(stringVal, columnIndex, scale); }  stringVal = getNativeString(columnIndex); return getBigDecimalFromString(stringVal, columnIndex, scale);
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
/*      */   protected InputStream getNativeBinaryStream(int columnIndex) throws SQLException {
/* 3148 */     checkRowPos();
/*      */     
/* 3150 */     byte[] b = getNativeBytes(columnIndex, false);
/*      */     
/* 3152 */     if (b != null) {
/* 3153 */       return new ByteArrayInputStream(b);
/*      */     }
/*      */     
/* 3156 */     return null;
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
/*      */   protected Blob getNativeBlob(int columnIndex) throws SQLException {
/* 3171 */     checkRowPos();
/*      */     
/* 3173 */     checkColumnBounds(columnIndex);
/*      */     
/* 3175 */     if (this.thisRow[columnIndex - 1] == null) {
/* 3176 */       this.wasNullFlag = true;
/*      */     } else {
/* 3178 */       this.wasNullFlag = false;
/*      */     } 
/*      */     
/* 3181 */     if (this.wasNullFlag) {
/* 3182 */       return null;
/*      */     }
/*      */     
/* 3185 */     int mysqlType = this.fields[columnIndex - 1].getMysqlType();
/*      */     
/* 3187 */     byte[] dataAsBytes = null;
/*      */     
/* 3189 */     switch (mysqlType) {
/*      */       case 249:
/*      */       case 250:
/*      */       case 251:
/*      */       case 252:
/* 3194 */         dataAsBytes = (byte[])this.thisRow[columnIndex - 1];
/*      */         break;
/*      */     } 
/* 3197 */     dataAsBytes = getNativeBytes(columnIndex, false);
/*      */ 
/*      */     
/* 3200 */     if (!this.connection.getEmulateLocators()) {
/* 3201 */       return new Blob(dataAsBytes);
/*      */     }
/*      */     
/* 3204 */     return new BlobFromLocator(this, columnIndex);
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
/*      */   protected byte getNativeByte(int columnIndex) throws SQLException {
/* 3219 */     return getNativeByte(columnIndex, true); } protected byte getNativeByte(int columnIndex, boolean overflowCheck) throws SQLException { long valueAsLong; byte valueAsByte; short valueAsShort;
/*      */     int valueAsInt;
/*      */     float valueAsFloat;
/*      */     double valueAsDouble;
/* 3223 */     checkRowPos();
/*      */     
/* 3225 */     checkColumnBounds(columnIndex);
/*      */     
/* 3227 */     if (this.thisRow[columnIndex - 1] == null) {
/* 3228 */       this.wasNullFlag = true;
/*      */       
/* 3230 */       return 0;
/*      */     } 
/*      */     
/* 3233 */     if (this.thisRow[columnIndex - 1] == null) {
/* 3234 */       this.wasNullFlag = true;
/*      */     } else {
/* 3236 */       this.wasNullFlag = false;
/*      */     } 
/*      */     
/* 3239 */     if (this.wasNullFlag) {
/* 3240 */       return 0;
/*      */     }
/*      */     
/* 3243 */     columnIndex--;
/*      */     
/* 3245 */     Field field = this.fields[columnIndex];
/*      */     
/* 3247 */     switch (field.getMysqlType()) {
/*      */       case 16:
/* 3249 */         valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex + 1);
/*      */         
/* 3251 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (valueAsLong < -128L || valueAsLong > 127L))
/*      */         {
/*      */           
/* 3254 */           throwRangeException(String.valueOf(valueAsLong), columnIndex + 1, -6);
/*      */         }
/*      */ 
/*      */         
/* 3258 */         return (byte)(int)valueAsLong;
/*      */       case 1:
/* 3260 */         valueAsByte = ((byte[])this.thisRow[columnIndex])[0];
/*      */         
/* 3262 */         if (!field.isUnsigned()) {
/* 3263 */           return valueAsByte;
/*      */         }
/*      */         
/* 3266 */         valueAsShort = (valueAsByte >= 0) ? (short)valueAsByte : (short)(valueAsByte + 256);
/*      */ 
/*      */         
/* 3269 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && 
/* 3270 */           valueAsShort > 127) {
/* 3271 */           throwRangeException(String.valueOf(valueAsShort), columnIndex + 1, -6);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3276 */         return (byte)valueAsShort;
/*      */       
/*      */       case 2:
/*      */       case 13:
/* 3280 */         valueAsShort = getNativeShort(columnIndex + 1);
/*      */         
/* 3282 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 3283 */           valueAsShort < -128 || valueAsShort > 127))
/*      */         {
/* 3285 */           throwRangeException(String.valueOf(valueAsShort), columnIndex + 1, -6);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3290 */         return (byte)valueAsShort;
/*      */       case 3:
/*      */       case 9:
/* 3293 */         valueAsInt = getNativeInt(columnIndex + 1, false);
/*      */         
/* 3295 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 3296 */           valueAsInt < -128 || valueAsInt > 127)) {
/* 3297 */           throwRangeException(String.valueOf(valueAsInt), columnIndex + 1, -6);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3302 */         return (byte)valueAsInt;
/*      */       
/*      */       case 4:
/* 3305 */         valueAsFloat = getNativeFloat(columnIndex + 1);
/*      */         
/* 3307 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 3308 */           valueAsFloat < -128.0F || valueAsFloat > 127.0F))
/*      */         {
/*      */           
/* 3311 */           throwRangeException(String.valueOf(valueAsFloat), columnIndex + 1, -6);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3316 */         return (byte)(int)valueAsFloat;
/*      */       
/*      */       case 5:
/* 3319 */         valueAsDouble = getNativeDouble(columnIndex + 1);
/*      */         
/* 3321 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 3322 */           valueAsDouble < -128.0D || valueAsDouble > 127.0D))
/*      */         {
/* 3324 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex + 1, -6);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3329 */         return (byte)(int)valueAsDouble;
/*      */       
/*      */       case 8:
/* 3332 */         valueAsLong = getNativeLong(columnIndex + 1, false, true);
/*      */         
/* 3334 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 3335 */           valueAsLong < -128L || valueAsLong > 127L))
/*      */         {
/* 3337 */           throwRangeException(String.valueOf(valueAsLong), columnIndex + 1, -6);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3342 */         return (byte)(int)valueAsLong;
/*      */     } 
/*      */     
/* 3345 */     if (this.useUsageAdvisor) {
/* 3346 */       issueConversionViaParsingWarning("getByte()", columnIndex, this.thisRow[columnIndex], this.fields[columnIndex], new int[] { 5, 1, 2, 3, 8, 4 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3356 */     return getByteFromString(getNativeString(columnIndex + 1), columnIndex + 1); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected byte[] getNativeBytes(int columnIndex, boolean noConversion) throws SQLException {
/* 3378 */     checkRowPos();
/*      */     
/* 3380 */     checkColumnBounds(columnIndex);
/*      */     
/* 3382 */     if (this.thisRow[columnIndex - 1] == null) {
/* 3383 */       this.wasNullFlag = true;
/*      */     } else {
/* 3385 */       this.wasNullFlag = false;
/*      */     } 
/*      */     
/* 3388 */     if (this.wasNullFlag) {
/* 3389 */       return null;
/*      */     }
/*      */     
/* 3392 */     Field field = this.fields[columnIndex - 1];
/*      */     
/* 3394 */     int mysqlType = field.getMysqlType();
/*      */ 
/*      */ 
/*      */     
/* 3398 */     if (noConversion) {
/* 3399 */       mysqlType = 252;
/*      */     }
/*      */     
/* 3402 */     switch (mysqlType) {
/*      */       case 16:
/*      */       case 249:
/*      */       case 250:
/*      */       case 251:
/*      */       case 252:
/* 3408 */         return (byte[])this.thisRow[columnIndex - 1];
/*      */     } 
/*      */     
/* 3411 */     int sqlType = field.getSQLType();
/*      */     
/* 3413 */     if (sqlType == -3 || sqlType == -2) {
/* 3414 */       return (byte[])this.thisRow[columnIndex - 1];
/*      */     }
/*      */     
/* 3417 */     return getBytesFromString(getNativeString(columnIndex), columnIndex);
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
/*      */   protected Reader getNativeCharacterStream(int columnIndex) throws SQLException {
/* 3438 */     String asString = null;
/*      */     
/* 3440 */     asString = getStringForClob(columnIndex);
/*      */     
/* 3442 */     if (asString == null) {
/* 3443 */       return null;
/*      */     }
/* 3445 */     return getCharacterStreamFromString(asString, columnIndex);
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
/*      */   protected Clob getNativeClob(int columnIndex) throws SQLException {
/* 3460 */     String stringVal = getStringForClob(columnIndex);
/*      */     
/* 3462 */     if (stringVal == null) {
/* 3463 */       return null;
/*      */     }
/*      */     
/* 3466 */     return getClobFromString(stringVal, columnIndex); } private String getNativeConvertToString(int columnIndex, Field field) throws SQLException { boolean booleanVal; byte tinyintVal; short unsignedTinyVal; int intVal; long longVal; float floatVal; double doubleVal;
/*      */     String stringVal;
/*      */     byte[] data;
/*      */     Date dt;
/*      */     Object obj;
/*      */     Time tm;
/*      */     Timestamp tstamp;
/*      */     String result;
/* 3474 */     int sqlType = field.getSQLType();
/* 3475 */     int mysqlType = field.getMysqlType();
/*      */     
/* 3477 */     switch (sqlType) {
/*      */       case -7:
/* 3479 */         return String.valueOf(getNumericRepresentationOfSQLBitType(columnIndex));
/*      */       case 16:
/* 3481 */         booleanVal = getBoolean(columnIndex);
/*      */         
/* 3483 */         if (this.wasNullFlag) {
/* 3484 */           return null;
/*      */         }
/*      */         
/* 3487 */         return String.valueOf(booleanVal);
/*      */       
/*      */       case -6:
/* 3490 */         tinyintVal = getNativeByte(columnIndex, false);
/*      */         
/* 3492 */         if (this.wasNullFlag) {
/* 3493 */           return null;
/*      */         }
/*      */         
/* 3496 */         if (!field.isUnsigned() || tinyintVal >= 0) {
/* 3497 */           return String.valueOf(tinyintVal);
/*      */         }
/*      */         
/* 3500 */         unsignedTinyVal = (short)(tinyintVal & 0xFF);
/*      */         
/* 3502 */         return String.valueOf(unsignedTinyVal);
/*      */ 
/*      */       
/*      */       case 5:
/* 3506 */         intVal = getNativeInt(columnIndex, false);
/*      */         
/* 3508 */         if (this.wasNullFlag) {
/* 3509 */           return null;
/*      */         }
/*      */         
/* 3512 */         if (!field.isUnsigned() || intVal >= 0) {
/* 3513 */           return String.valueOf(intVal);
/*      */         }
/*      */         
/* 3516 */         intVal &= 0xFFFF;
/*      */         
/* 3518 */         return String.valueOf(intVal);
/*      */       
/*      */       case 4:
/* 3521 */         intVal = getNativeInt(columnIndex, false);
/*      */         
/* 3523 */         if (this.wasNullFlag) {
/* 3524 */           return null;
/*      */         }
/*      */         
/* 3527 */         if (!field.isUnsigned() || intVal >= 0 || field.getMysqlType() == 9)
/*      */         {
/*      */           
/* 3530 */           return String.valueOf(intVal);
/*      */         }
/*      */         
/* 3533 */         longVal = intVal & 0xFFFFFFFFL;
/*      */         
/* 3535 */         return String.valueOf(longVal);
/*      */ 
/*      */       
/*      */       case -5:
/* 3539 */         if (!field.isUnsigned()) {
/* 3540 */           longVal = getNativeLong(columnIndex, false, true);
/*      */           
/* 3542 */           if (this.wasNullFlag) {
/* 3543 */             return null;
/*      */           }
/*      */           
/* 3546 */           return String.valueOf(longVal);
/*      */         } 
/*      */         
/* 3549 */         longVal = getNativeLong(columnIndex, false, false);
/*      */         
/* 3551 */         if (this.wasNullFlag) {
/* 3552 */           return null;
/*      */         }
/*      */         
/* 3555 */         return String.valueOf(convertLongToUlong(longVal));
/*      */       case 7:
/* 3557 */         floatVal = getNativeFloat(columnIndex);
/*      */         
/* 3559 */         if (this.wasNullFlag) {
/* 3560 */           return null;
/*      */         }
/*      */         
/* 3563 */         return String.valueOf(floatVal);
/*      */       
/*      */       case 6:
/*      */       case 8:
/* 3567 */         doubleVal = getNativeDouble(columnIndex);
/*      */         
/* 3569 */         if (this.wasNullFlag) {
/* 3570 */           return null;
/*      */         }
/*      */         
/* 3573 */         return String.valueOf(doubleVal);
/*      */       
/*      */       case 2:
/*      */       case 3:
/* 3577 */         stringVal = StringUtils.toAsciiString((byte[])this.thisRow[columnIndex - 1]);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3582 */         if (stringVal != null) {
/* 3583 */           BigDecimal val; this.wasNullFlag = false;
/*      */           
/* 3585 */           if (stringVal.length() == 0) {
/* 3586 */             val = new BigDecimal(0.0D);
/*      */             
/* 3588 */             return val.toString();
/*      */           } 
/*      */           
/*      */           try {
/* 3592 */             val = new BigDecimal(stringVal);
/* 3593 */           } catch (NumberFormatException ex) {
/* 3594 */             throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal", new Object[] { stringVal, new Integer(columnIndex) }), "S1009");
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 3601 */           return val.toString();
/*      */         } 
/*      */         
/* 3604 */         this.wasNullFlag = true;
/*      */         
/* 3606 */         return null;
/*      */ 
/*      */       
/*      */       case -1:
/*      */       case 1:
/*      */       case 12:
/* 3612 */         return extractStringFromNativeColumn(columnIndex, mysqlType);
/*      */       
/*      */       case -4:
/*      */       case -3:
/*      */       case -2:
/* 3617 */         if (!field.isBlob())
/* 3618 */           return extractStringFromNativeColumn(columnIndex, mysqlType); 
/* 3619 */         if (!field.isBinary()) {
/* 3620 */           return extractStringFromNativeColumn(columnIndex, mysqlType);
/*      */         }
/* 3622 */         data = getBytes(columnIndex);
/* 3623 */         obj = data;
/*      */         
/* 3625 */         if (data != null && data.length >= 2) {
/* 3626 */           if (data[0] == -84 && data[1] == -19) {
/*      */             
/*      */             try {
/* 3629 */               ByteArrayInputStream bytesIn = new ByteArrayInputStream(data);
/*      */               
/* 3631 */               ObjectInputStream objIn = new ObjectInputStream(bytesIn);
/*      */               
/* 3633 */               obj = objIn.readObject();
/* 3634 */               objIn.close();
/* 3635 */               bytesIn.close();
/* 3636 */             } catch (ClassNotFoundException cnfe) {
/* 3637 */               throw SQLError.createSQLException(Messages.getString("ResultSet.Class_not_found___91") + cnfe.toString() + Messages.getString("ResultSet._while_reading_serialized_object_92"));
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             }
/* 3643 */             catch (IOException ex) {
/* 3644 */               obj = data;
/*      */             } 
/*      */           }
/*      */           
/* 3648 */           return obj.toString();
/*      */         } 
/*      */         
/* 3651 */         return extractStringFromNativeColumn(columnIndex, mysqlType);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 91:
/* 3657 */         if (mysqlType == 13) {
/* 3658 */           short shortVal = getNativeShort(columnIndex);
/*      */           
/* 3660 */           if (!this.connection.getYearIsDateType()) {
/*      */             
/* 3662 */             if (this.wasNullFlag) {
/* 3663 */               return null;
/*      */             }
/*      */             
/* 3666 */             return String.valueOf(shortVal);
/*      */           } 
/*      */           
/* 3669 */           if (field.getLength() == 2L) {
/*      */             
/* 3671 */             if (shortVal <= 69) {
/* 3672 */               shortVal = (short)(shortVal + 100);
/*      */             }
/*      */             
/* 3675 */             shortVal = (short)(shortVal + 1900);
/*      */           } 
/*      */           
/* 3678 */           return fastDateCreate(null, shortVal, 1, 1).toString();
/*      */         } 
/*      */ 
/*      */         
/* 3682 */         dt = getNativeDate(columnIndex);
/*      */         
/* 3684 */         if (dt == null) {
/* 3685 */           return null;
/*      */         }
/*      */         
/* 3688 */         return String.valueOf(dt);
/*      */       
/*      */       case 92:
/* 3691 */         tm = getNativeTime(columnIndex, null, this.defaultTimeZone, false);
/*      */         
/* 3693 */         if (tm == null) {
/* 3694 */           return null;
/*      */         }
/*      */         
/* 3697 */         return String.valueOf(tm);
/*      */       
/*      */       case 93:
/* 3700 */         tstamp = getNativeTimestamp(columnIndex, null, this.defaultTimeZone, false);
/*      */ 
/*      */         
/* 3703 */         if (tstamp == null) {
/* 3704 */           return null;
/*      */         }
/*      */         
/* 3707 */         result = String.valueOf(tstamp);
/*      */         
/* 3709 */         if (!this.connection.getNoDatetimeStringSync()) {
/* 3710 */           return result;
/*      */         }
/*      */         
/* 3713 */         if (result.endsWith(".0")) {
/* 3714 */           return result.substring(0, result.length() - 2);
/*      */         }
/*      */         break;
/*      */     } 
/* 3718 */     return extractStringFromNativeColumn(columnIndex, mysqlType); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Date getNativeDate(int columnIndex) throws SQLException {
/* 3734 */     return getNativeDate(columnIndex, null);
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
/*      */   protected Date getNativeDate(int columnIndex, TimeZone tz) throws SQLException {
/* 3755 */     checkRowPos();
/* 3756 */     checkColumnBounds(columnIndex);
/*      */     
/* 3758 */     int mysqlType = this.fields[columnIndex - 1].getMysqlType();
/*      */     
/* 3760 */     if (mysqlType == 10) {
/* 3761 */       byte[] bits = (byte[])this.thisRow[columnIndex - 1];
/*      */       
/* 3763 */       if (bits == null) {
/* 3764 */         this.wasNullFlag = true;
/*      */         
/* 3766 */         return null;
/*      */       } 
/*      */       
/* 3769 */       this.wasNullFlag = false;
/*      */       
/* 3771 */       Date dateToReturn = null;
/*      */       
/* 3773 */       int year = 0;
/* 3774 */       int month = 0;
/* 3775 */       int day = 0;
/*      */       
/* 3777 */       int hour = 0;
/* 3778 */       int minute = 0;
/* 3779 */       int seconds = 0;
/*      */       
/* 3781 */       if (bits.length != 0) {
/* 3782 */         year = bits[0] & 0xFF | (bits[1] & 0xFF) << 8;
/*      */         
/* 3784 */         month = bits[2];
/* 3785 */         day = bits[3];
/*      */       } 
/*      */       
/* 3788 */       if (year == 0 && month == 0 && day == 0) {
/* 3789 */         if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */           
/* 3791 */           this.wasNullFlag = true;
/*      */           
/* 3793 */           return null;
/* 3794 */         }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */         {
/* 3796 */           throw SQLError.createSQLException("Value '0000-00-00' can not be represented as java.sql.Date", "S1009");
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3801 */         year = 1;
/* 3802 */         month = 1;
/* 3803 */         day = 1;
/*      */       } 
/*      */       
/* 3806 */       return fastDateCreate(getCalendarInstanceForSessionOrNew(), year, month, day);
/*      */     } 
/*      */ 
/*      */     
/* 3810 */     boolean rollForward = (tz != null && !tz.equals(getDefaultTimeZone()));
/*      */     
/* 3812 */     return (Date)getNativeDateTimeValue(columnIndex, null, 91, mysqlType, tz, rollForward);
/*      */   }
/*      */ 
/*      */   
/*      */   private Date getNativeDateViaParseConversion(int columnIndex) throws SQLException {
/* 3817 */     if (this.useUsageAdvisor) {
/* 3818 */       issueConversionViaParsingWarning("getDate()", columnIndex, this.thisRow[columnIndex - 1], this.fields[columnIndex - 1], new int[] { 10 });
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 3823 */     String stringVal = getNativeString(columnIndex);
/*      */     
/* 3825 */     return getDateFromString(stringVal, columnIndex);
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
/*      */   protected double getNativeDouble(int columnIndex) throws SQLException {
/*      */     byte[] bits;
/*      */     long valueAsLong;
/*      */     BigInteger asBigInt;
/* 3840 */     checkRowPos();
/* 3841 */     checkColumnBounds(columnIndex);
/*      */     
/* 3843 */     columnIndex--;
/*      */     
/* 3845 */     if (this.thisRow[columnIndex] == null) {
/* 3846 */       this.wasNullFlag = true;
/*      */       
/* 3848 */       return 0.0D;
/*      */     } 
/*      */     
/* 3851 */     this.wasNullFlag = false;
/*      */     
/* 3853 */     Field f = this.fields[columnIndex];
/*      */     
/* 3855 */     switch (f.getMysqlType()) {
/*      */       case 5:
/* 3857 */         bits = (byte[])this.thisRow[columnIndex];
/*      */         
/* 3859 */         valueAsLong = (bits[0] & 0xFF) | (bits[1] & 0xFF) << 8L | (bits[2] & 0xFF) << 16L | (bits[3] & 0xFF) << 24L | (bits[4] & 0xFF) << 32L | (bits[5] & 0xFF) << 40L | (bits[6] & 0xFF) << 48L | (bits[7] & 0xFF) << 56L;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3868 */         return Double.longBitsToDouble(valueAsLong);
/*      */       case 1:
/* 3870 */         if (!f.isUnsigned()) {
/* 3871 */           return getNativeByte(columnIndex + 1);
/*      */         }
/*      */         
/* 3874 */         return getNativeShort(columnIndex + 1);
/*      */       case 2:
/*      */       case 13:
/* 3877 */         if (!f.isUnsigned()) {
/* 3878 */           return getNativeShort(columnIndex + 1);
/*      */         }
/*      */         
/* 3881 */         return getNativeInt(columnIndex + 1);
/*      */       case 3:
/*      */       case 9:
/* 3884 */         if (!f.isUnsigned()) {
/* 3885 */           return getNativeInt(columnIndex + 1);
/*      */         }
/*      */         
/* 3888 */         return getNativeLong(columnIndex + 1);
/*      */       case 8:
/* 3890 */         valueAsLong = getNativeLong(columnIndex + 1);
/*      */         
/* 3892 */         if (!f.isUnsigned()) {
/* 3893 */           return valueAsLong;
/*      */         }
/*      */         
/* 3896 */         asBigInt = convertLongToUlong(valueAsLong);
/*      */ 
/*      */ 
/*      */         
/* 3900 */         return asBigInt.doubleValue();
/*      */       case 4:
/* 3902 */         return getNativeFloat(columnIndex + 1);
/*      */       case 16:
/* 3904 */         return getNumericRepresentationOfSQLBitType(columnIndex + 1);
/*      */     } 
/*      */     
/* 3907 */     if (this.useUsageAdvisor) {
/* 3908 */       issueConversionViaParsingWarning("getDouble()", columnIndex, this.thisRow[columnIndex], this.fields[columnIndex], new int[] { 5, 1, 2, 3, 8, 4 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3918 */     String stringVal = getNativeString(columnIndex + 1);
/*      */     
/* 3920 */     return getDoubleFromString(stringVal, columnIndex + 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected float getNativeFloat(int columnIndex) throws SQLException {
/*      */     long valueAsLong;
/*      */     Double valueAsDouble;
/*      */     float valueAsFloat;
/*      */     BigInteger asBigInt;
/*      */     byte[] bits;
/*      */     int asInt;
/* 3936 */     checkRowPos();
/* 3937 */     checkColumnBounds(columnIndex);
/*      */     
/* 3939 */     columnIndex--;
/*      */     
/* 3941 */     if (this.thisRow[columnIndex] == null) {
/* 3942 */       this.wasNullFlag = true;
/*      */       
/* 3944 */       return 0.0F;
/*      */     } 
/*      */     
/* 3947 */     this.wasNullFlag = false;
/*      */     
/* 3949 */     Field f = this.fields[columnIndex];
/*      */     
/* 3951 */     switch (f.getMysqlType()) {
/*      */       case 16:
/* 3953 */         valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex + 1);
/*      */         
/* 3955 */         return (float)valueAsLong;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 5:
/* 3962 */         valueAsDouble = new Double(getNativeDouble(columnIndex + 1));
/*      */         
/* 3964 */         valueAsFloat = valueAsDouble.floatValue();
/*      */         
/* 3966 */         if ((this.connection.getJdbcCompliantTruncationForReads() && valueAsFloat == Float.NEGATIVE_INFINITY) || valueAsFloat == Float.POSITIVE_INFINITY)
/*      */         {
/*      */           
/* 3969 */           throwRangeException(valueAsDouble.toString(), columnIndex + 1, 6);
/*      */         }
/*      */ 
/*      */         
/* 3973 */         return (float)getNativeDouble(columnIndex + 1);
/*      */       case 1:
/* 3975 */         if (!f.isUnsigned()) {
/* 3976 */           return getNativeByte(columnIndex + 1);
/*      */         }
/*      */         
/* 3979 */         return getNativeShort(columnIndex + 1);
/*      */       case 2:
/*      */       case 13:
/* 3982 */         if (!f.isUnsigned()) {
/* 3983 */           return getNativeShort(columnIndex + 1);
/*      */         }
/*      */         
/* 3986 */         return getNativeInt(columnIndex + 1);
/*      */       case 3:
/*      */       case 9:
/* 3989 */         if (!f.isUnsigned()) {
/* 3990 */           return getNativeInt(columnIndex + 1);
/*      */         }
/*      */         
/* 3993 */         return (float)getNativeLong(columnIndex + 1);
/*      */       case 8:
/* 3995 */         valueAsLong = getNativeLong(columnIndex + 1);
/*      */         
/* 3997 */         if (!f.isUnsigned()) {
/* 3998 */           return (float)valueAsLong;
/*      */         }
/*      */         
/* 4001 */         asBigInt = convertLongToUlong(valueAsLong);
/*      */ 
/*      */ 
/*      */         
/* 4005 */         return asBigInt.floatValue();
/*      */       case 4:
/* 4007 */         bits = (byte[])this.thisRow[columnIndex];
/*      */         
/* 4009 */         asInt = bits[0] & 0xFF | (bits[1] & 0xFF) << 8 | (bits[2] & 0xFF) << 16 | (bits[3] & 0xFF) << 24;
/*      */ 
/*      */         
/* 4012 */         return Float.intBitsToFloat(asInt);
/*      */     } 
/*      */ 
/*      */     
/* 4016 */     if (this.useUsageAdvisor) {
/* 4017 */       issueConversionViaParsingWarning("getFloat()", columnIndex, this.thisRow[columnIndex], this.fields[columnIndex], new int[] { 5, 1, 2, 3, 8, 4 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4027 */     String stringVal = getNativeString(columnIndex + 1);
/*      */     
/* 4029 */     return getFloatFromString(stringVal, columnIndex + 1);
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
/*      */   protected int getNativeInt(int columnIndex) throws SQLException {
/* 4045 */     return getNativeInt(columnIndex, true); } protected int getNativeInt(int columnIndex, boolean overflowCheck) throws SQLException { long valueAsLong; byte tinyintVal; short asShort;
/*      */     byte[] bits;
/*      */     int valueAsInt;
/*      */     double valueAsDouble;
/* 4049 */     checkRowPos();
/* 4050 */     checkColumnBounds(columnIndex);
/*      */     
/* 4052 */     columnIndex--;
/*      */     
/* 4054 */     if (this.thisRow[columnIndex] == null) {
/* 4055 */       this.wasNullFlag = true;
/*      */       
/* 4057 */       return 0;
/*      */     } 
/*      */     
/* 4060 */     this.wasNullFlag = false;
/*      */     
/* 4062 */     Field f = this.fields[columnIndex];
/*      */     
/* 4064 */     switch (f.getMysqlType()) {
/*      */       case 16:
/* 4066 */         valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex + 1);
/*      */         
/* 4068 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (valueAsLong < -2147483648L || valueAsLong > 2147483647L))
/*      */         {
/*      */           
/* 4071 */           throwRangeException(String.valueOf(valueAsLong), columnIndex + 1, 4);
/*      */         }
/*      */ 
/*      */         
/* 4075 */         return (short)(int)valueAsLong;
/*      */       case 1:
/* 4077 */         tinyintVal = getNativeByte(columnIndex + 1, false);
/*      */         
/* 4079 */         if (!f.isUnsigned() || tinyintVal >= 0) {
/* 4080 */           return tinyintVal;
/*      */         }
/*      */         
/* 4083 */         return tinyintVal + 256;
/*      */       case 2:
/*      */       case 13:
/* 4086 */         asShort = getNativeShort(columnIndex + 1, false);
/*      */         
/* 4088 */         if (!f.isUnsigned() || asShort >= 0) {
/* 4089 */           return asShort;
/*      */         }
/*      */         
/* 4092 */         return asShort + 65536;
/*      */       case 3:
/*      */       case 9:
/* 4095 */         bits = (byte[])this.thisRow[columnIndex];
/*      */         
/* 4097 */         valueAsInt = bits[0] & 0xFF | (bits[1] & 0xFF) << 8 | (bits[2] & 0xFF) << 16 | (bits[3] & 0xFF) << 24;
/*      */ 
/*      */         
/* 4100 */         if (!f.isUnsigned()) {
/* 4101 */           return valueAsInt;
/*      */         }
/*      */         
/* 4104 */         valueAsLong = (valueAsInt >= 0) ? valueAsInt : (valueAsInt + 4294967296L);
/*      */ 
/*      */         
/* 4107 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && valueAsLong > 2147483647L)
/*      */         {
/* 4109 */           throwRangeException(String.valueOf(valueAsLong), columnIndex + 1, 4);
/*      */         }
/*      */ 
/*      */         
/* 4113 */         return (int)valueAsLong;
/*      */       case 8:
/* 4115 */         valueAsLong = getNativeLong(columnIndex + 1, false, true);
/*      */         
/* 4117 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4118 */           valueAsLong < -2147483648L || valueAsLong > 2147483647L))
/*      */         {
/* 4120 */           throwRangeException(String.valueOf(valueAsLong), columnIndex + 1, 4);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4125 */         return (int)valueAsLong;
/*      */       case 5:
/* 4127 */         valueAsDouble = getNativeDouble(columnIndex + 1);
/*      */         
/* 4129 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4130 */           valueAsDouble < -2.147483648E9D || valueAsDouble > 2.147483647E9D))
/*      */         {
/* 4132 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex + 1, 4);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4137 */         return (int)valueAsDouble;
/*      */       case 4:
/* 4139 */         valueAsDouble = getNativeFloat(columnIndex + 1);
/*      */         
/* 4141 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4142 */           valueAsDouble < -2.147483648E9D || valueAsDouble > 2.147483647E9D))
/*      */         {
/* 4144 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex + 1, 4);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4149 */         return (int)valueAsDouble;
/*      */     } 
/*      */ 
/*      */     
/* 4153 */     if (this.useUsageAdvisor) {
/* 4154 */       issueConversionViaParsingWarning("getInt()", columnIndex, this.thisRow[columnIndex], this.fields[columnIndex], new int[] { 5, 1, 2, 3, 8, 4 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4164 */     String stringVal = getNativeString(columnIndex + 1);
/*      */     
/* 4166 */     return getIntFromString(stringVal, columnIndex + 1); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected long getNativeLong(int columnIndex) throws SQLException {
/* 4182 */     return getNativeLong(columnIndex, true, true); } protected long getNativeLong(int columnIndex, boolean overflowCheck, boolean expandUnsignedLong) throws SQLException { int asInt;
/*      */     byte[] bits;
/*      */     long valueAsLong;
/*      */     BigInteger asBigInt;
/*      */     double valueAsDouble;
/* 4187 */     checkRowPos();
/* 4188 */     checkColumnBounds(columnIndex);
/*      */     
/* 4190 */     columnIndex--;
/*      */     
/* 4192 */     if (this.thisRow[columnIndex] == null) {
/* 4193 */       this.wasNullFlag = true;
/*      */       
/* 4195 */       return 0L;
/*      */     } 
/*      */     
/* 4198 */     this.wasNullFlag = false;
/*      */     
/* 4200 */     Field f = this.fields[columnIndex];
/*      */     
/* 4202 */     switch (f.getMysqlType()) {
/*      */       case 16:
/* 4204 */         return getNumericRepresentationOfSQLBitType(columnIndex + 1);
/*      */       case 1:
/* 4206 */         if (!f.isUnsigned()) {
/* 4207 */           return getNativeByte(columnIndex + 1);
/*      */         }
/*      */         
/* 4210 */         return getNativeInt(columnIndex + 1);
/*      */       case 2:
/* 4212 */         if (!f.isUnsigned()) {
/* 4213 */           return getNativeShort(columnIndex + 1);
/*      */         }
/*      */         
/* 4216 */         return getNativeInt(columnIndex + 1, false);
/*      */       
/*      */       case 13:
/* 4219 */         return getNativeShort(columnIndex + 1);
/*      */       case 3:
/*      */       case 9:
/* 4222 */         asInt = getNativeInt(columnIndex + 1, false);
/*      */         
/* 4224 */         if (!f.isUnsigned() || asInt >= 0) {
/* 4225 */           return asInt;
/*      */         }
/*      */         
/* 4228 */         return asInt + 4294967296L;
/*      */       
/*      */       case 8:
/* 4231 */         bits = (byte[])this.thisRow[columnIndex];
/*      */         
/* 4233 */         valueAsLong = (bits[0] & 0xFF) | (bits[1] & 0xFF) << 8L | (bits[2] & 0xFF) << 16L | (bits[3] & 0xFF) << 24L | (bits[4] & 0xFF) << 32L | (bits[5] & 0xFF) << 40L | (bits[6] & 0xFF) << 48L | (bits[7] & 0xFF) << 56L;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4242 */         if (!f.isUnsigned() || !expandUnsignedLong) {
/* 4243 */           return valueAsLong;
/*      */         }
/*      */         
/* 4246 */         asBigInt = convertLongToUlong(valueAsLong);
/*      */         
/* 4248 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (asBigInt.compareTo(new BigInteger(String.valueOf(Long.MAX_VALUE))) > 0 || asBigInt.compareTo(new BigInteger(String.valueOf(Long.MIN_VALUE))) < 0))
/*      */         {
/*      */           
/* 4251 */           throwRangeException(asBigInt.toString(), columnIndex + 1, -5);
/*      */         }
/*      */ 
/*      */         
/* 4255 */         return getLongFromString(asBigInt.toString(), columnIndex + 1);
/*      */       
/*      */       case 5:
/* 4258 */         valueAsDouble = getNativeDouble(columnIndex + 1);
/*      */         
/* 4260 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4261 */           valueAsDouble < -9.223372036854776E18D || valueAsDouble > 9.223372036854776E18D))
/*      */         {
/* 4263 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex + 1, -5);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4268 */         return (long)valueAsDouble;
/*      */       case 4:
/* 4270 */         valueAsDouble = getNativeFloat(columnIndex + 1);
/*      */         
/* 4272 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4273 */           valueAsDouble < -9.223372036854776E18D || valueAsDouble > 9.223372036854776E18D))
/*      */         {
/* 4275 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex + 1, -5);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4280 */         return (long)valueAsDouble;
/*      */     } 
/*      */     
/* 4283 */     if (this.useUsageAdvisor) {
/* 4284 */       issueConversionViaParsingWarning("getLong()", columnIndex, this.thisRow[columnIndex], this.fields[columnIndex], new int[] { 5, 1, 2, 3, 8, 4 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4294 */     String stringVal = getNativeString(columnIndex + 1);
/*      */     
/* 4296 */     return getLongFromString(stringVal, columnIndex + 1); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Ref getNativeRef(int i) throws SQLException {
/* 4314 */     throw new NotImplemented();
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
/*      */   protected short getNativeShort(int columnIndex) throws SQLException {
/* 4329 */     return getNativeShort(columnIndex, true); } protected short getNativeShort(int columnIndex, boolean overflowCheck) throws SQLException { byte tinyintVal, bits[]; short asShort; int valueAsInt; long valueAsLong;
/*      */     BigInteger asBigInt;
/*      */     double valueAsDouble;
/*      */     float valueAsFloat;
/* 4333 */     checkRowPos();
/* 4334 */     checkColumnBounds(columnIndex);
/*      */     
/* 4336 */     columnIndex--;
/*      */     
/* 4338 */     if (this.thisRow[columnIndex] == null) {
/* 4339 */       this.wasNullFlag = true;
/*      */       
/* 4341 */       return 0;
/*      */     } 
/*      */     
/* 4344 */     this.wasNullFlag = false;
/*      */     
/* 4346 */     Field f = this.fields[columnIndex];
/*      */     
/* 4348 */     switch (f.getMysqlType()) {
/*      */       
/*      */       case 1:
/* 4351 */         tinyintVal = getNativeByte(columnIndex + 1, false);
/*      */         
/* 4353 */         if (!f.isUnsigned() || tinyintVal >= 0) {
/* 4354 */           return (short)tinyintVal;
/*      */         }
/*      */         
/* 4357 */         return (short)(tinyintVal + 256);
/*      */       case 2:
/*      */       case 13:
/* 4360 */         bits = (byte[])this.thisRow[columnIndex];
/*      */         
/* 4362 */         asShort = (short)(bits[0] & 0xFF | (bits[1] & 0xFF) << 8);
/*      */         
/* 4364 */         if (!f.isUnsigned()) {
/* 4365 */           return asShort;
/*      */         }
/*      */         
/* 4368 */         valueAsInt = asShort & 0xFFFF;
/*      */         
/* 4370 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && valueAsInt > 32767)
/*      */         {
/* 4372 */           throwRangeException(String.valueOf(valueAsInt), columnIndex + 1, 5);
/*      */         }
/*      */ 
/*      */         
/* 4376 */         return (short)valueAsInt;
/*      */       case 3:
/*      */       case 9:
/* 4379 */         if (!f.isUnsigned()) {
/* 4380 */           valueAsInt = getNativeInt(columnIndex + 1, false);
/*      */           
/* 4382 */           if ((overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && valueAsInt > 32767) || valueAsInt < -32768)
/*      */           {
/*      */             
/* 4385 */             throwRangeException(String.valueOf(valueAsInt), columnIndex + 1, 5);
/*      */           }
/*      */ 
/*      */           
/* 4389 */           return (short)valueAsInt;
/*      */         } 
/*      */         
/* 4392 */         valueAsLong = getNativeLong(columnIndex + 1, false, true);
/*      */         
/* 4394 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && valueAsLong > 32767L)
/*      */         {
/* 4396 */           throwRangeException(String.valueOf(valueAsLong), columnIndex + 1, 5);
/*      */         }
/*      */ 
/*      */         
/* 4400 */         return (short)(int)valueAsLong;
/*      */       
/*      */       case 8:
/* 4403 */         valueAsLong = getNativeLong(columnIndex + 1, false, false);
/*      */         
/* 4405 */         if (!f.isUnsigned()) {
/* 4406 */           if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4407 */             valueAsLong < -32768L || valueAsLong > 32767L))
/*      */           {
/* 4409 */             throwRangeException(String.valueOf(valueAsLong), columnIndex + 1, 5);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 4414 */           return (short)(int)valueAsLong;
/*      */         } 
/*      */         
/* 4417 */         asBigInt = convertLongToUlong(valueAsLong);
/*      */         
/* 4419 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (asBigInt.compareTo(new BigInteger(String.valueOf(32767))) > 0 || asBigInt.compareTo(new BigInteger(String.valueOf(-32768))) < 0))
/*      */         {
/*      */           
/* 4422 */           throwRangeException(asBigInt.toString(), columnIndex + 1, 5);
/*      */         }
/*      */ 
/*      */         
/* 4426 */         return (short)getIntFromString(asBigInt.toString(), columnIndex + 1);
/*      */       
/*      */       case 5:
/* 4429 */         valueAsDouble = getNativeDouble(columnIndex + 1);
/*      */         
/* 4431 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4432 */           valueAsDouble < -32768.0D || valueAsDouble > 32767.0D))
/*      */         {
/* 4434 */           throwRangeException(String.valueOf(valueAsDouble), columnIndex + 1, 5);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4439 */         return (short)(int)valueAsDouble;
/*      */       case 4:
/* 4441 */         valueAsFloat = getNativeFloat(columnIndex + 1);
/*      */         
/* 4443 */         if (overflowCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 4444 */           valueAsFloat < -32768.0F || valueAsFloat > 32767.0F))
/*      */         {
/* 4446 */           throwRangeException(String.valueOf(valueAsFloat), columnIndex + 1, 5);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4451 */         return (short)(int)valueAsFloat;
/*      */     } 
/*      */     
/* 4454 */     if (this.useUsageAdvisor) {
/* 4455 */       issueConversionViaParsingWarning("getShort()", columnIndex, this.thisRow[columnIndex], this.fields[columnIndex], new int[] { 5, 1, 2, 3, 8, 4 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4465 */     String stringVal = getNativeString(columnIndex + 1);
/*      */     
/* 4467 */     return getShortFromString(stringVal, columnIndex + 1); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getNativeString(int columnIndex) throws SQLException {
/* 4483 */     checkRowPos();
/* 4484 */     checkColumnBounds(columnIndex);
/*      */     
/* 4486 */     if (this.fields == null) {
/* 4487 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Query_generated_no_fields_for_ResultSet_133"), "S1002");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4494 */     if (this.thisRow[columnIndex - 1] == null) {
/* 4495 */       this.wasNullFlag = true;
/*      */       
/* 4497 */       return null;
/*      */     } 
/*      */     
/* 4500 */     this.wasNullFlag = false;
/*      */     
/* 4502 */     String stringVal = null;
/*      */     
/* 4504 */     if (this.thisRow[columnIndex - 1] instanceof String) {
/* 4505 */       return (String)this.thisRow[columnIndex - 1];
/*      */     }
/*      */     
/* 4508 */     Field field = this.fields[columnIndex - 1];
/*      */ 
/*      */     
/* 4511 */     stringVal = getNativeConvertToString(columnIndex, field);
/*      */     
/* 4513 */     if (field.isZeroFill() && stringVal != null) {
/* 4514 */       int origLength = stringVal.length();
/*      */       
/* 4516 */       StringBuffer zeroFillBuf = new StringBuffer(origLength);
/*      */       
/* 4518 */       long numZeros = field.getLength() - origLength;
/*      */       long i;
/* 4520 */       for (i = 0L; i < numZeros; i++) {
/* 4521 */         zeroFillBuf.append('0');
/*      */       }
/*      */       
/* 4524 */       zeroFillBuf.append(stringVal);
/*      */       
/* 4526 */       stringVal = zeroFillBuf.toString();
/*      */     } 
/*      */     
/* 4529 */     return stringVal;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Time getNativeTime(int columnIndex, Calendar targetCalendar, TimeZone tz, boolean rollForward) throws SQLException {
/* 4536 */     checkRowPos();
/* 4537 */     checkColumnBounds(columnIndex);
/*      */     
/* 4539 */     if (this.thisRow[columnIndex - 1] == null) {
/* 4540 */       this.wasNullFlag = true;
/*      */       
/* 4542 */       return null;
/*      */     } 
/* 4544 */     this.wasNullFlag = false;
/*      */ 
/*      */     
/* 4547 */     int mysqlType = this.fields[columnIndex - 1].getMysqlType();
/*      */     
/* 4549 */     if (mysqlType == 11) {
/*      */       
/* 4551 */       byte[] bits = (byte[])this.thisRow[columnIndex - 1];
/*      */       
/* 4553 */       int length = bits.length;
/* 4554 */       int hour = 0;
/* 4555 */       int minute = 0;
/* 4556 */       int seconds = 0;
/*      */       
/* 4558 */       if (length != 0) {
/*      */ 
/*      */         
/* 4561 */         hour = bits[5];
/* 4562 */         minute = bits[6];
/* 4563 */         seconds = bits[7];
/*      */       } 
/*      */       
/* 4566 */       Calendar sessionCalendar = getCalendarInstanceForSessionOrNew();
/*      */       
/* 4568 */       synchronized (sessionCalendar) {
/* 4569 */         Time time = TimeUtil.fastTimeCreate(sessionCalendar, hour, minute, seconds);
/*      */ 
/*      */ 
/*      */         
/* 4573 */         Time adjustedTime = TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, time, this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4579 */         return adjustedTime;
/*      */       } 
/*      */     } 
/*      */     
/* 4583 */     return (Time)getNativeDateTimeValue(columnIndex, targetCalendar, 92, mysqlType, tz, rollForward);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Time getNativeTimeViaParseConversion(int columnIndex, Calendar targetCalendar, TimeZone tz, boolean rollForward) throws SQLException {
/* 4590 */     if (this.useUsageAdvisor) {
/* 4591 */       issueConversionViaParsingWarning("getTime()", columnIndex, this.thisRow[columnIndex - 1], this.fields[columnIndex - 1], new int[] { 11 });
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 4596 */     String strTime = getNativeString(columnIndex);
/*      */     
/* 4598 */     return getTimeFromString(strTime, targetCalendar, columnIndex, tz, rollForward);
/*      */   }
/*      */   
/*      */   private Timestamp getNativeTimestamp(int columnIndex, Calendar targetCalendar, TimeZone tz, boolean rollForward) throws SQLException {
/*      */     byte[] bits;
/*      */     int length, year, month, day, hour, minute, seconds, nanos;
/*      */     Calendar sessionCalendar;
/* 4605 */     checkRowPos();
/* 4606 */     checkColumnBounds(columnIndex);
/*      */     
/* 4608 */     if (this.thisRow[columnIndex - 1] == null) {
/* 4609 */       this.wasNullFlag = true;
/*      */       
/* 4611 */       return null;
/*      */     } 
/*      */     
/* 4614 */     this.wasNullFlag = false;
/*      */     
/* 4616 */     int mysqlType = this.fields[columnIndex - 1].getMysqlType();
/*      */     
/* 4618 */     switch (mysqlType) {
/*      */       case 7:
/*      */       case 12:
/* 4621 */         bits = (byte[])this.thisRow[columnIndex - 1];
/*      */         
/* 4623 */         length = bits.length;
/*      */         
/* 4625 */         year = 0;
/* 4626 */         month = 0;
/* 4627 */         day = 0;
/*      */         
/* 4629 */         hour = 0;
/* 4630 */         minute = 0;
/* 4631 */         seconds = 0;
/*      */         
/* 4633 */         nanos = 0;
/*      */         
/* 4635 */         if (length != 0) {
/* 4636 */           year = bits[0] & 0xFF | (bits[1] & 0xFF) << 8;
/* 4637 */           month = bits[2];
/* 4638 */           day = bits[3];
/*      */           
/* 4640 */           if (length > 4) {
/* 4641 */             hour = bits[4];
/* 4642 */             minute = bits[5];
/* 4643 */             seconds = bits[6];
/*      */           } 
/*      */           
/* 4646 */           if (length > 7) {
/* 4647 */             nanos = bits[7] & 0xFF | (bits[8] & 0xFF) << 8 | (bits[9] & 0xFF) << 16 | (bits[10] & 0xFF) << 24;
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 4653 */         if (year == 0 && month == 0 && day == 0) {
/* 4654 */           if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */             
/* 4656 */             this.wasNullFlag = true;
/*      */             
/* 4658 */             return null;
/* 4659 */           }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */           {
/* 4661 */             throw SQLError.createSQLException("Value '0000-00-00' can not be represented as java.sql.Timestamp", "S1009");
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 4666 */           year = 1;
/* 4667 */           month = 1;
/* 4668 */           day = 1;
/*      */         } 
/*      */         
/* 4671 */         sessionCalendar = this.connection.getUseJDBCCompliantTimezoneShift() ? this.connection.getUtcCalendar() : getCalendarInstanceForSessionOrNew();
/*      */ 
/*      */ 
/*      */         
/* 4675 */         synchronized (sessionCalendar) {
/* 4676 */           Timestamp ts = fastTimestampCreate(sessionCalendar, year, month, day, hour, minute, seconds, nanos);
/*      */ 
/*      */ 
/*      */           
/* 4680 */           Timestamp adjustedTs = TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, ts, this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 4686 */           return adjustedTs;
/*      */         } 
/*      */     } 
/*      */     
/* 4690 */     return (Timestamp)getNativeDateTimeValue(columnIndex, targetCalendar, 93, mysqlType, tz, rollForward);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Timestamp getNativeTimestampViaParseConversion(int columnIndex, Calendar targetCalendar, TimeZone tz, boolean rollForward) throws SQLException {
/* 4698 */     if (this.useUsageAdvisor) {
/* 4699 */       issueConversionViaParsingWarning("getTimestamp()", columnIndex, this.thisRow[columnIndex - 1], this.fields[columnIndex - 1], new int[] { 7, 12 });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4705 */     String strTimestamp = getNativeString(columnIndex);
/*      */     
/* 4707 */     return getTimestampFromString(columnIndex, targetCalendar, strTimestamp, tz, rollForward);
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
/*      */   protected InputStream getNativeUnicodeStream(int columnIndex) throws SQLException {
/* 4734 */     checkRowPos();
/*      */     
/* 4736 */     return getBinaryStream(columnIndex);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected URL getNativeURL(int colIndex) throws SQLException {
/* 4743 */     String val = getString(colIndex);
/*      */     
/* 4745 */     if (val == null) {
/* 4746 */       return null;
/*      */     }
/*      */     
/*      */     try {
/* 4750 */       return new URL(val);
/* 4751 */     } catch (MalformedURLException mfe) {
/* 4752 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Malformed_URL____141") + val + "'", "S1009");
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
/*      */   protected ResultSet getNextResultSet() {
/* 4764 */     return this.nextResultSet;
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
/*      */   public Object getObject(int columnIndex) throws SQLException {
/*      */     String stringVal;
/* 4791 */     checkRowPos();
/* 4792 */     checkColumnBounds(columnIndex);
/*      */     
/* 4794 */     if (this.thisRow[columnIndex - 1] == null) {
/* 4795 */       this.wasNullFlag = true;
/*      */       
/* 4797 */       return null;
/*      */     } 
/*      */     
/* 4800 */     this.wasNullFlag = false;
/*      */ 
/*      */     
/* 4803 */     Field field = this.fields[columnIndex - 1];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4811 */     if (this.isBinaryEncoded && !(this.thisRow[columnIndex - 1] instanceof byte[])) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 4819 */       if (field.getSQLType() == -7 && field.getLength() > 0L)
/*      */       {
/*      */ 
/*      */         
/* 4823 */         return new Boolean(getBoolean(columnIndex));
/*      */       }
/*      */       
/* 4826 */       Object columnValue = this.thisRow[columnIndex - 1];
/*      */       
/* 4828 */       if (columnValue == null) {
/* 4829 */         this.wasNullFlag = true;
/*      */         
/* 4831 */         return null;
/*      */       } 
/*      */       
/* 4834 */       return columnValue;
/*      */     } 
/*      */     
/* 4837 */     switch (field.getSQLType()) {
/*      */       case -7:
/*      */       case 16:
/* 4840 */         if (field.getMysqlType() == 16 && !field.isSingleBit())
/*      */         {
/* 4842 */           return getBytes(columnIndex);
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4848 */         return new Boolean(getBoolean(columnIndex));
/*      */       
/*      */       case -6:
/* 4851 */         if (!field.isUnsigned()) {
/* 4852 */           return new Integer(getByte(columnIndex));
/*      */         }
/*      */         
/* 4855 */         return new Integer(getInt(columnIndex));
/*      */ 
/*      */       
/*      */       case 5:
/* 4859 */         return new Integer(getInt(columnIndex));
/*      */ 
/*      */       
/*      */       case 4:
/* 4863 */         if (!field.isUnsigned() || field.getMysqlType() == 9)
/*      */         {
/* 4865 */           return new Integer(getInt(columnIndex));
/*      */         }
/*      */         
/* 4868 */         return new Long(getLong(columnIndex));
/*      */ 
/*      */       
/*      */       case -5:
/* 4872 */         if (!field.isUnsigned()) {
/* 4873 */           return new Long(getLong(columnIndex));
/*      */         }
/*      */         
/* 4876 */         stringVal = getString(columnIndex);
/*      */         
/* 4878 */         if (stringVal == null) {
/* 4879 */           return null;
/*      */         }
/*      */         
/*      */         try {
/* 4883 */           return new BigInteger(stringVal);
/* 4884 */         } catch (NumberFormatException nfe) {
/* 4885 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigInteger", new Object[] { new Integer(columnIndex), stringVal }), "S1009");
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*      */       case 3:
/* 4893 */         stringVal = getString(columnIndex);
/*      */ 
/*      */ 
/*      */         
/* 4897 */         if (stringVal != null) {
/* 4898 */           BigDecimal val; if (stringVal.length() == 0) {
/* 4899 */             val = new BigDecimal(0.0D);
/*      */             
/* 4901 */             return val;
/*      */           } 
/*      */           
/*      */           try {
/* 4905 */             val = new BigDecimal(stringVal);
/* 4906 */           } catch (NumberFormatException ex) {
/* 4907 */             throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal____86") + stringVal + Messages.getString("ResultSet.___in_column__87") + columnIndex + "(" + this.fields[columnIndex - 1] + ").", "S1009");
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 4918 */           return val;
/*      */         } 
/*      */         
/* 4921 */         return null;
/*      */       
/*      */       case 7:
/* 4924 */         return new Float(getFloat(columnIndex));
/*      */       
/*      */       case 6:
/*      */       case 8:
/* 4928 */         return new Double(getDouble(columnIndex));
/*      */       
/*      */       case 1:
/*      */       case 12:
/* 4932 */         if (!field.isOpaqueBinary()) {
/* 4933 */           return getString(columnIndex);
/*      */         }
/*      */         
/* 4936 */         return getBytes(columnIndex);
/*      */       case -1:
/* 4938 */         if (!field.isOpaqueBinary()) {
/* 4939 */           return getStringForClob(columnIndex);
/*      */         }
/*      */         
/* 4942 */         return getBytes(columnIndex);
/*      */       
/*      */       case -4:
/*      */       case -3:
/*      */       case -2:
/* 4947 */         if (field.getMysqlType() == 255)
/* 4948 */           return getBytes(columnIndex); 
/* 4949 */         if (field.isBinary() || field.isBlob()) {
/* 4950 */           byte[] data = getBytes(columnIndex);
/*      */           
/* 4952 */           if (this.connection.getAutoDeserialize()) {
/* 4953 */             Object obj = data;
/*      */             
/* 4955 */             if (data != null && data.length >= 2) {
/* 4956 */               if (data[0] == -84 && data[1] == -19) {
/*      */                 
/*      */                 try {
/* 4959 */                   ByteArrayInputStream bytesIn = new ByteArrayInputStream(data);
/*      */                   
/* 4961 */                   ObjectInputStream objIn = new ObjectInputStream(bytesIn);
/*      */                   
/* 4963 */                   obj = objIn.readObject();
/* 4964 */                   objIn.close();
/* 4965 */                   bytesIn.close();
/* 4966 */                 } catch (ClassNotFoundException cnfe) {
/* 4967 */                   throw SQLError.createSQLException(Messages.getString("ResultSet.Class_not_found___91") + cnfe.toString() + Messages.getString("ResultSet._while_reading_serialized_object_92"));
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*      */                 }
/* 4973 */                 catch (IOException ex) {
/* 4974 */                   obj = data;
/*      */                 } 
/*      */               } else {
/* 4977 */                 return getString(columnIndex);
/*      */               } 
/*      */             }
/*      */             
/* 4981 */             return obj;
/*      */           } 
/*      */           
/* 4984 */           return data;
/*      */         } 
/*      */       
/*      */       case 91:
/* 4988 */         if (field.getMysqlType() == 13 && !this.connection.getYearIsDateType())
/*      */         {
/* 4990 */           return new Short(getShort(columnIndex));
/*      */         }
/*      */         
/* 4993 */         return getDate(columnIndex);
/*      */       
/*      */       case 92:
/* 4996 */         return getTime(columnIndex);
/*      */       
/*      */       case 93:
/* 4999 */         return getTimestamp(columnIndex);
/*      */     } 
/*      */     
/* 5002 */     return getString(columnIndex);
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
/*      */   public Object getObject(int i, Map map) throws SQLException {
/* 5022 */     return getObject(i);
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
/*      */   public Object getObject(String columnName) throws SQLException {
/* 5049 */     return getObject(findColumn(columnName));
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
/*      */   public Object getObject(String colName, Map map) throws SQLException {
/* 5069 */     return getObject(findColumn(colName), map);
/*      */   }
/*      */   
/*      */   protected Object getObjectStoredProc(int columnIndex, int desiredSqlType) throws SQLException {
/*      */     String stringVal;
/* 5074 */     checkRowPos();
/* 5075 */     checkColumnBounds(columnIndex);
/*      */     
/* 5077 */     if (this.thisRow[columnIndex - 1] == null) {
/* 5078 */       this.wasNullFlag = true;
/*      */       
/* 5080 */       return null;
/*      */     } 
/*      */     
/* 5083 */     this.wasNullFlag = false;
/*      */ 
/*      */     
/* 5086 */     Field field = this.fields[columnIndex - 1];
/*      */     
/* 5088 */     switch (desiredSqlType) {
/*      */ 
/*      */ 
/*      */       
/*      */       case -7:
/*      */       case 16:
/* 5094 */         return new Boolean(getBoolean(columnIndex));
/*      */       
/*      */       case -6:
/* 5097 */         return new Integer(getInt(columnIndex));
/*      */       
/*      */       case 5:
/* 5100 */         return new Integer(getInt(columnIndex));
/*      */ 
/*      */       
/*      */       case 4:
/* 5104 */         if (!field.isUnsigned() || field.getMysqlType() == 9)
/*      */         {
/* 5106 */           return new Integer(getInt(columnIndex));
/*      */         }
/*      */         
/* 5109 */         return new Long(getLong(columnIndex));
/*      */ 
/*      */       
/*      */       case -5:
/* 5113 */         if (field.isUnsigned()) {
/* 5114 */           return getBigDecimal(columnIndex);
/*      */         }
/*      */         
/* 5117 */         return new Long(getLong(columnIndex));
/*      */ 
/*      */       
/*      */       case 2:
/*      */       case 3:
/* 5122 */         stringVal = getString(columnIndex);
/*      */ 
/*      */         
/* 5125 */         if (stringVal != null) {
/* 5126 */           BigDecimal val; if (stringVal.length() == 0) {
/* 5127 */             val = new BigDecimal(0.0D);
/*      */             
/* 5129 */             return val;
/*      */           } 
/*      */           
/*      */           try {
/* 5133 */             val = new BigDecimal(stringVal);
/* 5134 */           } catch (NumberFormatException ex) {
/* 5135 */             throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_BigDecimal____86") + stringVal + Messages.getString("ResultSet.___in_column__87") + columnIndex + "(" + this.fields[columnIndex - 1] + ").", "S1009");
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 5146 */           return val;
/*      */         } 
/*      */         
/* 5149 */         return null;
/*      */       
/*      */       case 7:
/* 5152 */         return new Float(getFloat(columnIndex));
/*      */ 
/*      */       
/*      */       case 6:
/* 5156 */         if (!this.connection.getRunningCTS13()) {
/* 5157 */           return new Double(getFloat(columnIndex));
/*      */         }
/* 5159 */         return new Float(getFloat(columnIndex));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 8:
/* 5166 */         return new Double(getDouble(columnIndex));
/*      */       
/*      */       case 1:
/*      */       case 12:
/* 5170 */         return getString(columnIndex);
/*      */       case -1:
/* 5172 */         return getStringForClob(columnIndex);
/*      */       case -4:
/*      */       case -3:
/*      */       case -2:
/* 5176 */         return getBytes(columnIndex);
/*      */       
/*      */       case 91:
/* 5179 */         if (field.getMysqlType() == 13 && !this.connection.getYearIsDateType())
/*      */         {
/* 5181 */           return new Short(getShort(columnIndex));
/*      */         }
/*      */         
/* 5184 */         return getDate(columnIndex);
/*      */       
/*      */       case 92:
/* 5187 */         return getTime(columnIndex);
/*      */       
/*      */       case 93:
/* 5190 */         return getTimestamp(columnIndex);
/*      */     } 
/*      */     
/* 5193 */     return getString(columnIndex);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected Object getObjectStoredProc(int i, Map map, int desiredSqlType) throws SQLException {
/* 5199 */     return getObjectStoredProc(i, desiredSqlType);
/*      */   }
/*      */ 
/*      */   
/*      */   protected Object getObjectStoredProc(String columnName, int desiredSqlType) throws SQLException {
/* 5204 */     return getObjectStoredProc(findColumn(columnName), desiredSqlType);
/*      */   }
/*      */ 
/*      */   
/*      */   protected Object getObjectStoredProc(String colName, Map map, int desiredSqlType) throws SQLException {
/* 5209 */     return getObjectStoredProc(findColumn(colName), map, desiredSqlType);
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
/*      */   public Ref getRef(int i) throws SQLException {
/* 5226 */     checkColumnBounds(i);
/* 5227 */     throw new NotImplemented();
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
/*      */   public Ref getRef(String colName) throws SQLException {
/* 5244 */     return getRef(findColumn(colName));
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
/*      */   public int getRow() throws SQLException {
/* 5261 */     checkClosed();
/*      */     
/* 5263 */     int currentRowNumber = this.rowData.getCurrentRowNumber();
/* 5264 */     int row = 0;
/*      */ 
/*      */ 
/*      */     
/* 5268 */     if (!this.rowData.isDynamic()) {
/* 5269 */       if (currentRowNumber < 0 || this.rowData.isAfterLast() || this.rowData.isEmpty()) {
/*      */         
/* 5271 */         row = 0;
/*      */       } else {
/* 5273 */         row = currentRowNumber + 1;
/*      */       } 
/*      */     } else {
/*      */       
/* 5277 */       row = currentRowNumber + 1;
/*      */     } 
/*      */     
/* 5280 */     return row;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getServerInfo() {
/* 5289 */     return this.serverInfo;
/*      */   }
/*      */ 
/*      */   
/*      */   private long getNumericRepresentationOfSQLBitType(int columnIndex) throws SQLException {
/* 5294 */     if (this.fields[columnIndex - 1].isSingleBit() || ((byte[])this.thisRow[columnIndex - 1]).length == 1)
/*      */     {
/* 5296 */       return ((byte[])this.thisRow[columnIndex - 1])[0];
/*      */     }
/*      */ 
/*      */     
/* 5300 */     byte[] asBytes = (byte[])this.thisRow[columnIndex - 1];
/*      */ 
/*      */     
/* 5303 */     int shift = 0;
/*      */     
/* 5305 */     long[] steps = new long[asBytes.length];
/*      */     
/* 5307 */     for (int i = asBytes.length - 1; i >= 0; i--) {
/* 5308 */       steps[i] = (asBytes[i] & 0xFF) << shift;
/* 5309 */       shift += 8;
/*      */     } 
/*      */     
/* 5312 */     long valueAsLong = 0L;
/*      */     
/* 5314 */     for (int j = 0; j < asBytes.length; j++) {
/* 5315 */       valueAsLong |= steps[j];
/*      */     }
/*      */     
/* 5318 */     return valueAsLong;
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
/*      */   public short getShort(int columnIndex) throws SQLException {
/* 5333 */     if (!this.isBinaryEncoded) {
/* 5334 */       checkRowPos();
/*      */       
/* 5336 */       if (this.connection.getUseFastIntParsing()) {
/*      */         
/* 5338 */         checkColumnBounds(columnIndex);
/*      */         
/* 5340 */         if (this.thisRow[columnIndex - 1] == null) {
/* 5341 */           this.wasNullFlag = true;
/*      */         } else {
/* 5343 */           this.wasNullFlag = false;
/*      */         } 
/*      */         
/* 5346 */         if (this.wasNullFlag) {
/* 5347 */           return 0;
/*      */         }
/*      */         
/* 5350 */         byte[] shortAsBytes = (byte[])this.thisRow[columnIndex - 1];
/*      */         
/* 5352 */         if (shortAsBytes.length == 0) {
/* 5353 */           return (short)convertToZeroWithEmptyCheck();
/*      */         }
/*      */         
/* 5356 */         boolean needsFullParse = false;
/*      */         
/* 5358 */         for (int i = 0; i < shortAsBytes.length; i++) {
/* 5359 */           if ((char)shortAsBytes[i] == 'e' || (char)shortAsBytes[i] == 'E') {
/*      */             
/* 5361 */             needsFullParse = true;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */         
/* 5367 */         if (!needsFullParse) {
/*      */           try {
/* 5369 */             return parseShortWithOverflowCheck(columnIndex, shortAsBytes, null);
/*      */           }
/* 5371 */           catch (NumberFormatException nfe) {
/*      */             
/*      */             try {
/* 5374 */               return parseShortAsDouble(columnIndex, new String(shortAsBytes));
/*      */             }
/* 5376 */             catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */               
/* 5380 */               if (this.fields[columnIndex - 1].getMysqlType() == 16) {
/* 5381 */                 long valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex);
/*      */                 
/* 5383 */                 if (this.connection.getJdbcCompliantTruncationForReads() && (valueAsLong < -32768L || valueAsLong > 32767L))
/*      */                 {
/*      */                   
/* 5386 */                   throwRangeException(String.valueOf(valueAsLong), columnIndex, 5);
/*      */                 }
/*      */ 
/*      */                 
/* 5390 */                 return (short)(int)valueAsLong;
/*      */               } 
/*      */               
/* 5393 */               throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getShort()_-____96") + new String(shortAsBytes) + "'", "S1009");
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 5403 */       String val = null;
/*      */       
/*      */       try {
/* 5406 */         val = getString(columnIndex);
/*      */         
/* 5408 */         if (val != null) {
/*      */           
/* 5410 */           if (val.length() == 0) {
/* 5411 */             return (short)convertToZeroWithEmptyCheck();
/*      */           }
/*      */           
/* 5414 */           if (val.indexOf("e") == -1 && val.indexOf("E") == -1 && val.indexOf(".") == -1)
/*      */           {
/* 5416 */             return parseShortWithOverflowCheck(columnIndex, null, val);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 5421 */           return parseShortAsDouble(columnIndex, val);
/*      */         } 
/*      */         
/* 5424 */         return 0;
/* 5425 */       } catch (NumberFormatException nfe) {
/*      */         try {
/* 5427 */           return parseShortAsDouble(columnIndex, val);
/* 5428 */         } catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */           
/* 5432 */           if (this.fields[columnIndex - 1].getMysqlType() == 16) {
/* 5433 */             long valueAsLong = getNumericRepresentationOfSQLBitType(columnIndex);
/*      */             
/* 5435 */             if (this.connection.getJdbcCompliantTruncationForReads() && (valueAsLong < -32768L || valueAsLong > 32767L))
/*      */             {
/*      */               
/* 5438 */               throwRangeException(String.valueOf(valueAsLong), columnIndex, 5);
/*      */             }
/*      */ 
/*      */             
/* 5442 */             return (short)(int)valueAsLong;
/*      */           } 
/*      */           
/* 5445 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getShort()_-____96") + val + "'", "S1009");
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5453 */     return getNativeShort(columnIndex);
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
/*      */   public short getShort(String columnName) throws SQLException {
/* 5468 */     return getShort(findColumn(columnName));
/*      */   }
/*      */ 
/*      */   
/*      */   private final short getShortFromString(String val, int columnIndex) throws SQLException {
/*      */     try {
/* 5474 */       if (val != null) {
/*      */         
/* 5476 */         if (val.length() == 0) {
/* 5477 */           return (short)convertToZeroWithEmptyCheck();
/*      */         }
/*      */         
/* 5480 */         if (val.indexOf("e") == -1 && val.indexOf("E") == -1 && val.indexOf(".") == -1)
/*      */         {
/* 5482 */           return parseShortWithOverflowCheck(columnIndex, null, val);
/*      */         }
/*      */ 
/*      */         
/* 5486 */         return parseShortAsDouble(columnIndex, val);
/*      */       } 
/*      */       
/* 5489 */       return 0;
/* 5490 */     } catch (NumberFormatException nfe) {
/*      */       try {
/* 5492 */         return parseShortAsDouble(columnIndex, val);
/* 5493 */       } catch (NumberFormatException newNfe) {
/*      */ 
/*      */ 
/*      */         
/* 5497 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Invalid_value_for_getShort()_-____217") + val + Messages.getString("ResultSet.___in_column__218") + columnIndex, "S1009");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Statement getStatement() throws SQLException {
/* 5516 */     if (this.isClosed && !this.retainOwningStatement) {
/* 5517 */       throw SQLError.createSQLException("Operation not allowed on closed ResultSet. Statements can be retained over result set closure by setting the connection property \"retainStatementAfterResultSetClose\" to \"true\".", "S1000");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5525 */     if (this.wrapperStatement != null) {
/* 5526 */       return this.wrapperStatement;
/*      */     }
/*      */     
/* 5529 */     return this.owningStatement;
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
/*      */   public String getString(int columnIndex) throws SQLException {
/* 5544 */     String stringVal = getStringInternal(columnIndex, true);
/*      */     
/* 5546 */     if (stringVal != null && this.padCharsWithSpace) {
/* 5547 */       Field f = this.fields[columnIndex - 1];
/*      */       
/* 5549 */       if (f.getMysqlType() == 254) {
/* 5550 */         int fieldLength = (int)f.getLength() / f.getMaxBytesPerCharacter();
/*      */ 
/*      */         
/* 5553 */         int currentLength = stringVal.length();
/*      */         
/* 5555 */         if (currentLength < fieldLength) {
/* 5556 */           StringBuffer paddedBuf = new StringBuffer(fieldLength);
/* 5557 */           paddedBuf.append(stringVal);
/*      */           
/* 5559 */           int difference = fieldLength - currentLength;
/*      */           
/* 5561 */           paddedBuf.append(EMPTY_SPACE, 0, difference);
/*      */           
/* 5563 */           stringVal = paddedBuf.toString();
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 5568 */     return stringVal;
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
/*      */   public String getString(String columnName) throws SQLException {
/* 5584 */     return getString(findColumn(columnName));
/*      */   }
/*      */   
/*      */   private String getStringForClob(int columnIndex) throws SQLException {
/* 5588 */     String asString = null;
/*      */     
/* 5590 */     String forcedEncoding = this.connection.getClobCharacterEncoding();
/*      */ 
/*      */     
/* 5593 */     if (forcedEncoding == null) {
/* 5594 */       if (!this.isBinaryEncoded) {
/* 5595 */         asString = getString(columnIndex);
/*      */       } else {
/* 5597 */         asString = getNativeString(columnIndex);
/*      */       } 
/*      */     } else {
/*      */       try {
/* 5601 */         byte[] asBytes = null;
/*      */         
/* 5603 */         if (!this.isBinaryEncoded) {
/* 5604 */           asBytes = getBytes(columnIndex);
/*      */         } else {
/* 5606 */           asBytes = getNativeBytes(columnIndex, true);
/*      */         } 
/*      */         
/* 5609 */         if (asBytes != null) {
/* 5610 */           asString = new String(asBytes, forcedEncoding);
/*      */         }
/* 5612 */       } catch (UnsupportedEncodingException uee) {
/* 5613 */         throw SQLError.createSQLException("Unsupported character encoding " + forcedEncoding, "S1009");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 5618 */     return asString;
/*      */   }
/*      */ 
/*      */   
/*      */   protected String getStringInternal(int columnIndex, boolean checkDateTypes) throws SQLException {
/* 5623 */     if (!this.isBinaryEncoded) {
/* 5624 */       checkRowPos();
/* 5625 */       checkColumnBounds(columnIndex);
/*      */       
/* 5627 */       if (this.fields == null) {
/* 5628 */         throw SQLError.createSQLException(Messages.getString("ResultSet.Query_generated_no_fields_for_ResultSet_99"), "S1002");
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 5634 */       if (this.thisRow[columnIndex - 1] == null) {
/* 5635 */         this.wasNullFlag = true;
/*      */         
/* 5637 */         return null;
/*      */       } 
/*      */       
/* 5640 */       this.wasNullFlag = false;
/*      */       
/* 5642 */       String stringVal = null;
/* 5643 */       columnIndex--;
/*      */       
/* 5645 */       if (this.fields[columnIndex].getMysqlType() == 16) {
/* 5646 */         if (this.fields[columnIndex].isSingleBit()) {
/* 5647 */           byte[] asBytes = (byte[])this.thisRow[columnIndex];
/*      */           
/* 5649 */           if (asBytes.length == 0) {
/* 5650 */             return String.valueOf(convertToZeroWithEmptyCheck());
/*      */           }
/*      */           
/* 5653 */           return String.valueOf(asBytes[0]);
/*      */         } 
/*      */         
/* 5656 */         return String.valueOf(getNumericRepresentationOfSQLBitType(columnIndex + 1));
/*      */       } 
/*      */       
/* 5659 */       String encoding = this.fields[columnIndex].getCharacterSet();
/*      */       
/* 5661 */       if (this.connection != null && this.connection.getUseUnicode()) {
/*      */         try {
/* 5663 */           if (encoding == null) {
/* 5664 */             stringVal = new String((byte[])this.thisRow[columnIndex]);
/*      */           } else {
/*      */             
/* 5667 */             SingleByteCharsetConverter converter = this.connection.getCharsetConverter(encoding);
/*      */ 
/*      */             
/* 5670 */             if (converter != null) {
/* 5671 */               stringVal = converter.toString((byte[])this.thisRow[columnIndex]);
/*      */             } else {
/*      */               
/* 5674 */               stringVal = new String((byte[])this.thisRow[columnIndex], encoding);
/*      */             }
/*      */           
/*      */           }
/*      */         
/* 5679 */         } catch (UnsupportedEncodingException E) {
/* 5680 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Unsupported_character_encoding____101") + encoding + "'.", "0S100");
/*      */         }
/*      */       
/*      */       }
/*      */       else {
/*      */         
/* 5686 */         stringVal = StringUtils.toAsciiString((byte[])this.thisRow[columnIndex]);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 5695 */       if (this.fields[columnIndex].getMysqlType() == 13) {
/* 5696 */         if (!this.connection.getYearIsDateType()) {
/* 5697 */           return stringVal;
/*      */         }
/*      */         
/* 5700 */         Date dt = getDateFromString(stringVal, columnIndex + 1);
/*      */         
/* 5702 */         if (dt == null) {
/* 5703 */           this.wasNullFlag = true;
/*      */           
/* 5705 */           return null;
/*      */         } 
/*      */         
/* 5708 */         this.wasNullFlag = false;
/*      */         
/* 5710 */         return dt.toString();
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 5715 */       if (checkDateTypes && !this.connection.getNoDatetimeStringSync()) {
/* 5716 */         Time tm; Date dt; Timestamp ts; switch (this.fields[columnIndex].getSQLType()) {
/*      */           case 92:
/* 5718 */             tm = getTimeFromString(stringVal, null, columnIndex + 1, getDefaultTimeZone(), false);
/*      */ 
/*      */             
/* 5721 */             if (tm == null) {
/* 5722 */               this.wasNullFlag = true;
/*      */               
/* 5724 */               return null;
/*      */             } 
/*      */             
/* 5727 */             this.wasNullFlag = false;
/*      */             
/* 5729 */             return tm.toString();
/*      */           
/*      */           case 91:
/* 5732 */             dt = getDateFromString(stringVal, columnIndex + 1);
/*      */             
/* 5734 */             if (dt == null) {
/* 5735 */               this.wasNullFlag = true;
/*      */               
/* 5737 */               return null;
/*      */             } 
/*      */             
/* 5740 */             this.wasNullFlag = false;
/*      */             
/* 5742 */             return dt.toString();
/*      */           case 93:
/* 5744 */             ts = getTimestampFromString(columnIndex + 1, null, stringVal, getDefaultTimeZone(), false);
/*      */ 
/*      */             
/* 5747 */             if (ts == null) {
/* 5748 */               this.wasNullFlag = true;
/*      */               
/* 5750 */               return null;
/*      */             } 
/*      */             
/* 5753 */             this.wasNullFlag = false;
/*      */             
/* 5755 */             return ts.toString();
/*      */         } 
/*      */ 
/*      */ 
/*      */       
/*      */       } 
/* 5761 */       return stringVal;
/*      */     } 
/*      */     
/* 5764 */     return getNativeString(columnIndex);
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
/*      */   public Time getTime(int columnIndex) throws SQLException {
/* 5779 */     return getTimeInternal(columnIndex, null, getDefaultTimeZone(), false);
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
/*      */   public Time getTime(int columnIndex, Calendar cal) throws SQLException {
/* 5799 */     return getTimeInternal(columnIndex, cal, cal.getTimeZone(), true);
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
/*      */   public Time getTime(String columnName) throws SQLException {
/* 5814 */     return getTime(findColumn(columnName));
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
/*      */   public Time getTime(String columnName, Calendar cal) throws SQLException {
/* 5834 */     return getTime(findColumn(columnName), cal);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Time getTimeFromString(String timeAsString, Calendar targetCalendar, int columnIndex, TimeZone tz, boolean rollForward) throws SQLException {
/* 5841 */     int hr = 0;
/* 5842 */     int min = 0;
/* 5843 */     int sec = 0;
/*      */ 
/*      */     
/*      */     try {
/* 5847 */       if (timeAsString == null) {
/* 5848 */         this.wasNullFlag = true;
/*      */         
/* 5850 */         return null;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 5861 */       timeAsString = timeAsString.trim();
/*      */       
/* 5863 */       if (timeAsString.equals("0") || timeAsString.equals("0000-00-00") || timeAsString.equals("0000-00-00 00:00:00") || timeAsString.equals("00000000000000")) {
/*      */ 
/*      */ 
/*      */         
/* 5867 */         if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */           
/* 5869 */           this.wasNullFlag = true;
/*      */           
/* 5871 */           return null;
/* 5872 */         }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */         {
/* 5874 */           throw SQLError.createSQLException("Value '" + timeAsString + "' can not be represented as java.sql.Time", "S1009");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 5881 */         return fastTimeCreate(null, 0, 0, 0);
/*      */       } 
/*      */       
/* 5884 */       this.wasNullFlag = false;
/*      */       
/* 5886 */       Field timeColField = this.fields[columnIndex - 1];
/*      */       
/* 5888 */       if (timeColField.getMysqlType() == 7)
/*      */       
/* 5890 */       { int length = timeAsString.length();
/*      */         
/* 5892 */         switch (length) {
/*      */           
/*      */           case 19:
/* 5895 */             hr = Integer.parseInt(timeAsString.substring(length - 8, length - 6));
/*      */             
/* 5897 */             min = Integer.parseInt(timeAsString.substring(length - 5, length - 3));
/*      */             
/* 5899 */             sec = Integer.parseInt(timeAsString.substring(length - 2, length));
/*      */             break;
/*      */ 
/*      */ 
/*      */           
/*      */           case 12:
/*      */           case 14:
/* 5906 */             hr = Integer.parseInt(timeAsString.substring(length - 6, length - 4));
/*      */             
/* 5908 */             min = Integer.parseInt(timeAsString.substring(length - 4, length - 2));
/*      */             
/* 5910 */             sec = Integer.parseInt(timeAsString.substring(length - 2, length));
/*      */             break;
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 10:
/* 5917 */             hr = Integer.parseInt(timeAsString.substring(6, 8));
/* 5918 */             min = Integer.parseInt(timeAsString.substring(8, 10));
/* 5919 */             sec = 0;
/*      */             break;
/*      */ 
/*      */ 
/*      */           
/*      */           default:
/* 5925 */             throw SQLError.createSQLException(Messages.getString("ResultSet.Timestamp_too_small_to_convert_to_Time_value_in_column__257") + columnIndex + "(" + this.fields[columnIndex - 1] + ").", "S1009");
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 5934 */         SQLWarning precisionLost = new SQLWarning(Messages.getString("ResultSet.Precision_lost_converting_TIMESTAMP_to_Time_with_getTime()_on_column__261") + columnIndex + "(" + this.fields[columnIndex - 1] + ").");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 5941 */         if (this.warningChain == null) {
/* 5942 */           this.warningChain = precisionLost;
/*      */         } else {
/* 5944 */           this.warningChain.setNextWarning(precisionLost);
/*      */         }  }
/* 5946 */       else if (timeColField.getMysqlType() == 12)
/* 5947 */       { hr = Integer.parseInt(timeAsString.substring(11, 13));
/* 5948 */         min = Integer.parseInt(timeAsString.substring(14, 16));
/* 5949 */         sec = Integer.parseInt(timeAsString.substring(17, 19));
/*      */         
/* 5951 */         SQLWarning precisionLost = new SQLWarning(Messages.getString("ResultSet.Precision_lost_converting_DATETIME_to_Time_with_getTime()_on_column__264") + columnIndex + "(" + this.fields[columnIndex - 1] + ").");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 5958 */         if (this.warningChain == null) {
/* 5959 */           this.warningChain = precisionLost;
/*      */         } else {
/* 5961 */           this.warningChain.setNextWarning(precisionLost);
/*      */         }  }
/* 5963 */       else { if (timeColField.getMysqlType() == 10) {
/* 5964 */           return fastTimeCreate(null, 0, 0, 0);
/*      */         }
/*      */ 
/*      */         
/* 5968 */         if (timeAsString.length() != 5 && timeAsString.length() != 8)
/*      */         {
/* 5970 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Time____267") + timeAsString + Messages.getString("ResultSet.___in_column__268") + columnIndex, "S1009");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 5977 */         hr = Integer.parseInt(timeAsString.substring(0, 2));
/* 5978 */         min = Integer.parseInt(timeAsString.substring(3, 5));
/* 5979 */         sec = (timeAsString.length() == 5) ? 0 : Integer.parseInt(timeAsString.substring(6)); }
/*      */ 
/*      */ 
/*      */       
/* 5983 */       Calendar sessionCalendar = getCalendarInstanceForSessionOrNew();
/*      */       
/* 5985 */       synchronized (sessionCalendar) {
/* 5986 */         return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimeCreate(sessionCalendar, hr, min, sec), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */       
/*      */       }
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 5994 */     catch (Exception ex) {
/* 5995 */       throw SQLError.createSQLException(ex.toString(), "S1009");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Time getTimeFromBytes(byte[] timeAsBytes, Calendar targetCalendar, int columnIndex, TimeZone tz, boolean rollForward) throws SQLException {
/* 6004 */     checkColumnBounds(columnIndex);
/*      */     
/* 6006 */     int hr = 0;
/* 6007 */     int min = 0;
/* 6008 */     int sec = 0;
/*      */ 
/*      */     
/*      */     try {
/* 6012 */       if (timeAsBytes == null) {
/* 6013 */         this.wasNullFlag = true;
/*      */         
/* 6015 */         return null;
/*      */       } 
/*      */       
/* 6018 */       int length = timeAsBytes.length;
/*      */       
/* 6020 */       boolean allZeroTime = true;
/* 6021 */       boolean onlyTimePresent = (StringUtils.indexOf(timeAsBytes, ':') != -1);
/*      */       
/* 6023 */       for (int i = 0; i < length; i++) {
/* 6024 */         byte b = timeAsBytes[i];
/*      */         
/* 6026 */         if (b == 32 || b == 45 || b == 47) {
/* 6027 */           onlyTimePresent = false;
/*      */         }
/*      */         
/* 6030 */         if (b != 48 && b != 32 && b != 58 && b != 45 && b != 47 && b != 46) {
/*      */           
/* 6032 */           allZeroTime = false;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */       
/* 6038 */       if (!onlyTimePresent && allZeroTime) {
/* 6039 */         if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */           
/* 6041 */           this.wasNullFlag = true;
/*      */           
/* 6043 */           return null;
/* 6044 */         }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */         {
/* 6046 */           throw SQLError.createSQLException("Value '" + new String(timeAsBytes) + "' can not be represented as java.sql.Time", "S1009");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6053 */         return fastTimeCreate(null, 0, 0, 0);
/*      */       } 
/*      */       
/* 6056 */       this.wasNullFlag = false;
/*      */       
/* 6058 */       Field timeColField = this.fields[columnIndex - 1];
/*      */       
/* 6060 */       if (timeColField.getMysqlType() == 7)
/*      */       
/* 6062 */       { switch (length) {
/*      */           
/*      */           case 19:
/* 6065 */             hr = StringUtils.getInt(timeAsBytes, length - 8, length - 6);
/*      */             
/* 6067 */             min = StringUtils.getInt(timeAsBytes, length - 5, length - 3);
/*      */             
/* 6069 */             sec = StringUtils.getInt(timeAsBytes, length - 2, length);
/*      */             break;
/*      */ 
/*      */ 
/*      */           
/*      */           case 12:
/*      */           case 14:
/* 6076 */             hr = StringUtils.getInt(timeAsBytes, length - 6, length - 4);
/*      */             
/* 6078 */             min = StringUtils.getInt(timeAsBytes, length - 4, length - 2);
/*      */             
/* 6080 */             sec = StringUtils.getInt(timeAsBytes, length - 2, length);
/*      */             break;
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 10:
/* 6087 */             hr = StringUtils.getInt(timeAsBytes, 6, 8);
/* 6088 */             min = StringUtils.getInt(timeAsBytes, 8, 10);
/* 6089 */             sec = 0;
/*      */             break;
/*      */ 
/*      */ 
/*      */           
/*      */           default:
/* 6095 */             throw SQLError.createSQLException(Messages.getString("ResultSet.Timestamp_too_small_to_convert_to_Time_value_in_column__257") + columnIndex + "(" + this.fields[columnIndex - 1] + ").", "S1009");
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6104 */         SQLWarning precisionLost = new SQLWarning(Messages.getString("ResultSet.Precision_lost_converting_TIMESTAMP_to_Time_with_getTime()_on_column__261") + columnIndex + "(" + this.fields[columnIndex - 1] + ").");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6111 */         if (this.warningChain == null) {
/* 6112 */           this.warningChain = precisionLost;
/*      */         } else {
/* 6114 */           this.warningChain.setNextWarning(precisionLost);
/*      */         }  }
/* 6116 */       else if (timeColField.getMysqlType() == 12)
/* 6117 */       { hr = StringUtils.getInt(timeAsBytes, 11, 13);
/* 6118 */         min = StringUtils.getInt(timeAsBytes, 14, 16);
/* 6119 */         sec = StringUtils.getInt(timeAsBytes, 17, 19);
/*      */         
/* 6121 */         SQLWarning precisionLost = new SQLWarning(Messages.getString("ResultSet.Precision_lost_converting_DATETIME_to_Time_with_getTime()_on_column__264") + columnIndex + "(" + this.fields[columnIndex - 1] + ").");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6128 */         if (this.warningChain == null) {
/* 6129 */           this.warningChain = precisionLost;
/*      */         } else {
/* 6131 */           this.warningChain.setNextWarning(precisionLost);
/*      */         }  }
/* 6133 */       else { if (timeColField.getMysqlType() == 10) {
/* 6134 */           return fastTimeCreate(null, 0, 0, 0);
/*      */         }
/*      */ 
/*      */         
/* 6138 */         if (length != 5 && length != 8)
/*      */         {
/* 6140 */           throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Time____267") + new String(timeAsBytes) + Messages.getString("ResultSet.___in_column__268") + columnIndex, "S1009");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6147 */         hr = StringUtils.getInt(timeAsBytes, 0, 2);
/* 6148 */         min = StringUtils.getInt(timeAsBytes, 3, 5);
/* 6149 */         sec = (length == 5) ? 0 : StringUtils.getInt(timeAsBytes, 6, 8); }
/*      */ 
/*      */       
/* 6152 */       Calendar sessionCalendar = getCalendarInstanceForSessionOrNew();
/*      */       
/* 6154 */       synchronized (sessionCalendar) {
/* 6155 */         return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimeCreate(sessionCalendar, hr, min, sec), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */       
/*      */       }
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 6163 */     catch (Exception ex) {
/* 6164 */       throw SQLError.createSQLException(ex.toString(), "S1009");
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
/*      */   private Time getTimeInternal(int columnIndex, Calendar targetCalendar, TimeZone tz, boolean rollForward) throws SQLException {
/* 6186 */     if (this.isBinaryEncoded) {
/* 6187 */       return getNativeTime(columnIndex, targetCalendar, tz, rollForward);
/*      */     }
/*      */     
/* 6190 */     if (!this.useFastDateParsing) {
/* 6191 */       String timeAsString = getStringInternal(columnIndex, false);
/*      */       
/* 6193 */       return getTimeFromString(timeAsString, targetCalendar, columnIndex, tz, rollForward);
/*      */     } 
/*      */     
/* 6196 */     checkColumnBounds(columnIndex);
/*      */     
/* 6198 */     return getTimeFromBytes(((byte[][])this.thisRow)[columnIndex - 1], targetCalendar, columnIndex, tz, rollForward);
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
/*      */   public Timestamp getTimestamp(int columnIndex) throws SQLException {
/* 6216 */     checkColumnBounds(columnIndex);
/*      */     
/* 6218 */     return getTimestampInternal(columnIndex, null, getDefaultTimeZone(), false);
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
/*      */   public Timestamp getTimestamp(int columnIndex, Calendar cal) throws SQLException {
/* 6240 */     return getTimestampInternal(columnIndex, cal, cal.getTimeZone(), true);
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
/*      */   public Timestamp getTimestamp(String columnName) throws SQLException {
/* 6256 */     return getTimestamp(findColumn(columnName));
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
/*      */   public Timestamp getTimestamp(String columnName, Calendar cal) throws SQLException {
/* 6277 */     return getTimestamp(findColumn(columnName), cal);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Timestamp getTimestampFromString(int columnIndex, Calendar targetCalendar, String timestampValue, TimeZone tz, boolean rollForward) throws SQLException {
/*      */     try {
/* 6285 */       this.wasNullFlag = false;
/*      */       
/* 6287 */       if (timestampValue == null) {
/* 6288 */         this.wasNullFlag = true;
/*      */         
/* 6290 */         return null;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 6301 */       timestampValue = timestampValue.trim();
/*      */       
/* 6303 */       int length = timestampValue.length();
/*      */       
/* 6305 */       Calendar sessionCalendar = this.connection.getUseJDBCCompliantTimezoneShift() ? this.connection.getUtcCalendar() : getCalendarInstanceForSessionOrNew();
/*      */ 
/*      */ 
/*      */       
/* 6309 */       synchronized (sessionCalendar) {
/* 6310 */         int year; int month; int day; int hour; int minutes; int seconds; int nanos; if (length > 0 && timestampValue.charAt(0) == '0' && (timestampValue.equals("0000-00-00") || timestampValue.equals("0000-00-00 00:00:00") || timestampValue.equals("00000000000000") || timestampValue.equals("0"))) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 6317 */           if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */             
/* 6319 */             this.wasNullFlag = true;
/*      */             
/* 6321 */             return null;
/* 6322 */           }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */           {
/* 6324 */             throw SQLError.createSQLException("Value '" + timestampValue + "' can not be represented as java.sql.Timestamp", "S1009");
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 6331 */           return fastTimestampCreate(null, 1, 1, 1, 0, 0, 0, 0);
/*      */         } 
/* 6333 */         if (this.fields[columnIndex - 1].getMysqlType() == 13)
/*      */         {
/* 6335 */           return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, Integer.parseInt(timestampValue.substring(0, 4)), 1, 1, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6345 */         if (timestampValue.endsWith(".")) {
/* 6346 */           timestampValue = timestampValue.substring(0, timestampValue.length() - 1);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 6351 */         switch (length) {
/*      */           case 19:
/*      */           case 20:
/*      */           case 21:
/*      */           case 22:
/*      */           case 23:
/*      */           case 24:
/*      */           case 25:
/*      */           case 26:
/* 6360 */             year = Integer.parseInt(timestampValue.substring(0, 4));
/* 6361 */             month = Integer.parseInt(timestampValue.substring(5, 7));
/*      */             
/* 6363 */             day = Integer.parseInt(timestampValue.substring(8, 10));
/* 6364 */             hour = Integer.parseInt(timestampValue.substring(11, 13));
/*      */             
/* 6366 */             minutes = Integer.parseInt(timestampValue.substring(14, 16));
/*      */             
/* 6368 */             seconds = Integer.parseInt(timestampValue.substring(17, 19));
/*      */ 
/*      */             
/* 6371 */             nanos = 0;
/*      */             
/* 6373 */             if (length > 19) {
/* 6374 */               int decimalIndex = timestampValue.lastIndexOf('.');
/*      */               
/* 6376 */               if (decimalIndex != -1) {
/* 6377 */                 if (decimalIndex + 2 <= timestampValue.length()) {
/* 6378 */                   nanos = Integer.parseInt(timestampValue.substring(decimalIndex + 1));
/*      */                 } else {
/*      */                   
/* 6381 */                   throw new IllegalArgumentException();
/*      */                 } 
/*      */               }
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 6391 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year, month, day, hour, minutes, seconds, nanos), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 14:
/* 6400 */             year = Integer.parseInt(timestampValue.substring(0, 4));
/* 6401 */             month = Integer.parseInt(timestampValue.substring(4, 6));
/*      */             
/* 6403 */             day = Integer.parseInt(timestampValue.substring(6, 8));
/* 6404 */             hour = Integer.parseInt(timestampValue.substring(8, 10));
/*      */             
/* 6406 */             minutes = Integer.parseInt(timestampValue.substring(10, 12));
/*      */             
/* 6408 */             seconds = Integer.parseInt(timestampValue.substring(12, 14));
/*      */ 
/*      */             
/* 6411 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year, month, day, hour, minutes, seconds, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 12:
/* 6420 */             year = Integer.parseInt(timestampValue.substring(0, 2));
/*      */             
/* 6422 */             if (year <= 69) {
/* 6423 */               year += 100;
/*      */             }
/*      */             
/* 6426 */             month = Integer.parseInt(timestampValue.substring(2, 4));
/*      */             
/* 6428 */             day = Integer.parseInt(timestampValue.substring(4, 6));
/* 6429 */             hour = Integer.parseInt(timestampValue.substring(6, 8));
/* 6430 */             minutes = Integer.parseInt(timestampValue.substring(8, 10));
/*      */             
/* 6432 */             seconds = Integer.parseInt(timestampValue.substring(10, 12));
/*      */ 
/*      */             
/* 6435 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year + 1900, month, day, hour, minutes, seconds, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 10:
/* 6450 */             if (this.fields[columnIndex - 1].getMysqlType() == 10 || timestampValue.indexOf("-") != -1) {
/*      */               
/* 6452 */               year = Integer.parseInt(timestampValue.substring(0, 4));
/* 6453 */               month = Integer.parseInt(timestampValue.substring(5, 7));
/*      */               
/* 6455 */               day = Integer.parseInt(timestampValue.substring(8, 10));
/* 6456 */               hour = 0;
/* 6457 */               minutes = 0;
/*      */             } else {
/* 6459 */               year = Integer.parseInt(timestampValue.substring(0, 2));
/*      */               
/* 6461 */               if (year <= 69) {
/* 6462 */                 year += 100;
/*      */               }
/*      */               
/* 6465 */               month = Integer.parseInt(timestampValue.substring(2, 4));
/*      */               
/* 6467 */               day = Integer.parseInt(timestampValue.substring(4, 6));
/* 6468 */               hour = Integer.parseInt(timestampValue.substring(6, 8));
/* 6469 */               minutes = Integer.parseInt(timestampValue.substring(8, 10));
/*      */ 
/*      */               
/* 6472 */               year += 1900;
/*      */             } 
/*      */             
/* 6475 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year, month, day, hour, minutes, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 8:
/* 6484 */             if (timestampValue.indexOf(":") != -1) {
/* 6485 */               int i = Integer.parseInt(timestampValue.substring(0, 2));
/*      */               
/* 6487 */               int j = Integer.parseInt(timestampValue.substring(3, 5));
/*      */               
/* 6489 */               int k = Integer.parseInt(timestampValue.substring(6, 8));
/*      */ 
/*      */               
/* 6492 */               return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, 1970, 1, 1, i, j, k, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 6503 */             year = Integer.parseInt(timestampValue.substring(0, 4));
/* 6504 */             month = Integer.parseInt(timestampValue.substring(4, 6));
/*      */             
/* 6506 */             day = Integer.parseInt(timestampValue.substring(6, 8));
/*      */             
/* 6508 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year - 1900, month - 1, day, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 6:
/* 6517 */             year = Integer.parseInt(timestampValue.substring(0, 2));
/*      */             
/* 6519 */             if (year <= 69) {
/* 6520 */               year += 100;
/*      */             }
/*      */             
/* 6523 */             month = Integer.parseInt(timestampValue.substring(2, 4));
/*      */             
/* 6525 */             day = Integer.parseInt(timestampValue.substring(4, 6));
/*      */             
/* 6527 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year + 1900, month, day, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 4:
/* 6536 */             year = Integer.parseInt(timestampValue.substring(0, 2));
/*      */             
/* 6538 */             if (year <= 69) {
/* 6539 */               year += 100;
/*      */             }
/*      */             
/* 6542 */             month = Integer.parseInt(timestampValue.substring(2, 4));
/*      */ 
/*      */             
/* 6545 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year + 1900, month, 1, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 2:
/* 6554 */             year = Integer.parseInt(timestampValue.substring(0, 2));
/*      */             
/* 6556 */             if (year <= 69) {
/* 6557 */               year += 100;
/*      */             }
/*      */             
/* 6560 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(null, year + 1900, 1, 1, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6569 */         throw new SQLException("Bad format for Timestamp '" + timestampValue + "' in column " + columnIndex + ".", "S1009");
/*      */ 
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/* 6576 */     catch (Exception e) {
/* 6577 */       throw new SQLException("Cannot convert value '" + timestampValue + "' from column " + columnIndex + " to TIMESTAMP.", "S1009");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Timestamp getTimestampFromBytes(int columnIndex, Calendar targetCalendar, byte[] timestampAsBytes, TimeZone tz, boolean rollForward) throws SQLException {
/* 6588 */     checkColumnBounds(columnIndex);
/*      */     
/*      */     try {
/* 6591 */       this.wasNullFlag = false;
/*      */       
/* 6593 */       if (timestampAsBytes == null) {
/* 6594 */         this.wasNullFlag = true;
/*      */         
/* 6596 */         return null;
/*      */       } 
/*      */       
/* 6599 */       int length = timestampAsBytes.length;
/*      */       
/* 6601 */       Calendar sessionCalendar = this.connection.getUseJDBCCompliantTimezoneShift() ? this.connection.getUtcCalendar() : getCalendarInstanceForSessionOrNew();
/*      */ 
/*      */ 
/*      */       
/* 6605 */       synchronized (sessionCalendar) {
/* 6606 */         int year, month, day, hour, minutes, seconds, nanos; boolean allZeroTimestamp = true;
/*      */         
/* 6608 */         boolean onlyTimePresent = (StringUtils.indexOf(timestampAsBytes, ':') != -1);
/*      */         
/* 6610 */         for (int i = 0; i < length; i++) {
/* 6611 */           byte b = timestampAsBytes[i];
/*      */           
/* 6613 */           if (b == 32 || b == 45 || b == 47) {
/* 6614 */             onlyTimePresent = false;
/*      */           }
/*      */           
/* 6617 */           if (b != 48 && b != 32 && b != 58 && b != 45 && b != 47 && b != 46) {
/*      */             
/* 6619 */             allZeroTimestamp = false;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */         
/* 6625 */         if (!onlyTimePresent && allZeroTimestamp) {
/*      */           
/* 6627 */           if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */             
/* 6629 */             this.wasNullFlag = true;
/*      */             
/* 6631 */             return null;
/* 6632 */           }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */           {
/* 6634 */             throw SQLError.createSQLException("Value '" + timestampAsBytes + "' can not be represented as java.sql.Timestamp", "S1009");
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 6641 */           return fastTimestampCreate(null, 1, 1, 1, 0, 0, 0, 0);
/*      */         } 
/* 6643 */         if (this.fields[columnIndex - 1].getMysqlType() == 13)
/*      */         {
/* 6645 */           return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, StringUtils.getInt(timestampAsBytes, 0, 4), 1, 1, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6654 */         if (timestampAsBytes[length - 1] == 46) {
/* 6655 */           length--;
/*      */         }
/*      */ 
/*      */         
/* 6659 */         switch (length) {
/*      */           case 19:
/*      */           case 20:
/*      */           case 21:
/*      */           case 22:
/*      */           case 23:
/*      */           case 24:
/*      */           case 25:
/*      */           case 26:
/* 6668 */             year = StringUtils.getInt(timestampAsBytes, 0, 4);
/* 6669 */             month = StringUtils.getInt(timestampAsBytes, 5, 7);
/* 6670 */             day = StringUtils.getInt(timestampAsBytes, 8, 10);
/* 6671 */             hour = StringUtils.getInt(timestampAsBytes, 11, 13);
/* 6672 */             minutes = StringUtils.getInt(timestampAsBytes, 14, 16);
/* 6673 */             seconds = StringUtils.getInt(timestampAsBytes, 17, 19);
/*      */             
/* 6675 */             nanos = 0;
/*      */             
/* 6677 */             if (length > 19) {
/* 6678 */               int decimalIndex = StringUtils.lastIndexOf(timestampAsBytes, '.');
/*      */               
/* 6680 */               if (decimalIndex != -1) {
/* 6681 */                 if (decimalIndex + 2 <= length) {
/* 6682 */                   nanos = StringUtils.getInt(timestampAsBytes, decimalIndex + 1, length);
/*      */                 } else {
/* 6684 */                   throw new IllegalArgumentException();
/*      */                 } 
/*      */               }
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 6694 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year, month, day, hour, minutes, seconds, nanos), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 14:
/* 6703 */             year = StringUtils.getInt(timestampAsBytes, 0, 4);
/* 6704 */             month = StringUtils.getInt(timestampAsBytes, 4, 6);
/* 6705 */             day = StringUtils.getInt(timestampAsBytes, 6, 8);
/* 6706 */             hour = StringUtils.getInt(timestampAsBytes, 8, 10);
/* 6707 */             minutes = StringUtils.getInt(timestampAsBytes, 10, 12);
/* 6708 */             seconds = StringUtils.getInt(timestampAsBytes, 12, 14);
/*      */             
/* 6710 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year, month, day, hour, minutes, seconds, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 12:
/* 6719 */             year = StringUtils.getInt(timestampAsBytes, 0, 2);
/*      */             
/* 6721 */             if (year <= 69) {
/* 6722 */               year += 100;
/*      */             }
/*      */             
/* 6725 */             month = StringUtils.getInt(timestampAsBytes, 2, 4);
/* 6726 */             day = StringUtils.getInt(timestampAsBytes, 4, 6);
/* 6727 */             hour = StringUtils.getInt(timestampAsBytes, 6, 8);
/* 6728 */             minutes = StringUtils.getInt(timestampAsBytes, 8, 10);
/* 6729 */             seconds = StringUtils.getInt(timestampAsBytes, 10, 12);
/*      */             
/* 6731 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year + 1900, month, day, hour, minutes, seconds, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 10:
/* 6746 */             if (this.fields[columnIndex - 1].getMysqlType() == 10 || StringUtils.indexOf(timestampAsBytes, '-') != -1) {
/*      */               
/* 6748 */               year = StringUtils.getInt(timestampAsBytes, 0, 4);
/* 6749 */               month = StringUtils.getInt(timestampAsBytes, 5, 7);
/* 6750 */               day = StringUtils.getInt(timestampAsBytes, 8, 10);
/* 6751 */               hour = 0;
/* 6752 */               minutes = 0;
/*      */             } else {
/* 6754 */               year = StringUtils.getInt(timestampAsBytes, 0, 2);
/*      */               
/* 6756 */               if (year <= 69) {
/* 6757 */                 year += 100;
/*      */               }
/*      */               
/* 6760 */               month = StringUtils.getInt(timestampAsBytes, 2, 4);
/* 6761 */               day = StringUtils.getInt(timestampAsBytes, 4, 6);
/* 6762 */               hour = StringUtils.getInt(timestampAsBytes, 6, 8);
/* 6763 */               minutes = StringUtils.getInt(timestampAsBytes, 8, 10);
/*      */               
/* 6765 */               year += 1900;
/*      */             } 
/*      */             
/* 6768 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year, month, day, hour, minutes, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 8:
/* 6777 */             if (StringUtils.indexOf(timestampAsBytes, ':') != -1) {
/* 6778 */               int j = StringUtils.getInt(timestampAsBytes, 0, 2);
/* 6779 */               int k = StringUtils.getInt(timestampAsBytes, 3, 5);
/* 6780 */               int m = StringUtils.getInt(timestampAsBytes, 6, 8);
/*      */               
/* 6782 */               return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, 1970, 1, 1, j, k, m, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 6793 */             year = StringUtils.getInt(timestampAsBytes, 0, 4);
/* 6794 */             month = StringUtils.getInt(timestampAsBytes, 4, 6);
/* 6795 */             day = StringUtils.getInt(timestampAsBytes, 6, 8);
/*      */             
/* 6797 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year - 1900, month - 1, day, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 6:
/* 6806 */             year = StringUtils.getInt(timestampAsBytes, 0, 2);
/*      */             
/* 6808 */             if (year <= 69) {
/* 6809 */               year += 100;
/*      */             }
/*      */             
/* 6812 */             month = StringUtils.getInt(timestampAsBytes, 2, 4);
/* 6813 */             day = StringUtils.getInt(timestampAsBytes, 4, 6);
/*      */             
/* 6815 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year + 1900, month, day, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 4:
/* 6824 */             year = StringUtils.getInt(timestampAsBytes, 0, 2);
/*      */             
/* 6826 */             if (year <= 69) {
/* 6827 */               year += 100;
/*      */             }
/*      */             
/* 6830 */             month = StringUtils.getInt(timestampAsBytes, 2, 4);
/*      */             
/* 6832 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(sessionCalendar, year + 1900, month, 1, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 2:
/* 6841 */             year = StringUtils.getInt(timestampAsBytes, 0, 2);
/*      */             
/* 6843 */             if (year <= 69) {
/* 6844 */               year += 100;
/*      */             }
/*      */             
/* 6847 */             return TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, fastTimestampCreate(null, year + 1900, 1, 1, 0, 0, 0, 0), this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 6856 */         throw new SQLException("Bad format for Timestamp '" + new String(timestampAsBytes) + "' in column " + columnIndex + ".", "S1009");
/*      */ 
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/* 6863 */     catch (Exception e) {
/* 6864 */       throw new SQLException("Cannot convert value '" + new String(timestampAsBytes) + "' from column " + columnIndex + " to TIMESTAMP.", "S1009");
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
/*      */   private Timestamp getTimestampInternal(int columnIndex, Calendar targetCalendar, TimeZone tz, boolean rollForward) throws SQLException {
/* 6887 */     if (this.isBinaryEncoded) {
/* 6888 */       return getNativeTimestamp(columnIndex, targetCalendar, tz, rollForward);
/*      */     }
/*      */ 
/*      */     
/* 6892 */     if (!this.useFastDateParsing) {
/* 6893 */       String timestampValue = getStringInternal(columnIndex, false);
/*      */       
/* 6895 */       return getTimestampFromString(columnIndex, targetCalendar, timestampValue, tz, rollForward);
/*      */     } 
/*      */ 
/*      */     
/* 6899 */     return getTimestampFromBytes(columnIndex, targetCalendar, ((byte[][])this.thisRow)[columnIndex - 1], tz, rollForward);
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
/*      */   public int getType() throws SQLException {
/* 6916 */     return this.resultSetType;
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
/*      */   public InputStream getUnicodeStream(int columnIndex) throws SQLException {
/* 6938 */     if (!this.isBinaryEncoded) {
/* 6939 */       checkRowPos();
/*      */       
/* 6941 */       return getBinaryStream(columnIndex);
/*      */     } 
/*      */     
/* 6944 */     return getNativeBinaryStream(columnIndex);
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
/*      */   public InputStream getUnicodeStream(String columnName) throws SQLException {
/* 6961 */     return getUnicodeStream(findColumn(columnName));
/*      */   }
/*      */   
/*      */   long getUpdateCount() {
/* 6965 */     return this.updateCount;
/*      */   }
/*      */   
/*      */   long getUpdateID() {
/* 6969 */     return this.updateId;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public URL getURL(int colIndex) throws SQLException {
/* 6976 */     String val = getString(colIndex);
/*      */     
/* 6978 */     if (val == null) {
/* 6979 */       return null;
/*      */     }
/*      */     
/*      */     try {
/* 6983 */       return new URL(val);
/* 6984 */     } catch (MalformedURLException mfe) {
/* 6985 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Malformed_URL____104") + val + "'", "S1009");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public URL getURL(String colName) throws SQLException {
/* 6995 */     String val = getString(colName);
/*      */     
/* 6997 */     if (val == null) {
/* 6998 */       return null;
/*      */     }
/*      */     
/*      */     try {
/* 7002 */       return new URL(val);
/* 7003 */     } catch (MalformedURLException mfe) {
/* 7004 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Malformed_URL____107") + val + "'", "S1009");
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
/*      */   public SQLWarning getWarnings() throws SQLException {
/* 7031 */     return this.warningChain;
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
/*      */   public void insertRow() throws SQLException {
/* 7046 */     throw new NotUpdatable();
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
/*      */   public boolean isAfterLast() throws SQLException {
/* 7063 */     checkClosed();
/*      */     
/* 7065 */     boolean b = this.rowData.isAfterLast();
/*      */     
/* 7067 */     return b;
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
/*      */   public boolean isBeforeFirst() throws SQLException {
/* 7084 */     checkClosed();
/*      */     
/* 7086 */     return this.rowData.isBeforeFirst();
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
/*      */   public boolean isFirst() throws SQLException {
/* 7102 */     checkClosed();
/*      */     
/* 7104 */     return this.rowData.isFirst();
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
/*      */   public boolean isLast() throws SQLException {
/* 7123 */     checkClosed();
/*      */     
/* 7125 */     return this.rowData.isLast();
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
/*      */   private void issueConversionViaParsingWarning(String methodName, int columnIndex, Object value, Field fieldInfo, int[] typesWithNoParseConversion) throws SQLException {
/* 7137 */     StringBuffer originalQueryBuf = new StringBuffer();
/*      */     
/* 7139 */     if (this.owningStatement != null && this.owningStatement instanceof PreparedStatement) {
/*      */       
/* 7141 */       originalQueryBuf.append(Messages.getString("ResultSet.CostlyConversionCreatedFromQuery"));
/* 7142 */       originalQueryBuf.append(((PreparedStatement)this.owningStatement).originalSql);
/*      */       
/* 7144 */       originalQueryBuf.append("\n\n");
/*      */     } else {
/* 7146 */       originalQueryBuf.append(".");
/*      */     } 
/*      */     
/* 7149 */     StringBuffer convertibleTypesBuf = new StringBuffer();
/*      */     
/* 7151 */     for (int i = 0; i < typesWithNoParseConversion.length; i++) {
/* 7152 */       convertibleTypesBuf.append(MysqlDefs.typeToName(typesWithNoParseConversion[i]));
/* 7153 */       convertibleTypesBuf.append("\n");
/*      */     } 
/*      */     
/* 7156 */     String message = Messages.getString("ResultSet.CostlyConversion", new Object[] { methodName, new Integer(columnIndex + 1), fieldInfo.getOriginalName(), fieldInfo.getOriginalTableName(), originalQueryBuf.toString(), (value != null) ? value.getClass().getName() : ResultSetMetaData.getClassNameForJavaType(fieldInfo.getSQLType(), fieldInfo.isUnsigned(), fieldInfo.getMysqlType(), (fieldInfo.isBinary() || fieldInfo.isBlob()), fieldInfo.isOpaqueBinary()), MysqlDefs.typeToName(fieldInfo.getMysqlType()), convertibleTypesBuf.toString() });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 7171 */     this.eventSink.consumeEvent(new ProfilerEvent((byte)0, "", (this.owningStatement == null) ? "N/A" : this.owningStatement.currentCatalog, this.connectionId, (this.owningStatement == null) ? -1 : this.owningStatement.getId(), this.resultId, System.currentTimeMillis(), 0L, Constants.MILLIS_I18N, null, this.pointOfOrigin, message));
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
/*      */   public boolean last() throws SQLException {
/* 7195 */     checkClosed();
/*      */     
/* 7197 */     if (this.rowData.size() == 0) {
/* 7198 */       return false;
/*      */     }
/*      */     
/* 7201 */     if (this.onInsertRow) {
/* 7202 */       this.onInsertRow = false;
/*      */     }
/*      */     
/* 7205 */     if (this.doingUpdates) {
/* 7206 */       this.doingUpdates = false;
/*      */     }
/*      */     
/* 7209 */     this.rowData.beforeLast();
/* 7210 */     this.thisRow = this.rowData.next();
/*      */     
/* 7212 */     return true;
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
/*      */   public void moveToCurrentRow() throws SQLException {
/* 7234 */     throw new NotUpdatable();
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
/*      */   public void moveToInsertRow() throws SQLException {
/* 7255 */     throw new NotUpdatable();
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
/*      */   public boolean next() throws SQLException {
/*      */     boolean b;
/* 7274 */     checkClosed();
/*      */     
/* 7276 */     if (this.onInsertRow) {
/* 7277 */       this.onInsertRow = false;
/*      */     }
/*      */     
/* 7280 */     if (this.doingUpdates) {
/* 7281 */       this.doingUpdates = false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 7286 */     if (!reallyResult()) {
/* 7287 */       throw SQLError.createSQLException(Messages.getString("ResultSet.ResultSet_is_from_UPDATE._No_Data_115"), "S1000");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 7293 */     if (this.rowData.size() == 0) {
/* 7294 */       b = false;
/*      */     }
/* 7296 */     else if (!this.rowData.hasNext()) {
/*      */       
/* 7298 */       this.rowData.next();
/* 7299 */       b = false;
/*      */     } else {
/* 7301 */       clearWarnings();
/* 7302 */       this.thisRow = this.rowData.next();
/* 7303 */       b = true;
/*      */     } 
/*      */ 
/*      */     
/* 7307 */     return b;
/*      */   }
/*      */ 
/*      */   
/*      */   private int parseIntAsDouble(int columnIndex, String val) throws NumberFormatException, SQLException {
/* 7312 */     if (val == null) {
/* 7313 */       return 0;
/*      */     }
/*      */     
/* 7316 */     double valueAsDouble = Double.parseDouble(val);
/*      */     
/* 7318 */     if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 7319 */       valueAsDouble < -2.147483648E9D || valueAsDouble > 2.147483647E9D))
/*      */     {
/* 7321 */       throwRangeException(String.valueOf(valueAsDouble), columnIndex, 4);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 7326 */     return (int)valueAsDouble;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private int parseIntWithOverflowCheck(int columnIndex, byte[] valueAsBytes, String valueAsString) throws NumberFormatException, SQLException {
/* 7332 */     int intValue = 0;
/*      */     
/* 7334 */     if (valueAsBytes == null && valueAsString == null) {
/* 7335 */       return 0;
/*      */     }
/*      */     
/* 7338 */     if (valueAsBytes != null) {
/* 7339 */       intValue = StringUtils.getInt(valueAsBytes);
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 7349 */       valueAsString = valueAsString.trim();
/*      */       
/* 7351 */       intValue = Integer.parseInt(valueAsString);
/*      */     } 
/*      */     
/* 7354 */     if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 7355 */       intValue == Integer.MIN_VALUE || intValue == Integer.MAX_VALUE)) {
/* 7356 */       long valueAsLong = Long.parseLong((valueAsString == null) ? new String(valueAsBytes) : valueAsString);
/*      */ 
/*      */ 
/*      */       
/* 7360 */       if (valueAsLong < -2147483648L || valueAsLong > 2147483647L)
/*      */       {
/* 7362 */         throwRangeException((valueAsString == null) ? new String(valueAsBytes) : valueAsString, columnIndex, 4);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 7369 */     return intValue;
/*      */   }
/*      */ 
/*      */   
/*      */   private long parseLongAsDouble(int columnIndex, String val) throws NumberFormatException, SQLException {
/* 7374 */     if (val == null) {
/* 7375 */       return 0L;
/*      */     }
/*      */     
/* 7378 */     double valueAsDouble = Double.parseDouble(val);
/*      */     
/* 7380 */     if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 7381 */       valueAsDouble < -9.223372036854776E18D || valueAsDouble > 9.223372036854776E18D))
/*      */     {
/* 7383 */       throwRangeException(val, columnIndex, -5);
/*      */     }
/*      */ 
/*      */     
/* 7387 */     return (long)valueAsDouble;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private long parseLongWithOverflowCheck(int columnIndex, byte[] valueAsBytes, String valueAsString, boolean doCheck) throws NumberFormatException, SQLException {
/* 7394 */     long longValue = 0L;
/*      */     
/* 7396 */     if (valueAsBytes == null && valueAsString == null) {
/* 7397 */       return 0L;
/*      */     }
/*      */     
/* 7400 */     if (valueAsBytes != null) {
/* 7401 */       longValue = StringUtils.getLong(valueAsBytes);
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 7411 */       valueAsString = valueAsString.trim();
/*      */       
/* 7413 */       longValue = Long.parseLong(valueAsString);
/*      */     } 
/*      */     
/* 7416 */     if (doCheck && this.connection.getJdbcCompliantTruncationForReads() && (
/* 7417 */       longValue == Long.MIN_VALUE || longValue == Long.MAX_VALUE)) {
/*      */       
/* 7419 */       double valueAsDouble = Double.parseDouble((valueAsString == null) ? new String(valueAsBytes) : valueAsString);
/*      */ 
/*      */ 
/*      */       
/* 7423 */       if (valueAsDouble < -9.223372036854776E18D || valueAsDouble > 9.223372036854776E18D)
/*      */       {
/* 7425 */         throwRangeException((valueAsString == null) ? new String(valueAsBytes) : valueAsString, columnIndex, -5);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 7432 */     return longValue;
/*      */   }
/*      */ 
/*      */   
/*      */   private short parseShortAsDouble(int columnIndex, String val) throws NumberFormatException, SQLException {
/* 7437 */     if (val == null) {
/* 7438 */       return 0;
/*      */     }
/*      */     
/* 7441 */     double valueAsDouble = Double.parseDouble(val);
/*      */     
/* 7443 */     if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 7444 */       valueAsDouble < -32768.0D || valueAsDouble > 32767.0D))
/*      */     {
/* 7446 */       throwRangeException(String.valueOf(valueAsDouble), columnIndex, 5);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 7451 */     return (short)(int)valueAsDouble;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private short parseShortWithOverflowCheck(int columnIndex, byte[] valueAsBytes, String valueAsString) throws NumberFormatException, SQLException {
/* 7458 */     short shortValue = 0;
/*      */     
/* 7460 */     if (valueAsBytes == null && valueAsString == null) {
/* 7461 */       return 0;
/*      */     }
/*      */     
/* 7464 */     if (valueAsBytes != null) {
/* 7465 */       shortValue = StringUtils.getShort(valueAsBytes);
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 7475 */       valueAsString = valueAsString.trim();
/*      */       
/* 7477 */       shortValue = Short.parseShort(valueAsString);
/*      */     } 
/*      */     
/* 7480 */     if (this.connection.getJdbcCompliantTruncationForReads() && (
/* 7481 */       shortValue == Short.MIN_VALUE || shortValue == Short.MAX_VALUE)) {
/* 7482 */       long valueAsLong = Long.parseLong((valueAsString == null) ? new String(valueAsBytes) : valueAsString);
/*      */ 
/*      */ 
/*      */       
/* 7486 */       if (valueAsLong < -32768L || valueAsLong > 32767L)
/*      */       {
/* 7488 */         throwRangeException((valueAsString == null) ? new String(valueAsBytes) : valueAsString, columnIndex, 5);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 7495 */     return shortValue;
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
/*      */   public boolean prev() throws SQLException {
/* 7519 */     checkClosed();
/*      */     
/* 7521 */     int rowIndex = this.rowData.getCurrentRowNumber();
/*      */     
/* 7523 */     if (rowIndex - 1 >= 0) {
/* 7524 */       rowIndex--;
/* 7525 */       this.rowData.setCurrentRow(rowIndex);
/* 7526 */       this.thisRow = this.rowData.getAt(rowIndex);
/*      */       
/* 7528 */       return true;
/* 7529 */     }  if (rowIndex - 1 == -1) {
/* 7530 */       rowIndex--;
/* 7531 */       this.rowData.setCurrentRow(rowIndex);
/* 7532 */       this.thisRow = null;
/*      */       
/* 7534 */       return false;
/*      */     } 
/* 7536 */     return false;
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
/*      */   public boolean previous() throws SQLException {
/* 7559 */     if (this.onInsertRow) {
/* 7560 */       this.onInsertRow = false;
/*      */     }
/*      */     
/* 7563 */     if (this.doingUpdates) {
/* 7564 */       this.doingUpdates = false;
/*      */     }
/*      */     
/* 7567 */     return prev();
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
/*      */   protected void realClose(boolean calledExplicitly) throws SQLException {
/* 7580 */     if (this.isClosed) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/* 7585 */       if (this.useUsageAdvisor)
/*      */       {
/*      */ 
/*      */         
/* 7589 */         if (!calledExplicitly) {
/* 7590 */           this.eventSink.consumeEvent(new ProfilerEvent((byte)0, "", (this.owningStatement == null) ? "N/A" : this.owningStatement.currentCatalog, this.connectionId, (this.owningStatement == null) ? -1 : this.owningStatement.getId(), this.resultId, System.currentTimeMillis(), 0L, Constants.MILLIS_I18N, null, this.pointOfOrigin, Messages.getString("ResultSet.ResultSet_implicitly_closed_by_driver")));
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 7609 */         if (this.rowData instanceof RowDataStatic) {
/*      */ 
/*      */ 
/*      */           
/* 7613 */           if (this.rowData.size() > this.connection.getResultSetSizeThreshold())
/*      */           {
/* 7615 */             this.eventSink.consumeEvent(new ProfilerEvent((byte)0, "", (this.owningStatement == null) ? Messages.getString("ResultSet.N/A_159") : this.owningStatement.currentCatalog, this.connectionId, (this.owningStatement == null) ? -1 : this.owningStatement.getId(), this.resultId, System.currentTimeMillis(), 0L, Constants.MILLIS_I18N, null, this.pointOfOrigin, Messages.getString("ResultSet.Too_Large_Result_Set", new Object[] { new Integer(this.rowData.size()), new Integer(this.connection.getResultSetSizeThreshold()) })));
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 7643 */           if (!isLast() && !isAfterLast() && this.rowData.size() != 0)
/*      */           {
/* 7645 */             this.eventSink.consumeEvent(new ProfilerEvent((byte)0, "", (this.owningStatement == null) ? Messages.getString("ResultSet.N/A_159") : this.owningStatement.currentCatalog, this.connectionId, (this.owningStatement == null) ? -1 : this.owningStatement.getId(), this.resultId, System.currentTimeMillis(), 0L, Constants.MILLIS_I18N, null, this.pointOfOrigin, Messages.getString("ResultSet.Possible_incomplete_traversal_of_result_set", new Object[] { new Integer(getRow()), new Integer(this.rowData.size()) })));
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 7678 */         if (this.columnUsed.length > 0 && !this.rowData.wasEmpty()) {
/* 7679 */           StringBuffer buf = new StringBuffer(Messages.getString("ResultSet.The_following_columns_were_never_referenced"));
/*      */ 
/*      */ 
/*      */           
/* 7683 */           boolean issueWarn = false;
/*      */           
/* 7685 */           for (int i = 0; i < this.columnUsed.length; i++) {
/* 7686 */             if (!this.columnUsed[i]) {
/* 7687 */               if (!issueWarn) {
/* 7688 */                 issueWarn = true;
/*      */               } else {
/* 7690 */                 buf.append(", ");
/*      */               } 
/*      */               
/* 7693 */               buf.append(this.fields[i].getFullName());
/*      */             } 
/*      */           } 
/*      */           
/* 7697 */           if (issueWarn) {
/* 7698 */             this.eventSink.consumeEvent(new ProfilerEvent((byte)0, "", (this.owningStatement == null) ? "N/A" : this.owningStatement.currentCatalog, this.connectionId, (this.owningStatement == null) ? -1 : this.owningStatement.getId(), 0, System.currentTimeMillis(), 0L, Constants.MILLIS_I18N, null, this.pointOfOrigin, buf.toString()));
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */ 
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/*      */     finally {
/*      */ 
/*      */       
/* 7712 */       SQLException exceptionDuringClose = null;
/*      */       
/* 7714 */       if (this.rowData != null) {
/*      */         try {
/* 7716 */           this.rowData.close();
/* 7717 */         } catch (SQLException sqlEx) {
/* 7718 */           exceptionDuringClose = sqlEx;
/*      */         } 
/*      */       }
/*      */       
/* 7722 */       this.rowData = null;
/* 7723 */       this.defaultTimeZone = null;
/* 7724 */       this.fields = null;
/* 7725 */       this.columnNameToIndex = null;
/* 7726 */       this.fullColumnNameToIndex = null;
/*      */       
/* 7728 */       this.eventSink = null;
/* 7729 */       this.warningChain = null;
/*      */       
/* 7731 */       if (!this.retainOwningStatement) {
/* 7732 */         this.owningStatement = null;
/*      */       }
/*      */       
/* 7735 */       this.catalog = null;
/* 7736 */       this.serverInfo = null;
/* 7737 */       this.thisRow = null;
/* 7738 */       this.fastDateCal = null;
/* 7739 */       this.connection = null;
/*      */       
/* 7741 */       this.isClosed = true;
/*      */       
/* 7743 */       if (exceptionDuringClose != null) {
/* 7744 */         throw exceptionDuringClose;
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   boolean reallyResult() {
/* 7750 */     if (this.rowData != null) {
/* 7751 */       return true;
/*      */     }
/*      */     
/* 7754 */     return this.reallyResult;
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
/*      */   public void refreshRow() throws SQLException {
/* 7778 */     throw new NotUpdatable();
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
/*      */   public boolean relative(int rows) throws SQLException {
/* 7808 */     checkClosed();
/*      */     
/* 7810 */     if (this.rowData.size() == 0) {
/* 7811 */       return false;
/*      */     }
/*      */     
/* 7814 */     this.rowData.moveRowRelative(rows);
/* 7815 */     this.thisRow = this.rowData.getAt(this.rowData.getCurrentRowNumber());
/*      */     
/* 7817 */     return (!this.rowData.isAfterLast() && !this.rowData.isBeforeFirst());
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
/*      */   public boolean rowDeleted() throws SQLException {
/* 7836 */     throw new NotImplemented();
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
/*      */   public boolean rowInserted() throws SQLException {
/* 7854 */     throw new NotImplemented();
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
/*      */   public boolean rowUpdated() throws SQLException {
/* 7872 */     throw new NotImplemented();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setBinaryEncoded() {
/* 7880 */     this.isBinaryEncoded = true;
/*      */   }
/*      */   
/*      */   private void setDefaultTimeZone(TimeZone defaultTimeZone) {
/* 7884 */     this.defaultTimeZone = defaultTimeZone;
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
/*      */   public void setFetchDirection(int direction) throws SQLException {
/* 7903 */     if (direction != 1000 && direction != 1001 && direction != 1002)
/*      */     {
/* 7905 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Illegal_value_for_fetch_direction_64"), "S1009");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 7911 */     this.fetchDirection = direction;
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
/*      */   public void setFetchSize(int rows) throws SQLException {
/* 7931 */     if (rows < 0) {
/* 7932 */       throw SQLError.createSQLException(Messages.getString("ResultSet.Value_must_be_between_0_and_getMaxRows()_66"), "S1009");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 7938 */     this.fetchSize = rows;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setFirstCharOfQuery(char c) {
/* 7949 */     this.firstCharOfQuery = c;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setNextResultSet(ResultSet nextResultSet) {
/* 7960 */     this.nextResultSet = nextResultSet;
/*      */   }
/*      */   
/*      */   protected void setOwningStatement(Statement owningStatement) {
/* 7964 */     this.owningStatement = owningStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setResultSetConcurrency(int concurrencyFlag) {
/* 7974 */     this.resultSetConcurrency = concurrencyFlag;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setResultSetType(int typeFlag) {
/* 7985 */     this.resultSetType = typeFlag;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setServerInfo(String info) {
/* 7995 */     this.serverInfo = info;
/*      */   }
/*      */   
/*      */   void setStatementUsedForFetchingRows(PreparedStatement stmt) {
/* 7999 */     this.statementUsedForFetchingRows = stmt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setWrapperStatement(Statement wrapperStatement) {
/* 8007 */     this.wrapperStatement = wrapperStatement;
/*      */   }
/*      */ 
/*      */   
/*      */   private void throwRangeException(String valueAsString, int columnIndex, int jdbcType) throws SQLException {
/* 8012 */     String datatype = null;
/*      */     
/* 8014 */     switch (jdbcType)
/*      */     { case -6:
/* 8016 */         datatype = "TINYINT";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 8043 */         throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");case 5: datatype = "SMALLINT"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");case 4: datatype = "INTEGER"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");case -5: datatype = "BIGINT"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");case 7: datatype = "REAL"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");case 6: datatype = "FLOAT"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");case 8: datatype = "DOUBLE"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");case 3: datatype = "DECIMAL"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003"); }  datatype = " (JDBC type '" + jdbcType + "')"; throw SQLError.createSQLException("'" + valueAsString + "' in column '" + columnIndex + "' is outside valid range for the datatype " + datatype + ".", "22003");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/* 8054 */     if (this.reallyResult) {
/* 8055 */       return super.toString();
/*      */     }
/*      */     
/* 8058 */     return "Result set representing update count of " + this.updateCount;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateArray(int arg0, Array arg1) throws SQLException {
/* 8065 */     throw new NotImplemented();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateArray(String arg0, Array arg1) throws SQLException {
/* 8072 */     throw new NotImplemented();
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
/*      */   public void updateAsciiStream(int columnIndex, InputStream x, int length) throws SQLException {
/* 8096 */     throw new NotUpdatable();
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
/*      */   public void updateAsciiStream(String columnName, InputStream x, int length) throws SQLException {
/* 8118 */     updateAsciiStream(findColumn(columnName), x, length);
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
/*      */   public void updateBigDecimal(int columnIndex, BigDecimal x) throws SQLException {
/* 8139 */     throw new NotUpdatable();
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
/*      */   public void updateBigDecimal(String columnName, BigDecimal x) throws SQLException {
/* 8158 */     updateBigDecimal(findColumn(columnName), x);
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
/*      */   public void updateBinaryStream(int columnIndex, InputStream x, int length) throws SQLException {
/* 8182 */     throw new NotUpdatable();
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
/*      */   public void updateBinaryStream(String columnName, InputStream x, int length) throws SQLException {
/* 8204 */     updateBinaryStream(findColumn(columnName), x, length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBlob(int arg0, Blob arg1) throws SQLException {
/* 8211 */     throw new NotUpdatable();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBlob(String arg0, Blob arg1) throws SQLException {
/* 8218 */     throw new NotUpdatable();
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
/*      */   public void updateBoolean(int columnIndex, boolean x) throws SQLException {
/* 8238 */     throw new NotUpdatable();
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
/*      */   public void updateBoolean(String columnName, boolean x) throws SQLException {
/* 8256 */     updateBoolean(findColumn(columnName), x);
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
/*      */   public void updateByte(int columnIndex, byte x) throws SQLException {
/* 8276 */     throw new NotUpdatable();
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
/*      */   public void updateByte(String columnName, byte x) throws SQLException {
/* 8294 */     updateByte(findColumn(columnName), x);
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
/*      */   public void updateBytes(int columnIndex, byte[] x) throws SQLException {
/* 8314 */     throw new NotUpdatable();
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
/*      */   public void updateBytes(String columnName, byte[] x) throws SQLException {
/* 8332 */     updateBytes(findColumn(columnName), x);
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
/*      */   public void updateCharacterStream(int columnIndex, Reader x, int length) throws SQLException {
/* 8356 */     throw new NotUpdatable();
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
/*      */   public void updateCharacterStream(String columnName, Reader reader, int length) throws SQLException {
/* 8378 */     updateCharacterStream(findColumn(columnName), reader, length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateClob(int arg0, Clob arg1) throws SQLException {
/* 8385 */     throw new NotImplemented();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateClob(String columnName, Clob clob) throws SQLException {
/* 8393 */     updateClob(findColumn(columnName), clob);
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
/*      */   public void updateDate(int columnIndex, Date x) throws SQLException {
/* 8414 */     throw new NotUpdatable();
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
/*      */   public void updateDate(String columnName, Date x) throws SQLException {
/* 8433 */     updateDate(findColumn(columnName), x);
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
/*      */   public void updateDouble(int columnIndex, double x) throws SQLException {
/* 8453 */     throw new NotUpdatable();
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
/*      */   public void updateDouble(String columnName, double x) throws SQLException {
/* 8471 */     updateDouble(findColumn(columnName), x);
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
/*      */   public void updateFloat(int columnIndex, float x) throws SQLException {
/* 8491 */     throw new NotUpdatable();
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
/*      */   public void updateFloat(String columnName, float x) throws SQLException {
/* 8509 */     updateFloat(findColumn(columnName), x);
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
/*      */   public void updateInt(int columnIndex, int x) throws SQLException {
/* 8529 */     throw new NotUpdatable();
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
/*      */   public void updateInt(String columnName, int x) throws SQLException {
/* 8547 */     updateInt(findColumn(columnName), x);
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
/*      */   public void updateLong(int columnIndex, long x) throws SQLException {
/* 8567 */     throw new NotUpdatable();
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
/*      */   public void updateLong(String columnName, long x) throws SQLException {
/* 8585 */     updateLong(findColumn(columnName), x);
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
/*      */   public void updateNull(int columnIndex) throws SQLException {
/* 8603 */     throw new NotUpdatable();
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
/*      */   public void updateNull(String columnName) throws SQLException {
/* 8619 */     updateNull(findColumn(columnName));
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
/*      */   public void updateObject(int columnIndex, Object x) throws SQLException {
/* 8639 */     throw new NotUpdatable();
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
/*      */   public void updateObject(int columnIndex, Object x, int scale) throws SQLException {
/* 8664 */     throw new NotUpdatable();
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
/*      */   public void updateObject(String columnName, Object x) throws SQLException {
/* 8682 */     updateObject(findColumn(columnName), x);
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
/*      */   public void updateObject(String columnName, Object x, int scale) throws SQLException {
/* 8705 */     updateObject(findColumn(columnName), x);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateRef(int arg0, Ref arg1) throws SQLException {
/* 8712 */     throw new NotImplemented();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateRef(String arg0, Ref arg1) throws SQLException {
/* 8719 */     throw new NotImplemented();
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
/*      */   public void updateRow() throws SQLException {
/* 8733 */     throw new NotUpdatable();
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
/*      */   public void updateShort(int columnIndex, short x) throws SQLException {
/* 8753 */     throw new NotUpdatable();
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
/*      */   public void updateShort(String columnName, short x) throws SQLException {
/* 8771 */     updateShort(findColumn(columnName), x);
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
/*      */   public void updateString(int columnIndex, String x) throws SQLException {
/* 8791 */     throw new NotUpdatable();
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
/*      */   public void updateString(String columnName, String x) throws SQLException {
/* 8809 */     updateString(findColumn(columnName), x);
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
/*      */   public void updateTime(int columnIndex, Time x) throws SQLException {
/* 8830 */     throw new NotUpdatable();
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
/*      */   public void updateTime(String columnName, Time x) throws SQLException {
/* 8849 */     updateTime(findColumn(columnName), x);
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
/*      */   public void updateTimestamp(int columnIndex, Timestamp x) throws SQLException {
/* 8871 */     throw new NotUpdatable();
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
/*      */   public void updateTimestamp(String columnName, Timestamp x) throws SQLException {
/* 8890 */     updateTimestamp(findColumn(columnName), x);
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
/*      */   public boolean wasNull() throws SQLException {
/* 8905 */     return this.wasNullFlag;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Calendar getGmtCalendar() {
/* 8912 */     if (this.gmtCalendar == null) {
/* 8913 */       this.gmtCalendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
/*      */     }
/*      */     
/* 8916 */     return this.gmtCalendar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Object getNativeDateTimeValue(int columnIndex, Calendar targetCalendar, int jdbcType, int mysqlType, TimeZone tz, boolean rollForward) throws SQLException {
/* 8924 */     int length, year = 0;
/* 8925 */     int month = 0;
/* 8926 */     int day = 0;
/*      */     
/* 8928 */     int hour = 0;
/* 8929 */     int minute = 0;
/* 8930 */     int seconds = 0;
/*      */     
/* 8932 */     int nanos = 0;
/*      */     
/* 8934 */     byte[] bits = (byte[])this.thisRow[columnIndex - 1];
/*      */     
/* 8936 */     if (bits == null) {
/* 8937 */       this.wasNullFlag = true;
/*      */       
/* 8939 */       return null;
/*      */     } 
/*      */     
/* 8942 */     Calendar sessionCalendar = this.connection.getUseJDBCCompliantTimezoneShift() ? this.connection.getUtcCalendar() : getCalendarInstanceForSessionOrNew();
/*      */ 
/*      */ 
/*      */     
/* 8946 */     this.wasNullFlag = false;
/*      */     
/* 8948 */     boolean populatedFromDateTimeValue = false;
/*      */     
/* 8950 */     switch (mysqlType) {
/*      */       case 7:
/*      */       case 12:
/* 8953 */         populatedFromDateTimeValue = true;
/*      */         
/* 8955 */         length = bits.length;
/*      */         
/* 8957 */         if (length != 0) {
/* 8958 */           year = bits[0] & 0xFF | (bits[1] & 0xFF) << 8;
/* 8959 */           month = bits[2];
/* 8960 */           day = bits[3];
/*      */           
/* 8962 */           if (length > 4) {
/* 8963 */             hour = bits[4];
/* 8964 */             minute = bits[5];
/* 8965 */             seconds = bits[6];
/*      */           } 
/*      */           
/* 8968 */           if (length > 7) {
/* 8969 */             nanos = bits[7] & 0xFF | (bits[8] & 0xFF) << 8 | (bits[9] & 0xFF) << 16 | (bits[10] & 0xFF) << 24;
/*      */           }
/*      */         } 
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 10:
/* 8977 */         populatedFromDateTimeValue = true;
/*      */         
/* 8979 */         if (bits.length != 0) {
/* 8980 */           year = bits[0] & 0xFF | (bits[1] & 0xFF) << 8;
/* 8981 */           month = bits[2];
/* 8982 */           day = bits[3];
/*      */         } 
/*      */         break;
/*      */       
/*      */       case 11:
/* 8987 */         populatedFromDateTimeValue = true;
/*      */         
/* 8989 */         if (bits.length != 0) {
/*      */ 
/*      */           
/* 8992 */           hour = bits[5];
/* 8993 */           minute = bits[6];
/* 8994 */           seconds = bits[7];
/*      */         } 
/*      */         
/* 8997 */         year = 1970;
/* 8998 */         month = 1;
/* 8999 */         day = 1;
/*      */         break;
/*      */       
/*      */       default:
/* 9003 */         populatedFromDateTimeValue = false;
/*      */         break;
/*      */     } 
/* 9006 */     switch (jdbcType) {
/*      */       case 92:
/* 9008 */         if (populatedFromDateTimeValue) {
/* 9009 */           Time time = TimeUtil.fastTimeCreate(getCalendarInstanceForSessionOrNew(), hour, minute, seconds);
/*      */ 
/*      */ 
/*      */           
/* 9013 */           Time adjustedTime = TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, time, this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 9019 */           return adjustedTime;
/*      */         } 
/*      */         
/* 9022 */         return getNativeTimeViaParseConversion(columnIndex, targetCalendar, tz, rollForward);
/*      */ 
/*      */       
/*      */       case 91:
/* 9026 */         if (populatedFromDateTimeValue) {
/* 9027 */           if (year == 0 && month == 0 && day == 0) {
/* 9028 */             if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */               
/* 9030 */               this.wasNullFlag = true;
/*      */               
/* 9032 */               return null;
/* 9033 */             }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */             {
/* 9035 */               throw new SQLException("Value '0000-00-00' can not be represented as java.sql.Date", "S1009");
/*      */             }
/*      */ 
/*      */ 
/*      */             
/* 9040 */             year = 1;
/* 9041 */             month = 1;
/* 9042 */             day = 1;
/*      */           } 
/*      */           
/* 9045 */           return fastDateCreate(getCalendarInstanceForSessionOrNew(), year, month, day);
/*      */         } 
/*      */ 
/*      */         
/* 9049 */         return getNativeDateViaParseConversion(columnIndex);
/*      */       case 93:
/* 9051 */         if (populatedFromDateTimeValue) {
/* 9052 */           if (year == 0 && month == 0 && day == 0) {
/* 9053 */             if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior())) {
/*      */               
/* 9055 */               this.wasNullFlag = true;
/*      */               
/* 9057 */               return null;
/* 9058 */             }  if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */             {
/* 9060 */               throw new SQLException("Value '0000-00-00' can not be represented as java.sql.Timestamp", "S1009");
/*      */             }
/*      */ 
/*      */ 
/*      */             
/* 9065 */             year = 1;
/* 9066 */             month = 1;
/* 9067 */             day = 1;
/*      */           } 
/*      */           
/* 9070 */           Timestamp ts = fastTimestampCreate(getCalendarInstanceForSessionOrNew(), year, month, day, hour, minute, seconds, nanos);
/*      */ 
/*      */ 
/*      */           
/* 9074 */           Timestamp adjustedTs = TimeUtil.changeTimezone(this.connection, sessionCalendar, targetCalendar, ts, this.connection.getServerTimezoneTZ(), tz, rollForward);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 9080 */           return adjustedTs;
/*      */         } 
/*      */         
/* 9083 */         return getNativeTimestampViaParseConversion(columnIndex, targetCalendar, tz, rollForward);
/*      */     } 
/*      */     
/* 9086 */     throw new SQLException("Internal error - conversion method doesn't support this type", "S1000");
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/mysql-connector-java-5.0.8-bin.jar!/com/mysql/jdbc/ResultSet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */