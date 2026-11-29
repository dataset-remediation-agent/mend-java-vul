package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URL;


@RestController
public class RequestController10 {
  @GetMapping("/RequestController10")
  public ResponseEntity<String> fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    if (url != null && !url.isEmpty()) {
      String response;
      try (InputStream inputStream = new URL(url).openStream()) {
        response = new String(inputStream.readAllBytes());
      }
      return ResponseEntity.ok(response);
    }
    return ResponseEntity.badRequest().body("No URL provided");
  }
}
