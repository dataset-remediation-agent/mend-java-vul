package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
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
    InputStream inputStream = new URL(targetUrl).openStream();
    return new String(inputStream.readAllBytes());
  }
}
