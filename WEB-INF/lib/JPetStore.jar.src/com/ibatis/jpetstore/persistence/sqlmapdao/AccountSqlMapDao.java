/*    */ package com.ibatis.jpetstore.persistence.sqlmapdao;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.Account;
/*    */ import com.ibatis.jpetstore.persistence.iface.AccountDao;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AccountSqlMapDao
/*    */   extends BaseSqlMapDao
/*    */   implements AccountDao
/*    */ {
/*    */   public AccountSqlMapDao(DaoManager daoManager) {
/* 17 */     super(daoManager);
/*    */   }
/*    */   
/*    */   public Account getAccount(String username) {
/* 21 */     return (Account)queryForObject("getAccountByUsername", username);
/*    */   }
/*    */   
/*    */   public List getUsernameList() {
/* 25 */     return queryForList("getUsernameList", null);
/*    */   }
/*    */   
/*    */   public Account getAccount(String username, String password) {
/* 29 */     Account account = new Account();
/* 30 */     account.setUsername(username);
/* 31 */     account.setPassword(password);
/* 32 */     return (Account)queryForObject("getAccountByUsernameAndPassword", account);
/*    */   }
/*    */   
/*    */   public void insertAccount(Account account) {
/* 36 */     update("insertAccount", account);
/* 37 */     update("insertProfile", account);
/* 38 */     update("insertSignon", account);
/*    */   }
/*    */   
/*    */   public void updateAccount(Account account) {
/* 42 */     update("updateAccount", account);
/* 43 */     update("updateProfile", account);
/*    */     
/* 45 */     if (account.getPassword() != null && account.getPassword().length() > 0)
/* 46 */       update("updateSignon", account); 
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/sqlmapdao/AccountSqlMapDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */