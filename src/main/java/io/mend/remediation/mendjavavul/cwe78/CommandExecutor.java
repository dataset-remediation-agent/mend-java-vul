package io.mend.remediation.mendjavavul.cwe78;

import java.io.IOException;
import java.util.Set;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;

public class CommandExecutor {
  public static void execute(String command) throws IOException {
    // Define allowed commands that this executor can run.
    Set<String> allowedCommands = Set.of("ls", "whoami", "date", "hostname");
    if (command == null || !allowedCommands.contains(command)) {
      throw new IllegalArgumentException("Unauthorized command: " + command);
    }
    CommandLine cmd = CommandLine.parse(command);
    DefaultExecutor executor = new DefaultExecutor();
    executor.execute(cmd);
  }
}
