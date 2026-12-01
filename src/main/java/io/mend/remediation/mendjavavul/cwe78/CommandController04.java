package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import java.io.IOException;
import java.util.Set;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;


@Controller
public class CommandController04 {
  private void executeCommand(String command) throws IOException {
    CommandLine cmd = CommandLine.parse(command);
    DefaultExecutor executor = new DefaultExecutor();
    executor.execute(cmd);
  }

  @PostMapping("CommandController04")
  public ResponseEntity<String> execute(HttpServletRequest request) throws IOException {
    String action = request.getParameter("action");
    Set<String> allowedCommands = Set.of("ls", "whoami", "date", "hostname");
    if (action == null || !allowedCommands.contains(action)) {
      throw new IllegalArgumentException("Unauthorized command: " + action);
    }

    executeCommand(action);
    return ResponseEntity.ok("{\"message\":\"Command executed\"}");
  }
}
