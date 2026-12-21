package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import java.nio.file.Files;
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
      File canonicalBase = new File(BASE_DIRECTORY).getCanonicalFile();
      File canonicalFile = dictionaryFile.getCanonicalFile();
      if (canonicalFile.equals(canonicalBase)
          || !canonicalFile.toPath().startsWith(canonicalBase.toPath())
          || Files.isSymbolicLink(dictionaryFile.toPath())) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
      boolean success = canonicalFile.delete();
      if (!success) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
    } catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }
    return ResponseEntity.ok("");
  }
}
