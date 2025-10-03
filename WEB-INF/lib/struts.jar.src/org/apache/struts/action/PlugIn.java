package org.apache.struts.action;

import javax.servlet.ServletException;
import org.apache.struts.config.ModuleConfig;

public interface PlugIn {
  void destroy();
  
  void init(ActionServlet paramActionServlet, ModuleConfig paramModuleConfig) throws ServletException;
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/action/PlugIn.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */