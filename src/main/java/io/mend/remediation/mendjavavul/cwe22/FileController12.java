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
public class FileController12 extends HttpServlet {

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

  @PostMapping("/deleteFile12")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {

    String filename = request.getParameter("filename");

    if (StringUtils.isBlank(filename)) {
      return ResponseEntity.badRequest().body("Error: filename is empty.");
    } else {
      filename = filename + ".pdf";
    }
    String appPath = getServletContext().getRealPath("");
    File baseDir = new File(appPath + File.separator + "pdf");
    File dictionaryFile = new File(baseDir, filename);
    try {
      String baseCanonicalPath = baseDir.getCanonicalPath();
      String fileCanonicalPath = dictionaryFile.getCanonicalPath();
      if (!fileCanonicalPath.startsWith(baseCanonicalPath + File.separator)) {
        return ResponseEntity.badRequest().body("Error: invalid filename.");
      }
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: could not process filename.");
    }
    boolean success = dictionaryFile.delete();
    if (!success) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }

    return ResponseEntity.ok("");
  }
}
