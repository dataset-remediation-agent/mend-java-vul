package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController10 {

  private final Logger logger = LoggerFactory.getLogger(RedirectController10.class);
  @GetMapping(value = "/RedirectController10")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response) {
    String url = request.getParameter("url");
    boolean sale = Boolean.parseBoolean(request.getParameter("sale"));
    if (url == null || url.isEmpty()) {
      logger.error("URL is empty");
      return;
    }
    try {
      innerRedirect(response, url, sale);
    } catch (IOException e) {
      logger.error("Error redirecting");
    }
  }

  private static void innerRedirect(HttpServletResponse response, String url, boolean sale)
      throws IOException {
    if (sale) {
      response.sendRedirect("https://www.example.com/sale");
    } else {
      if (!url.startsWith("/") || url.startsWith("//") || url.startsWith("/\\")
          || url.contains("://") || url.matches("(?s).*[\\t\\r\\n].*")) {
        response.sendRedirect("/");
        return;
      }
      response.sendRedirect(url);
    }
  }
}
