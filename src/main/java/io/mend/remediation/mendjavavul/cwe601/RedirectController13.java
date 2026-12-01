package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController13 {
  @GetMapping("/login")
  public void login(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    String username = request.getParameter("username");
    String password = request.getParameter("password");
    String redirectUrl = request.getParameter("redirectUrl");
    boolean isAuthenticated = authenticate(username, password);

    if (isAuthenticated) {
      if (redirectUrl != null
          && redirectUrl.startsWith("/")
          && !redirectUrl.startsWith("//")
          && !redirectUrl.startsWith("/\\")
          && !redirectUrl.contains("://")
          && !redirectUrl.matches("(?s).*[\\t\\r\\n].*")) {
        response.sendRedirect(redirectUrl);
      } else {
        response.sendRedirect("/");
      }
    } else {
      // Redirect to login page with error message
      response.sendRedirect("/login?error=true");
    }
  }

  private boolean authenticate(String username, String password) {
    // Dummy authentication logic for demonstration
    return "admin".equals(username) && "password".equals(password);
  }
}
