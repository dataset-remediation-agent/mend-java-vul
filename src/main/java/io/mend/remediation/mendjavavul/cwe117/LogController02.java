package io.mend.remediation.mendjavavul.cwe117;

import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController02 {
  private Logger logger = LoggerFactory.getLogger(LogController02.class);

  public void overrideLogger(Logger logger) {
    this.logger = logger;
  }
  @GetMapping(value = "/LogController02")
  public void greeting(HttpServletRequest request) {
    String name = request.getParameter("name");
    logger.info("Greeting " + String.valueOf(name).replaceAll("[^a-zA-Z0-9 _-]", ""));
  }
}
