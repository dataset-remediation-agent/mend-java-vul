package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;

@Controller
public class CommandController03 {
  @PostMapping("CommandController03")
  public ResponseEntity<String> execute(HttpServletRequest request) {
    String action = request.getParameter("action");

    try {
      CommandLine cmd = new CommandLine("/bin/sh");
      cmd.addArgument("-c", false);
      cmd.addArgument(action, false);

      DefaultExecutor executor = new DefaultExecutor();
      executor.execute(cmd);

      return ResponseEntity.ok("{\"message\":\"Command executed\"}");
    } catch (Exception e) {
      return ResponseEntity
          .status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body("{\"error\":\"" + e.getMessage() + "\"}");
    }
  }
}
