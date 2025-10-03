package com.ibatis.jpetstore.persistence.iface;

import com.ibatis.jpetstore.domain.Account;
import java.util.List;

public interface AccountDao {
  Account getAccount(String paramString);
  
  List getUsernameList();
  
  Account getAccount(String paramString1, String paramString2);
  
  void insertAccount(Account paramAccount);
  
  void updateAccount(Account paramAccount);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/JPetStore.jar!/com/ibatis/jpetstore/persistence/iface/AccountDao.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */