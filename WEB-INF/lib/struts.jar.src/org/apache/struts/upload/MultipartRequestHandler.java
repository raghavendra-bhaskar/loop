package org.apache.struts.upload;

import java.util.Hashtable;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionServlet;

public interface MultipartRequestHandler {
  public static final String ATTRIBUTE_MAX_LENGTH_EXCEEDED = "org.apache.struts.upload.MaxLengthExceeded";
  
  void setServlet(ActionServlet paramActionServlet);
  
  void setMapping(ActionMapping paramActionMapping);
  
  ActionServlet getServlet();
  
  ActionMapping getMapping();
  
  void handleRequest(HttpServletRequest paramHttpServletRequest) throws ServletException;
  
  Hashtable getTextElements();
  
  Hashtable getFileElements();
  
  Hashtable getAllElements();
  
  void rollback();
  
  void finish();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/MultipartRequestHandler.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */