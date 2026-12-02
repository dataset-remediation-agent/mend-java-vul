package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController08 {

  private final String BASE_DIRECTORY = "./src/test/resources/testfiles";

  @PostMapping("/deleteFile8")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String filename = getFilename(request);
    try {
      File baseDir = new File(BASE_DIRECTORY);
      File dictionaryFile = new File(baseDir, filename);
      String baseCanonicalPath = baseDir.getCanonicalPath();
      String fileCanonicalPath = dictionaryFile.getCanonicalPath();
      if (!fileCanonicalPath.startsWith(baseCanonicalPath + File.separator)) {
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

  private static String getFilename(HttpServletRequest request) {
    String filename = request.getParameter("filename");
    return filename;
  }
}
