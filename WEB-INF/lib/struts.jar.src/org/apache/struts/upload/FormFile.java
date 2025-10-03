package org.apache.struts.upload;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public interface FormFile {
  String getContentType();
  
  void setContentType(String paramString);
  
  int getFileSize();
  
  void setFileSize(int paramInt);
  
  String getFileName();
  
  void setFileName(String paramString);
  
  byte[] getFileData() throws FileNotFoundException, IOException;
  
  InputStream getInputStream() throws FileNotFoundException, IOException;
  
  void destroy();
}


/* Location:              /Users/vinaykumarhs/Downloads/shared/app/1.0/JPetStore.war!/WEB-INF/lib/struts.jar!/org/apache/struts/upload/FormFile.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */