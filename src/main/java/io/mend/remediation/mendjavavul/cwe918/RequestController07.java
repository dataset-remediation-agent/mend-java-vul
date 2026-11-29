package io.mend.remediation.mendjavavul.cwe918;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URL;


@RestController
public class RequestController07 {

  public static InputStream fetchUrl(String url) throws IOException {
    return new URL(url).openStream();
  }

  @GetMapping("/RequestController07")
  public String fetch(HttpServletRequest request) throws IOException {
    String url = request.getParameter("url");
    InputStream inputStream = RequestController07.fetchUrl(url);
    return new String(inputStream.readAllBytes());
  }
}
