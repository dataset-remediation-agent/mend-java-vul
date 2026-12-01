package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import java.io.IOException;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.apache.commons.lang3.StringUtils;
@Controller
public class FileController11 extends HttpServlet {

  private ServletContext servletContext;

  public void setServletContext(ServletContext servletContext) {
    this.servletContext = servletContext;
  }

  @Override
  public ServletContext getServletContext() {
    if (servletContext != null) {
      return servletContext;
    }
    return super.getServletContext();
  }

  @PostMapping("/deleteFile11")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {

    String filename = request.getParameter("filename");

    if (StringUtils.isBlank(filename)) {
      return ResponseEntity.badRequest().body("Error: filename is empty.");
    } else {
      filename = filename + ".pdf";
    }
    String appPath = getServletContext().getRealPath("");

    try {

      File dictionaryFile = new File(appPath + File.separator + "pdf" + File.separator + filename);
      try {
        String basePath = new File(appPath, "pdf").getCanonicalPath() + File.separator;
        if (!dictionaryFile.getCanonicalPath().startsWith(basePath)) {
          return ResponseEntity.badRequest().body("Error: Attempt to delete file outside of the base directory.");
        }
      } catch (IOException e) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
      boolean success = dictionaryFile.delete();
      if (!success) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
    }
    catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }

    return ResponseEntity.ok("");
  }
}
