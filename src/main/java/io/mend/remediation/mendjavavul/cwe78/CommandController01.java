package io.mend.remediation.mendjavavul.cwe78;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import java.io.IOException;
import java.util.Set;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;

@Controller
public class CommandController01 {
  @GetMapping("CommandController01")
  public int execute(HttpServletRequest request) throws IOException {
    String action = request.getParameter("action");
    Set<String> allowedCommands = Set.of("ls", "whoami", "date", "hostname");
    if (action == null || !allowedCommands.contains(action)) {
      throw new IllegalArgumentException("Unauthorized command: " + action);
    }
    CommandLine cmd = CommandLine.parse(action);
    DefaultExecutor executor = new DefaultExecutor();
    return executor.execute(cmd);

  }
}
