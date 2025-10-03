package org.apache.struts.config;

import java.util.Iterator;
import java.util.Locale;
import javax.sql.DataSource;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionFormBean;
import org.apache.struts.action.ActionFormBeans;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionForwards;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMappings;
import org.apache.struts.action.ActionMessages;
import org.apache.struts.upload.MultipartRequestWrapper;
import org.apache.struts.util.MessageResources;

public interface ConfigHelperInterface {
  DataSource getDataSource();
  
  ActionMessages getActionMessages();
  
  ActionFormBeans getActionFormBeans();
  
  ActionForwards getActionForwards();
  
  ActionMappings getActionMappings();
  
  MessageResources getMessageResources();
  
  String getServletMapping();
  
  Locale getLocale();
  
  String getToken();
  
  ActionErrors getActionErrors();
  
  Throwable getException();
  
  MultipartRequestWrapper getMultipartRequestWrapper();
  
  ActionMapping getMapping();
  
  boolean isMessage(String paramString);
  
  ActionForm getActionForm();
  
  ActionFormBean getFormBean(String paramString);
  
  ActionForward getActionForward(String paramString);
  
  ActionMapping getActionMapping(String paramString);
  
  String getActionMappingName(String paramString);
  
  String getActionMappingURL(String paramString);
  
  String getEncodeURL(String paramString);
  
  String getOrigRef();
  
  String getBaseRef();
  
  String getLink(String paramString);
  
  String getMessage(String paramString);
  
  String getMessage(String paramString, Object[] paramArrayOfObject);
  
  String getAction(String paramString);
  
  int getErrorSize();
  
  boolean getErrorsEmpty();
  
  Iterator getErrors();
  
  String getErrorOutput();
  
  int getErrorSize(String paramString);
  
  String getErrorOutput(String paramString);
  
  Iterator getErrors(String paramString);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/config/ConfigHelperInterface.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */