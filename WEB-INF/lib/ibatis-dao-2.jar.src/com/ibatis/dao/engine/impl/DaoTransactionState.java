/*    */ package com.ibatis.dao.engine.impl;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DaoTransactionState
/*    */ {
/*  9 */   public static final DaoTransactionState ACTIVE = new DaoTransactionState();
/* 10 */   public static final DaoTransactionState INACTIVE = new DaoTransactionState();
/* 11 */   public static final DaoTransactionState COMMITTED = new DaoTransactionState();
/* 12 */   public static final DaoTransactionState ROLLEDBACK = new DaoTransactionState();
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-dao-2.jar!/com/ibatis/dao/engine/impl/DaoTransactionState.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */