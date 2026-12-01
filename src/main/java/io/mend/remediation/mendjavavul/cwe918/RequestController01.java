package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URL;
import java.net.MalformedURLException;
import java.util.Locale;
import java.util.Set;


@RestController
public class RequestController01 {
  @GetMapping("/RequestController01")
  public String fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    // The hosts this endpoint is meant to call.
    Set<String> allowedHosts = Set.of("example.com", "api.example.com");
    URL validatedUrl;
    try {
      validatedUrl = new URL(url);
    } catch (MalformedURLException e) {
      return "Invalid URL.";
    }
    String protocol = validatedUrl.getProtocol();
    if (!(protocol.equals("https") || protocol.equals("http"))
        || !allowedHosts.contains(validatedUrl.getHost().toLowerCase(Locale.ROOT))) {
      return "Invalid URL.";
    }
    InputStream inputStream = validatedUrl.openStream();
    return new String(inputStream.readAllBytes());
  }
}
