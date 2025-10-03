package com.ibatis.common.beans;

public interface Probe {
  Object getObject(Object paramObject, String paramString);
  
  void setObject(Object paramObject1, String paramString, Object paramObject2);
  
  Class getPropertyTypeForSetter(Object paramObject, String paramString);
  
  Class getPropertyTypeForGetter(Object paramObject, String paramString);
  
  boolean hasWritableProperty(Object paramObject, String paramString);
  
  boolean hasReadableProperty(Object paramObject, String paramString);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-common-2.jar!/com/ibatis/common/beans/Probe.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */