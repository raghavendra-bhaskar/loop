package org.apache.struts.tiles;

import java.io.Serializable;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.ServletRequest;

public interface ComponentDefinitionsFactory extends Serializable {
  ComponentDefinition getDefinition(String paramString, ServletRequest paramServletRequest, ServletContext paramServletContext) throws NoSuchDefinitionException, DefinitionsFactoryException;
  
  void initFactory(ServletContext paramServletContext, Map paramMap) throws DefinitionsFactoryException;
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/tiles/ComponentDefinitionsFactory.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */