package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;
import java.util.Set;
import java.io.InputStream;
import java.net.URL;


@RestController
public class RequestController04 {

  public InputStream fetchUrl(String url) throws IOException {
    // The hosts this endpoint is meant to call.
    Set<String> allowedHosts = Set.of("example.com", "api.example.com");
    URL validatedUrl = new URL(url); // MalformedURLException is an IOException
    String protocol = validatedUrl.getProtocol();
    if (!(protocol.equals("https") || protocol.equals("http"))
        || !allowedHosts.contains(validatedUrl.getHost().toLowerCase(Locale.ROOT))) {
      throw new IOException("URL not allowed: " + url);
    }
    return validatedUrl.openStream();
  }

  @GetMapping("/RequestController04")
  public String fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    InputStream inputStream = fetchUrl(url);
    return new String(inputStream.readAllBytes());
  }
}
