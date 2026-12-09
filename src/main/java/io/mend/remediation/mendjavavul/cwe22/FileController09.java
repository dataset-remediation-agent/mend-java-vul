package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController09 {

  private final String BASE_DIRECTORY = "./src/test/resources/testfiles";

  @PostMapping("/deleteFile9")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String filename = request.getParameter("filename");
    try {
      File dictionaryFile = new File(BASE_DIRECTORY, filename.replace("-", "."));
      File baseDir = new File(BASE_DIRECTORY);
      String canonicalBase = baseDir.getCanonicalPath();
      String canonicalTarget = dictionaryFile.getCanonicalPath();
      if (!canonicalTarget.startsWith(canonicalBase + File.separator)) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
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
