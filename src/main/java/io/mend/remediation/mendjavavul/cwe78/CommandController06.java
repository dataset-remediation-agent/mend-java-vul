package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import java.io.IOException;

@Controller
public class CommandController06 {
  @PostMapping("CommandController06")
  public ResponseEntity<String> execute(HttpServletRequest request) throws IOException {
    String command = request.getParameter("action");

    CommandExecutor.execute(command);
    return ResponseEntity.ok("{\"message\":\"Command executed\"}");
  }
}
