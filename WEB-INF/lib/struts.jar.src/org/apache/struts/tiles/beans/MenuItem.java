package org.apache.struts.tiles.beans;

import java.io.Serializable;

public interface MenuItem extends Serializable {
  void setValue(String paramString);
  
  String getValue();
  
  void setLink(String paramString);
  
  String getLink();
  
  void setIcon(String paramString);
  
  String getIcon();
  
  void setTooltip(String paramString);
  
  String getTooltip();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/beans/MenuItem.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */