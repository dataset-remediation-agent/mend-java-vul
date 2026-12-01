package io.mend.remediation.mendjavavul.cwe117;

import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController05 {
  private Logger logger = LoggerFactory.getLogger(LogController05.class);

  public void overrideLogger(Logger logger) {
    this.logger = logger;
  }
  @GetMapping(value = "/LogController05")
  public void greeting(HttpServletRequest request) {
    String name = request.getParameter("name");
    logger.info(new StringBuilder().append("Greeting ").append(String.valueOf(name).replaceAll("[\r\n]", "_")).append("!").toString());
  }
}
