package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController12 {
  private final Logger logger = LoggerFactory.getLogger(RedirectController12.class);
  @GetMapping(value = "/RedirectController12")
  public void sendRedirect(HttpServletRequest request, HttpServletResponse response) {
    String query = request.getQueryString();
    if (query.contains("fwd"))
    {
      String fwd = request.getParameter("fwd");
      try
      {
        request.getRequestDispatcher(fwd).forward(request, response);
      }
      catch (ServletException | IOException e)
      {
        logger.error("Error forwarding");
      }
    }
  }
}
