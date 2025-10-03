/*    */ package com.ibatis.jpetstore.service;
/*    */ 
/*    */ import com.ibatis.dao.client.DaoManager;
/*    */ import com.ibatis.jpetstore.domain.Account;
/*    */ import com.ibatis.jpetstore.persistence.DaoConfig;
/*    */ import com.ibatis.jpetstore.persistence.iface.AccountDao;
/*    */ import java.util.List;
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
/*    */ public class AccountService
/*    */ {
/* 20 */   private static final AccountService instance = new AccountService();
/*    */ 
/*    */ 
/*    */   
/* 24 */   private DaoManager daoManager = DaoConfig.getDaomanager();
/*    */ 
/*    */   
/*    */   private AccountDao accountDao;
/*    */ 
/*    */   
/*    */   public AccountService() {
/* 31 */     this.accountDao = (AccountDao)this.daoManager.getDao(AccountDao.class);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static AccountService getInstance() {
/* 37 */     return instance;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Account getAccount(String username) {
/* 43 */     return this.accountDao.getAccount(username);
/*    */   }
/*    */   
/*    */   public Account getAccount(String username, String password) {
/* 47 */     return this.accountDao.getAccount(username, password);
/*    */   }
/*    */   
/*    */   public void insertAccount(Account account) {
/* 51 */     this.accountDao.insertAccount(account);
/*    */   }
/*    */   
/*    */   public void updateAccount(Account account) {
/* 55 */     this.accountDao.updateAccount(account);
/*    */   }
/*    */   
/*    */   public List getUsernameList() {
/* 59 */     return this.accountDao.getUsernameList();
/*    */   }
/*    */ }


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/service/AccountService.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */