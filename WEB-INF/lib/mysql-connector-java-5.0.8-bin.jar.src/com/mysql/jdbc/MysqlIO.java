/*      */ package com.mysql.jdbc;
/*      */ 
/*      */ import com.mysql.jdbc.profiler.ProfileEventSink;
/*      */ import com.mysql.jdbc.profiler.ProfilerEvent;
/*      */ import com.mysql.jdbc.util.ReadAheadInputStream;
/*      */ import com.mysql.jdbc.util.ResultSetUtil;
/*      */ import java.io.BufferedInputStream;
/*      */ import java.io.BufferedOutputStream;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.io.EOFException;
/*      */ import java.io.FileInputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.OutputStreamWriter;
/*      */ import java.lang.ref.SoftReference;
/*      */ import java.math.BigInteger;
/*      */ import java.net.MalformedURLException;
/*      */ import java.net.Socket;
/*      */ import java.net.URL;
/*      */ import java.security.NoSuchAlgorithmException;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.SQLException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Calendar;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Properties;
/*      */ import java.util.zip.Deflater;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ class MysqlIO
/*      */ {
/*      */   protected static final int NULL_LENGTH = -1;
/*      */   protected static final int COMP_HEADER_LENGTH = 3;
/*      */   protected static final int MIN_COMPRESS_LEN = 50;
/*      */   protected static final int HEADER_LENGTH = 4;
/*      */   protected static final int AUTH_411_OVERHEAD = 33;
/*   72 */   private static int maxBufferSize = 65535;
/*      */   
/*      */   private static final int CLIENT_COMPRESS = 32;
/*      */   
/*      */   protected static final int CLIENT_CONNECT_WITH_DB = 8;
/*      */   
/*      */   private static final int CLIENT_FOUND_ROWS = 2;
/*      */   
/*      */   private static final int CLIENT_LOCAL_FILES = 128;
/*      */   
/*      */   private static final int CLIENT_LONG_FLAG = 4;
/*      */   
/*      */   private static final int CLIENT_LONG_PASSWORD = 1;
/*      */   
/*      */   private static final int CLIENT_PROTOCOL_41 = 512;
/*      */   
/*      */   private static final int CLIENT_INTERACTIVE = 1024;
/*      */   
/*      */   protected static final int CLIENT_SSL = 2048;
/*      */   
/*      */   private static final int CLIENT_TRANSACTIONS = 8192;
/*      */   protected static final int CLIENT_RESERVED = 16384;
/*      */   protected static final int CLIENT_SECURE_CONNECTION = 32768;
/*      */   private static final int CLIENT_MULTI_QUERIES = 65536;
/*      */   private static final int CLIENT_MULTI_RESULTS = 131072;
/*      */   private static final int SERVER_STATUS_IN_TRANS = 1;
/*      */   private static final int SERVER_STATUS_AUTOCOMMIT = 2;
/*      */   private static final int SERVER_MORE_RESULTS_EXISTS = 8;
/*      */   private static final int SERVER_QUERY_NO_GOOD_INDEX_USED = 16;
/*      */   private static final int SERVER_QUERY_NO_INDEX_USED = 32;
/*      */   private static final int SERVER_STATUS_CURSOR_EXISTS = 64;
/*      */   private static final String FALSE_SCRAMBLE = "xxxxxxxx";
/*      */   protected static final int MAX_QUERY_SIZE_TO_LOG = 1024;
/*      */   protected static final int MAX_QUERY_SIZE_TO_EXPLAIN = 1048576;
/*      */   protected static final int INITIAL_PACKET_SIZE = 1024;
/*  107 */   private static String jvmPlatformCharset = null;
/*      */ 
/*      */   
/*      */   private boolean binaryResultsAreUnpacked = true;
/*      */ 
/*      */   
/*      */   protected static final String ZERO_DATE_VALUE_MARKER = "0000-00-00";
/*      */ 
/*      */   
/*      */   protected static final String ZERO_DATETIME_VALUE_MARKER = "0000-00-00 00:00:00";
/*      */   
/*      */   private static final int MAX_PACKET_DUMP_LENGTH = 1024;
/*      */ 
/*      */   
/*      */   static {
/*  122 */     OutputStreamWriter outWriter = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  130 */       outWriter = new OutputStreamWriter(new ByteArrayOutputStream());
/*  131 */       jvmPlatformCharset = outWriter.getEncoding();
/*      */     } finally {
/*      */       try {
/*  134 */         if (outWriter != null) {
/*  135 */           outWriter.close();
/*      */         }
/*  137 */       } catch (IOException ioEx) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean packetSequenceReset = false;
/*      */ 
/*      */ 
/*      */   
/*      */   protected int serverCharsetIndex;
/*      */ 
/*      */ 
/*      */   
/*  153 */   private Buffer reusablePacket = null;
/*  154 */   private Buffer sendPacket = null;
/*  155 */   private Buffer sharedSendPacket = null;
/*      */ 
/*      */   
/*  158 */   protected BufferedOutputStream mysqlOutput = null;
/*      */   protected Connection connection;
/*  160 */   private Deflater deflater = null;
/*  161 */   protected InputStream mysqlInput = null;
/*  162 */   private LinkedList packetDebugRingBuffer = null;
/*  163 */   private RowData streamingData = null;
/*      */ 
/*      */   
/*  166 */   protected Socket mysqlConnection = null;
/*  167 */   private SocketFactory socketFactory = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private SoftReference loadFileBufRef;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private SoftReference splitBufRef;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  183 */   protected String host = null;
/*      */   protected String seed;
/*  185 */   private String serverVersion = null;
/*  186 */   private String socketFactoryClassName = null;
/*  187 */   private byte[] packetHeaderBuf = new byte[4];
/*      */   
/*      */   private boolean colDecimalNeedsBump = false;
/*      */   
/*      */   private boolean hadWarnings = false;
/*      */   
/*      */   private boolean has41NewNewProt = false;
/*      */   
/*      */   private boolean hasLongColumnInfo = false;
/*      */   
/*      */   private boolean isInteractiveClient = false;
/*      */   
/*      */   private boolean logSlowQueries = false;
/*      */   
/*      */   private boolean platformDbCharsetMatches = true;
/*      */   
/*      */   private boolean profileSql = false;
/*      */   
/*      */   private boolean queryBadIndexUsed = false;
/*      */   private boolean queryNoIndexUsed = false;
/*      */   private boolean use41Extensions = false;
/*      */   private boolean useCompression = false;
/*      */   private boolean useNewLargePackets = false;
/*      */   private boolean useNewUpdateCounts = false;
/*  211 */   private byte packetSequence = 0;
/*  212 */   private byte readPacketSequence = -1;
/*      */   private boolean checkPacketSequence = false;
/*  214 */   byte protocolVersion = 0;
/*  215 */   private int maxAllowedPacket = 1048576;
/*  216 */   protected int maxThreeBytes = 16581375;
/*  217 */   protected int port = 3306;
/*      */   protected int serverCapabilities;
/*  219 */   private int serverMajorVersion = 0;
/*  220 */   private int serverMinorVersion = 0;
/*  221 */   private int serverStatus = 0;
/*  222 */   private int serverSubMinorVersion = 0;
/*  223 */   private int warningCount = 0;
/*  224 */   protected long clientParam = 0L;
/*  225 */   protected long lastPacketSentTimeMs = 0L;
/*      */ 
/*      */   
/*      */   private boolean traceProtocol = false;
/*      */ 
/*      */   
/*      */   private boolean enablePacketDebug = false;
/*      */ 
/*      */   
/*      */   private Calendar sessionCalendar;
/*      */ 
/*      */   
/*      */   private boolean useConnectWithDb;
/*      */ 
/*      */   
/*      */   private boolean needToGrabQueryFromPacket;
/*      */   
/*      */   private boolean autoGenerateTestcaseScript;
/*      */   
/*      */   private long threadId;
/*      */   
/*      */   private boolean useNanosForElapsedTime;
/*      */   
/*      */   private long slowQueryThreshold;
/*      */   
/*      */   private String queryTimingUnits;
/*      */ 
/*      */   
/*      */   public MysqlIO(String host, int port, Properties props, String socketFactoryClassName, Connection conn, int socketTimeout) throws IOException, SQLException {
/*  254 */     this.connection = conn;
/*      */     
/*  256 */     if (this.connection.getEnablePacketDebug()) {
/*  257 */       this.packetDebugRingBuffer = new LinkedList();
/*      */     }
/*      */     
/*  260 */     this.logSlowQueries = this.connection.getLogSlowQueries();
/*      */     
/*  262 */     this.reusablePacket = new Buffer(1024);
/*  263 */     this.sendPacket = new Buffer(1024);
/*      */     
/*  265 */     this.port = port;
/*  266 */     this.host = host;
/*      */     
/*  268 */     this.socketFactoryClassName = socketFactoryClassName;
/*  269 */     this.socketFactory = createSocketFactory();
/*      */     
/*  271 */     this.mysqlConnection = this.socketFactory.connect(this.host, this.port, props);
/*      */ 
/*      */     
/*  274 */     if (socketTimeout != 0) {
/*      */       try {
/*  276 */         this.mysqlConnection.setSoTimeout(socketTimeout);
/*  277 */       } catch (Exception ex) {}
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  283 */     this.mysqlConnection = this.socketFactory.beforeHandshake();
/*      */     
/*  285 */     if (this.connection.getUseReadAheadInput()) {
/*  286 */       this.mysqlInput = (InputStream)new ReadAheadInputStream(this.mysqlConnection.getInputStream(), 16384, this.connection.getTraceProtocol(), this.connection.getLog());
/*      */     
/*      */     }
/*  289 */     else if (this.connection.useUnbufferedInput()) {
/*  290 */       this.mysqlInput = this.mysqlConnection.getInputStream();
/*      */     } else {
/*  292 */       this.mysqlInput = new BufferedInputStream(this.mysqlConnection.getInputStream(), 16384);
/*      */     } 
/*      */ 
/*      */     
/*  296 */     this.mysqlOutput = new BufferedOutputStream(this.mysqlConnection.getOutputStream(), 16384);
/*      */ 
/*      */     
/*  299 */     this.isInteractiveClient = this.connection.getInteractiveClient();
/*  300 */     this.profileSql = this.connection.getProfileSql();
/*  301 */     this.sessionCalendar = Calendar.getInstance();
/*  302 */     this.autoGenerateTestcaseScript = this.connection.getAutoGenerateTestcaseScript();
/*      */ 
/*      */     
/*  305 */     this.needToGrabQueryFromPacket = (this.profileSql || this.logSlowQueries || this.autoGenerateTestcaseScript);
/*      */ 
/*      */     
/*  308 */     if (this.connection.getUseNanosForElapsedTime() && Util.nanoTimeAvailable()) {
/*      */       
/*  310 */       this.useNanosForElapsedTime = true;
/*      */       
/*  312 */       this.queryTimingUnits = Messages.getString("Nanoseconds");
/*      */     } else {
/*  314 */       this.queryTimingUnits = Messages.getString("Milliseconds");
/*      */     } 
/*      */     
/*  317 */     if (this.connection.getLogSlowQueries()) {
/*  318 */       calculateSlowQueryThreshold();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasLongColumnInfo() {
/*  328 */     return this.hasLongColumnInfo;
/*      */   }
/*      */   
/*      */   protected boolean isDataAvailable() throws SQLException {
/*      */     try {
/*  333 */       return (this.mysqlInput.available() > 0);
/*  334 */     } catch (IOException ioEx) {
/*  335 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ioEx);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected long getLastPacketSentTimeMs() {
/*  346 */     return this.lastPacketSentTimeMs;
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
/*      */   protected ResultSet getResultSet(Statement callingStatement, long columnCount, int maxRows, int resultSetType, int resultSetConcurrency, boolean streamResults, String catalog, boolean isBinaryEncoded, boolean unpackFieldInfo, Field[] metadataFromCache) throws SQLException {
/*  376 */     Field[] fields = null;
/*      */ 
/*      */ 
/*      */     
/*  380 */     if (unpackFieldInfo) {
/*  381 */       fields = new Field[(int)columnCount];
/*      */       
/*  383 */       for (int i = 0; i < columnCount; i++) {
/*  384 */         Buffer fieldPacket = null;
/*      */         
/*  386 */         fieldPacket = readPacket();
/*  387 */         fields[i] = unpackField(fieldPacket, false);
/*      */       } 
/*      */     } else {
/*  390 */       for (int i = 0; i < columnCount; i++) {
/*  391 */         skipPacket();
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  397 */     Buffer packet = reuseAndReadPacket(this.reusablePacket);
/*      */     
/*  399 */     readServerStatusForResultSets(packet);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  405 */     if (this.connection.versionMeetsMinimum(5, 0, 2) && this.connection.getUseCursorFetch() && isBinaryEncoded && callingStatement != null && callingStatement.getFetchSize() != 0 && callingStatement.getResultSetType() == 1003) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  411 */       ServerPreparedStatement prepStmt = (ServerPreparedStatement)callingStatement;
/*      */       
/*  413 */       Field[] fieldMetadata = ((ResultSetMetaData)prepStmt.getMetaData()).fields;
/*      */       
/*  415 */       boolean usingCursor = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  423 */       if (this.connection.versionMeetsMinimum(5, 0, 5)) {
/*  424 */         usingCursor = ((this.serverStatus & 0x40) != 0);
/*      */       }
/*      */ 
/*      */       
/*  428 */       if (usingCursor) {
/*  429 */         RowData rows = new CursorRowProvider(this, prepStmt, fields);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  434 */         ResultSet resultSet = buildResultSetWithRows(callingStatement, catalog, fields, rows, resultSetType, resultSetConcurrency, isBinaryEncoded);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  440 */         if (usingCursor) {
/*  441 */           resultSet.setFetchSize(callingStatement.getFetchSize());
/*      */         }
/*      */         
/*  444 */         return resultSet;
/*      */       } 
/*      */     } 
/*      */     
/*  448 */     RowData rowData = null;
/*      */     
/*  450 */     if (!streamResults) {
/*  451 */       rowData = readSingleRowSet(columnCount, maxRows, resultSetConcurrency, isBinaryEncoded, unpackFieldInfo ? fields : metadataFromCache);
/*      */     } else {
/*      */       
/*  454 */       rowData = new RowDataDynamic(this, (int)columnCount, unpackFieldInfo ? fields : metadataFromCache, isBinaryEncoded);
/*      */       
/*  456 */       this.streamingData = rowData;
/*      */     } 
/*      */     
/*  459 */     ResultSet rs = buildResultSetWithRows(callingStatement, catalog, fields, rowData, resultSetType, resultSetConcurrency, isBinaryEncoded);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  464 */     return rs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void forceClose() {
/*      */     try {
/*  472 */       if (this.mysqlInput != null) {
/*  473 */         this.mysqlInput.close();
/*      */       }
/*  475 */     } catch (IOException ioEx) {
/*      */ 
/*      */       
/*  478 */       this.mysqlInput = null;
/*      */     } 
/*      */     
/*      */     try {
/*  482 */       if (this.mysqlOutput != null) {
/*  483 */         this.mysqlOutput.close();
/*      */       }
/*  485 */     } catch (IOException ioEx) {
/*      */ 
/*      */       
/*  488 */       this.mysqlOutput = null;
/*      */     } 
/*      */     
/*      */     try {
/*  492 */       if (this.mysqlConnection != null) {
/*  493 */         this.mysqlConnection.close();
/*      */       }
/*  495 */     } catch (IOException ioEx) {
/*      */ 
/*      */       
/*  498 */       this.mysqlConnection = null;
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
/*      */   protected final void skipPacket() throws SQLException {
/*      */     try {
/*  511 */       int lengthRead = readFully(this.mysqlInput, this.packetHeaderBuf, 0, 4);
/*      */ 
/*      */       
/*  514 */       if (lengthRead < 4) {
/*  515 */         forceClose();
/*  516 */         throw new IOException(Messages.getString("MysqlIO.1"));
/*      */       } 
/*      */       
/*  519 */       int packetLength = (this.packetHeaderBuf[0] & 0xFF) + ((this.packetHeaderBuf[1] & 0xFF) << 8) + ((this.packetHeaderBuf[2] & 0xFF) << 16);
/*      */ 
/*      */ 
/*      */       
/*  523 */       if (this.traceProtocol) {
/*  524 */         StringBuffer traceMessageBuf = new StringBuffer();
/*      */         
/*  526 */         traceMessageBuf.append(Messages.getString("MysqlIO.2"));
/*  527 */         traceMessageBuf.append(packetLength);
/*  528 */         traceMessageBuf.append(Messages.getString("MysqlIO.3"));
/*  529 */         traceMessageBuf.append(StringUtils.dumpAsHex(this.packetHeaderBuf, 4));
/*      */ 
/*      */         
/*  532 */         this.connection.getLog().logTrace(traceMessageBuf.toString());
/*      */       } 
/*      */       
/*  535 */       byte multiPacketSeq = this.packetHeaderBuf[3];
/*      */       
/*  537 */       if (!this.packetSequenceReset) {
/*  538 */         if (this.enablePacketDebug && this.checkPacketSequence) {
/*  539 */           checkPacketSequencing(multiPacketSeq);
/*      */         }
/*      */       } else {
/*  542 */         this.packetSequenceReset = false;
/*      */       } 
/*      */       
/*  545 */       this.readPacketSequence = multiPacketSeq;
/*      */       
/*  547 */       skipFully(this.mysqlInput, packetLength);
/*  548 */     } catch (IOException ioEx) {
/*  549 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ioEx);
/*      */     }
/*  551 */     catch (OutOfMemoryError oom) {
/*      */       
/*  553 */       try { this.connection.realClose(false, false, true, oom);
/*      */         
/*  555 */         throw oom; } finally { Exception exception = null; }
/*      */     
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
/*      */   protected final Buffer readPacket() throws SQLException {
/*      */     try {
/*  573 */       int lengthRead = readFully(this.mysqlInput, this.packetHeaderBuf, 0, 4);
/*      */ 
/*      */       
/*  576 */       if (lengthRead < 4) {
/*  577 */         forceClose();
/*  578 */         throw new IOException(Messages.getString("MysqlIO.1"));
/*      */       } 
/*      */       
/*  581 */       int packetLength = (this.packetHeaderBuf[0] & 0xFF) + ((this.packetHeaderBuf[1] & 0xFF) << 8) + ((this.packetHeaderBuf[2] & 0xFF) << 16);
/*      */ 
/*      */ 
/*      */       
/*  585 */       if (this.traceProtocol) {
/*  586 */         StringBuffer traceMessageBuf = new StringBuffer();
/*      */         
/*  588 */         traceMessageBuf.append(Messages.getString("MysqlIO.2"));
/*  589 */         traceMessageBuf.append(packetLength);
/*  590 */         traceMessageBuf.append(Messages.getString("MysqlIO.3"));
/*  591 */         traceMessageBuf.append(StringUtils.dumpAsHex(this.packetHeaderBuf, 4));
/*      */ 
/*      */         
/*  594 */         this.connection.getLog().logTrace(traceMessageBuf.toString());
/*      */       } 
/*      */       
/*  597 */       byte multiPacketSeq = this.packetHeaderBuf[3];
/*      */       
/*  599 */       if (!this.packetSequenceReset) {
/*  600 */         if (this.enablePacketDebug && this.checkPacketSequence) {
/*  601 */           checkPacketSequencing(multiPacketSeq);
/*      */         }
/*      */       } else {
/*  604 */         this.packetSequenceReset = false;
/*      */       } 
/*      */       
/*  607 */       this.readPacketSequence = multiPacketSeq;
/*      */ 
/*      */       
/*  610 */       byte[] buffer = new byte[packetLength + 1];
/*  611 */       int numBytesRead = readFully(this.mysqlInput, buffer, 0, packetLength);
/*      */ 
/*      */       
/*  614 */       if (numBytesRead != packetLength) {
/*  615 */         throw new IOException("Short read, expected " + packetLength + " bytes, only read " + numBytesRead);
/*      */       }
/*      */ 
/*      */       
/*  619 */       buffer[packetLength] = 0;
/*      */       
/*  621 */       Buffer packet = new Buffer(buffer);
/*  622 */       packet.setBufLength(packetLength + 1);
/*      */       
/*  624 */       if (this.traceProtocol) {
/*  625 */         StringBuffer traceMessageBuf = new StringBuffer();
/*      */         
/*  627 */         traceMessageBuf.append(Messages.getString("MysqlIO.4"));
/*  628 */         traceMessageBuf.append(getPacketDumpToLog(packet, packetLength));
/*      */ 
/*      */         
/*  631 */         this.connection.getLog().logTrace(traceMessageBuf.toString());
/*      */       } 
/*      */       
/*  634 */       if (this.enablePacketDebug) {
/*  635 */         enqueuePacketForDebugging(false, false, 0, this.packetHeaderBuf, packet);
/*      */       }
/*      */ 
/*      */       
/*  639 */       return packet;
/*  640 */     } catch (IOException ioEx) {
/*  641 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ioEx);
/*      */     }
/*  643 */     catch (OutOfMemoryError oom) {
/*      */       
/*  645 */       try { this.connection.realClose(false, false, true, oom);
/*      */         
/*  647 */         throw oom; } finally { Exception exception = null; }
/*      */     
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
/*      */   protected final Field unpackField(Buffer packet, boolean extractDefaultValues) throws SQLException {
/*  665 */     if (this.use41Extensions) {
/*      */ 
/*      */       
/*  668 */       if (this.has41NewNewProt) {
/*      */         
/*  670 */         int catalogNameStart = packet.getPosition() + 1;
/*  671 */         int catalogNameLength = packet.fastSkipLenString();
/*  672 */         catalogNameStart = adjustStartForFieldLength(catalogNameStart, catalogNameLength);
/*      */       } 
/*      */       
/*  675 */       int databaseNameStart = packet.getPosition() + 1;
/*  676 */       int databaseNameLength = packet.fastSkipLenString();
/*  677 */       databaseNameStart = adjustStartForFieldLength(databaseNameStart, databaseNameLength);
/*      */       
/*  679 */       int i = packet.getPosition() + 1;
/*  680 */       int j = packet.fastSkipLenString();
/*  681 */       i = adjustStartForFieldLength(i, j);
/*      */ 
/*      */       
/*  684 */       int originalTableNameStart = packet.getPosition() + 1;
/*  685 */       int originalTableNameLength = packet.fastSkipLenString();
/*  686 */       originalTableNameStart = adjustStartForFieldLength(originalTableNameStart, originalTableNameLength);
/*      */ 
/*      */       
/*  689 */       int k = packet.getPosition() + 1;
/*  690 */       int m = packet.fastSkipLenString();
/*      */       
/*  692 */       k = adjustStartForFieldLength(k, m);
/*      */ 
/*      */       
/*  695 */       int originalColumnNameStart = packet.getPosition() + 1;
/*  696 */       int originalColumnNameLength = packet.fastSkipLenString();
/*  697 */       originalColumnNameStart = adjustStartForFieldLength(originalColumnNameStart, originalColumnNameLength);
/*      */       
/*  699 */       packet.readByte();
/*      */       
/*  701 */       short charSetNumber = (short)packet.readInt();
/*      */       
/*  703 */       long l = 0L;
/*      */       
/*  705 */       if (this.has41NewNewProt) {
/*  706 */         l = packet.readLong();
/*      */       } else {
/*  708 */         l = packet.readLongInt();
/*      */       } 
/*      */       
/*  711 */       int n = packet.readByte() & 0xFF;
/*      */       
/*  713 */       short s1 = 0;
/*      */       
/*  715 */       if (this.hasLongColumnInfo) {
/*  716 */         s1 = (short)packet.readInt();
/*      */       } else {
/*  718 */         s1 = (short)(packet.readByte() & 0xFF);
/*      */       } 
/*      */       
/*  721 */       int i1 = packet.readByte() & 0xFF;
/*      */       
/*  723 */       int defaultValueStart = -1;
/*  724 */       int defaultValueLength = -1;
/*      */       
/*  726 */       if (extractDefaultValues) {
/*  727 */         defaultValueStart = packet.getPosition() + 1;
/*  728 */         defaultValueLength = packet.fastSkipLenString();
/*      */       } 
/*      */       
/*  731 */       Field field1 = new Field(this.connection, packet.getByteBuffer(), databaseNameStart, databaseNameLength, i, j, originalTableNameStart, originalTableNameLength, k, m, originalColumnNameStart, originalColumnNameLength, l, n, s1, i1, defaultValueStart, defaultValueLength, charSetNumber);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  739 */       return field1;
/*      */     } 
/*      */     
/*  742 */     int tableNameStart = packet.getPosition() + 1;
/*  743 */     int tableNameLength = packet.fastSkipLenString();
/*  744 */     tableNameStart = adjustStartForFieldLength(tableNameStart, tableNameLength);
/*      */     
/*  746 */     int nameStart = packet.getPosition() + 1;
/*  747 */     int nameLength = packet.fastSkipLenString();
/*  748 */     nameStart = adjustStartForFieldLength(nameStart, nameLength);
/*      */     
/*  750 */     int colLength = packet.readnBytes();
/*  751 */     int colType = packet.readnBytes();
/*  752 */     packet.readByte();
/*      */     
/*  754 */     short colFlag = 0;
/*      */     
/*  756 */     if (this.hasLongColumnInfo) {
/*  757 */       colFlag = (short)packet.readInt();
/*      */     } else {
/*  759 */       colFlag = (short)(packet.readByte() & 0xFF);
/*      */     } 
/*      */     
/*  762 */     int colDecimals = packet.readByte() & 0xFF;
/*      */     
/*  764 */     if (this.colDecimalNeedsBump) {
/*  765 */       colDecimals++;
/*      */     }
/*      */     
/*  768 */     Field field = new Field(this.connection, packet.getByteBuffer(), nameStart, nameLength, tableNameStart, tableNameLength, colLength, colType, colFlag, colDecimals);
/*      */ 
/*      */ 
/*      */     
/*  772 */     return field;
/*      */   }
/*      */   
/*      */   private int adjustStartForFieldLength(int nameStart, int nameLength) {
/*  776 */     if (nameLength < 251) {
/*  777 */       return nameStart;
/*      */     }
/*      */     
/*  780 */     if (nameLength >= 251 && nameLength < 65536) {
/*  781 */       return nameStart + 2;
/*      */     }
/*      */     
/*  784 */     if (nameLength >= 65536 && nameLength < 16777216) {
/*  785 */       return nameStart + 3;
/*      */     }
/*      */     
/*  788 */     return nameStart + 8;
/*      */   }
/*      */   
/*      */   protected boolean isSetNeededForAutoCommitMode(boolean autoCommitFlag) {
/*  792 */     if (this.use41Extensions && this.connection.getElideSetAutoCommits()) {
/*  793 */       boolean autoCommitModeOnServer = ((this.serverStatus & 0x2) != 0);
/*      */ 
/*      */       
/*  796 */       if (!autoCommitFlag && versionMeetsMinimum(5, 0, 0)) {
/*      */ 
/*      */ 
/*      */         
/*  800 */         boolean inTransactionOnServer = ((this.serverStatus & 0x1) != 0);
/*      */ 
/*      */         
/*  803 */         return !inTransactionOnServer;
/*      */       } 
/*      */       
/*  806 */       return (autoCommitModeOnServer != autoCommitFlag);
/*      */     } 
/*      */     
/*  809 */     return true;
/*      */   }
/*      */   
/*      */   protected boolean inTransactionOnServer() {
/*  813 */     return ((this.serverStatus & 0x1) != 0);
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
/*      */   protected void changeUser(String userName, String password, String database) throws SQLException {
/*  827 */     this.packetSequence = -1;
/*      */     
/*  829 */     int passwordLength = 16;
/*  830 */     int userLength = (userName != null) ? userName.length() : 0;
/*  831 */     int databaseLength = (database != null) ? database.length() : 0;
/*      */     
/*  833 */     int packLength = (userLength + passwordLength + databaseLength) * 2 + 7 + 4 + 33;
/*      */     
/*  835 */     if ((this.serverCapabilities & 0x8000) != 0) {
/*  836 */       Buffer changeUserPacket = new Buffer(packLength + 1);
/*  837 */       changeUserPacket.writeByte((byte)17);
/*      */       
/*  839 */       if (versionMeetsMinimum(4, 1, 1)) {
/*  840 */         secureAuth411(changeUserPacket, packLength, userName, password, database, false);
/*      */       } else {
/*      */         
/*  843 */         secureAuth(changeUserPacket, packLength, userName, password, database, false);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  848 */       Buffer packet = new Buffer(packLength);
/*  849 */       packet.writeByte((byte)17);
/*      */ 
/*      */       
/*  852 */       packet.writeString(userName);
/*      */       
/*  854 */       if (this.protocolVersion > 9) {
/*  855 */         packet.writeString(Util.newCrypt(password, this.seed));
/*      */       } else {
/*  857 */         packet.writeString(Util.oldCrypt(password, this.seed));
/*      */       } 
/*      */       
/*  860 */       boolean localUseConnectWithDb = (this.useConnectWithDb && database != null && database.length() > 0);
/*      */ 
/*      */       
/*  863 */       if (localUseConnectWithDb) {
/*  864 */         packet.writeString(database);
/*      */       }
/*      */       
/*  867 */       send(packet, packet.getPosition());
/*  868 */       checkErrorPacket();
/*      */       
/*  870 */       if (!localUseConnectWithDb) {
/*  871 */         changeDatabaseTo(database);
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
/*      */   protected Buffer checkErrorPacket() throws SQLException {
/*  885 */     return checkErrorPacket(-1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void checkForCharsetMismatch() {
/*  892 */     if (this.connection.getUseUnicode() && this.connection.getEncoding() != null) {
/*      */       
/*  894 */       String encodingToCheck = jvmPlatformCharset;
/*      */       
/*  896 */       if (encodingToCheck == null) {
/*  897 */         encodingToCheck = System.getProperty("file.encoding");
/*      */       }
/*      */       
/*  900 */       if (encodingToCheck == null) {
/*  901 */         this.platformDbCharsetMatches = false;
/*      */       } else {
/*  903 */         this.platformDbCharsetMatches = encodingToCheck.equals(this.connection.getEncoding());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void clearInputStream() throws SQLException {
/*      */     try {
/*  911 */       int len = this.mysqlInput.available();
/*      */       
/*  913 */       while (len > 0) {
/*  914 */         this.mysqlInput.skip(len);
/*  915 */         len = this.mysqlInput.available();
/*      */       } 
/*  917 */     } catch (IOException ioEx) {
/*  918 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ioEx);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void resetReadPacketSequence() {
/*  924 */     this.readPacketSequence = 0;
/*      */   }
/*      */   
/*      */   protected void dumpPacketRingBuffer() throws SQLException {
/*  928 */     if (this.packetDebugRingBuffer != null && this.connection.getEnablePacketDebug()) {
/*      */       
/*  930 */       StringBuffer dumpBuffer = new StringBuffer();
/*      */       
/*  932 */       dumpBuffer.append("Last " + this.packetDebugRingBuffer.size() + " packets received from server, from oldest->newest:\n");
/*      */       
/*  934 */       dumpBuffer.append("\n");
/*      */       
/*  936 */       Iterator ringBufIter = this.packetDebugRingBuffer.iterator();
/*  937 */       while (ringBufIter.hasNext()) {
/*  938 */         dumpBuffer.append(ringBufIter.next());
/*  939 */         dumpBuffer.append("\n");
/*      */       } 
/*      */       
/*  942 */       this.connection.getLog().logTrace(dumpBuffer.toString());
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
/*      */   protected void explainSlowQuery(byte[] querySQL, String truncatedQuery) throws SQLException {
/*  956 */     if (StringUtils.startsWithIgnoreCaseAndWs(truncatedQuery, "SELECT")) {
/*      */       
/*  958 */       PreparedStatement stmt = null;
/*  959 */       ResultSet rs = null;
/*      */ 
/*      */       
/*  962 */       try { stmt = this.connection.clientPrepareStatement("EXPLAIN ?");
/*  963 */         stmt.setBytesNoEscapeNoQuotes(1, querySQL);
/*  964 */         rs = stmt.executeQuery();
/*      */         
/*  966 */         StringBuffer explainResults = new StringBuffer(Messages.getString("MysqlIO.8") + truncatedQuery + Messages.getString("MysqlIO.9"));
/*      */ 
/*      */ 
/*      */         
/*  970 */         ResultSetUtil.appendResultSetSlashGStyle(explainResults, rs);
/*      */         
/*  972 */         this.connection.getLog().logWarn(explainResults.toString()); }
/*  973 */       catch (SQLException sqlEx) {  }
/*      */       finally
/*  975 */       { if (rs != null) {
/*  976 */           rs.close();
/*      */         }
/*      */         
/*  979 */         if (stmt != null) {
/*  980 */           stmt.close();
/*      */         } }
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   static int getMaxBuf() {
/*  988 */     return maxBufferSize;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final int getServerMajorVersion() {
/*  997 */     return this.serverMajorVersion;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final int getServerMinorVersion() {
/* 1006 */     return this.serverMinorVersion;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final int getServerSubMinorVersion() {
/* 1015 */     return this.serverSubMinorVersion;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   String getServerVersion() {
/* 1024 */     return this.serverVersion;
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
/*      */   void doHandshake(String user, String password, String database) throws SQLException {
/* 1041 */     this.checkPacketSequence = false;
/* 1042 */     this.readPacketSequence = 0;
/*      */     
/* 1044 */     Buffer buf = readPacket();
/*      */ 
/*      */     
/* 1047 */     this.protocolVersion = buf.readByte();
/*      */     
/* 1049 */     if (this.protocolVersion == -1) {
/*      */       try {
/* 1051 */         this.mysqlConnection.close();
/* 1052 */       } catch (Exception e) {}
/*      */ 
/*      */ 
/*      */       
/* 1056 */       int errno = 2000;
/*      */       
/* 1058 */       errno = buf.readInt();
/*      */       
/* 1060 */       String serverErrorMessage = buf.readString();
/*      */       
/* 1062 */       StringBuffer errorBuf = new StringBuffer(Messages.getString("MysqlIO.10"));
/*      */       
/* 1064 */       errorBuf.append(serverErrorMessage);
/* 1065 */       errorBuf.append("\"");
/*      */       
/* 1067 */       String xOpen = SQLError.mysqlToSqlState(errno, this.connection.getUseSqlStateCodes());
/*      */ 
/*      */       
/* 1070 */       throw SQLError.createSQLException(SQLError.get(xOpen) + ", " + errorBuf.toString(), xOpen, errno);
/*      */     } 
/*      */ 
/*      */     
/* 1074 */     this.serverVersion = buf.readString();
/*      */ 
/*      */     
/* 1077 */     int point = this.serverVersion.indexOf(".");
/*      */     
/* 1079 */     if (point != -1) {
/*      */       try {
/* 1081 */         int n = Integer.parseInt(this.serverVersion.substring(0, point));
/* 1082 */         this.serverMajorVersion = n;
/* 1083 */       } catch (NumberFormatException NFE1) {}
/*      */ 
/*      */ 
/*      */       
/* 1087 */       String remaining = this.serverVersion.substring(point + 1, this.serverVersion.length());
/*      */       
/* 1089 */       point = remaining.indexOf(".");
/*      */       
/* 1091 */       if (point != -1) {
/*      */         try {
/* 1093 */           int n = Integer.parseInt(remaining.substring(0, point));
/* 1094 */           this.serverMinorVersion = n;
/* 1095 */         } catch (NumberFormatException nfe) {}
/*      */ 
/*      */ 
/*      */         
/* 1099 */         remaining = remaining.substring(point + 1, remaining.length());
/*      */         
/* 1101 */         int pos = 0;
/*      */         
/* 1103 */         while (pos < remaining.length() && 
/* 1104 */           remaining.charAt(pos) >= '0' && remaining.charAt(pos) <= '9')
/*      */         {
/*      */ 
/*      */ 
/*      */           
/* 1109 */           pos++;
/*      */         }
/*      */         
/*      */         try {
/* 1113 */           int n = Integer.parseInt(remaining.substring(0, pos));
/* 1114 */           this.serverSubMinorVersion = n;
/* 1115 */         } catch (NumberFormatException nfe) {}
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1121 */     if (versionMeetsMinimum(4, 0, 8)) {
/* 1122 */       this.maxThreeBytes = 16777215;
/* 1123 */       this.useNewLargePackets = true;
/*      */     } else {
/* 1125 */       this.maxThreeBytes = 16581375;
/* 1126 */       this.useNewLargePackets = false;
/*      */     } 
/*      */     
/* 1129 */     this.colDecimalNeedsBump = versionMeetsMinimum(3, 23, 0);
/* 1130 */     this.colDecimalNeedsBump = !versionMeetsMinimum(3, 23, 15);
/* 1131 */     this.useNewUpdateCounts = versionMeetsMinimum(3, 22, 5);
/*      */     
/* 1133 */     this.threadId = buf.readLong();
/* 1134 */     this.seed = buf.readString();
/*      */     
/* 1136 */     this.serverCapabilities = 0;
/*      */     
/* 1138 */     if (buf.getPosition() < buf.getBufLength()) {
/* 1139 */       this.serverCapabilities = buf.readInt();
/*      */     }
/*      */     
/* 1142 */     if (versionMeetsMinimum(4, 1, 1)) {
/* 1143 */       int position = buf.getPosition();
/*      */ 
/*      */       
/* 1146 */       this.serverCharsetIndex = buf.readByte() & 0xFF;
/* 1147 */       this.serverStatus = buf.readInt();
/* 1148 */       buf.setPosition(position + 16);
/*      */       
/* 1150 */       String seedPart2 = buf.readString();
/* 1151 */       StringBuffer newSeed = new StringBuffer(20);
/* 1152 */       newSeed.append(this.seed);
/* 1153 */       newSeed.append(seedPart2);
/* 1154 */       this.seed = newSeed.toString();
/*      */     } 
/*      */     
/* 1157 */     if ((this.serverCapabilities & 0x20) != 0 && this.connection.getUseCompression())
/*      */     {
/* 1159 */       this.clientParam |= 0x20L;
/*      */     }
/*      */     
/* 1162 */     this.useConnectWithDb = (database != null && database.length() > 0 && !this.connection.getCreateDatabaseIfNotExist());
/*      */ 
/*      */ 
/*      */     
/* 1166 */     if (this.useConnectWithDb) {
/* 1167 */       this.clientParam |= 0x8L;
/*      */     }
/*      */     
/* 1170 */     if ((this.serverCapabilities & 0x800) == 0 && this.connection.getUseSSL()) {
/*      */       
/* 1172 */       if (this.connection.getRequireSSL()) {
/* 1173 */         this.connection.close();
/* 1174 */         forceClose();
/* 1175 */         throw SQLError.createSQLException(Messages.getString("MysqlIO.15"), "08001");
/*      */       } 
/*      */ 
/*      */       
/* 1179 */       this.connection.setUseSSL(false);
/*      */     } 
/*      */     
/* 1182 */     if ((this.serverCapabilities & 0x4) != 0) {
/*      */       
/* 1184 */       this.clientParam |= 0x4L;
/* 1185 */       this.hasLongColumnInfo = true;
/*      */     } 
/*      */ 
/*      */     
/* 1189 */     this.clientParam |= 0x2L;
/*      */     
/* 1191 */     if (this.connection.getAllowLoadLocalInfile()) {
/* 1192 */       this.clientParam |= 0x80L;
/*      */     }
/*      */     
/* 1195 */     if (this.isInteractiveClient) {
/* 1196 */       this.clientParam |= 0x400L;
/*      */     }
/*      */ 
/*      */     
/* 1200 */     if (this.protocolVersion > 9) {
/* 1201 */       this.clientParam |= 0x1L;
/*      */     } else {
/* 1203 */       this.clientParam &= 0xFFFFFFFFFFFFFFFEL;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1209 */     if (versionMeetsMinimum(4, 1, 0)) {
/* 1210 */       if (versionMeetsMinimum(4, 1, 1)) {
/* 1211 */         this.clientParam |= 0x200L;
/* 1212 */         this.has41NewNewProt = true;
/*      */ 
/*      */         
/* 1215 */         this.clientParam |= 0x2000L;
/*      */ 
/*      */         
/* 1218 */         this.clientParam |= 0x20000L;
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1223 */         if (this.connection.getAllowMultiQueries()) {
/* 1224 */           this.clientParam |= 0x10000L;
/*      */         }
/*      */       } else {
/* 1227 */         this.clientParam |= 0x4000L;
/* 1228 */         this.has41NewNewProt = false;
/*      */       } 
/*      */       
/* 1231 */       this.use41Extensions = true;
/*      */     } 
/*      */     
/* 1234 */     int passwordLength = 16;
/* 1235 */     int userLength = (user != null) ? user.length() : 0;
/* 1236 */     int databaseLength = (database != null) ? database.length() : 0;
/*      */     
/* 1238 */     int packLength = (userLength + passwordLength + databaseLength) * 2 + 7 + 4 + 33;
/*      */     
/* 1240 */     Buffer packet = null;
/*      */     
/* 1242 */     if (!this.connection.getUseSSL()) {
/* 1243 */       if ((this.serverCapabilities & 0x8000) != 0) {
/* 1244 */         this.clientParam |= 0x8000L;
/*      */         
/* 1246 */         if (versionMeetsMinimum(4, 1, 1)) {
/* 1247 */           secureAuth411(null, packLength, user, password, database, true);
/*      */         } else {
/*      */           
/* 1250 */           secureAuth(null, packLength, user, password, database, true);
/*      */         } 
/*      */       } else {
/*      */         
/* 1254 */         packet = new Buffer(packLength);
/*      */         
/* 1256 */         if ((this.clientParam & 0x4000L) != 0L) {
/* 1257 */           if (versionMeetsMinimum(4, 1, 1)) {
/* 1258 */             packet.writeLong(this.clientParam);
/* 1259 */             packet.writeLong(this.maxThreeBytes);
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1264 */             packet.writeByte((byte)8);
/*      */ 
/*      */             
/* 1267 */             packet.writeBytesNoNull(new byte[23]);
/*      */           } else {
/* 1269 */             packet.writeLong(this.clientParam);
/* 1270 */             packet.writeLong(this.maxThreeBytes);
/*      */           } 
/*      */         } else {
/* 1273 */           packet.writeInt((int)this.clientParam);
/* 1274 */           packet.writeLongInt(this.maxThreeBytes);
/*      */         } 
/*      */ 
/*      */         
/* 1278 */         packet.writeString(user, "Cp1252", this.connection);
/*      */         
/* 1280 */         if (this.protocolVersion > 9) {
/* 1281 */           packet.writeString(Util.newCrypt(password, this.seed), "Cp1252", this.connection);
/*      */         } else {
/* 1283 */           packet.writeString(Util.oldCrypt(password, this.seed), "Cp1252", this.connection);
/*      */         } 
/*      */         
/* 1286 */         if (this.useConnectWithDb) {
/* 1287 */           packet.writeString(database, "Cp1252", this.connection);
/*      */         }
/*      */         
/* 1290 */         send(packet, packet.getPosition());
/*      */       } 
/*      */     } else {
/* 1293 */       negotiateSSLConnection(user, password, database, packLength);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1299 */     if (!versionMeetsMinimum(4, 1, 1)) {
/* 1300 */       checkErrorPacket();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1306 */     if ((this.serverCapabilities & 0x20) != 0 && this.connection.getUseCompression()) {
/*      */ 
/*      */ 
/*      */       
/* 1310 */       this.deflater = new Deflater();
/* 1311 */       this.useCompression = true;
/* 1312 */       this.mysqlInput = new CompressedInputStream(this.connection, this.mysqlInput);
/*      */     } 
/*      */ 
/*      */     
/* 1316 */     if (!this.useConnectWithDb) {
/* 1317 */       changeDatabaseTo(database);
/*      */     }
/*      */   }
/*      */   
/*      */   private void changeDatabaseTo(String database) throws SQLException, CommunicationsException {
/* 1322 */     if (database == null || database.length() == 0) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/* 1327 */       sendCommand(2, database, null, false, null);
/* 1328 */     } catch (Exception ex) {
/* 1329 */       if (this.connection.getCreateDatabaseIfNotExist()) {
/* 1330 */         sendCommand(3, "CREATE DATABASE IF NOT EXISTS " + database, null, false, null);
/*      */ 
/*      */         
/* 1333 */         sendCommand(2, database, null, false, null);
/*      */       } else {
/* 1335 */         throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ex);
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final Object[] nextRow(Field[] fields, int columnCount, boolean isBinaryEncoded, int resultSetConcurrency) throws SQLException {
/* 1360 */     Buffer rowPacket = checkErrorPacket();
/*      */     
/* 1362 */     if (!isBinaryEncoded) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1367 */       rowPacket.setPosition(rowPacket.getPosition() - 1);
/*      */       
/* 1369 */       if (!rowPacket.isLastDataPacket()) {
/* 1370 */         byte[][] rowData = new byte[columnCount][];
/*      */         
/* 1372 */         int offset = 0;
/*      */         
/* 1374 */         for (int i = 0; i < columnCount; i++) {
/* 1375 */           rowData[i] = rowPacket.readLenByteArray(offset);
/*      */         }
/*      */         
/* 1378 */         return (Object[])rowData;
/*      */       } 
/*      */       
/* 1381 */       readServerStatusForResultSets(rowPacket);
/*      */       
/* 1383 */       return null;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1390 */     if (!rowPacket.isLastDataPacket()) {
/* 1391 */       return unpackBinaryResultSetRow(fields, rowPacket, resultSetConcurrency);
/*      */     }
/*      */ 
/*      */     
/* 1395 */     rowPacket.setPosition(rowPacket.getPosition() - 1);
/* 1396 */     readServerStatusForResultSets(rowPacket);
/*      */     
/* 1398 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void quit() throws SQLException {
/* 1407 */     Buffer packet = new Buffer(6);
/* 1408 */     this.packetSequence = -1;
/* 1409 */     packet.writeByte((byte)1);
/* 1410 */     send(packet, packet.getPosition());
/* 1411 */     forceClose();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   Buffer getSharedSendPacket() {
/* 1421 */     if (this.sharedSendPacket == null) {
/* 1422 */       this.sharedSendPacket = new Buffer(1024);
/*      */     }
/*      */     
/* 1425 */     return this.sharedSendPacket;
/*      */   }
/*      */   
/*      */   void closeStreamer(RowData streamer) throws SQLException {
/* 1429 */     if (this.streamingData == null) {
/* 1430 */       throw SQLError.createSQLException(Messages.getString("MysqlIO.17") + streamer + Messages.getString("MysqlIO.18"));
/*      */     }
/*      */ 
/*      */     
/* 1434 */     if (streamer != this.streamingData) {
/* 1435 */       throw SQLError.createSQLException(Messages.getString("MysqlIO.19") + streamer + Messages.getString("MysqlIO.20") + Messages.getString("MysqlIO.21") + Messages.getString("MysqlIO.22"));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1441 */     this.streamingData = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   ResultSet readAllResults(Statement callingStatement, int maxRows, int resultSetType, int resultSetConcurrency, boolean streamResults, String catalog, Buffer resultPacket, boolean isBinaryEncoded, long preSentColumnCount, boolean unpackFieldInfo, Field[] metadataFromCache) throws SQLException {
/* 1449 */     resultPacket.setPosition(resultPacket.getPosition() - 1);
/*      */     
/* 1451 */     ResultSet topLevelResultSet = readResultsForQueryOrUpdate(callingStatement, maxRows, resultSetType, resultSetConcurrency, streamResults, catalog, resultPacket, isBinaryEncoded, preSentColumnCount, unpackFieldInfo, metadataFromCache);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1456 */     ResultSet currentResultSet = topLevelResultSet;
/*      */     
/* 1458 */     boolean checkForMoreResults = ((this.clientParam & 0x20000L) != 0L);
/*      */ 
/*      */     
/* 1461 */     boolean serverHasMoreResults = ((this.serverStatus & 0x8) != 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1467 */     if (serverHasMoreResults && streamResults) {
/* 1468 */       clearInputStream();
/*      */       
/* 1470 */       throw SQLError.createSQLException(Messages.getString("MysqlIO.23"), "S1C00");
/*      */     } 
/*      */ 
/*      */     
/* 1474 */     boolean moreRowSetsExist = checkForMoreResults & serverHasMoreResults;
/*      */     
/* 1476 */     while (moreRowSetsExist) {
/* 1477 */       Buffer fieldPacket = checkErrorPacket();
/* 1478 */       fieldPacket.setPosition(0);
/*      */       
/* 1480 */       ResultSet newResultSet = readResultsForQueryOrUpdate(callingStatement, maxRows, resultSetType, resultSetConcurrency, streamResults, catalog, fieldPacket, isBinaryEncoded, preSentColumnCount, unpackFieldInfo, metadataFromCache);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1485 */       currentResultSet.setNextResultSet(newResultSet);
/*      */       
/* 1487 */       currentResultSet = newResultSet;
/*      */       
/* 1489 */       moreRowSetsExist = ((this.serverStatus & 0x8) != 0);
/*      */     } 
/*      */     
/* 1492 */     if (!streamResults) {
/* 1493 */       clearInputStream();
/*      */     }
/*      */     
/* 1496 */     reclaimLargeReusablePacket();
/*      */     
/* 1498 */     return topLevelResultSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void resetMaxBuf() {
/* 1505 */     this.maxAllowedPacket = this.connection.getMaxAllowedPacket();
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
/*      */   final Buffer sendCommand(int command, String extraData, Buffer queryPacket, boolean skipCheck, String extraDataCharEncoding) throws SQLException {
/* 1536 */     this.enablePacketDebug = this.connection.getEnablePacketDebug();
/* 1537 */     this.traceProtocol = this.connection.getTraceProtocol();
/* 1538 */     this.readPacketSequence = 0;
/*      */ 
/*      */     
/*      */     try {
/* 1542 */       checkForOutstandingStreamingData();
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1547 */       this.serverStatus = 0;
/* 1548 */       this.hadWarnings = false;
/* 1549 */       this.warningCount = 0;
/*      */       
/* 1551 */       this.queryNoIndexUsed = false;
/* 1552 */       this.queryBadIndexUsed = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1558 */       if (this.useCompression) {
/* 1559 */         int bytesLeft = this.mysqlInput.available();
/*      */         
/* 1561 */         if (bytesLeft > 0) {
/* 1562 */           this.mysqlInput.skip(bytesLeft);
/*      */         }
/*      */       } 
/*      */       
/*      */       try {
/* 1567 */         clearInputStream();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1576 */         if (queryPacket == null) {
/* 1577 */           int packLength = 8 + ((extraData != null) ? extraData.length() : 0) + 2;
/*      */ 
/*      */           
/* 1580 */           if (this.sendPacket == null) {
/* 1581 */             this.sendPacket = new Buffer(packLength);
/*      */           }
/*      */           
/* 1584 */           this.packetSequence = -1;
/* 1585 */           this.readPacketSequence = 0;
/* 1586 */           this.checkPacketSequence = true;
/* 1587 */           this.sendPacket.clear();
/*      */           
/* 1589 */           this.sendPacket.writeByte((byte)command);
/*      */           
/* 1591 */           if (command == 2 || command == 5 || command == 6 || command == 3 || command == 22) {
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1596 */             if (extraDataCharEncoding == null) {
/* 1597 */               this.sendPacket.writeStringNoNull(extraData);
/*      */             } else {
/* 1599 */               this.sendPacket.writeStringNoNull(extraData, extraDataCharEncoding, this.connection.getServerCharacterEncoding(), this.connection.parserKnowsUnicode(), this.connection);
/*      */             
/*      */             }
/*      */           
/*      */           }
/* 1604 */           else if (command == 12) {
/* 1605 */             long id = (new Long(extraData)).longValue();
/* 1606 */             this.sendPacket.writeLong(id);
/*      */           } 
/*      */           
/* 1609 */           send(this.sendPacket, this.sendPacket.getPosition());
/*      */         } else {
/* 1611 */           this.packetSequence = -1;
/* 1612 */           send(queryPacket, queryPacket.getPosition());
/*      */         } 
/* 1614 */       } catch (SQLException sqlEx) {
/*      */         
/* 1616 */         throw sqlEx;
/* 1617 */       } catch (Exception ex) {
/* 1618 */         throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ex);
/*      */       } 
/*      */ 
/*      */       
/* 1622 */       Buffer returnPacket = null;
/*      */       
/* 1624 */       if (!skipCheck) {
/* 1625 */         if (command == 23 || command == 26) {
/*      */           
/* 1627 */           this.readPacketSequence = 0;
/* 1628 */           this.packetSequenceReset = true;
/*      */         } 
/*      */         
/* 1631 */         returnPacket = checkErrorPacket(command);
/*      */       } 
/*      */       
/* 1634 */       return returnPacket;
/* 1635 */     } catch (IOException ioEx) {
/* 1636 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ioEx);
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
/*      */   final ResultSet sqlQueryDirect(Statement callingStatement, String query, String characterEncoding, Buffer queryPacket, int maxRows, Connection conn, int resultSetType, int resultSetConcurrency, boolean streamResults, String catalog, boolean unpackFieldInfo) throws Exception {
/* 1665 */     long queryStartTime = 0L;
/* 1666 */     long queryEndTime = 0L;
/*      */     
/* 1668 */     if (query != null) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1674 */       int packLength = 5 + query.length() * 2 + 2;
/*      */       
/* 1676 */       if (this.sendPacket == null) {
/* 1677 */         this.sendPacket = new Buffer(packLength);
/*      */       } else {
/* 1679 */         this.sendPacket.clear();
/*      */       } 
/*      */       
/* 1682 */       this.sendPacket.writeByte((byte)3);
/*      */       
/* 1684 */       if (characterEncoding != null) {
/* 1685 */         if (this.platformDbCharsetMatches) {
/* 1686 */           this.sendPacket.writeStringNoNull(query, characterEncoding, this.connection.getServerCharacterEncoding(), this.connection.parserKnowsUnicode(), this.connection);
/*      */ 
/*      */ 
/*      */         
/*      */         }
/* 1691 */         else if (StringUtils.startsWithIgnoreCaseAndWs(query, "LOAD DATA")) {
/* 1692 */           this.sendPacket.writeBytesNoNull(query.getBytes());
/*      */         } else {
/* 1694 */           this.sendPacket.writeStringNoNull(query, characterEncoding, this.connection.getServerCharacterEncoding(), this.connection.parserKnowsUnicode(), this.connection);
/*      */         
/*      */         }
/*      */ 
/*      */       
/*      */       }
/*      */       else {
/*      */         
/* 1702 */         this.sendPacket.writeStringNoNull(query);
/*      */       } 
/*      */       
/* 1705 */       queryPacket = this.sendPacket;
/*      */     } 
/*      */     
/* 1708 */     byte[] queryBuf = null;
/* 1709 */     int oldPacketPosition = 0;
/*      */ 
/*      */ 
/*      */     
/* 1713 */     if (this.needToGrabQueryFromPacket) {
/* 1714 */       queryBuf = queryPacket.getByteBuffer();
/*      */ 
/*      */       
/* 1717 */       oldPacketPosition = queryPacket.getPosition();
/*      */       
/* 1719 */       queryStartTime = getCurrentTimeNanosOrMillis();
/*      */     } 
/*      */ 
/*      */     
/* 1723 */     Buffer resultPacket = sendCommand(3, null, queryPacket, false, null);
/*      */ 
/*      */     
/* 1726 */     long fetchBeginTime = 0L;
/* 1727 */     long fetchEndTime = 0L;
/*      */     
/* 1729 */     String profileQueryToLog = null;
/*      */     
/* 1731 */     boolean queryWasSlow = false;
/*      */     
/* 1733 */     if (this.profileSql || this.logSlowQueries) {
/* 1734 */       queryEndTime = getCurrentTimeNanosOrMillis();
/*      */       
/* 1736 */       boolean shouldExtractQuery = false;
/*      */       
/* 1738 */       if (this.profileSql) {
/* 1739 */         shouldExtractQuery = true;
/* 1740 */       } else if (this.logSlowQueries) {
/*      */         
/* 1742 */         if (queryEndTime - queryStartTime > this.slowQueryThreshold) {
/* 1743 */           shouldExtractQuery = true;
/* 1744 */           queryWasSlow = true;
/*      */         } 
/*      */       } 
/*      */       
/* 1748 */       if (shouldExtractQuery) {
/*      */         
/* 1750 */         boolean truncated = false;
/*      */         
/* 1752 */         int extractPosition = oldPacketPosition;
/*      */         
/* 1754 */         if (oldPacketPosition > this.connection.getMaxQuerySizeToLog()) {
/* 1755 */           extractPosition = this.connection.getMaxQuerySizeToLog() + 5;
/* 1756 */           truncated = true;
/*      */         } 
/*      */         
/* 1759 */         profileQueryToLog = new String(queryBuf, 5, extractPosition - 5);
/*      */ 
/*      */         
/* 1762 */         if (truncated) {
/* 1763 */           profileQueryToLog = profileQueryToLog + Messages.getString("MysqlIO.25");
/*      */         }
/*      */       } 
/*      */       
/* 1767 */       fetchBeginTime = queryEndTime;
/*      */     } 
/*      */     
/* 1770 */     if (this.autoGenerateTestcaseScript) {
/* 1771 */       String testcaseQuery = null;
/*      */       
/* 1773 */       if (query != null) {
/* 1774 */         testcaseQuery = query;
/*      */       } else {
/* 1776 */         testcaseQuery = new String(queryBuf, 5, oldPacketPosition - 5);
/*      */       } 
/*      */ 
/*      */       
/* 1780 */       StringBuffer debugBuf = new StringBuffer(testcaseQuery.length() + 32);
/* 1781 */       this.connection.generateConnectionCommentBlock(debugBuf);
/* 1782 */       debugBuf.append(testcaseQuery);
/* 1783 */       debugBuf.append(';');
/* 1784 */       this.connection.dumpTestcaseQuery(debugBuf.toString());
/*      */     } 
/*      */     
/* 1787 */     ResultSet rs = readAllResults(callingStatement, maxRows, resultSetType, resultSetConcurrency, streamResults, catalog, resultPacket, false, -1L, unpackFieldInfo, null);
/*      */ 
/*      */ 
/*      */     
/* 1791 */     if (queryWasSlow) {
/* 1792 */       StringBuffer mesgBuf = new StringBuffer(48 + profileQueryToLog.length());
/*      */ 
/*      */       
/* 1795 */       mesgBuf.append(Messages.getString("MysqlIO.SlowQuery", new Object[] { new Long(this.slowQueryThreshold), this.queryTimingUnits, new Long(queryEndTime - queryStartTime) }));
/*      */ 
/*      */ 
/*      */       
/* 1799 */       mesgBuf.append(profileQueryToLog);
/*      */       
/* 1801 */       ProfileEventSink eventSink = ProfileEventSink.getInstance(this.connection);
/*      */       
/* 1803 */       eventSink.consumeEvent(new ProfilerEvent((byte)6, "", catalog, this.connection.getId(), (callingStatement != null) ? callingStatement.getId() : 999, rs.resultId, System.currentTimeMillis(), (int)(queryEndTime - queryStartTime), this.queryTimingUnits, null, new Throwable(), mesgBuf.toString()));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1810 */       if (this.connection.getExplainSlowQueries()) {
/* 1811 */         if (oldPacketPosition < 1048576) {
/* 1812 */           explainSlowQuery(queryPacket.getBytes(5, oldPacketPosition - 5), profileQueryToLog);
/*      */         } else {
/*      */           
/* 1815 */           this.connection.getLog().logWarn(Messages.getString("MysqlIO.28") + 1048576 + Messages.getString("MysqlIO.29"));
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1823 */     if (this.profileSql) {
/* 1824 */       fetchEndTime = getCurrentTimeNanosOrMillis();
/*      */       
/* 1826 */       ProfileEventSink eventSink = ProfileEventSink.getInstance(this.connection);
/*      */       
/* 1828 */       eventSink.consumeEvent(new ProfilerEvent((byte)3, "", catalog, this.connection.getId(), (callingStatement != null) ? callingStatement.getId() : 999, rs.resultId, System.currentTimeMillis(), queryEndTime - queryStartTime, this.queryTimingUnits, null, new Throwable(), profileQueryToLog));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1836 */       eventSink.consumeEvent(new ProfilerEvent((byte)5, "", catalog, this.connection.getId(), (callingStatement != null) ? callingStatement.getId() : 999, rs.resultId, System.currentTimeMillis(), fetchEndTime - fetchBeginTime, this.queryTimingUnits, null, new Throwable(), null));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1844 */       if (this.queryBadIndexUsed) {
/* 1845 */         eventSink.consumeEvent(new ProfilerEvent((byte)6, "", catalog, this.connection.getId(), (callingStatement != null) ? callingStatement.getId() : 999, rs.resultId, System.currentTimeMillis(), queryEndTime - queryStartTime, this.queryTimingUnits, null, new Throwable(), Messages.getString("MysqlIO.33") + profileQueryToLog));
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
/*      */ 
/*      */       
/* 1858 */       if (this.queryNoIndexUsed) {
/* 1859 */         eventSink.consumeEvent(new ProfilerEvent((byte)6, "", catalog, this.connection.getId(), (callingStatement != null) ? callingStatement.getId() : 999, rs.resultId, System.currentTimeMillis(), queryEndTime - queryStartTime, this.queryTimingUnits, null, new Throwable(), Messages.getString("MysqlIO.35") + profileQueryToLog));
/*      */       }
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
/*      */     
/* 1873 */     if (this.hadWarnings) {
/* 1874 */       scanForAndThrowDataTruncation();
/*      */     }
/*      */     
/* 1877 */     return rs;
/*      */   }
/*      */   
/*      */   private void calculateSlowQueryThreshold() {
/* 1881 */     this.slowQueryThreshold = this.connection.getSlowQueryThresholdMillis();
/*      */     
/* 1883 */     if (this.connection.getUseNanosForElapsedTime()) {
/* 1884 */       long nanosThreshold = this.connection.getSlowQueryThresholdNanos();
/*      */       
/* 1886 */       if (nanosThreshold != 0L) {
/* 1887 */         this.slowQueryThreshold = nanosThreshold;
/*      */       } else {
/* 1889 */         this.slowQueryThreshold *= 1000000L;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   protected long getCurrentTimeNanosOrMillis() {
/* 1895 */     if (this.useNanosForElapsedTime) {
/* 1896 */       return Util.getCurrentTimeNanosOrMillis();
/*      */     }
/*      */     
/* 1899 */     return System.currentTimeMillis();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   String getHost() {
/* 1908 */     return this.host;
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
/*      */   boolean isVersion(int major, int minor, int subminor) {
/* 1923 */     return (major == getServerMajorVersion() && minor == getServerMinorVersion() && subminor == getServerSubMinorVersion());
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
/*      */   boolean versionMeetsMinimum(int major, int minor, int subminor) {
/* 1939 */     if (getServerMajorVersion() >= major) {
/* 1940 */       if (getServerMajorVersion() == major) {
/* 1941 */         if (getServerMinorVersion() >= minor) {
/* 1942 */           if (getServerMinorVersion() == minor) {
/* 1943 */             return (getServerSubMinorVersion() >= subminor);
/*      */           }
/*      */ 
/*      */           
/* 1947 */           return true;
/*      */         } 
/*      */ 
/*      */         
/* 1951 */         return false;
/*      */       } 
/*      */ 
/*      */       
/* 1955 */       return true;
/*      */     } 
/*      */     
/* 1958 */     return false;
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
/*      */   private static final String getPacketDumpToLog(Buffer packetToDump, int packetLength) {
/* 1972 */     if (packetLength < 1024) {
/* 1973 */       return packetToDump.dump(packetLength);
/*      */     }
/*      */     
/* 1976 */     StringBuffer packetDumpBuf = new StringBuffer(4096);
/* 1977 */     packetDumpBuf.append(packetToDump.dump(1024));
/* 1978 */     packetDumpBuf.append(Messages.getString("MysqlIO.36"));
/* 1979 */     packetDumpBuf.append(1024);
/* 1980 */     packetDumpBuf.append(Messages.getString("MysqlIO.37"));
/*      */     
/* 1982 */     return packetDumpBuf.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   private final int readFully(InputStream in, byte[] b, int off, int len) throws IOException {
/* 1987 */     if (len < 0) {
/* 1988 */       throw new IndexOutOfBoundsException();
/*      */     }
/*      */     
/* 1991 */     int n = 0;
/*      */     
/* 1993 */     while (n < len) {
/* 1994 */       int count = in.read(b, off + n, len - n);
/*      */       
/* 1996 */       if (count < 0) {
/* 1997 */         throw new EOFException(Messages.getString("MysqlIO.EOF", new Object[] { new Integer(len), new Integer(n) }));
/*      */       }
/*      */ 
/*      */       
/* 2001 */       n += count;
/*      */     } 
/*      */     
/* 2004 */     return n;
/*      */   }
/*      */   
/*      */   private final long skipFully(InputStream in, long len) throws IOException {
/* 2008 */     if (len < 0L) {
/* 2009 */       throw new IOException("Negative skip length not allowed");
/*      */     }
/*      */     
/* 2012 */     long n = 0L;
/*      */     
/* 2014 */     while (n < len) {
/* 2015 */       long count = in.skip(len - n);
/*      */       
/* 2017 */       if (count < 0L) {
/* 2018 */         throw new EOFException(Messages.getString("MysqlIO.EOF", new Object[] { new Long(len), new Long(n) }));
/*      */       }
/*      */ 
/*      */       
/* 2022 */       n += count;
/*      */     } 
/*      */     
/* 2025 */     return n;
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
/*      */   private final ResultSet readResultsForQueryOrUpdate(Statement callingStatement, int maxRows, int resultSetType, int resultSetConcurrency, boolean streamResults, String catalog, Buffer resultPacket, boolean isBinaryEncoded, long preSentColumnCount, boolean unpackFieldInfo, Field[] metadataFromCache) throws SQLException {
/* 2053 */     long columnCount = resultPacket.readFieldLength();
/*      */     
/* 2055 */     if (columnCount == 0L)
/* 2056 */       return buildResultSetWithUpdates(callingStatement, resultPacket); 
/* 2057 */     if (columnCount == -1L) {
/* 2058 */       String charEncoding = null;
/*      */       
/* 2060 */       if (this.connection.getUseUnicode()) {
/* 2061 */         charEncoding = this.connection.getEncoding();
/*      */       }
/*      */       
/* 2064 */       String fileName = null;
/*      */       
/* 2066 */       if (this.platformDbCharsetMatches) {
/* 2067 */         fileName = (charEncoding != null) ? resultPacket.readString(charEncoding) : resultPacket.readString();
/*      */       }
/*      */       else {
/*      */         
/* 2071 */         fileName = resultPacket.readString();
/*      */       } 
/*      */       
/* 2074 */       return sendFileToServer(callingStatement, fileName);
/*      */     } 
/* 2076 */     ResultSet results = getResultSet(callingStatement, columnCount, maxRows, resultSetType, resultSetConcurrency, streamResults, catalog, isBinaryEncoded, unpackFieldInfo, metadataFromCache);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2081 */     return results;
/*      */   }
/*      */ 
/*      */   
/*      */   private int alignPacketSize(int a, int l) {
/* 2086 */     return a + l - 1 & (l - 1 ^ 0xFFFFFFFF);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ResultSet buildResultSetWithRows(Statement callingStatement, String catalog, Field[] fields, RowData rows, int resultSetType, int resultSetConcurrency, boolean isBinaryEncoded) throws SQLException {
/* 2094 */     ResultSet rs = null;
/*      */     
/* 2096 */     switch (resultSetConcurrency) {
/*      */       case 1007:
/* 2098 */         rs = new ResultSet(catalog, fields, rows, this.connection, callingStatement);
/*      */ 
/*      */         
/* 2101 */         if (isBinaryEncoded) {
/* 2102 */           rs.setBinaryEncoded();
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
/* 2118 */         rs.setResultSetType(resultSetType);
/* 2119 */         rs.setResultSetConcurrency(resultSetConcurrency);
/*      */         
/* 2121 */         return rs;case 1008: rs = new UpdatableResultSet(catalog, fields, rows, this.connection, callingStatement); rs.setResultSetType(resultSetType); rs.setResultSetConcurrency(resultSetConcurrency); return rs;
/*      */     } 
/*      */     return new ResultSet(catalog, fields, rows, this.connection, callingStatement);
/*      */   }
/*      */   
/*      */   private ResultSet buildResultSetWithUpdates(Statement callingStatement, Buffer resultPacket) throws SQLException {
/* 2127 */     long updateCount = -1L;
/* 2128 */     long updateID = -1L;
/* 2129 */     String info = null;
/*      */     
/*      */     try {
/* 2132 */       if (this.useNewUpdateCounts) {
/* 2133 */         updateCount = resultPacket.newReadLength();
/* 2134 */         updateID = resultPacket.newReadLength();
/*      */       } else {
/* 2136 */         updateCount = resultPacket.readLength();
/* 2137 */         updateID = resultPacket.readLength();
/*      */       } 
/*      */       
/* 2140 */       if (this.use41Extensions) {
/* 2141 */         this.serverStatus = resultPacket.readInt();
/*      */         
/* 2143 */         this.warningCount = resultPacket.readInt();
/*      */         
/* 2145 */         if (this.warningCount > 0) {
/* 2146 */           this.hadWarnings = true;
/*      */         }
/*      */         
/* 2149 */         resultPacket.readByte();
/*      */         
/* 2151 */         if (this.profileSql) {
/* 2152 */           this.queryNoIndexUsed = ((this.serverStatus & 0x10) != 0);
/*      */           
/* 2154 */           this.queryBadIndexUsed = ((this.serverStatus & 0x20) != 0);
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 2159 */       if (this.connection.isReadInfoMsgEnabled()) {
/* 2160 */         info = resultPacket.readString();
/*      */       }
/* 2162 */     } catch (Exception ex) {
/* 2163 */       throw SQLError.createSQLException(SQLError.get("S1000") + ": " + ex.getClass().getName(), "S1000", -1);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2168 */     ResultSet updateRs = new ResultSet(updateCount, updateID, this.connection, callingStatement);
/*      */ 
/*      */     
/* 2171 */     if (info != null) {
/* 2172 */       updateRs.setServerInfo(info);
/*      */     }
/*      */     
/* 2175 */     return updateRs;
/*      */   }
/*      */   
/*      */   private void checkForOutstandingStreamingData() throws SQLException {
/* 2179 */     if (this.streamingData != null) {
/* 2180 */       if (!this.connection.getClobberStreamingResults()) {
/* 2181 */         throw SQLError.createSQLException(Messages.getString("MysqlIO.39") + this.streamingData + Messages.getString("MysqlIO.40") + Messages.getString("MysqlIO.41") + Messages.getString("MysqlIO.42"));
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2189 */       this.streamingData.getOwner().realClose(false);
/*      */ 
/*      */       
/* 2192 */       clearInputStream();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private Buffer compressPacket(Buffer packet, int offset, int packetLen, int headerLength) throws SQLException {
/* 2198 */     packet.writeLongInt(packetLen - headerLength);
/* 2199 */     packet.writeByte((byte)0);
/*      */     
/* 2201 */     int lengthToWrite = 0;
/* 2202 */     int compressedLength = 0;
/* 2203 */     byte[] bytesToCompress = packet.getByteBuffer();
/* 2204 */     byte[] compressedBytes = null;
/* 2205 */     int offsetWrite = 0;
/*      */     
/* 2207 */     if (packetLen < 50) {
/* 2208 */       lengthToWrite = packetLen;
/* 2209 */       compressedBytes = packet.getByteBuffer();
/* 2210 */       compressedLength = 0;
/* 2211 */       offsetWrite = offset;
/*      */     } else {
/* 2213 */       compressedBytes = new byte[bytesToCompress.length * 2];
/*      */       
/* 2215 */       this.deflater.reset();
/* 2216 */       this.deflater.setInput(bytesToCompress, offset, packetLen);
/* 2217 */       this.deflater.finish();
/*      */       
/* 2219 */       int compLen = this.deflater.deflate(compressedBytes);
/*      */       
/* 2221 */       if (compLen > packetLen) {
/* 2222 */         lengthToWrite = packetLen;
/* 2223 */         compressedBytes = packet.getByteBuffer();
/* 2224 */         compressedLength = 0;
/* 2225 */         offsetWrite = offset;
/*      */       } else {
/* 2227 */         lengthToWrite = compLen;
/* 2228 */         headerLength += 3;
/* 2229 */         compressedLength = packetLen;
/*      */       } 
/*      */     } 
/*      */     
/* 2233 */     Buffer compressedPacket = new Buffer(packetLen + headerLength);
/*      */     
/* 2235 */     compressedPacket.setPosition(0);
/* 2236 */     compressedPacket.writeLongInt(lengthToWrite);
/* 2237 */     compressedPacket.writeByte(this.packetSequence);
/* 2238 */     compressedPacket.writeLongInt(compressedLength);
/* 2239 */     compressedPacket.writeBytesNoNull(compressedBytes, offsetWrite, lengthToWrite);
/*      */ 
/*      */     
/* 2242 */     return compressedPacket;
/*      */   }
/*      */ 
/*      */   
/*      */   private final void readServerStatusForResultSets(Buffer rowPacket) throws SQLException {
/* 2247 */     if (this.use41Extensions) {
/* 2248 */       rowPacket.readByte();
/*      */       
/* 2250 */       this.warningCount = rowPacket.readInt();
/*      */       
/* 2252 */       if (this.warningCount > 0) {
/* 2253 */         this.hadWarnings = true;
/*      */       }
/*      */       
/* 2256 */       this.serverStatus = rowPacket.readInt();
/*      */       
/* 2258 */       if (this.profileSql) {
/* 2259 */         this.queryNoIndexUsed = ((this.serverStatus & 0x10) != 0);
/*      */         
/* 2261 */         this.queryBadIndexUsed = ((this.serverStatus & 0x20) != 0);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private SocketFactory createSocketFactory() throws SQLException {
/*      */     try {
/* 2269 */       if (this.socketFactoryClassName == null) {
/* 2270 */         throw SQLError.createSQLException(Messages.getString("MysqlIO.75"), "08001");
/*      */       }
/*      */ 
/*      */       
/* 2274 */       return (SocketFactory)Class.forName(this.socketFactoryClassName).newInstance();
/*      */     }
/* 2276 */     catch (Exception ex) {
/* 2277 */       throw SQLError.createSQLException(Messages.getString("MysqlIO.76") + this.socketFactoryClassName + Messages.getString("MysqlIO.77") + ex.toString() + (this.connection.getParanoid() ? "" : Util.stackTraceToString(ex)), "08001");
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
/*      */   private void enqueuePacketForDebugging(boolean isPacketBeingSent, boolean isPacketReused, int sendLength, byte[] header, Buffer packet) throws SQLException {
/* 2289 */     if (this.packetDebugRingBuffer.size() + 1 > this.connection.getPacketDebugBufferSize()) {
/* 2290 */       this.packetDebugRingBuffer.removeFirst();
/*      */     }
/*      */     
/* 2293 */     StringBuffer packetDump = null;
/*      */     
/* 2295 */     if (!isPacketBeingSent) {
/* 2296 */       int bytesToDump = Math.min(1024, packet.getBufLength());
/*      */ 
/*      */       
/* 2299 */       Buffer packetToDump = new Buffer(4 + bytesToDump);
/*      */       
/* 2301 */       packetToDump.setPosition(0);
/* 2302 */       packetToDump.writeBytesNoNull(header);
/* 2303 */       packetToDump.writeBytesNoNull(packet.getBytes(0, bytesToDump));
/*      */       
/* 2305 */       String packetPayload = packetToDump.dump(bytesToDump);
/*      */       
/* 2307 */       packetDump = new StringBuffer(96 + packetPayload.length());
/*      */       
/* 2309 */       packetDump.append("Server ");
/*      */       
/* 2311 */       if (isPacketReused) {
/* 2312 */         packetDump.append("(re-used)");
/*      */       } else {
/* 2314 */         packetDump.append("(new)");
/*      */       } 
/*      */       
/* 2317 */       packetDump.append(" ");
/* 2318 */       packetDump.append(packet.toSuperString());
/* 2319 */       packetDump.append(" --------------------> Client\n");
/* 2320 */       packetDump.append("\nPacket payload:\n\n");
/* 2321 */       packetDump.append(packetPayload);
/*      */       
/* 2323 */       if (bytesToDump == 1024) {
/* 2324 */         packetDump.append("\nNote: Packet of " + packet.getBufLength() + " bytes truncated to " + 'Ѐ' + " bytes.\n");
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/* 2329 */       int bytesToDump = Math.min(1024, sendLength);
/*      */       
/* 2331 */       String packetPayload = packet.dump(bytesToDump);
/*      */       
/* 2333 */       packetDump = new StringBuffer(68 + packetPayload.length());
/*      */       
/* 2335 */       packetDump.append("Client ");
/* 2336 */       packetDump.append(packet.toSuperString());
/* 2337 */       packetDump.append("--------------------> Server\n");
/* 2338 */       packetDump.append("\nPacket payload:\n\n");
/* 2339 */       packetDump.append(packetPayload);
/*      */       
/* 2341 */       if (bytesToDump == 1024) {
/* 2342 */         packetDump.append("\nNote: Packet of " + sendLength + " bytes truncated to " + 'Ѐ' + " bytes.\n");
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2348 */     this.packetDebugRingBuffer.addLast(packetDump);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RowData readSingleRowSet(long columnCount, int maxRows, int resultSetConcurrency, boolean isBinaryEncoded, Field[] fields) throws SQLException {
/* 2355 */     ArrayList rows = new ArrayList();
/*      */ 
/*      */     
/* 2358 */     Object rowBytes = nextRow(fields, (int)columnCount, isBinaryEncoded, resultSetConcurrency);
/*      */ 
/*      */     
/* 2361 */     int rowCount = 0;
/*      */     
/* 2363 */     if (rowBytes != null) {
/* 2364 */       rows.add(rowBytes);
/* 2365 */       rowCount = 1;
/*      */     } 
/*      */     
/* 2368 */     while (rowBytes != null) {
/* 2369 */       rowBytes = nextRow(fields, (int)columnCount, isBinaryEncoded, resultSetConcurrency);
/*      */ 
/*      */       
/* 2372 */       if (rowBytes != null && (
/* 2373 */         maxRows == -1 || rowCount < maxRows)) {
/* 2374 */         rows.add(rowBytes);
/* 2375 */         rowCount++;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2380 */     RowData rowData = new RowDataStatic(rows);
/*      */     
/* 2382 */     return rowData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reclaimLargeReusablePacket() {
/* 2389 */     if (this.reusablePacket != null && this.reusablePacket.getCapacity() > 1048576)
/*      */     {
/* 2391 */       this.reusablePacket = new Buffer(1024);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final Buffer reuseAndReadPacket(Buffer reuse) throws SQLException {
/*      */     // Byte code:
/*      */     //   0: aload_1
/*      */     //   1: iconst_0
/*      */     //   2: invokevirtual setWasMultiPacket : (Z)V
/*      */     //   5: aload_0
/*      */     //   6: aload_0
/*      */     //   7: getfield mysqlInput : Ljava/io/InputStream;
/*      */     //   10: aload_0
/*      */     //   11: getfield packetHeaderBuf : [B
/*      */     //   14: iconst_0
/*      */     //   15: iconst_4
/*      */     //   16: invokespecial readFully : (Ljava/io/InputStream;[BII)I
/*      */     //   19: istore_2
/*      */     //   20: iload_2
/*      */     //   21: iconst_4
/*      */     //   22: if_icmpge -> 43
/*      */     //   25: aload_0
/*      */     //   26: invokevirtual forceClose : ()V
/*      */     //   29: new java/io/IOException
/*      */     //   32: dup
/*      */     //   33: ldc_w 'MysqlIO.43'
/*      */     //   36: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   39: invokespecial <init> : (Ljava/lang/String;)V
/*      */     //   42: athrow
/*      */     //   43: aload_0
/*      */     //   44: getfield packetHeaderBuf : [B
/*      */     //   47: iconst_0
/*      */     //   48: baload
/*      */     //   49: sipush #255
/*      */     //   52: iand
/*      */     //   53: aload_0
/*      */     //   54: getfield packetHeaderBuf : [B
/*      */     //   57: iconst_1
/*      */     //   58: baload
/*      */     //   59: sipush #255
/*      */     //   62: iand
/*      */     //   63: bipush #8
/*      */     //   65: ishl
/*      */     //   66: iadd
/*      */     //   67: aload_0
/*      */     //   68: getfield packetHeaderBuf : [B
/*      */     //   71: iconst_2
/*      */     //   72: baload
/*      */     //   73: sipush #255
/*      */     //   76: iand
/*      */     //   77: bipush #16
/*      */     //   79: ishl
/*      */     //   80: iadd
/*      */     //   81: istore_3
/*      */     //   82: aload_0
/*      */     //   83: getfield traceProtocol : Z
/*      */     //   86: ifeq -> 160
/*      */     //   89: new java/lang/StringBuffer
/*      */     //   92: dup
/*      */     //   93: invokespecial <init> : ()V
/*      */     //   96: astore #4
/*      */     //   98: aload #4
/*      */     //   100: ldc_w 'MysqlIO.44'
/*      */     //   103: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   106: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   109: pop
/*      */     //   110: aload #4
/*      */     //   112: iload_3
/*      */     //   113: invokevirtual append : (I)Ljava/lang/StringBuffer;
/*      */     //   116: pop
/*      */     //   117: aload #4
/*      */     //   119: ldc_w 'MysqlIO.45'
/*      */     //   122: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   125: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   128: pop
/*      */     //   129: aload #4
/*      */     //   131: aload_0
/*      */     //   132: getfield packetHeaderBuf : [B
/*      */     //   135: iconst_4
/*      */     //   136: invokestatic dumpAsHex : ([BI)Ljava/lang/String;
/*      */     //   139: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   142: pop
/*      */     //   143: aload_0
/*      */     //   144: getfield connection : Lcom/mysql/jdbc/Connection;
/*      */     //   147: invokevirtual getLog : ()Lcom/mysql/jdbc/log/Log;
/*      */     //   150: aload #4
/*      */     //   152: invokevirtual toString : ()Ljava/lang/String;
/*      */     //   155: invokeinterface logTrace : (Ljava/lang/Object;)V
/*      */     //   160: aload_0
/*      */     //   161: getfield packetHeaderBuf : [B
/*      */     //   164: iconst_3
/*      */     //   165: baload
/*      */     //   166: istore #4
/*      */     //   168: aload_0
/*      */     //   169: getfield packetSequenceReset : Z
/*      */     //   172: ifne -> 198
/*      */     //   175: aload_0
/*      */     //   176: getfield enablePacketDebug : Z
/*      */     //   179: ifeq -> 203
/*      */     //   182: aload_0
/*      */     //   183: getfield checkPacketSequence : Z
/*      */     //   186: ifeq -> 203
/*      */     //   189: aload_0
/*      */     //   190: iload #4
/*      */     //   192: invokespecial checkPacketSequencing : (B)V
/*      */     //   195: goto -> 203
/*      */     //   198: aload_0
/*      */     //   199: iconst_0
/*      */     //   200: putfield packetSequenceReset : Z
/*      */     //   203: aload_0
/*      */     //   204: iload #4
/*      */     //   206: putfield readPacketSequence : B
/*      */     //   209: aload_1
/*      */     //   210: iconst_0
/*      */     //   211: invokevirtual setPosition : (I)V
/*      */     //   214: aload_1
/*      */     //   215: invokevirtual getByteBuffer : ()[B
/*      */     //   218: arraylength
/*      */     //   219: iload_3
/*      */     //   220: if_icmpgt -> 232
/*      */     //   223: aload_1
/*      */     //   224: iload_3
/*      */     //   225: iconst_1
/*      */     //   226: iadd
/*      */     //   227: newarray byte
/*      */     //   229: invokevirtual setByteBuffer : ([B)V
/*      */     //   232: aload_1
/*      */     //   233: iload_3
/*      */     //   234: invokevirtual setBufLength : (I)V
/*      */     //   237: aload_0
/*      */     //   238: aload_0
/*      */     //   239: getfield mysqlInput : Ljava/io/InputStream;
/*      */     //   242: aload_1
/*      */     //   243: invokevirtual getByteBuffer : ()[B
/*      */     //   246: iconst_0
/*      */     //   247: iload_3
/*      */     //   248: invokespecial readFully : (Ljava/io/InputStream;[BII)I
/*      */     //   251: istore #5
/*      */     //   253: iload #5
/*      */     //   255: iload_3
/*      */     //   256: if_icmpeq -> 296
/*      */     //   259: new java/io/IOException
/*      */     //   262: dup
/*      */     //   263: new java/lang/StringBuffer
/*      */     //   266: dup
/*      */     //   267: invokespecial <init> : ()V
/*      */     //   270: ldc 'Short read, expected '
/*      */     //   272: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   275: iload_3
/*      */     //   276: invokevirtual append : (I)Ljava/lang/StringBuffer;
/*      */     //   279: ldc ' bytes, only read '
/*      */     //   281: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   284: iload #5
/*      */     //   286: invokevirtual append : (I)Ljava/lang/StringBuffer;
/*      */     //   289: invokevirtual toString : ()Ljava/lang/String;
/*      */     //   292: invokespecial <init> : (Ljava/lang/String;)V
/*      */     //   295: athrow
/*      */     //   296: aload_0
/*      */     //   297: getfield traceProtocol : Z
/*      */     //   300: ifeq -> 352
/*      */     //   303: new java/lang/StringBuffer
/*      */     //   306: dup
/*      */     //   307: invokespecial <init> : ()V
/*      */     //   310: astore #6
/*      */     //   312: aload #6
/*      */     //   314: ldc_w 'MysqlIO.46'
/*      */     //   317: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   320: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   323: pop
/*      */     //   324: aload #6
/*      */     //   326: aload_1
/*      */     //   327: iload_3
/*      */     //   328: invokestatic getPacketDumpToLog : (Lcom/mysql/jdbc/Buffer;I)Ljava/lang/String;
/*      */     //   331: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   334: pop
/*      */     //   335: aload_0
/*      */     //   336: getfield connection : Lcom/mysql/jdbc/Connection;
/*      */     //   339: invokevirtual getLog : ()Lcom/mysql/jdbc/log/Log;
/*      */     //   342: aload #6
/*      */     //   344: invokevirtual toString : ()Ljava/lang/String;
/*      */     //   347: invokeinterface logTrace : (Ljava/lang/Object;)V
/*      */     //   352: aload_0
/*      */     //   353: getfield enablePacketDebug : Z
/*      */     //   356: ifeq -> 371
/*      */     //   359: aload_0
/*      */     //   360: iconst_0
/*      */     //   361: iconst_1
/*      */     //   362: iconst_0
/*      */     //   363: aload_0
/*      */     //   364: getfield packetHeaderBuf : [B
/*      */     //   367: aload_1
/*      */     //   368: invokespecial enqueuePacketForDebugging : (ZZI[BLcom/mysql/jdbc/Buffer;)V
/*      */     //   371: iconst_0
/*      */     //   372: istore #6
/*      */     //   374: iload_3
/*      */     //   375: aload_0
/*      */     //   376: getfield maxThreeBytes : I
/*      */     //   379: if_icmpne -> 929
/*      */     //   382: aload_1
/*      */     //   383: aload_0
/*      */     //   384: getfield maxThreeBytes : I
/*      */     //   387: invokevirtual setPosition : (I)V
/*      */     //   390: iload_3
/*      */     //   391: istore #7
/*      */     //   393: iconst_1
/*      */     //   394: istore #6
/*      */     //   396: aload_0
/*      */     //   397: aload_0
/*      */     //   398: getfield mysqlInput : Ljava/io/InputStream;
/*      */     //   401: aload_0
/*      */     //   402: getfield packetHeaderBuf : [B
/*      */     //   405: iconst_0
/*      */     //   406: iconst_4
/*      */     //   407: invokespecial readFully : (Ljava/io/InputStream;[BII)I
/*      */     //   410: istore_2
/*      */     //   411: iload_2
/*      */     //   412: iconst_4
/*      */     //   413: if_icmpge -> 434
/*      */     //   416: aload_0
/*      */     //   417: invokevirtual forceClose : ()V
/*      */     //   420: new java/io/IOException
/*      */     //   423: dup
/*      */     //   424: ldc_w 'MysqlIO.47'
/*      */     //   427: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   430: invokespecial <init> : (Ljava/lang/String;)V
/*      */     //   433: athrow
/*      */     //   434: aload_0
/*      */     //   435: getfield packetHeaderBuf : [B
/*      */     //   438: iconst_0
/*      */     //   439: baload
/*      */     //   440: sipush #255
/*      */     //   443: iand
/*      */     //   444: aload_0
/*      */     //   445: getfield packetHeaderBuf : [B
/*      */     //   448: iconst_1
/*      */     //   449: baload
/*      */     //   450: sipush #255
/*      */     //   453: iand
/*      */     //   454: bipush #8
/*      */     //   456: ishl
/*      */     //   457: iadd
/*      */     //   458: aload_0
/*      */     //   459: getfield packetHeaderBuf : [B
/*      */     //   462: iconst_2
/*      */     //   463: baload
/*      */     //   464: sipush #255
/*      */     //   467: iand
/*      */     //   468: bipush #16
/*      */     //   470: ishl
/*      */     //   471: iadd
/*      */     //   472: istore_3
/*      */     //   473: new com/mysql/jdbc/Buffer
/*      */     //   476: dup
/*      */     //   477: iload_3
/*      */     //   478: invokespecial <init> : (I)V
/*      */     //   481: astore #8
/*      */     //   483: iconst_1
/*      */     //   484: istore #9
/*      */     //   486: iload #9
/*      */     //   488: ifne -> 571
/*      */     //   491: aload_0
/*      */     //   492: aload_0
/*      */     //   493: getfield mysqlInput : Ljava/io/InputStream;
/*      */     //   496: aload_0
/*      */     //   497: getfield packetHeaderBuf : [B
/*      */     //   500: iconst_0
/*      */     //   501: iconst_4
/*      */     //   502: invokespecial readFully : (Ljava/io/InputStream;[BII)I
/*      */     //   505: istore_2
/*      */     //   506: iload_2
/*      */     //   507: iconst_4
/*      */     //   508: if_icmpge -> 529
/*      */     //   511: aload_0
/*      */     //   512: invokevirtual forceClose : ()V
/*      */     //   515: new java/io/IOException
/*      */     //   518: dup
/*      */     //   519: ldc_w 'MysqlIO.48'
/*      */     //   522: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   525: invokespecial <init> : (Ljava/lang/String;)V
/*      */     //   528: athrow
/*      */     //   529: aload_0
/*      */     //   530: getfield packetHeaderBuf : [B
/*      */     //   533: iconst_0
/*      */     //   534: baload
/*      */     //   535: sipush #255
/*      */     //   538: iand
/*      */     //   539: aload_0
/*      */     //   540: getfield packetHeaderBuf : [B
/*      */     //   543: iconst_1
/*      */     //   544: baload
/*      */     //   545: sipush #255
/*      */     //   548: iand
/*      */     //   549: bipush #8
/*      */     //   551: ishl
/*      */     //   552: iadd
/*      */     //   553: aload_0
/*      */     //   554: getfield packetHeaderBuf : [B
/*      */     //   557: iconst_2
/*      */     //   558: baload
/*      */     //   559: sipush #255
/*      */     //   562: iand
/*      */     //   563: bipush #16
/*      */     //   565: ishl
/*      */     //   566: iadd
/*      */     //   567: istore_3
/*      */     //   568: goto -> 574
/*      */     //   571: iconst_0
/*      */     //   572: istore #9
/*      */     //   574: aload_0
/*      */     //   575: getfield useNewLargePackets : Z
/*      */     //   578: ifne -> 593
/*      */     //   581: iload_3
/*      */     //   582: iconst_1
/*      */     //   583: if_icmpne -> 593
/*      */     //   586: aload_0
/*      */     //   587: invokevirtual clearInputStream : ()V
/*      */     //   590: goto -> 919
/*      */     //   593: iload_3
/*      */     //   594: aload_0
/*      */     //   595: getfield maxThreeBytes : I
/*      */     //   598: if_icmpge -> 760
/*      */     //   601: aload_0
/*      */     //   602: getfield packetHeaderBuf : [B
/*      */     //   605: iconst_3
/*      */     //   606: baload
/*      */     //   607: istore #10
/*      */     //   609: iload #10
/*      */     //   611: iload #4
/*      */     //   613: iconst_1
/*      */     //   614: iadd
/*      */     //   615: if_icmpeq -> 632
/*      */     //   618: new java/io/IOException
/*      */     //   621: dup
/*      */     //   622: ldc_w 'MysqlIO.49'
/*      */     //   625: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   628: invokespecial <init> : (Ljava/lang/String;)V
/*      */     //   631: athrow
/*      */     //   632: iload #10
/*      */     //   634: istore #4
/*      */     //   636: aload #8
/*      */     //   638: iconst_0
/*      */     //   639: invokevirtual setPosition : (I)V
/*      */     //   642: aload #8
/*      */     //   644: iload_3
/*      */     //   645: invokevirtual setBufLength : (I)V
/*      */     //   648: aload #8
/*      */     //   650: invokevirtual getByteBuffer : ()[B
/*      */     //   653: astore #11
/*      */     //   655: iload_3
/*      */     //   656: istore #12
/*      */     //   658: aload_0
/*      */     //   659: aload_0
/*      */     //   660: getfield mysqlInput : Ljava/io/InputStream;
/*      */     //   663: aload #11
/*      */     //   665: iconst_0
/*      */     //   666: iload_3
/*      */     //   667: invokespecial readFully : (Ljava/io/InputStream;[BII)I
/*      */     //   670: istore #13
/*      */     //   672: iload #13
/*      */     //   674: iload #12
/*      */     //   676: if_icmpeq -> 741
/*      */     //   679: new com/mysql/jdbc/CommunicationsException
/*      */     //   682: dup
/*      */     //   683: aload_0
/*      */     //   684: getfield connection : Lcom/mysql/jdbc/Connection;
/*      */     //   687: aload_0
/*      */     //   688: getfield lastPacketSentTimeMs : J
/*      */     //   691: new java/lang/StringBuffer
/*      */     //   694: dup
/*      */     //   695: invokespecial <init> : ()V
/*      */     //   698: ldc_w 'MysqlIO.50'
/*      */     //   701: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   704: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   707: iload #12
/*      */     //   709: invokevirtual append : (I)Ljava/lang/StringBuffer;
/*      */     //   712: ldc_w 'MysqlIO.51'
/*      */     //   715: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   718: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   721: iload #13
/*      */     //   723: invokevirtual append : (I)Ljava/lang/StringBuffer;
/*      */     //   726: ldc '.'
/*      */     //   728: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   731: invokevirtual toString : ()Ljava/lang/String;
/*      */     //   734: invokestatic createSQLException : (Ljava/lang/String;)Ljava/sql/SQLException;
/*      */     //   737: invokespecial <init> : (Lcom/mysql/jdbc/Connection;JLjava/lang/Exception;)V
/*      */     //   740: athrow
/*      */     //   741: aload_1
/*      */     //   742: aload #11
/*      */     //   744: iconst_0
/*      */     //   745: iload #12
/*      */     //   747: invokevirtual writeBytesNoNull : ([BII)V
/*      */     //   750: iload #7
/*      */     //   752: iload #12
/*      */     //   754: iadd
/*      */     //   755: istore #7
/*      */     //   757: goto -> 919
/*      */     //   760: aload_0
/*      */     //   761: getfield packetHeaderBuf : [B
/*      */     //   764: iconst_3
/*      */     //   765: baload
/*      */     //   766: istore #10
/*      */     //   768: iload #10
/*      */     //   770: iload #4
/*      */     //   772: iconst_1
/*      */     //   773: iadd
/*      */     //   774: if_icmpeq -> 791
/*      */     //   777: new java/io/IOException
/*      */     //   780: dup
/*      */     //   781: ldc_w 'MysqlIO.53'
/*      */     //   784: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   787: invokespecial <init> : (Ljava/lang/String;)V
/*      */     //   790: athrow
/*      */     //   791: iload #10
/*      */     //   793: istore #4
/*      */     //   795: aload #8
/*      */     //   797: iconst_0
/*      */     //   798: invokevirtual setPosition : (I)V
/*      */     //   801: aload #8
/*      */     //   803: iload_3
/*      */     //   804: invokevirtual setBufLength : (I)V
/*      */     //   807: aload #8
/*      */     //   809: invokevirtual getByteBuffer : ()[B
/*      */     //   812: astore #11
/*      */     //   814: iload_3
/*      */     //   815: istore #12
/*      */     //   817: aload_0
/*      */     //   818: aload_0
/*      */     //   819: getfield mysqlInput : Ljava/io/InputStream;
/*      */     //   822: aload #11
/*      */     //   824: iconst_0
/*      */     //   825: iload_3
/*      */     //   826: invokespecial readFully : (Ljava/io/InputStream;[BII)I
/*      */     //   829: istore #13
/*      */     //   831: iload #13
/*      */     //   833: iload #12
/*      */     //   835: if_icmpeq -> 900
/*      */     //   838: new com/mysql/jdbc/CommunicationsException
/*      */     //   841: dup
/*      */     //   842: aload_0
/*      */     //   843: getfield connection : Lcom/mysql/jdbc/Connection;
/*      */     //   846: aload_0
/*      */     //   847: getfield lastPacketSentTimeMs : J
/*      */     //   850: new java/lang/StringBuffer
/*      */     //   853: dup
/*      */     //   854: invokespecial <init> : ()V
/*      */     //   857: ldc_w 'MysqlIO.54'
/*      */     //   860: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   863: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   866: iload #12
/*      */     //   868: invokevirtual append : (I)Ljava/lang/StringBuffer;
/*      */     //   871: ldc_w 'MysqlIO.55'
/*      */     //   874: invokestatic getString : (Ljava/lang/String;)Ljava/lang/String;
/*      */     //   877: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   880: iload #13
/*      */     //   882: invokevirtual append : (I)Ljava/lang/StringBuffer;
/*      */     //   885: ldc '.'
/*      */     //   887: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuffer;
/*      */     //   890: invokevirtual toString : ()Ljava/lang/String;
/*      */     //   893: invokestatic createSQLException : (Ljava/lang/String;)Ljava/sql/SQLException;
/*      */     //   896: invokespecial <init> : (Lcom/mysql/jdbc/Connection;JLjava/lang/Exception;)V
/*      */     //   899: athrow
/*      */     //   900: aload_1
/*      */     //   901: aload #11
/*      */     //   903: iconst_0
/*      */     //   904: iload #12
/*      */     //   906: invokevirtual writeBytesNoNull : ([BII)V
/*      */     //   909: iload #7
/*      */     //   911: iload #12
/*      */     //   913: iadd
/*      */     //   914: istore #7
/*      */     //   916: goto -> 486
/*      */     //   919: aload_1
/*      */     //   920: iconst_0
/*      */     //   921: invokevirtual setPosition : (I)V
/*      */     //   924: aload_1
/*      */     //   925: iconst_1
/*      */     //   926: invokevirtual setWasMultiPacket : (Z)V
/*      */     //   929: iload #6
/*      */     //   931: ifne -> 941
/*      */     //   934: aload_1
/*      */     //   935: invokevirtual getByteBuffer : ()[B
/*      */     //   938: iload_3
/*      */     //   939: iconst_0
/*      */     //   940: bastore
/*      */     //   941: aload_1
/*      */     //   942: areturn
/*      */     //   943: astore_2
/*      */     //   944: new com/mysql/jdbc/CommunicationsException
/*      */     //   947: dup
/*      */     //   948: aload_0
/*      */     //   949: getfield connection : Lcom/mysql/jdbc/Connection;
/*      */     //   952: aload_0
/*      */     //   953: getfield lastPacketSentTimeMs : J
/*      */     //   956: aload_2
/*      */     //   957: invokespecial <init> : (Lcom/mysql/jdbc/Connection;JLjava/lang/Exception;)V
/*      */     //   960: athrow
/*      */     //   961: astore_2
/*      */     //   962: aload_0
/*      */     //   963: invokevirtual clearInputStream : ()V
/*      */     //   966: jsr -> 980
/*      */     //   969: goto -> 999
/*      */     //   972: astore #14
/*      */     //   974: jsr -> 980
/*      */     //   977: aload #14
/*      */     //   979: athrow
/*      */     //   980: astore #15
/*      */     //   982: aload_0
/*      */     //   983: getfield connection : Lcom/mysql/jdbc/Connection;
/*      */     //   986: iconst_0
/*      */     //   987: iconst_0
/*      */     //   988: iconst_1
/*      */     //   989: aload_2
/*      */     //   990: invokevirtual realClose : (ZZZLjava/lang/Throwable;)V
/*      */     //   993: aload_2
/*      */     //   994: athrow
/*      */     //   995: astore #16
/*      */     //   997: aload_2
/*      */     //   998: athrow
/*      */     //   999: goto -> 999
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #2409	-> 0
/*      */     //   #2411	-> 5
/*      */     //   #2414	-> 20
/*      */     //   #2415	-> 25
/*      */     //   #2416	-> 29
/*      */     //   #2419	-> 43
/*      */     //   #2423	-> 82
/*      */     //   #2424	-> 89
/*      */     //   #2426	-> 98
/*      */     //   #2427	-> 110
/*      */     //   #2428	-> 117
/*      */     //   #2429	-> 129
/*      */     //   #2432	-> 143
/*      */     //   #2435	-> 160
/*      */     //   #2437	-> 168
/*      */     //   #2438	-> 175
/*      */     //   #2439	-> 189
/*      */     //   #2442	-> 198
/*      */     //   #2445	-> 203
/*      */     //   #2448	-> 209
/*      */     //   #2456	-> 214
/*      */     //   #2457	-> 223
/*      */     //   #2461	-> 232
/*      */     //   #2464	-> 237
/*      */     //   #2467	-> 253
/*      */     //   #2468	-> 259
/*      */     //   #2472	-> 296
/*      */     //   #2473	-> 303
/*      */     //   #2475	-> 312
/*      */     //   #2476	-> 324
/*      */     //   #2479	-> 335
/*      */     //   #2482	-> 352
/*      */     //   #2483	-> 359
/*      */     //   #2487	-> 371
/*      */     //   #2489	-> 374
/*      */     //   #2490	-> 382
/*      */     //   #2492	-> 390
/*      */     //   #2495	-> 393
/*      */     //   #2497	-> 396
/*      */     //   #2500	-> 411
/*      */     //   #2501	-> 416
/*      */     //   #2502	-> 420
/*      */     //   #2505	-> 434
/*      */     //   #2509	-> 473
/*      */     //   #2510	-> 483
/*      */     //   #2513	-> 486
/*      */     //   #2514	-> 491
/*      */     //   #2517	-> 506
/*      */     //   #2518	-> 511
/*      */     //   #2519	-> 515
/*      */     //   #2523	-> 529
/*      */     //   #2527	-> 571
/*      */     //   #2530	-> 574
/*      */     //   #2531	-> 586
/*      */     //   #2533	-> 590
/*      */     //   #2534	-> 593
/*      */     //   #2535	-> 601
/*      */     //   #2537	-> 609
/*      */     //   #2538	-> 618
/*      */     //   #2542	-> 632
/*      */     //   #2545	-> 636
/*      */     //   #2548	-> 642
/*      */     //   #2551	-> 648
/*      */     //   #2552	-> 655
/*      */     //   #2554	-> 658
/*      */     //   #2557	-> 672
/*      */     //   #2558	-> 679
/*      */     //   #2568	-> 741
/*      */     //   #2570	-> 750
/*      */     //   #2572	-> 757
/*      */     //   #2575	-> 760
/*      */     //   #2577	-> 768
/*      */     //   #2578	-> 777
/*      */     //   #2582	-> 791
/*      */     //   #2585	-> 795
/*      */     //   #2588	-> 801
/*      */     //   #2591	-> 807
/*      */     //   #2592	-> 814
/*      */     //   #2594	-> 817
/*      */     //   #2597	-> 831
/*      */     //   #2598	-> 838
/*      */     //   #2607	-> 900
/*      */     //   #2609	-> 909
/*      */     //   #2612	-> 919
/*      */     //   #2613	-> 924
/*      */     //   #2616	-> 929
/*      */     //   #2617	-> 934
/*      */     //   #2620	-> 941
/*      */     //   #2621	-> 943
/*      */     //   #2622	-> 944
/*      */     //   #2624	-> 961
/*      */     //   #2627	-> 962
/*      */     //   #2628	-> 966
/*      */     //   #2634	-> 969
/*      */     //   #2629	-> 972
/*      */     //   #2630	-> 982
/*      */     //   #2632	-> 993
/*      */     //   #2637	-> 999
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   98	62	4	traceMessageBuf	Ljava/lang/StringBuffer;
/*      */     //   312	40	6	traceMessageBuf	Ljava/lang/StringBuffer;
/*      */     //   609	151	10	newPacketSeq	B
/*      */     //   655	105	11	byteBuf	[B
/*      */     //   658	102	12	lengthToWrite	I
/*      */     //   672	88	13	bytesRead	I
/*      */     //   768	148	10	newPacketSeq	B
/*      */     //   814	102	11	byteBuf	[B
/*      */     //   817	99	12	lengthToWrite	I
/*      */     //   831	85	13	bytesRead	I
/*      */     //   393	536	7	packetEndPoint	I
/*      */     //   483	446	8	multiPacket	Lcom/mysql/jdbc/Buffer;
/*      */     //   486	443	9	firstMultiPkt	Z
/*      */     //   20	923	2	lengthRead	I
/*      */     //   82	861	3	packetLength	I
/*      */     //   168	775	4	multiPacketSeq	B
/*      */     //   253	690	5	numBytesRead	I
/*      */     //   374	569	6	isMultiPacket	Z
/*      */     //   944	17	2	ioEx	Ljava/io/IOException;
/*      */     //   962	37	2	oom	Ljava/lang/OutOfMemoryError;
/*      */     //   0	1002	0	this	Lcom/mysql/jdbc/MysqlIO;
/*      */     //   0	1002	1	reuse	Lcom/mysql/jdbc/Buffer;
/*      */     // Exception table:
/*      */     //   from	to	target	type
/*      */     //   0	942	943	java/io/IOException
/*      */     //   0	942	961	java/lang/OutOfMemoryError
/*      */     //   962	969	972	finally
/*      */     //   972	977	972	finally
/*      */     //   982	993	995	finally
/*      */     //   995	997	995	finally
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkPacketSequencing(byte multiPacketSeq) throws CommunicationsException {
/* 2645 */     if (multiPacketSeq == Byte.MIN_VALUE && this.readPacketSequence != Byte.MAX_VALUE) {
/* 2646 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, new IOException("Packets out of order, expected packet # -128, but received packet # " + multiPacketSeq));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2652 */     if (this.readPacketSequence == -1 && multiPacketSeq != 0) {
/* 2653 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, new IOException("Packets out of order, expected packet # -1, but received packet # " + multiPacketSeq));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2659 */     if (multiPacketSeq != Byte.MIN_VALUE && this.readPacketSequence != -1 && multiPacketSeq != this.readPacketSequence + 1)
/*      */     {
/* 2661 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, new IOException("Packets out of order, expected packet # " + (this.readPacketSequence + 1) + ", but received packet # " + multiPacketSeq));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void enableMultiQueries() throws SQLException {
/* 2670 */     Buffer buf = getSharedSendPacket();
/*      */     
/* 2672 */     buf.clear();
/* 2673 */     buf.writeByte((byte)27);
/* 2674 */     buf.writeInt(0);
/* 2675 */     sendCommand(27, null, buf, false, null);
/*      */   }
/*      */   
/*      */   void disableMultiQueries() throws SQLException {
/* 2679 */     Buffer buf = getSharedSendPacket();
/*      */     
/* 2681 */     buf.clear();
/* 2682 */     buf.writeByte((byte)27);
/* 2683 */     buf.writeInt(1);
/* 2684 */     sendCommand(27, null, buf, false, null);
/*      */   }
/*      */ 
/*      */   
/*      */   private final void send(Buffer packet, int packetLen) throws SQLException {
/*      */     try {
/* 2690 */       if (packetLen > this.maxAllowedPacket) {
/* 2691 */         throw new PacketTooBigException(packetLen, this.maxAllowedPacket);
/*      */       }
/*      */       
/* 2694 */       if (this.connection.getMaintainTimeStats()) {
/* 2695 */         this.lastPacketSentTimeMs = System.currentTimeMillis();
/*      */       }
/*      */       
/* 2698 */       if (this.serverMajorVersion >= 4 && packetLen >= this.maxThreeBytes) {
/*      */         
/* 2700 */         sendSplitPackets(packet);
/*      */       } else {
/* 2702 */         this.packetSequence = (byte)(this.packetSequence + 1);
/*      */         
/* 2704 */         Buffer packetToSend = packet;
/*      */         
/* 2706 */         packetToSend.setPosition(0);
/*      */         
/* 2708 */         if (this.useCompression) {
/* 2709 */           int originalPacketLen = packetLen;
/*      */           
/* 2711 */           packetToSend = compressPacket(packet, 0, packetLen, 4);
/*      */           
/* 2713 */           packetLen = packetToSend.getPosition();
/*      */           
/* 2715 */           if (this.traceProtocol) {
/* 2716 */             StringBuffer traceMessageBuf = new StringBuffer();
/*      */             
/* 2718 */             traceMessageBuf.append(Messages.getString("MysqlIO.57"));
/* 2719 */             traceMessageBuf.append(getPacketDumpToLog(packetToSend, packetLen));
/*      */             
/* 2721 */             traceMessageBuf.append(Messages.getString("MysqlIO.58"));
/* 2722 */             traceMessageBuf.append(getPacketDumpToLog(packet, originalPacketLen));
/*      */ 
/*      */             
/* 2725 */             this.connection.getLog().logTrace(traceMessageBuf.toString());
/*      */           } 
/*      */         } else {
/* 2728 */           packetToSend.writeLongInt(packetLen - 4);
/* 2729 */           packetToSend.writeByte(this.packetSequence);
/*      */           
/* 2731 */           if (this.traceProtocol) {
/* 2732 */             StringBuffer traceMessageBuf = new StringBuffer();
/*      */             
/* 2734 */             traceMessageBuf.append(Messages.getString("MysqlIO.59"));
/* 2735 */             traceMessageBuf.append(packetToSend.dump(packetLen));
/*      */             
/* 2737 */             this.connection.getLog().logTrace(traceMessageBuf.toString());
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 2742 */         this.mysqlOutput.write(packetToSend.getByteBuffer(), 0, packetLen);
/*      */         
/* 2744 */         this.mysqlOutput.flush();
/*      */       } 
/*      */       
/* 2747 */       if (this.enablePacketDebug) {
/* 2748 */         enqueuePacketForDebugging(true, false, packetLen + 5, this.packetHeaderBuf, packet);
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2755 */       if (packet == this.sharedSendPacket) {
/* 2756 */         reclaimLargeSharedSendPacket();
/*      */       }
/* 2758 */     } catch (IOException ioEx) {
/* 2759 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ioEx);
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
/*      */   private final ResultSet sendFileToServer(Statement callingStatement, String fileName) throws SQLException {
/* 2777 */     Buffer filePacket = (this.loadFileBufRef == null) ? null : this.loadFileBufRef.get();
/*      */ 
/*      */     
/* 2780 */     int bigPacketLength = Math.min(this.connection.getMaxAllowedPacket() - 12, alignPacketSize(this.connection.getMaxAllowedPacket() - 16, 4096) - 12);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2785 */     int oneMeg = 1048576;
/*      */     
/* 2787 */     int smallerPacketSizeAligned = Math.min(oneMeg - 12, alignPacketSize(oneMeg - 16, 4096) - 12);
/*      */ 
/*      */     
/* 2790 */     int packetLength = Math.min(smallerPacketSizeAligned, bigPacketLength);
/*      */     
/* 2792 */     if (filePacket == null) {
/*      */       try {
/* 2794 */         filePacket = new Buffer(packetLength + 4);
/* 2795 */         this.loadFileBufRef = new SoftReference(filePacket);
/* 2796 */       } catch (OutOfMemoryError oom) {
/* 2797 */         throw SQLError.createSQLException("Could not allocate packet of " + packetLength + " bytes required for LOAD DATA LOCAL INFILE operation." + " Try increasing max heap allocation for JVM or decreasing server variable " + "'max_allowed_packet'", "S1001");
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2805 */     filePacket.clear();
/* 2806 */     send(filePacket, 0);
/*      */     
/* 2808 */     byte[] fileBuf = new byte[packetLength];
/*      */     
/* 2810 */     BufferedInputStream fileIn = null;
/*      */     
/*      */     try {
/* 2813 */       if (!this.connection.getAllowLoadLocalInfile()) {
/* 2814 */         throw SQLError.createSQLException(Messages.getString("MysqlIO.LoadDataLocalNotAllowed"), "S1000");
/*      */       }
/*      */ 
/*      */ 
/*      */       
/* 2819 */       if (!this.connection.getAllowUrlInLocalInfile()) {
/* 2820 */         fileIn = new BufferedInputStream(new FileInputStream(fileName));
/*      */       
/*      */       }
/* 2823 */       else if (fileName.indexOf(":") != -1) {
/*      */         try {
/* 2825 */           URL urlFromFileName = new URL(fileName);
/* 2826 */           fileIn = new BufferedInputStream(urlFromFileName.openStream());
/* 2827 */         } catch (MalformedURLException badUrlEx) {
/*      */           
/* 2829 */           fileIn = new BufferedInputStream(new FileInputStream(fileName));
/*      */         } 
/*      */       } else {
/*      */         
/* 2833 */         fileIn = new BufferedInputStream(new FileInputStream(fileName));
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2838 */       int bytesRead = 0;
/*      */       
/* 2840 */       while ((bytesRead = fileIn.read(fileBuf)) != -1) {
/* 2841 */         filePacket.clear();
/* 2842 */         filePacket.writeBytesNoNull(fileBuf, 0, bytesRead);
/* 2843 */         send(filePacket, filePacket.getPosition());
/*      */       } 
/* 2845 */     } catch (IOException ioEx) {
/* 2846 */       StringBuffer messageBuf = new StringBuffer(Messages.getString("MysqlIO.60"));
/*      */ 
/*      */       
/* 2849 */       if (!this.connection.getParanoid()) {
/* 2850 */         messageBuf.append("'");
/*      */         
/* 2852 */         if (fileName != null) {
/* 2853 */           messageBuf.append(fileName);
/*      */         }
/*      */         
/* 2856 */         messageBuf.append("'");
/*      */       } 
/*      */       
/* 2859 */       messageBuf.append(Messages.getString("MysqlIO.63"));
/*      */       
/* 2861 */       if (!this.connection.getParanoid()) {
/* 2862 */         messageBuf.append(Messages.getString("MysqlIO.64"));
/* 2863 */         messageBuf.append(Util.stackTraceToString(ioEx));
/*      */       } 
/*      */       
/* 2866 */       throw SQLError.createSQLException(messageBuf.toString(), "S1009");
/*      */     } finally {
/*      */       
/* 2869 */       if (fileIn != null) {
/*      */         try {
/* 2871 */           fileIn.close();
/* 2872 */         } catch (Exception ex) {
/* 2873 */           throw SQLError.createSQLException(Messages.getString("MysqlIO.65"), "S1000");
/*      */         } 
/*      */ 
/*      */         
/* 2877 */         fileIn = null;
/*      */       } else {
/*      */         
/* 2880 */         filePacket.clear();
/* 2881 */         send(filePacket, filePacket.getPosition());
/* 2882 */         checkErrorPacket();
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2887 */     filePacket.clear();
/* 2888 */     send(filePacket, filePacket.getPosition());
/*      */     
/* 2890 */     Buffer resultPacket = checkErrorPacket();
/*      */     
/* 2892 */     return buildResultSetWithUpdates(callingStatement, resultPacket);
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
/*      */   private Buffer checkErrorPacket(int command) throws SQLException {
/* 2907 */     int statusCode = 0;
/* 2908 */     Buffer resultPacket = null;
/* 2909 */     this.serverStatus = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/* 2916 */       resultPacket = reuseAndReadPacket(this.reusablePacket);
/* 2917 */       statusCode = resultPacket.readByte();
/* 2918 */     } catch (SQLException sqlEx) {
/*      */       
/* 2920 */       throw sqlEx;
/* 2921 */     } catch (Exception fallThru) {
/* 2922 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, fallThru);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2927 */     if (statusCode == -1) {
/*      */       
/* 2929 */       int errno = 2000;
/*      */       
/* 2931 */       if (this.protocolVersion > 9) {
/* 2932 */         errno = resultPacket.readInt();
/*      */         
/* 2934 */         String xOpen = null;
/*      */         
/* 2936 */         String str1 = resultPacket.readString(this.connection.getErrorMessageEncoding());
/*      */ 
/*      */         
/* 2939 */         if (str1.startsWith("#")) {
/*      */ 
/*      */           
/* 2942 */           if (str1.length() > 6) {
/* 2943 */             xOpen = str1.substring(1, 6);
/* 2944 */             str1 = str1.substring(6);
/*      */             
/* 2946 */             if (xOpen.equals("HY000")) {
/* 2947 */               xOpen = SQLError.mysqlToSqlState(errno, this.connection.getUseSqlStateCodes());
/*      */             }
/*      */           } else {
/*      */             
/* 2951 */             xOpen = SQLError.mysqlToSqlState(errno, this.connection.getUseSqlStateCodes());
/*      */           } 
/*      */         } else {
/*      */           
/* 2955 */           xOpen = SQLError.mysqlToSqlState(errno, this.connection.getUseSqlStateCodes());
/*      */         } 
/*      */ 
/*      */         
/* 2959 */         clearInputStream();
/*      */         
/* 2961 */         StringBuffer stringBuffer = new StringBuffer();
/*      */         
/* 2963 */         String xOpenErrorMessage = SQLError.get(xOpen);
/*      */         
/* 2965 */         if (!this.connection.getUseOnlyServerErrorMessages() && 
/* 2966 */           xOpenErrorMessage != null) {
/* 2967 */           stringBuffer.append(xOpenErrorMessage);
/* 2968 */           stringBuffer.append(Messages.getString("MysqlIO.68"));
/*      */         } 
/*      */ 
/*      */         
/* 2972 */         stringBuffer.append(str1);
/*      */         
/* 2974 */         if (!this.connection.getUseOnlyServerErrorMessages() && 
/* 2975 */           xOpenErrorMessage != null) {
/* 2976 */           stringBuffer.append("\"");
/*      */         }
/*      */ 
/*      */         
/* 2980 */         appendInnodbStatusInformation(xOpen, stringBuffer);
/*      */         
/* 2982 */         if (xOpen != null && xOpen.startsWith("22")) {
/* 2983 */           throw new MysqlDataTruncation(stringBuffer.toString(), 0, true, false, 0, 0);
/*      */         }
/* 2985 */         throw SQLError.createSQLException(stringBuffer.toString(), xOpen, errno);
/*      */       } 
/*      */ 
/*      */       
/* 2989 */       String serverErrorMessage = resultPacket.readString(this.connection.getErrorMessageEncoding());
/*      */       
/* 2991 */       clearInputStream();
/*      */       
/* 2993 */       if (serverErrorMessage.indexOf(Messages.getString("MysqlIO.70")) != -1) {
/* 2994 */         throw SQLError.createSQLException(SQLError.get("S0022") + ", " + serverErrorMessage, "S0022", -1);
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3001 */       StringBuffer errorBuf = new StringBuffer(Messages.getString("MysqlIO.72"));
/*      */       
/* 3003 */       errorBuf.append(serverErrorMessage);
/* 3004 */       errorBuf.append("\"");
/*      */       
/* 3006 */       throw SQLError.createSQLException(SQLError.get("S1000") + ", " + errorBuf.toString(), "S1000", -1);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 3011 */     return resultPacket;
/*      */   }
/*      */ 
/*      */   
/*      */   private void appendInnodbStatusInformation(String xOpen, StringBuffer errorBuf) throws SQLException {
/* 3016 */     if (this.connection.getIncludeInnodbStatusInDeadlockExceptions() && xOpen != null && (xOpen.startsWith("40") || xOpen.startsWith("41")) && this.streamingData == null) {
/*      */ 
/*      */ 
/*      */       
/* 3020 */       ResultSet rs = null;
/*      */       
/*      */       try {
/* 3023 */         rs = sqlQueryDirect(null, "SHOW ENGINE INNODB STATUS", this.connection.getEncoding(), null, -1, this.connection, 1003, 1007, false, this.connection.getCatalog(), true);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3028 */         if (rs.next()) {
/* 3029 */           errorBuf.append("\n\n");
/* 3030 */           errorBuf.append(rs.getString(1));
/*      */         } else {
/* 3032 */           errorBuf.append(Messages.getString("MysqlIO.NoInnoDBStatusFound"));
/*      */         }
/*      */       
/* 3035 */       } catch (Exception ex) {
/* 3036 */         errorBuf.append(Messages.getString("MysqlIO.InnoDBStatusFailed"));
/*      */         
/* 3038 */         errorBuf.append("\n\n");
/* 3039 */         errorBuf.append(Util.stackTraceToString(ex));
/*      */       } finally {
/* 3041 */         if (rs != null) {
/* 3042 */           rs.close();
/*      */         }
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void sendSplitPackets(Buffer packet) throws SQLException {
/*      */     try {
/* 3071 */       Buffer headerPacket = (this.splitBufRef == null) ? null : this.splitBufRef.get();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3079 */       if (headerPacket == null) {
/* 3080 */         headerPacket = new Buffer(this.maxThreeBytes + 4);
/*      */         
/* 3082 */         this.splitBufRef = new SoftReference(headerPacket);
/*      */       } 
/*      */       
/* 3085 */       int len = packet.getPosition();
/* 3086 */       int splitSize = this.maxThreeBytes;
/* 3087 */       int originalPacketPos = 4;
/* 3088 */       byte[] origPacketBytes = packet.getByteBuffer();
/* 3089 */       byte[] headerPacketBytes = headerPacket.getByteBuffer();
/*      */       
/* 3091 */       while (len >= this.maxThreeBytes) {
/* 3092 */         this.packetSequence = (byte)(this.packetSequence + 1);
/*      */         
/* 3094 */         headerPacket.setPosition(0);
/* 3095 */         headerPacket.writeLongInt(splitSize);
/*      */         
/* 3097 */         headerPacket.writeByte(this.packetSequence);
/* 3098 */         System.arraycopy(origPacketBytes, originalPacketPos, headerPacketBytes, 4, splitSize);
/*      */ 
/*      */         
/* 3101 */         int i = splitSize + 4;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3107 */         if (!this.useCompression) {
/* 3108 */           this.mysqlOutput.write(headerPacketBytes, 0, splitSize + 4);
/*      */           
/* 3110 */           this.mysqlOutput.flush();
/*      */         }
/*      */         else {
/*      */           
/* 3114 */           headerPacket.setPosition(0);
/* 3115 */           Buffer packetToSend = compressPacket(headerPacket, 4, splitSize, 4);
/*      */           
/* 3117 */           i = packetToSend.getPosition();
/*      */           
/* 3119 */           this.mysqlOutput.write(packetToSend.getByteBuffer(), 0, i);
/*      */           
/* 3121 */           this.mysqlOutput.flush();
/*      */         } 
/*      */         
/* 3124 */         originalPacketPos += splitSize;
/* 3125 */         len -= splitSize;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3131 */       headerPacket.clear();
/* 3132 */       headerPacket.setPosition(0);
/* 3133 */       headerPacket.writeLongInt(len - 4);
/* 3134 */       this.packetSequence = (byte)(this.packetSequence + 1);
/* 3135 */       headerPacket.writeByte(this.packetSequence);
/*      */       
/* 3137 */       if (len != 0) {
/* 3138 */         System.arraycopy(origPacketBytes, originalPacketPos, headerPacketBytes, 4, len - 4);
/*      */       }
/*      */ 
/*      */       
/* 3142 */       int packetLen = len - 4;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3148 */       if (!this.useCompression) {
/* 3149 */         this.mysqlOutput.write(headerPacket.getByteBuffer(), 0, len);
/* 3150 */         this.mysqlOutput.flush();
/*      */       }
/*      */       else {
/*      */         
/* 3154 */         headerPacket.setPosition(0);
/* 3155 */         Buffer packetToSend = compressPacket(headerPacket, 4, packetLen, 4);
/*      */         
/* 3157 */         packetLen = packetToSend.getPosition();
/*      */         
/* 3159 */         this.mysqlOutput.write(packetToSend.getByteBuffer(), 0, packetLen);
/*      */         
/* 3161 */         this.mysqlOutput.flush();
/*      */       } 
/* 3163 */     } catch (IOException ioEx) {
/* 3164 */       throw new CommunicationsException(this.connection, this.lastPacketSentTimeMs, ioEx);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reclaimLargeSharedSendPacket() {
/* 3170 */     if (this.sharedSendPacket != null && this.sharedSendPacket.getCapacity() > 1048576)
/*      */     {
/* 3172 */       this.sharedSendPacket = new Buffer(1024);
/*      */     }
/*      */   }
/*      */   
/*      */   boolean hadWarnings() {
/* 3177 */     return this.hadWarnings;
/*      */   }
/*      */   
/*      */   void scanForAndThrowDataTruncation() throws SQLException {
/* 3181 */     if (this.streamingData == null && versionMeetsMinimum(4, 1, 0) && this.connection.getJdbcCompliantTruncation() && this.warningCount > 0)
/*      */     {
/* 3183 */       SQLError.convertShowWarningsToSQLWarnings(this.connection, this.warningCount, true);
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
/*      */   private void secureAuth(Buffer packet, int packLength, String user, String password, String database, boolean writeClientParams) throws SQLException {
/* 3204 */     if (packet == null) {
/* 3205 */       packet = new Buffer(packLength);
/*      */     }
/*      */     
/* 3208 */     if (writeClientParams) {
/* 3209 */       if (this.use41Extensions) {
/* 3210 */         if (versionMeetsMinimum(4, 1, 1)) {
/* 3211 */           packet.writeLong(this.clientParam);
/* 3212 */           packet.writeLong(this.maxThreeBytes);
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 3217 */           packet.writeByte((byte)8);
/*      */ 
/*      */           
/* 3220 */           packet.writeBytesNoNull(new byte[23]);
/*      */         } else {
/* 3222 */           packet.writeLong(this.clientParam);
/* 3223 */           packet.writeLong(this.maxThreeBytes);
/*      */         } 
/*      */       } else {
/* 3226 */         packet.writeInt((int)this.clientParam);
/* 3227 */         packet.writeLongInt(this.maxThreeBytes);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 3232 */     packet.writeString(user, "Cp1252", this.connection);
/*      */     
/* 3234 */     if (password.length() != 0) {
/*      */       
/* 3236 */       packet.writeString("xxxxxxxx", "Cp1252", this.connection);
/*      */     } else {
/*      */       
/* 3239 */       packet.writeString("", "Cp1252", this.connection);
/*      */     } 
/*      */     
/* 3242 */     if (this.useConnectWithDb) {
/* 3243 */       packet.writeString(database, "Cp1252", this.connection);
/*      */     }
/*      */     
/* 3246 */     send(packet, packet.getPosition());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3251 */     if (password.length() > 0) {
/* 3252 */       Buffer b = readPacket();
/*      */       
/* 3254 */       b.setPosition(0);
/*      */       
/* 3256 */       byte[] replyAsBytes = b.getByteBuffer();
/*      */       
/* 3258 */       if (replyAsBytes.length == 25 && replyAsBytes[0] != 0)
/*      */       {
/* 3260 */         if (replyAsBytes[0] != 42) {
/*      */           
/*      */           try {
/* 3263 */             byte[] buff = Security.passwordHashStage1(password);
/*      */ 
/*      */             
/* 3266 */             byte[] passwordHash = new byte[buff.length];
/* 3267 */             System.arraycopy(buff, 0, passwordHash, 0, buff.length);
/*      */ 
/*      */             
/* 3270 */             passwordHash = Security.passwordHashStage2(passwordHash, replyAsBytes);
/*      */ 
/*      */             
/* 3273 */             byte[] packetDataAfterSalt = new byte[replyAsBytes.length - 5];
/*      */ 
/*      */             
/* 3276 */             System.arraycopy(replyAsBytes, 4, packetDataAfterSalt, 0, replyAsBytes.length - 5);
/*      */ 
/*      */             
/* 3279 */             byte[] mysqlScrambleBuff = new byte[20];
/*      */ 
/*      */             
/* 3282 */             Security.passwordCrypt(packetDataAfterSalt, mysqlScrambleBuff, passwordHash, 20);
/*      */ 
/*      */ 
/*      */             
/* 3286 */             Security.passwordCrypt(mysqlScrambleBuff, buff, buff, 20);
/*      */             
/* 3288 */             Buffer packet2 = new Buffer(25);
/* 3289 */             packet2.writeBytesNoNull(buff);
/*      */             
/* 3291 */             this.packetSequence = (byte)(this.packetSequence + 1);
/*      */             
/* 3293 */             send(packet2, 24);
/* 3294 */           } catch (NoSuchAlgorithmException nse) {
/* 3295 */             throw SQLError.createSQLException(Messages.getString("MysqlIO.91") + Messages.getString("MysqlIO.92"), "S1000");
/*      */           } 
/*      */         } else {
/*      */ 
/*      */           
/*      */           try {
/*      */             
/* 3302 */             byte[] passwordHash = Security.createKeyFromOldPassword(password);
/*      */ 
/*      */             
/* 3305 */             byte[] netReadPos4 = new byte[replyAsBytes.length - 5];
/*      */             
/* 3307 */             System.arraycopy(replyAsBytes, 4, netReadPos4, 0, replyAsBytes.length - 5);
/*      */ 
/*      */             
/* 3310 */             byte[] mysqlScrambleBuff = new byte[20];
/*      */ 
/*      */             
/* 3313 */             Security.passwordCrypt(netReadPos4, mysqlScrambleBuff, passwordHash, 20);
/*      */ 
/*      */ 
/*      */             
/* 3317 */             String scrambledPassword = Util.scramble(new String(mysqlScrambleBuff), password);
/*      */ 
/*      */             
/* 3320 */             Buffer packet2 = new Buffer(packLength);
/* 3321 */             packet2.writeString(scrambledPassword, "Cp1252", this.connection);
/* 3322 */             this.packetSequence = (byte)(this.packetSequence + 1);
/*      */             
/* 3324 */             send(packet2, 24);
/* 3325 */           } catch (NoSuchAlgorithmException nse) {
/* 3326 */             throw SQLError.createSQLException(Messages.getString("MysqlIO.93") + Messages.getString("MysqlIO.94"), "S1000");
/*      */           } 
/*      */         } 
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void secureAuth411(Buffer packet, int packLength, String user, String password, String database, boolean writeClientParams) throws SQLException {
/* 3368 */     if (packet == null) {
/* 3369 */       packet = new Buffer(packLength);
/*      */     }
/*      */     
/* 3372 */     if (writeClientParams) {
/* 3373 */       if (this.use41Extensions) {
/* 3374 */         if (versionMeetsMinimum(4, 1, 1)) {
/* 3375 */           packet.writeLong(this.clientParam);
/* 3376 */           packet.writeLong(this.maxThreeBytes);
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 3381 */           packet.writeByte((byte)8);
/*      */ 
/*      */           
/* 3384 */           packet.writeBytesNoNull(new byte[23]);
/*      */         } else {
/* 3386 */           packet.writeLong(this.clientParam);
/* 3387 */           packet.writeLong(this.maxThreeBytes);
/*      */         } 
/*      */       } else {
/* 3390 */         packet.writeInt((int)this.clientParam);
/* 3391 */         packet.writeLongInt(this.maxThreeBytes);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 3396 */     packet.writeString(user);
/*      */     
/* 3398 */     if (password.length() != 0) {
/* 3399 */       packet.writeByte((byte)20);
/*      */       
/*      */       try {
/* 3402 */         packet.writeBytesNoNull(Security.scramble411(password, this.seed));
/* 3403 */       } catch (NoSuchAlgorithmException nse) {
/* 3404 */         throw SQLError.createSQLException(Messages.getString("MysqlIO.95") + Messages.getString("MysqlIO.96"), "S1000");
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 3410 */       packet.writeByte((byte)0);
/*      */     } 
/*      */     
/* 3413 */     if (this.useConnectWithDb) {
/* 3414 */       packet.writeString(database);
/*      */     }
/*      */     
/* 3417 */     send(packet, packet.getPosition());
/*      */     
/* 3419 */     byte savePacketSequence = this.packetSequence = (byte)(this.packetSequence + 1);
/*      */     
/* 3421 */     Buffer reply = checkErrorPacket();
/*      */     
/* 3423 */     if (reply.isLastDataPacket()) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3428 */       this.packetSequence = savePacketSequence = (byte)(savePacketSequence + 1);
/* 3429 */       packet.clear();
/*      */       
/* 3431 */       String seed323 = this.seed.substring(0, 8);
/* 3432 */       packet.writeString(Util.newCrypt(password, seed323));
/* 3433 */       send(packet, packet.getPosition());
/*      */ 
/*      */       
/* 3436 */       checkErrorPacket();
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
/*      */   private final Object[] unpackBinaryResultSetRow(Field[] fields, Buffer binaryData, int resultSetConcurrency) throws SQLException {
/* 3453 */     int numFields = fields.length;
/*      */     
/* 3455 */     Object[] unpackedRowData = new Object[numFields];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3462 */     int nullCount = (numFields + 9) / 8;
/*      */     
/* 3464 */     byte[] nullBitMask = new byte[nullCount];
/*      */     
/* 3466 */     for (int i = 0; i < nullCount; i++) {
/* 3467 */       nullBitMask[i] = binaryData.readByte();
/*      */     }
/*      */     
/* 3470 */     int nullMaskPos = 0;
/* 3471 */     int bit = 4;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3478 */     for (int j = 0; j < numFields; j++) {
/* 3479 */       if ((nullBitMask[nullMaskPos] & bit) != 0) {
/* 3480 */         unpackedRowData[j] = null;
/*      */       }
/* 3482 */       else if (resultSetConcurrency != 1008) {
/* 3483 */         extractNativeEncodedColumn(binaryData, fields, j, unpackedRowData);
/*      */       } else {
/*      */         
/* 3486 */         unpackNativeEncodedColumn(binaryData, fields, j, unpackedRowData);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 3491 */       if (((bit <<= 1) & 0xFF) == 0) {
/* 3492 */         bit = 1;
/*      */         
/* 3494 */         nullMaskPos++;
/*      */       } 
/*      */     } 
/*      */     
/* 3498 */     return unpackedRowData;
/*      */   }
/*      */ 
/*      */   
/*      */   private final void extractNativeEncodedColumn(Buffer binaryData, Field[] fields, int columnIndex, Object[] unpackedRowData) throws SQLException {
/*      */     int length;
/* 3504 */     Field curField = fields[columnIndex];
/*      */     
/* 3506 */     switch (curField.getMysqlType()) {
/*      */       case 6:
/*      */         return;
/*      */ 
/*      */       
/*      */       case 1:
/* 3512 */         (new byte[1])[0] = binaryData.readByte(); unpackedRowData[columnIndex] = new byte[1];
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*      */       case 13:
/* 3518 */         unpackedRowData[columnIndex] = binaryData.getBytes(2);
/*      */ 
/*      */       
/*      */       case 3:
/*      */       case 9:
/* 3523 */         unpackedRowData[columnIndex] = binaryData.getBytes(4);
/*      */ 
/*      */       
/*      */       case 8:
/* 3527 */         unpackedRowData[columnIndex] = binaryData.getBytes(8);
/*      */ 
/*      */       
/*      */       case 4:
/* 3531 */         unpackedRowData[columnIndex] = binaryData.getBytes(4);
/*      */ 
/*      */       
/*      */       case 5:
/* 3535 */         unpackedRowData[columnIndex] = binaryData.getBytes(8);
/*      */ 
/*      */       
/*      */       case 11:
/* 3539 */         length = (int)binaryData.readFieldLength();
/*      */         
/* 3541 */         unpackedRowData[columnIndex] = binaryData.getBytes(length);
/*      */ 
/*      */ 
/*      */       
/*      */       case 10:
/* 3546 */         length = (int)binaryData.readFieldLength();
/*      */         
/* 3548 */         unpackedRowData[columnIndex] = binaryData.getBytes(length);
/*      */ 
/*      */       
/*      */       case 7:
/*      */       case 12:
/* 3553 */         length = (int)binaryData.readFieldLength();
/*      */         
/* 3555 */         unpackedRowData[columnIndex] = binaryData.getBytes(length);
/*      */       
/*      */       case 0:
/*      */       case 15:
/*      */       case 246:
/*      */       case 249:
/*      */       case 250:
/*      */       case 251:
/*      */       case 252:
/*      */       case 253:
/*      */       case 254:
/*      */       case 255:
/* 3567 */         unpackedRowData[columnIndex] = binaryData.readLenByteArray(0);
/*      */ 
/*      */       
/*      */       case 16:
/* 3571 */         unpackedRowData[columnIndex] = binaryData.readLenByteArray(0);
/*      */     } 
/*      */ 
/*      */     
/* 3575 */     throw SQLError.createSQLException(Messages.getString("MysqlIO.97") + curField.getMysqlType() + Messages.getString("MysqlIO.98") + columnIndex + Messages.getString("MysqlIO.99") + fields.length + Messages.getString("MysqlIO.100"), "S1000"); } private final void unpackNativeEncodedColumn(Buffer binaryData, Field[] fields, int columnIndex, Object[] unpackedRowData) throws SQLException { byte tinyVal; short shortVal; int intVal;
/*      */     long longVal;
/*      */     float floatVal;
/*      */     double doubleVal;
/*      */     int length, hour, minute, seconds;
/*      */     byte[] timeAsBytes;
/*      */     int year, month, day;
/*      */     byte[] arrayOfByte1;
/*      */     int i, j, nanos, k;
/*      */     byte[] arrayOfByte2, arrayOfByte3;
/*      */     byte b;
/*      */     boolean bool;
/* 3587 */     Field curField = fields[columnIndex];
/*      */     
/* 3589 */     switch (curField.getMysqlType()) {
/*      */       case 6:
/*      */         return;
/*      */ 
/*      */       
/*      */       case 1:
/* 3595 */         tinyVal = binaryData.readByte();
/*      */         
/* 3597 */         if (!curField.isUnsigned()) {
/* 3598 */           unpackedRowData[columnIndex] = String.valueOf(tinyVal).getBytes();
/*      */         } else {
/*      */           
/* 3601 */           short unsignedTinyVal = (short)(tinyVal & 0xFF);
/*      */           
/* 3603 */           unpackedRowData[columnIndex] = String.valueOf(unsignedTinyVal).getBytes();
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*      */       case 13:
/* 3612 */         shortVal = (short)binaryData.readInt();
/*      */         
/* 3614 */         if (!curField.isUnsigned()) {
/* 3615 */           unpackedRowData[columnIndex] = String.valueOf(shortVal).getBytes();
/*      */         } else {
/*      */           
/* 3618 */           int unsignedShortVal = shortVal & 0xFFFF;
/*      */           
/* 3620 */           unpackedRowData[columnIndex] = String.valueOf(unsignedShortVal).getBytes();
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 3:
/*      */       case 9:
/* 3629 */         intVal = (int)binaryData.readLong();
/*      */         
/* 3631 */         if (!curField.isUnsigned()) {
/* 3632 */           unpackedRowData[columnIndex] = String.valueOf(intVal).getBytes();
/*      */         } else {
/*      */           
/* 3635 */           long l = intVal & 0xFFFFFFFFL;
/*      */           
/* 3637 */           unpackedRowData[columnIndex] = String.valueOf(l).getBytes();
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 8:
/* 3645 */         longVal = binaryData.readLongLong();
/*      */         
/* 3647 */         if (!curField.isUnsigned()) {
/* 3648 */           unpackedRowData[columnIndex] = String.valueOf(longVal).getBytes();
/*      */         } else {
/*      */           
/* 3651 */           BigInteger asBigInteger = ResultSet.convertLongToUlong(longVal);
/*      */           
/* 3653 */           unpackedRowData[columnIndex] = asBigInteger.toString().getBytes();
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 4:
/* 3661 */         floatVal = Float.intBitsToFloat(binaryData.readIntAsLong());
/*      */         
/* 3663 */         unpackedRowData[columnIndex] = String.valueOf(floatVal).getBytes();
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 5:
/* 3669 */         doubleVal = Double.longBitsToDouble(binaryData.readLongLong());
/*      */         
/* 3671 */         unpackedRowData[columnIndex] = String.valueOf(doubleVal).getBytes();
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 11:
/* 3677 */         length = (int)binaryData.readFieldLength();
/*      */         
/* 3679 */         hour = 0;
/* 3680 */         minute = 0;
/* 3681 */         seconds = 0;
/*      */         
/* 3683 */         if (length != 0) {
/* 3684 */           binaryData.readByte();
/* 3685 */           binaryData.readLong();
/* 3686 */           hour = binaryData.readByte();
/* 3687 */           minute = binaryData.readByte();
/* 3688 */           seconds = binaryData.readByte();
/*      */           
/* 3690 */           if (length > 8) {
/* 3691 */             binaryData.readLong();
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/* 3696 */         timeAsBytes = new byte[8];
/*      */         
/* 3698 */         timeAsBytes[0] = (byte)Character.forDigit(hour / 10, 10);
/* 3699 */         timeAsBytes[1] = (byte)Character.forDigit(hour % 10, 10);
/*      */         
/* 3701 */         timeAsBytes[2] = 58;
/*      */         
/* 3703 */         timeAsBytes[3] = (byte)Character.forDigit(minute / 10, 10);
/*      */         
/* 3705 */         timeAsBytes[4] = (byte)Character.forDigit(minute % 10, 10);
/*      */ 
/*      */         
/* 3708 */         timeAsBytes[5] = 58;
/*      */         
/* 3710 */         timeAsBytes[6] = (byte)Character.forDigit(seconds / 10, 10);
/*      */         
/* 3712 */         timeAsBytes[7] = (byte)Character.forDigit(seconds % 10, 10);
/*      */ 
/*      */         
/* 3715 */         unpackedRowData[columnIndex] = timeAsBytes;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 10:
/* 3721 */         length = (int)binaryData.readFieldLength();
/*      */         
/* 3723 */         year = 0;
/* 3724 */         month = 0;
/* 3725 */         day = 0;
/*      */         
/* 3727 */         hour = 0;
/* 3728 */         minute = 0;
/* 3729 */         seconds = 0;
/*      */         
/* 3731 */         if (length != 0) {
/* 3732 */           year = binaryData.readInt();
/* 3733 */           month = binaryData.readByte();
/* 3734 */           day = binaryData.readByte();
/*      */         } 
/*      */         
/* 3737 */         if (year == 0 && month == 0 && day == 0)
/* 3738 */           if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior()))
/*      */           
/* 3740 */           { unpackedRowData[columnIndex] = null; }
/*      */           else
/*      */           
/* 3743 */           { if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */             {
/* 3745 */               throw SQLError.createSQLException("Value '0000-00-00' can not be represented as java.sql.Date", "S1009");
/*      */             }
/*      */ 
/*      */             
/* 3749 */             year = 1;
/* 3750 */             month = 1;
/* 3751 */             day = 1;
/*      */ 
/*      */ 
/*      */             
/* 3755 */             byte[] dateAsBytes = new byte[10];
/*      */             
/* 3757 */             dateAsBytes[0] = (byte)Character.forDigit(year / 1000, 10);
/*      */ 
/*      */             
/* 3760 */             int after1000 = year % 1000;
/*      */             
/* 3762 */             dateAsBytes[1] = (byte)Character.forDigit(after1000 / 100, 10);
/*      */ 
/*      */             
/* 3765 */             int after100 = after1000 % 100;
/*      */             
/* 3767 */             dateAsBytes[2] = (byte)Character.forDigit(after100 / 10, 10);
/*      */             
/* 3769 */             dateAsBytes[3] = (byte)Character.forDigit(after100 % 10, 10);
/*      */ 
/*      */             
/* 3772 */             dateAsBytes[4] = 45;
/*      */             
/* 3774 */             dateAsBytes[5] = (byte)Character.forDigit(month / 10, 10);
/*      */             
/* 3776 */             dateAsBytes[6] = (byte)Character.forDigit(month % 10, 10);
/*      */ 
/*      */             
/* 3779 */             dateAsBytes[7] = 45;
/*      */             
/* 3781 */             dateAsBytes[8] = (byte)Character.forDigit(day / 10, 10);
/* 3782 */             dateAsBytes[9] = (byte)Character.forDigit(day % 10, 10);
/*      */             
/* 3784 */             unpackedRowData[columnIndex] = dateAsBytes; }   arrayOfByte1 = new byte[10]; arrayOfByte1[0] = (byte)Character.forDigit(year / 1000, 10); i = year % 1000; arrayOfByte1[1] = (byte)Character.forDigit(i / 100, 10); j = i % 100; arrayOfByte1[2] = (byte)Character.forDigit(j / 10, 10); arrayOfByte1[3] = (byte)Character.forDigit(j % 10, 10); arrayOfByte1[4] = 45; arrayOfByte1[5] = (byte)Character.forDigit(month / 10, 10); arrayOfByte1[6] = (byte)Character.forDigit(month % 10, 10); arrayOfByte1[7] = 45; arrayOfByte1[8] = (byte)Character.forDigit(day / 10, 10); arrayOfByte1[9] = (byte)Character.forDigit(day % 10, 10); unpackedRowData[columnIndex] = arrayOfByte1;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 7:
/*      */       case 12:
/* 3791 */         length = (int)binaryData.readFieldLength();
/*      */         
/* 3793 */         year = 0;
/* 3794 */         month = 0;
/* 3795 */         day = 0;
/*      */         
/* 3797 */         hour = 0;
/* 3798 */         minute = 0;
/* 3799 */         seconds = 0;
/*      */         
/* 3801 */         nanos = 0;
/*      */         
/* 3803 */         if (length != 0) {
/* 3804 */           year = binaryData.readInt();
/* 3805 */           month = binaryData.readByte();
/* 3806 */           day = binaryData.readByte();
/*      */           
/* 3808 */           if (length > 4) {
/* 3809 */             hour = binaryData.readByte();
/* 3810 */             minute = binaryData.readByte();
/* 3811 */             seconds = binaryData.readByte();
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3819 */         if (year == 0 && month == 0 && day == 0)
/* 3820 */           if ("convertToNull".equals(this.connection.getZeroDateTimeBehavior()))
/*      */           
/* 3822 */           { unpackedRowData[columnIndex] = null; }
/*      */           else
/*      */           
/* 3825 */           { if ("exception".equals(this.connection.getZeroDateTimeBehavior()))
/*      */             {
/* 3827 */               throw SQLError.createSQLException("Value '0000-00-00' can not be represented as java.sql.Timestamp", "S1009");
/*      */             }
/*      */ 
/*      */             
/* 3831 */             year = 1;
/* 3832 */             month = 1;
/* 3833 */             day = 1;
/*      */ 
/*      */ 
/*      */             
/* 3837 */             int stringLength = 19;
/*      */             
/* 3839 */             byte[] nanosAsBytes = Integer.toString(nanos).getBytes();
/*      */             
/* 3841 */             stringLength += 1 + nanosAsBytes.length;
/*      */             
/* 3843 */             byte[] datetimeAsBytes = new byte[stringLength];
/*      */             
/* 3845 */             datetimeAsBytes[0] = (byte)Character.forDigit(year / 1000, 10);
/*      */ 
/*      */             
/* 3848 */             int after1000 = year % 1000;
/*      */             
/* 3850 */             datetimeAsBytes[1] = (byte)Character.forDigit(after1000 / 100, 10);
/*      */ 
/*      */             
/* 3853 */             int after100 = after1000 % 100;
/*      */             
/* 3855 */             datetimeAsBytes[2] = (byte)Character.forDigit(after100 / 10, 10);
/*      */             
/* 3857 */             datetimeAsBytes[3] = (byte)Character.forDigit(after100 % 10, 10);
/*      */ 
/*      */             
/* 3860 */             datetimeAsBytes[4] = 45;
/*      */             
/* 3862 */             datetimeAsBytes[5] = (byte)Character.forDigit(month / 10, 10);
/*      */             
/* 3864 */             datetimeAsBytes[6] = (byte)Character.forDigit(month % 10, 10);
/*      */ 
/*      */             
/* 3867 */             datetimeAsBytes[7] = 45;
/*      */             
/* 3869 */             datetimeAsBytes[8] = (byte)Character.forDigit(day / 10, 10);
/*      */             
/* 3871 */             datetimeAsBytes[9] = (byte)Character.forDigit(day % 10, 10);
/*      */ 
/*      */             
/* 3874 */             datetimeAsBytes[10] = 32;
/*      */             
/* 3876 */             datetimeAsBytes[11] = (byte)Character.forDigit(hour / 10, 10);
/*      */             
/* 3878 */             datetimeAsBytes[12] = (byte)Character.forDigit(hour % 10, 10);
/*      */ 
/*      */             
/* 3881 */             datetimeAsBytes[13] = 58;
/*      */             
/* 3883 */             datetimeAsBytes[14] = (byte)Character.forDigit(minute / 10, 10);
/*      */             
/* 3885 */             datetimeAsBytes[15] = (byte)Character.forDigit(minute % 10, 10);
/*      */ 
/*      */             
/* 3888 */             datetimeAsBytes[16] = 58;
/*      */             
/* 3890 */             datetimeAsBytes[17] = (byte)Character.forDigit(seconds / 10, 10);
/*      */             
/* 3892 */             datetimeAsBytes[18] = (byte)Character.forDigit(seconds % 10, 10);
/*      */ 
/*      */             
/* 3895 */             datetimeAsBytes[19] = 46;
/*      */             
/* 3897 */             int nanosOffset = 20;
/*      */             
/* 3899 */             int m = 0; }   k = 19; arrayOfByte2 = Integer.toString(nanos).getBytes(); k += 1 + arrayOfByte2.length; arrayOfByte3 = new byte[k]; arrayOfByte3[0] = (byte)Character.forDigit(year / 1000, 10); i = year % 1000; arrayOfByte3[1] = (byte)Character.forDigit(i / 100, 10); j = i % 100; arrayOfByte3[2] = (byte)Character.forDigit(j / 10, 10); arrayOfByte3[3] = (byte)Character.forDigit(j % 10, 10); arrayOfByte3[4] = 45; arrayOfByte3[5] = (byte)Character.forDigit(month / 10, 10); arrayOfByte3[6] = (byte)Character.forDigit(month % 10, 10); arrayOfByte3[7] = 45; arrayOfByte3[8] = (byte)Character.forDigit(day / 10, 10); arrayOfByte3[9] = (byte)Character.forDigit(day % 10, 10); arrayOfByte3[10] = 32; arrayOfByte3[11] = (byte)Character.forDigit(hour / 10, 10); arrayOfByte3[12] = (byte)Character.forDigit(hour % 10, 10); arrayOfByte3[13] = 58; arrayOfByte3[14] = (byte)Character.forDigit(minute / 10, 10); arrayOfByte3[15] = (byte)Character.forDigit(minute % 10, 10); arrayOfByte3[16] = 58; arrayOfByte3[17] = (byte)Character.forDigit(seconds / 10, 10); arrayOfByte3[18] = (byte)Character.forDigit(seconds % 10, 10); arrayOfByte3[19] = 46; b = 20; bool = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 0:
/*      */       case 15:
/*      */       case 16:
/*      */       case 246:
/*      */       case 249:
/*      */       case 250:
/*      */       case 251:
/*      */       case 252:
/*      */       case 253:
/*      */       case 254:
/* 3918 */         unpackedRowData[columnIndex] = binaryData.readLenByteArray(0);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 3923 */     throw SQLError.createSQLException(Messages.getString("MysqlIO.97") + curField.getMysqlType() + Messages.getString("MysqlIO.98") + columnIndex + Messages.getString("MysqlIO.99") + fields.length + Messages.getString("MysqlIO.100"), "S1000"); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Calendar getCalendarInstanceForSessionOrNew() {
/* 3937 */     if (this.connection.getDynamicCalendars()) {
/* 3938 */       return Calendar.getInstance();
/*      */     }
/* 3940 */     return this.sessionCalendar;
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
/*      */   private void negotiateSSLConnection(String user, String password, String database, int packLength) throws SQLException, CommunicationsException {
/* 3958 */     if (!ExportControlled.enabled()) {
/* 3959 */       throw new ConnectionFeatureNotAvailableException(this.connection, this.lastPacketSentTimeMs, null);
/*      */     }
/*      */ 
/*      */     
/* 3963 */     boolean doSecureAuth = false;
/*      */     
/* 3965 */     if ((this.serverCapabilities & 0x8000) != 0) {
/* 3966 */       this.clientParam |= 0x8000L;
/* 3967 */       doSecureAuth = true;
/*      */     } 
/*      */     
/* 3970 */     this.clientParam |= 0x800L;
/*      */     
/* 3972 */     Buffer packet = new Buffer(packLength);
/*      */     
/* 3974 */     if (this.use41Extensions) {
/* 3975 */       packet.writeLong(this.clientParam);
/*      */     } else {
/* 3977 */       packet.writeInt((int)this.clientParam);
/*      */     } 
/*      */     
/* 3980 */     send(packet, packet.getPosition());
/*      */     
/* 3982 */     ExportControlled.transformSocketToSSLSocket(this);
/*      */     
/* 3984 */     packet.clear();
/*      */     
/* 3986 */     if (doSecureAuth) {
/* 3987 */       if (versionMeetsMinimum(4, 1, 1)) {
/* 3988 */         secureAuth411(null, packLength, user, password, database, true);
/*      */       } else {
/* 3990 */         secureAuth411(null, packLength, user, password, database, true);
/*      */       } 
/*      */     } else {
/* 3993 */       if (this.use41Extensions) {
/* 3994 */         packet.writeLong(this.clientParam);
/* 3995 */         packet.writeLong(this.maxThreeBytes);
/*      */       } else {
/* 3997 */         packet.writeInt((int)this.clientParam);
/* 3998 */         packet.writeLongInt(this.maxThreeBytes);
/*      */       } 
/*      */ 
/*      */       
/* 4002 */       packet.writeString(user);
/*      */       
/* 4004 */       if (this.protocolVersion > 9) {
/* 4005 */         packet.writeString(Util.newCrypt(password, this.seed));
/*      */       } else {
/* 4007 */         packet.writeString(Util.oldCrypt(password, this.seed));
/*      */       } 
/*      */       
/* 4010 */       if ((this.serverCapabilities & 0x8) != 0 && database != null && database.length() > 0)
/*      */       {
/* 4012 */         packet.writeString(database);
/*      */       }
/*      */       
/* 4015 */       send(packet, packet.getPosition());
/*      */     } 
/*      */   }
/*      */   
/*      */   protected int getServerStatus() {
/* 4020 */     return this.serverStatus;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected List fetchRowsViaCursor(List fetchedRows, long statementId, Field[] columnTypes, int fetchSize) throws SQLException {
/* 4026 */     if (fetchedRows == null) {
/* 4027 */       fetchedRows = new ArrayList(fetchSize);
/*      */     } else {
/* 4029 */       fetchedRows.clear();
/*      */     } 
/*      */     
/* 4032 */     this.sharedSendPacket.clear();
/*      */     
/* 4034 */     this.sharedSendPacket.writeByte((byte)28);
/* 4035 */     this.sharedSendPacket.writeLong(statementId);
/* 4036 */     this.sharedSendPacket.writeLong(fetchSize);
/*      */     
/* 4038 */     sendCommand(28, null, this.sharedSendPacket, true, null);
/*      */ 
/*      */     
/* 4041 */     Object[] row = null;
/*      */ 
/*      */     
/* 4044 */     while ((row = nextRow(columnTypes, columnTypes.length, true, 1007)) != null) {
/* 4045 */       fetchedRows.add(row);
/*      */     }
/*      */     
/* 4048 */     return fetchedRows;
/*      */   }
/*      */   
/*      */   protected long getThreadId() {
/* 4052 */     return this.threadId;
/*      */   }
/*      */   
/*      */   protected boolean useNanosForElapsedTime() {
/* 4056 */     return this.useNanosForElapsedTime;
/*      */   }
/*      */   
/*      */   protected long getSlowQueryThreshold() {
/* 4060 */     return this.slowQueryThreshold;
/*      */   }
/*      */   
/*      */   protected String getQueryTimingUnits() {
/* 4064 */     return this.queryTimingUnits;
/*      */   }
/*      */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/mysql-connector-java-5.0.8-bin.jar!/com/mysql/jdbc/MysqlIO.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */