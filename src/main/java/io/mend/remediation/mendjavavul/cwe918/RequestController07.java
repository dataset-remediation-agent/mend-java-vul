package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URL;

import java.util.Locale;
import java.util.Set;

@RestController
public class RequestController07 {

  public static InputStream fetchUrl(String url) throws IOException {
    // The hosts this endpoint is meant to call.
    Set<String> allowedHosts = Set.of("example.com", "api.example.com");
    URL validatedUrl = new URL(url); // MalformedURLException is an IOException
    String protocol = validatedUrl.getProtocol();
    if (!("https".equals(protocol) || "http".equals(protocol))
        || !allowedHosts.contains(validatedUrl.getHost().toLowerCase(Locale.ROOT))) {
      throw new IOException("URL not allowed: " + url);
    }
    return validatedUrl.openStream();
  }

  @GetMapping("/RequestController07")
  public String fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    InputStream inputStream = RequestController07.fetchUrl(url);
    return new String(inputStream.readAllBytes());
  }
}
