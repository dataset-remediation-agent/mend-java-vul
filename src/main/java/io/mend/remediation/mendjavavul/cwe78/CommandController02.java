package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import java.io.IOException;
import org.apache.commons.exec.CommandLine;
import java.util.Set;
import org.apache.commons.exec.DefaultExecutor;

@Controller
public class CommandController02 {
  @PostMapping("CommandController02")
  public ResponseEntity<String> execute(HttpServletRequest request) throws IOException {
    String action = request.getParameter("action");

    if (action != null && !action.isEmpty()) {
      // Only allow a fixed set of safe commands to be executed.
      Set<String> allowedCommands = Set.of("ls", "whoami", "date", "hostname");
      if (!allowedCommands.contains(action)) {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body("{\"error\":\"Unauthorized command\"}");
      }
      CommandLine cmd = CommandLine.parse(action);
      DefaultExecutor executor = new DefaultExecutor();
      int result = executor.execute(cmd);
      if (result != 0) {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("{\"error\":\"Command execution failed\"}");
      }
      return ResponseEntity.ok("{\"message\":\"Command executed\"}");
    } else {
      return ResponseEntity
          .status(HttpStatus.BAD_REQUEST)
          .body("{\"error\":\"No command specified\"}");
    }
  }
}
