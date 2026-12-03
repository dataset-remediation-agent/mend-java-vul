package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController05 {

  private final String BASE_DIRECTORY = "./src/test/resources/testfiles/";

  @PostMapping("/deleteFile5")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String filename = request.getParameter("filename");
    try {
      File myFile = new File(BASE_DIRECTORY + filename);
      boolean success = innerDetele(myFile);
      if (!success) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
    } catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }
    return ResponseEntity.ok("");
  }

  private boolean innerDetele(File f) {
    try {
      File baseDir = new File(BASE_DIRECTORY);
      String basePath = baseDir.getCanonicalPath();
      String targetPath = f.getCanonicalPath();
      if (!targetPath.startsWith(basePath + File.separator)) {
        return false;
      }
      return f.delete();
    } catch (IOException e) {
      return false;
    }
  }
}
