package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import org.apache.commons.exec.CommandLine;
import java.util.Set;
import org.apache.commons.exec.DefaultExecutor;

@Controller
public class CommandController09 {
  @PostMapping("CommandController09")
  public ResponseEntity<String> execute(HttpServletRequest request) {
    try {
      String command = request.getParameter("command");

      if (command != null && !command.isEmpty()) {
        Set<String> allowedCommands = Set.of("ls", "whoami", "date", "hostname");
        if (!allowedCommands.contains(command)) {
          return ResponseEntity
              .status(HttpStatus.BAD_REQUEST)
              .body("{\"error\":\"Unauthorized command\"}");
        }
        CommandLine cmd = CommandLine.parse(command);
        DefaultExecutor executor = new DefaultExecutor();
        executor.execute(cmd);
      } else {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body("{\"error\":\"No command specified\"}");
      }
    } catch (Exception e) {
      return ResponseEntity
          .status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body("{\"error\":\"An error occurred: " + e.getMessage() + "\"}");
    }

    return ResponseEntity.ok("{\"message\":\"Command executed\"}");
  }
}
