package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController04 {

  private final String BASE_DIRECTORY = "./src/test/resources/testfiles";

  @PostMapping("/deleteFile4")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String filename = request.getParameter("filename");
    try {
      String fullPath = createPath(BASE_DIRECTORY, filename);
      File file = new File(fullPath);
      String canonicalBase = new File(BASE_DIRECTORY).getCanonicalPath();
      String canonicalPath = file.getCanonicalPath();
      if (!canonicalPath.startsWith(canonicalBase + File.separator)) {
        return ResponseEntity.badRequest().body("Error: invalid file path.");
      }
      boolean success = file.delete();
      if (!success) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
    } catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }
    return ResponseEntity.ok("");
  }

  public String createPath(String base, String filename) {
    return base + File.separator + filename;
  }
}

