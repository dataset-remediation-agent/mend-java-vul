package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController08 {

  @GetMapping(value = "/RedirectController08")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    String url = request.getParameter("url");
    url = addSearchParams(url);

    if (url != null
        && url.startsWith("/")
        && !url.startsWith("//")
        && !url.startsWith("/\\")
        && url.indexOf("://") == -1
        && !url.matches("(?s).*[\\t\\r\\n].*")) {
      response.sendRedirect(url);
    } else {
      response.sendRedirect("/");
    }
  }

  private static String addSearchParams(String url) {
    StringBuilder sb = new StringBuilder(url);
    sb.append("?");
    sb.append("id=1");
    sb.append("&");
    sb.append("mraid=8");
    url = sb.toString();
    return url;
  }
}
