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
public class CommandController05 {
  @PostMapping("CommandController05")
  public ResponseEntity<String> execute(HttpServletRequest request) throws IOException {
    String command = request.getParameter("command");

    if (command != null && !command.isEmpty()) {
    Set<String> allowedCommands = Set.of("ls", "whoami", "date", "hostname");
    if (!allowedCommands.contains(command)) {
      throw new IllegalArgumentException("Unauthorized command: " + command);
    }
      CommandLine cmd = CommandLine.parse(command);
      DefaultExecutor executor = new DefaultExecutor();
      executor.execute(cmd);
    }

    return ResponseEntity.ok("{\"message\":\"Command executed\"}");
  }
}
