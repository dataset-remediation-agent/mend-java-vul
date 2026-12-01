package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController10 {

  private final String BASE_DIRECTORY = "./src/test/resources/testfiles";

  @PostMapping("/deleteFile10")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String filename = request.getParameter("filename");
    try {
      File dictionaryFile = getDictionaryFile(filename);
      boolean success = dictionaryFile.delete();
      if (!success) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
    } catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }
    return ResponseEntity.ok("");
  }

  private File getDictionaryFile(String filename) throws java.io.IOException {
    File baseDir = new File(BASE_DIRECTORY);
    File targetFile = new File(baseDir, filename);
    String baseCanonical = baseDir.getCanonicalPath();
    String targetCanonical = targetFile.getCanonicalPath();
    if (!targetCanonical.startsWith(baseCanonical + File.separator)) {
      throw new java.io.IOException("Invalid file path");
    }
    return targetFile;
  }
}
