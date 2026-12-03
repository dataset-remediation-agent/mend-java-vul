package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController07 {


  @PostMapping("/deleteFile7")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String filename = request.getParameter("filename");
    try {
      File baseDir = new File(System.getProperty("java.io.tmpdir"));
      File dictionaryFile = new File(baseDir, filename);
      String baseCanonical = baseDir.getCanonicalPath();
      String fileCanonical = dictionaryFile.getCanonicalPath();
      if (!fileCanonical.startsWith(baseCanonical + File.separator)) {
        return ResponseEntity.badRequest().body("Error: invalid filename.");
      }
      boolean success = dictionaryFile.delete();
      if (!success) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
    } catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }
    return ResponseEntity.ok("");
  }
}
