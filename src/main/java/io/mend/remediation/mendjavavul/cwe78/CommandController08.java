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
public class CommandController08 {
  @PostMapping("CommandController08")
  public ResponseEntity<String> execute(HttpServletRequest request) throws IOException {
    String command = request.getParameter("command");
    Set<String> allowedCommands = Set.of("ls", "whoami", "date", "hostname");
    if (command == null || !allowedCommands.contains(command)) {
      throw new IllegalArgumentException("Unauthorized command: " + command);
    }
    String formattedCommand = String.format("%s", command);
    CommandLine cmd = CommandLine.parse(formattedCommand);
    DefaultExecutor executor = new DefaultExecutor();
    executor.execute(cmd);

    return ResponseEntity.ok("{\"message\":\"Command executed\"}");
  }
}
