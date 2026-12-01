package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController05 {

  @GetMapping(value = "/RedirectController05")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    String url = request.getParameter("url") + "?inabox=1&mraid=1";
    if (url == null || !url.startsWith("/") || url.startsWith("//") || url.startsWith("/\\") || url.contains("://")
        || url.matches("(?s).*[\\t\\r\\n].*")) {
      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "URL is not a local path");
      return;
    }
    response.sendRedirect(url);
  }
}
