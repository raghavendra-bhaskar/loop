package com.ibatis.common.util;

import java.util.List;

public interface PaginatedList extends List {
  int getPageSize();
  
  boolean isFirstPage();
  
  boolean isMiddlePage();
  
  boolean isLastPage();
  
  boolean isNextPageAvailable();
  
  boolean isPreviousPageAvailable();
  
  boolean nextPage();
  
  boolean previousPage();
  
  void gotoPage(int paramInt);
  
  int getPageIndex();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/util/PaginatedList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */