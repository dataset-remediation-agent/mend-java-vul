package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController11 {
  private final Logger logger = LoggerFactory.getLogger(RedirectController11.class);
  @GetMapping(value = "/RedirectController11")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    String query = request.getQueryString();
    if (query.contains("url")) {
      String url = request.getParameter("url");
      if (url == null || !url.startsWith("/") || url.startsWith("//") || url.startsWith("/\\")
          || url.contains("://") || url.matches("(?s).*[\t\r\n].*")) {
        logger.error("URL is empty or not a local path");
        return;
      }
      response.sendRedirect(url);
    } else {
      logger.error("URL is empty");
    }
  }
}
