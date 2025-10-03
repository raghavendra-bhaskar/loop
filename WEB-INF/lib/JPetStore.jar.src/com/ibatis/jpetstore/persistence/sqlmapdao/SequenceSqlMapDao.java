/*    */ package com.ibatis.jpetstore.persistence.sqlmapdao;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoException;
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.Sequence;
/*    */ import com.ibatis.jpetstore.persistence.iface.SequenceDao;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SequenceSqlMapDao
/*    */   extends BaseSqlMapDao
/*    */   implements SequenceDao
/*    */ {
/*    */   public SequenceSqlMapDao(DaoManager daoManager) {
/* 16 */     super(daoManager);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public synchronized int getNextId(String name) {
/* 30 */     Sequence sequence = new Sequence(name, -1);
/*    */     
/* 32 */     sequence = (Sequence)queryForObject("getSequence", sequence);
/* 33 */     if (sequence == null) {
/* 34 */       throw new DaoException("Error: A null sequence was returned from the database (could not get next " + name + " sequence).");
/*    */     }
/* 36 */     Object parameterObject = new Sequence(name, sequence.getNextId() + 1);
/* 37 */     update("updateSequence", parameterObject);
/*    */     
/* 39 */     return sequence.getNextId();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/sqlmapdao/SequenceSqlMapDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */