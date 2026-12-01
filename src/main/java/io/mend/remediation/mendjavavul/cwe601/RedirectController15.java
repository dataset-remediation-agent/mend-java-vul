package io.mend.remediation.mendjavavul.cwe601;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController15 {
  private final Logger logger = LoggerFactory.getLogger(RedirectController15.class);
  @GetMapping(value = "/RedirectController15")
  public void addToCart(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    String itemId = request.getParameter("itemId");
    int quantity = Integer.parseInt(request.getParameter("quantity"));
    String redirectUrl = request.getParameter("redirectUrl");
    boolean isAdded = addItemToCart(itemId, quantity);
    response.setStatus(HttpServletResponse.SC_MOVED_TEMPORARILY);
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setHeader("Expires", "0");
    if (isAdded) {
      if (redirectUrl == null || !redirectUrl.startsWith("/") || redirectUrl.startsWith("//")
          || redirectUrl.startsWith("/\\") || redirectUrl.contains("://")
          || redirectUrl.matches("(?s).*[\\t\\r\\n].*")) {
        redirectUrl = "/";
      }
      response.sendRedirect(redirectUrl);
    } else {
      // Redirect to an error page or cart page with error message
      logger.error("Error adding item to cart");
      response.sendRedirect("/cart?error=true");
    }
  }

  private boolean addItemToCart(String itemId, int quantity) {
    // Dummy logic for demonstration
    return quantity > 0 && itemId != null && !itemId.isEmpty();
  }
}
