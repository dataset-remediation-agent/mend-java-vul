package io.mend.remediation.mendjavavul.cwe117;

import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class LogController01 {

  private Logger logger = LoggerFactory.getLogger(LogController01.class);

  public void overrideLogger(Logger logger) {
    this.logger = logger;
  }
  @GetMapping(value = "/LogController01")
  public void greeting(HttpServletRequest request) {
    String name = request.getParameter("name");
    logger.info(String.valueOf(name).replaceAll("[^a-zA-Z0-9 _-]", ""));
  }
}
