package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController02 {

  @GetMapping(value = "/RedirectController02")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    String url = request.getParameter("url");
    response.sendRedirect(url);
  }
}
