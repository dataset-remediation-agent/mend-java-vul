package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.MalformedURLException;
import java.util.Locale;
import java.util.Set;
import java.net.URL;


@RestController
public class RequestController08 {

  public static String getUrl(String url) {

    // if url is null or empty, return localhost
    if (url == null || url.isEmpty()) {
      return "http://localhost";
    }
    return url;
  }

  @GetMapping("/RequestController08")
  public String fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    String targetUrl = RequestController08.getUrl(url);
    // The hosts this endpoint is meant to call.
    Set<String> allowedHosts = Set.of("localhost");
    URL validatedUrl;
    try {
      validatedUrl = new URL(targetUrl);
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
