package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.util.Locale;
import java.util.Set;
import java.net.URL;


@RestController
public class RequestController09 {

  public static String getUrl(String url) {

    // if url is null or empty, return localhost
    if (url == null || url.isEmpty()) {
      return "http://localhost";
    }
    return url;
  }

  public static InputStream fetchUrl(String url) throws IOException {
    // The hosts this endpoint is meant to call.
    Set<String> allowedHosts = Set.of("localhost");
    URL validatedUrl = new URL(url); // MalformedURLException is an IOException
    String protocol = validatedUrl.getProtocol();
    if (!(protocol.equals("https") || protocol.equals("http"))
        || !allowedHosts.contains(validatedUrl.getHost().toLowerCase(Locale.ROOT))) {
      throw new IOException("URL not allowed: " + url);
    }
    return validatedUrl.openStream();
  }

  @GetMapping("/RequestController09")
  public String fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    String targetUrl = getUrl(url);
    InputStream inputStream = fetchUrl(targetUrl);
    return new String(inputStream.readAllBytes());
  }
}
