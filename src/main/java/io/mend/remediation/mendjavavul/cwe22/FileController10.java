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
      String basePath = new File(BASE_DIRECTORY).getCanonicalPath() + File.separator;
      if (!dictionaryFile.getCanonicalPath().startsWith(basePath)) {
        return ResponseEntity.badRequest().body("Error: Attempt to delete file outside of the base directory.");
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

  private File getDictionaryFile(String filename) {
    return new File(BASE_DIRECTORY, filename);
  }
}
