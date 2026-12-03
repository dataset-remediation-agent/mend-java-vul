package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController02 {

  private final String BASE_DIRECTORY = "./src/test/resources/testfiles";

  @PostMapping("/deleteFile2")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String path = request.getParameter("path");
    try {
      if (path == null || path.isEmpty() || ".".equals(path) || "..".equals(path)) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
      File baseDir = new File(BASE_DIRECTORY + "/abc");
      File dictionaryFile = new File(baseDir, path);
      String baseCanonical = baseDir.getCanonicalPath();
      String targetCanonical = dictionaryFile.getCanonicalPath();
      if (!targetCanonical.startsWith(baseCanonical + File.separator)) {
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
