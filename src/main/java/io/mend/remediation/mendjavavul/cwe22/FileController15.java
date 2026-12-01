package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import java.nio.file.Files;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController15 {


  @PostMapping("/deleteFile15")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String filename = request.getParameter("filename");
    try {
      String tmpdir = System.getProperty("java.io.tmpdir");
      File baseDir = new File(tmpdir);
      File dictionaryFile = new File(baseDir, filename);
      String baseCanonical = baseDir.getCanonicalPath();
      String targetCanonical = dictionaryFile.getCanonicalPath();
      if (!targetCanonical.startsWith(baseCanonical + File.separator)) {
        return ResponseEntity.badRequest().body("Error: invalid filename.");
      }
      Files.delete(dictionaryFile.toPath());
    } catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }
    return ResponseEntity.ok("");
  }
}
