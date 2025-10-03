package org.apache.struts.tiles;

import java.io.Serializable;
import javax.servlet.ServletContext;
import javax.servlet.ServletRequest;

public interface DefinitionsFactory extends Serializable {
  ComponentDefinition getDefinition(String paramString, ServletRequest paramServletRequest, ServletContext paramServletContext) throws NoSuchDefinitionException, DefinitionsFactoryException;
  
  void init(DefinitionsFactoryConfig paramDefinitionsFactoryConfig, ServletContext paramServletContext) throws DefinitionsFactoryException;
  
  void destroy();
  
  void setConfig(DefinitionsFactoryConfig paramDefinitionsFactoryConfig, ServletContext paramServletContext) throws DefinitionsFactoryException;
  
  DefinitionsFactoryConfig getConfig();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/DefinitionsFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */