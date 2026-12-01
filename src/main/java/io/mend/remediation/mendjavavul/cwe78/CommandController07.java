package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import java.io.IOException;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;


@Controller
public class CommandController07 {
  private String getCommand(HttpServletRequest request) {
    return request.getParameter("command");
  }

  @PostMapping("CommandController07")
  public ResponseEntity<String> execute(HttpServletRequest request) throws IOException {
    String command = getCommand(request);

    CommandLine cmd = new CommandLine("sh");
    cmd.addArgument("-c", false);
    cmd.addArgument(command, false);
    DefaultExecutor executor = new DefaultExecutor();
    executor.execute(cmd);

    return ResponseEntity.ok("{\"message\":\"Command executed\"}");
  }
}
