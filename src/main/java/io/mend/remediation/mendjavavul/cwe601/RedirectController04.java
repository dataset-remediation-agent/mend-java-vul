package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController04 {
  private final Logger logger = LoggerFactory.getLogger(RedirectController04.class);
  @GetMapping(value = "/RedirectController04")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response) {
    String url = request.getParameter("url");
    if (url == null || url.isEmpty() || !url.startsWith("/") || url.startsWith("//")
        || url.startsWith("/\\") || url.contains("://") || url.matches("(?s).*[\\t\\r\\n].*")) {
      logger.error("URL is empty or not a local path");
      return;
    }
    try {
      var absoluteUrl = new URI(url + "?inabox=1&mraid=1");
      response.sendRedirect(absoluteUrl.toString());
    } catch (IOException | URISyntaxException e) {
      logger.error("Error redirecting");
    }
  }
}
