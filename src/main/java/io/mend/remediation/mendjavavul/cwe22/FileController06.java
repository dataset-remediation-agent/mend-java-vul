package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FileController06 {

  private final String BASE_DIRECTORY = "./src/test/resources/testfiles";

  @PostMapping("/deleteFile6")
  public ResponseEntity<String> deleteFile(HttpServletRequest request) {
    String file = request.getParameter("file");
    String fileWithExtension = file + ".abc";
    boolean success = innerDelete(fileWithExtension);
    return success ? ResponseEntity.ok("") : ResponseEntity.badRequest().body("Error: could not delete file.");
  }

  private boolean innerDelete(String filename) {
    File baseDir = new File(BASE_DIRECTORY);
    File dictionaryFile = new File(baseDir, filename);
    try {
      String basePath = baseDir.getCanonicalPath() + File.separator;
      String targetPath = dictionaryFile.getCanonicalPath();
      if (!targetPath.startsWith(basePath)) {
        return false;
      }
    } catch (java.io.IOException e) {
      return false;
    }
    return dictionaryFile.delete();

  }
}
