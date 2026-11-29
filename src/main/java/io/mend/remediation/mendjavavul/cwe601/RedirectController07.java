package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController07 {

  @GetMapping(value = "/RedirectController07")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    String url = request.getParameter("url");
    StringBuilder sb = new StringBuilder(url);
    sb.append("?");
    sb.append("id=1");
    sb.append("&");
    sb.append("mraid=8");
    response.sendRedirect(sb.toString());
  }
}
