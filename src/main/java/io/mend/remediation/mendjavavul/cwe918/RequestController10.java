package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.MalformedURLException;
import java.util.Locale;
import java.util.Set;
import java.io.InputStream;
import java.net.URL;


@RestController
public class RequestController10 {
  @GetMapping("/RequestController10")
  public ResponseEntity<String> fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    if (url != null && !url.isEmpty()) {
      // The hosts this endpoint is meant to call.
      Set<String> allowedHosts = Set.of("example.com", "api.example.com");
      URL validatedUrl;
      try {
        validatedUrl = new URL(url);
      } catch (MalformedURLException e) {
        return ResponseEntity.badRequest().body("Invalid URL provided");
      }
      String protocol = validatedUrl.getProtocol();
      if (!("https".equals(protocol) || "http".equals(protocol))
          || !allowedHosts.contains(validatedUrl.getHost().toLowerCase(Locale.ROOT))) {
        return ResponseEntity.badRequest().body("Invalid URL provided");
      }
      String response;
      try (InputStream inputStream = validatedUrl.openStream()) {
        response = new String(inputStream.readAllBytes());
      }
      return ResponseEntity.ok(response);
    }
    return ResponseEntity.badRequest().body("No URL provided");
  }
}
