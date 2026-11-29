package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URL;


@RestController
public class RequestController05 {
  @GetMapping("/RequestController05")
  public ResponseEntity<String> fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    try {
      InputStream inputStream = new URL(url).openStream();
      String response = new String(inputStream.readAllBytes());
      return ResponseEntity.ok(response);
    } catch (IOException e) {
      return ResponseEntity.status(500).body("{\"error\":\"Request failed\", \"details\":\"" + e.getMessage() + "\"}");
    }
  }
}
