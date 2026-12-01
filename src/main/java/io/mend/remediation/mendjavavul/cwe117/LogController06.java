package io.mend.remediation.mendjavavul.cwe117;

import java.text.MessageFormat;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController06 {
  private Logger logger = LoggerFactory.getLogger(LogController06.class);

  public void overrideLogger(Logger logger) {
    this.logger = logger;
  }
  @GetMapping(value = "/LogController06")
  public void greeting(HttpServletRequest request) {
    String name = request.getParameter("name");
    logger.info(MessageFormat.format("Greeting {0}!", String.valueOf(name).replaceAll("[^a-zA-Z0-9 _-]", "")));
  }
}
