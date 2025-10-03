/*     */ package com.ibatis.sqlmap.engine.mapping.sql.dynamic;
/*     */ import com.ibatis.sqlmap.engine.builder.xml.XmlSqlMapClientBuilder;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.BasicParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.parameter.ParameterMapping;
/*     */ import com.ibatis.sqlmap.engine.mapping.result.ResultMap;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.Sql;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.SqlChild;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.SqlText;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements.SqlTag;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements.SqlTagContext;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements.SqlTagHandler;
/*     */ import com.ibatis.sqlmap.engine.mapping.sql.simple.SimpleDynamicSql;
/*     */ import com.ibatis.sqlmap.engine.mapping.statement.GeneralStatement;
/*     */ import com.ibatis.sqlmap.engine.scope.RequestScope;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ public class DynamicSql implements Sql, DynamicParent {
/*  23 */   private List children = new ArrayList();
/*     */   
/*     */   public String getSql(RequestScope request, Object parameterObject) {
/*  26 */     String sql = request.getDynamicSql();
/*  27 */     if (sql == null) {
/*  28 */       process(request, parameterObject);
/*  29 */       sql = request.getDynamicSql();
/*     */     } 
/*  31 */     return sql;
/*     */   }
/*     */   
/*     */   public ParameterMap getParameterMap(RequestScope request, Object parameterObject) {
/*  35 */     ParameterMap map = request.getDynamicParameterMap();
/*  36 */     if (map == null) {
/*  37 */       process(request, parameterObject);
/*  38 */       map = request.getDynamicParameterMap();
/*     */     } 
/*  40 */     return map;
/*     */   }
/*     */   
/*     */   public ResultMap getResultMap(RequestScope request, Object parameterObject) {
/*  44 */     return request.getResultMap();
/*     */   }
/*     */   
/*     */   public void cleanup(RequestScope request) {
/*  48 */     request.setDynamicSql(null);
/*  49 */     request.setDynamicParameterMap(null);
/*     */   }
/*     */   
/*     */   private void process(RequestScope request, Object parameterObject) {
/*  53 */     SqlTagContext ctx = new SqlTagContext();
/*  54 */     List localChildren = this.children;
/*  55 */     processBodyChildren(request, ctx, parameterObject, localChildren.iterator());
/*     */     
/*  57 */     BasicParameterMap map = new BasicParameterMap();
/*  58 */     map.setId(request.getStatement().getId() + "-InlineParameterMap");
/*  59 */     map.setParameterClass(((GeneralStatement)request.getStatement()).getParameterClass());
/*  60 */     map.setParameterMappingList(ctx.getParameterMappings());
/*     */     
/*  62 */     String dynSql = ctx.getBodyText();
/*     */ 
/*     */     
/*  65 */     if (SimpleDynamicSql.isSimpleDynamicSql(dynSql)) {
/*  66 */       dynSql = (new SimpleDynamicSql(dynSql)).getSql(request, parameterObject);
/*     */     }
/*     */     
/*  69 */     request.setDynamicSql(dynSql);
/*  70 */     request.setDynamicParameterMap((ParameterMap)map);
/*     */   }
/*     */   
/*     */   private void processBodyChildren(RequestScope request, SqlTagContext ctx, Object parameterObject, Iterator localChildren) {
/*  74 */     PrintWriter out = ctx.getWriter();
/*  75 */     processBodyChildren(request, ctx, parameterObject, localChildren, out);
/*     */   }
/*     */   
/*     */   private void processBodyChildren(RequestScope request, SqlTagContext ctx, Object parameterObject, Iterator localChildren, PrintWriter out) {
/*  79 */     label48: while (localChildren.hasNext()) {
/*  80 */       SqlChild child = localChildren.next();
/*  81 */       if (child instanceof SqlText) {
/*  82 */         SqlText sqlText = (SqlText)child;
/*  83 */         String sqlStatement = sqlText.getText();
/*  84 */         if (sqlText.isWhiteSpace()) {
/*  85 */           out.print(sqlStatement);
/*     */           continue;
/*     */         } 
/*  88 */         out.print(sqlStatement);
/*     */         
/*  90 */         ParameterMapping[] mappings = sqlText.getParameterMappings();
/*  91 */         if (mappings != null)
/*  92 */           for (int i = 0, n = mappings.length; i < n; i++) {
/*  93 */             ctx.addParameterMapping(mappings[i]);
/*     */           } 
/*     */         continue;
/*     */       } 
/*  97 */       if (child instanceof SqlTag) {
/*  98 */         SqlTag tag = (SqlTag)child;
/*  99 */         SqlTagHandler handler = tag.getHandler();
/* 100 */         int response = 1;
/*     */         while (true) {
/* 102 */           StringWriter sw = new StringWriter();
/* 103 */           PrintWriter pw = new PrintWriter(sw);
/*     */           
/* 105 */           response = handler.doStartFragment(ctx, tag, parameterObject);
/* 106 */           if (response != 0) {
/* 107 */             if (ctx.isOverridePrepend() && ctx.getFirstNonDynamicTagWithPrepend() == null && tag.isPrependAvailable() && !(tag.getHandler() instanceof com.ibatis.sqlmap.engine.mapping.sql.dynamic.elements.DynamicTagHandler))
/*     */             {
/*     */ 
/*     */               
/* 111 */               ctx.setFirstNonDynamicTagWithPrepend(tag);
/*     */             }
/*     */             
/* 114 */             processBodyChildren(request, ctx, parameterObject, tag.getChildren(), pw);
/* 115 */             pw.flush();
/* 116 */             pw.close();
/* 117 */             StringBuffer body = sw.getBuffer();
/* 118 */             response = handler.doEndFragment(ctx, tag, parameterObject, body);
/* 119 */             handler.doPrepend(ctx, tag, parameterObject, body);
/* 120 */             if (response != 0 && 
/* 121 */               body.length() > 0) {
/*     */ 
/*     */               
/* 124 */               if (handler.isPostParseRequired()) {
/* 125 */                 SqlText sqlText = XmlSqlMapClientBuilder.parseInlineParameterMap(body.toString());
/* 126 */                 out.print(sqlText.getText());
/* 127 */                 ParameterMapping[] mappings = sqlText.getParameterMappings();
/* 128 */                 if (mappings != null) {
/* 129 */                   for (int i = 0, n = mappings.length; i < n; i++) {
/* 130 */                     ctx.addParameterMapping(mappings[i]);
/*     */                   }
/*     */                 }
/*     */               } else {
/* 134 */                 out.print(body.toString());
/*     */               } 
/* 136 */               if (tag.isPrependAvailable() && tag == ctx.getFirstNonDynamicTagWithPrepend()) {
/* 137 */                 ctx.setOverridePrepend(false);
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 142 */           if (response != 2)
/*     */             continue label48; 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   } public void addChild(SqlChild child) {
/* 148 */     this.children.add(child);
/*     */   }
/*     */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/mapping/sql/dynamic/DynamicSql.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */