package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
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
      String decodedFilename = filename.replace("-", ".");
      Path name = Paths.get(decodedFilename).getFileName();
      if (name == null || !decodedFilename.equals(name.toString()) || decodedFilename.isEmpty()
          || ".".equals(decodedFilename) || "..".equals(decodedFilename)) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
      Path base = Paths.get(BASE_DIRECTORY).toRealPath();
      Path target = base.resolve(name).normalize();
      if (!base.equals(target.getParent())) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
      // Delete the entry itself without following a symbolic link at the final component.
      File dictionaryFile = target.toFile();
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
