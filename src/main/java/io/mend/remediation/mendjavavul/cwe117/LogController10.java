package io.mend.remediation.mendjavavul.cwe117;

import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController10 {
  private Logger logger = LoggerFactory.getLogger(LogController10.class);
  private Map<String, Integer> nameToAge = Map.of("Alice", 25, "Bob", 30, "Charlie", 35);
  private Map<Integer, String> errorCodes = Map.of(1, "Name not found");

  public void overrideLogger(Logger logger) {
    this.logger = logger;
  }

  @GetMapping(value = "/LogController10")
  public int getAge(HttpServletRequest request) {
    String name = request.getParameter("name");
    if (nameToAge.containsKey(name)) {
      return nameToAge.get(name);
    } else {
      String errorMessage = errorCodes.get(1) + " " + name;
      String safeErrorMessage = errorMessage.replaceAll("[\r\n]", "_");
      logger.error(safeErrorMessage);
      return -1;
    }
  }
}
