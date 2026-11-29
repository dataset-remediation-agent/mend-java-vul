package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URL;


@RestController
public class RequestController02 {

  public String getUrl(String url) {

    if (url == null || url.isEmpty()) {
      return null;
    }
    return url;
  }

  @GetMapping("/RequestController02")
  public String fetch(HttpServletRequest request) throws IOException {
    String targetUrl = getUrl(request.getParameter("url"));
    InputStream inputStream = new URL(targetUrl).openStream();
    return new String(inputStream.readAllBytes());
  }
}
