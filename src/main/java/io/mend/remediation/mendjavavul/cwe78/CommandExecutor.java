package io.mend.remediation.mendjavavul.cwe78;

import java.io.IOException;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;

public class CommandExecutor {
  public static void execute(String command) throws IOException {
    CommandLine cmd = CommandLine.parse(command);
    DefaultExecutor executor = new DefaultExecutor();
    executor.execute(cmd);
  }
}
