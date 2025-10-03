/*     */ package com.ibatis.common.util;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Stopwatch
/*     */ {
/*  14 */   private static final Log log = LogFactory.getLog(Stopwatch.class);
/*     */   
/*  16 */   private Map taskMap = new HashMap();
/*     */   
/*  18 */   private String currentTaskName = null;
/*  19 */   private long currentTaskTime = 0L;
/*     */   
/*     */   public Iterator getTaskNames() {
/*  22 */     return this.taskMap.keySet().iterator();
/*     */   }
/*     */   
/*     */   public long getTaskCount(String taskName) {
/*  26 */     return ((TaskStat)this.taskMap.get(taskName)).getCount();
/*     */   }
/*     */   
/*     */   public long getTotalTaskTime(String taskName) {
/*  30 */     return ((TaskStat)this.taskMap.get(taskName)).getTotal();
/*     */   }
/*     */   
/*     */   public long getMaxTaskTime(String taskName) {
/*  34 */     return ((TaskStat)this.taskMap.get(taskName)).getMax();
/*     */   }
/*     */   
/*     */   public long getMinTaskTime(String taskName) {
/*  38 */     return ((TaskStat)this.taskMap.get(taskName)).getMin();
/*     */   }
/*     */   
/*     */   public long getAvgTaskTime(String taskName) {
/*  42 */     return ((TaskStat)this.taskMap.get(taskName)).getAverage();
/*     */   }
/*     */   
/*     */   public void start(String taskName) {
/*  46 */     if (log.isDebugEnabled()) {
/*  47 */       log.debug("Starting: " + taskName);
/*     */     }
/*  49 */     this.currentTaskName = taskName;
/*  50 */     this.currentTaskTime = System.currentTimeMillis();
/*     */   }
/*     */   
/*     */   public void stop() {
/*  54 */     if (log.isDebugEnabled()) {
/*  55 */       log.debug("Stopping: " + this.currentTaskName);
/*     */     }
/*  57 */     this.currentTaskTime = System.currentTimeMillis() - this.currentTaskTime;
/*  58 */     appendTaskTime(this.currentTaskName, this.currentTaskTime);
/*     */   }
/*     */   
/*     */   private synchronized void appendTaskTime(String taskName, long taskTime) {
/*  62 */     TaskStat stat = (TaskStat)this.taskMap.get(taskName);
/*  63 */     if (stat == null) {
/*  64 */       stat = new TaskStat();
/*  65 */       this.taskMap.put(taskName, stat);
/*     */     } 
/*  67 */     stat.appendTaskTime(taskTime);
/*     */   }
/*     */   
/*     */   public void mergeStopwatch(Stopwatch watch) {
/*  71 */     Iterator names = watch.getTaskNames();
/*  72 */     while (names.hasNext()) {
/*  73 */       String name = names.next();
/*  74 */       long taskTime = watch.getTotalTaskTime(name);
/*  75 */       appendTaskTime(name, taskTime);
/*     */     } 
/*     */   }
/*     */   
/*     */   public synchronized void reset() {
/*  80 */     this.taskMap.clear();
/*     */   }
/*     */   
/*     */   public String toString() {
/*  84 */     StringBuffer buffer = new StringBuffer();
/*  85 */     buffer.append("Task,Count,Total,Max,Min,Avg\n");
/*  86 */     Iterator names = getTaskNames();
/*  87 */     while (names.hasNext()) {
/*  88 */       String name = names.next();
/*  89 */       long taskCount = getTaskCount(name);
/*  90 */       long taskTime = getTotalTaskTime(name);
/*  91 */       long taskMin = getMinTaskTime(name);
/*  92 */       long taskMax = getMaxTaskTime(name);
/*  93 */       long taskAvg = getAvgTaskTime(name);
/*  94 */       buffer.append(name + "," + taskCount + "," + taskTime + "," + taskMax + "," + taskMin + "," + taskAvg + "\n");
/*     */     } 
/*  96 */     return buffer.toString();
/*     */   } private class TaskStat { private static final long UNSET = -999999L; private long count; private long total;
/*     */     private TaskStat(Stopwatch this$0) {
/*  99 */       Stopwatch.this = Stopwatch.this;
/*     */ 
/*     */       
/* 102 */       this.count = 0L;
/* 103 */       this.total = 0L;
/* 104 */       this.min = -999999L;
/* 105 */       this.max = -999999L;
/*     */     } private long min; private long max; private final Stopwatch this$0;
/*     */     public void appendTaskTime(long taskTime) {
/* 108 */       this.count++;
/* 109 */       this.total += taskTime;
/* 110 */       if (this.max == -999999L || taskTime > this.max) {
/* 111 */         this.max = taskTime;
/*     */       }
/* 113 */       if (this.min == -999999L || taskTime < this.min) {
/* 114 */         this.min = taskTime;
/*     */       }
/*     */     }
/*     */     
/*     */     public long getTotal() {
/* 119 */       return this.total;
/*     */     }
/*     */     
/*     */     public long getMax() {
/* 123 */       return this.max;
/*     */     }
/*     */     
/*     */     public long getMin() {
/* 127 */       return this.min;
/*     */     }
/*     */     
/*     */     public long getCount() {
/* 131 */       return this.count;
/*     */     }
/*     */     
/*     */     public long getAverage() {
/* 135 */       if (this.count > 0L) {
/* 136 */         return Math.round(this.total / this.count);
/*     */       }
/* 138 */       return 0L;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/util/Stopwatch.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */