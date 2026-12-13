package io.mend.remediation.mendjavavul.cwe22;

import java.io.File;
import java.nio.file.LinkOption;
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
      Path name = Paths.get(filename.replace("-", "."));
      String leaf = name.toString();
      if (name.getRoot() != null || name.getNameCount() != 1
          || leaf.isEmpty() || leaf.equals(".") || leaf.equals("..")) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
      Path base = new File(BASE_DIRECTORY).toPath().toRealPath();
      // Deletion removes a symbolic link itself, not its target.
      Path target = base.resolve(name).toRealPath(LinkOption.NOFOLLOW_LINKS);
      if (!base.equals(target.getParent())) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
      boolean success = target.toFile().delete();
      if (!success) {
        return ResponseEntity.badRequest().body("Error: could not delete file.");
      }
    } catch (Exception ex) {
      return ResponseEntity.badRequest().body("Error: could not delete file.");
    }
    return ResponseEntity.ok("");
  }
}
