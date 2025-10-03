package com.ibatis.sqlmap.engine.builder.xml;

import java.io.Reader;
import java.io.Writer;

public interface XmlConverter {
  Reader convertXml(Reader paramReader);
  
  void convertXml(Reader paramReader, Writer paramWriter);
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/ibatis-sqlmap-2.jar!/com/ibatis/sqlmap/engine/builder/xml/XmlConverter.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */