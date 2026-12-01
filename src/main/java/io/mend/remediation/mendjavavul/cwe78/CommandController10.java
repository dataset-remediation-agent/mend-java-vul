package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;


@Controller
public class CommandController10 {
  @PostMapping("CommandController10")
  public ResponseEntity<String> execute(HttpServletRequest request) {
    String command = request.getParameter("command");

    if (command != null && !command.isEmpty()) {
      try {
        CommandLine cmd = new CommandLine("sh");
        cmd.addArgument("-c", false);
        cmd.addArgument(command, false);
        DefaultExecutor executor = new DefaultExecutor();
        executor.execute(cmd);

        return ResponseEntity.ok("{\"message\":\"Command executed\"}");
      } catch (Exception e) {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("{\"error\":\"An error occurred: " + e.getMessage() + "\"}");
      }
    } else {
      return ResponseEntity
          .status(HttpStatus.BAD_REQUEST)
          .body("{\"error\":\"No command specified\"}");
    }
  }
}
