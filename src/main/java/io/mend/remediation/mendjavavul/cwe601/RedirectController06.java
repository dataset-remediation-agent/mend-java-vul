package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController06 {
  private final Logger logger = LoggerFactory.getLogger(RedirectController06.class);
  @GetMapping(value = "/RedirectController06")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response) {
    String localPathWithParams = request.getParameter("url");
    if (localPathWithParams == null || localPathWithParams.isEmpty()) {
      logger.error("URL is empty");
      return;
    }
    if (!localPathWithParams.startsWith("/") || localPathWithParams.startsWith("//")
        || localPathWithParams.startsWith("/\\") || localPathWithParams.contains("://")
        || localPathWithParams.matches("(?s).*[\\t\\r\\n].*")) {
      logger.error("URL is not a local path");
      return;
    }
    try {
      String path = localPathWithParams.split("\\?")[0];
      response.sendRedirect(path);
    } catch (IOException e) {
      logger.error("Error redirecting");
    }
  }
}
