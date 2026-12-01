package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController01 {

  private final Logger logger = LoggerFactory.getLogger(RedirectController01.class);
  @GetMapping(value = "/RedirectController01")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response) {
    String url = request.getParameter("url");
    if (url == null || url.isEmpty()) {
      logger.error("URL is empty");
      return;
    }
    if (!url.startsWith("/") || url.startsWith("//") || url.startsWith("/\\") || url.contains("://")
        || url.matches("(?s).*[\\t\\r\\n].*")) {
      logger.error("URL is not a local path");
      return;
    }
    try {
      response.sendRedirect(url);
    } catch (IOException e) {
      logger.error("Error redirecting");
    }
  }
}
