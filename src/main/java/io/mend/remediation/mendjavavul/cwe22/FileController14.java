package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.apache.commons.lang3.StringUtils;

@Controller
public class FileController14 extends HttpServlet {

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

  @PostMapping("/deleteFile14")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {

    String filename = request.getParameter("filename");

    if (StringUtils.isBlank(filename)) {
      return ResponseEntity.badRequest().body("Error: filename is empty.");
    } else {
      filename = filename + ".pdf";
    }
    String appPath = getServletContext().getRealPath("");

    File dictionaryFile = getDictionaryFile(filename, appPath);
    try {
      File baseDir = new File(appPath + File.separator + "pdf");
      File canonicalBaseDir = baseDir.getCanonicalFile();
      File canonicalTargetFile = dictionaryFile.getCanonicalFile();
      if (!canonicalTargetFile.getPath().startsWith(canonicalBaseDir.getPath() + File.separator)) {
        return ResponseEntity.badRequest().body("Error: invalid filename.");
      }
      Files.delete(canonicalTargetFile.toPath());
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }

    return ResponseEntity.ok("");
  }

  private static File getDictionaryFile(String filename, String appPath) {
    return new File(appPath + File.separator + "pdf" + File.separator + filename);
  }
}
