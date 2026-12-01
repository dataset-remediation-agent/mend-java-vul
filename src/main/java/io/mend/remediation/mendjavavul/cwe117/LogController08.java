package io.mend.remediation.mendjavavul.cwe117;

import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController08 {
  private Logger logger = LoggerFactory.getLogger(LogController08.class);
  private Map<String, Integer> nameToAge = Map.of("Alice", 25, "Bob", 30, "Charlie", 35);

  public void overrideLogger(Logger logger) {
    this.logger = logger;
  }

  @GetMapping(value = "/LogController08")
  public int getAge(HttpServletRequest request) {
    String name = request.getParameter("name");
    return getAgeInner(name);
  }

  private int getAgeInner(String name) {
    if (nameToAge.containsKey(name)) {
      return nameToAge.get(name);
    } else {
      logger.error("Name not found: {}", String.valueOf(name).replaceAll("[^a-zA-Z0-9 _-]", ""));
      return -1;
    }
  }
}
