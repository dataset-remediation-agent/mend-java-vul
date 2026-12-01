package io.mend.remediation.mendjavavul.cwe79;

import java.io.IOException;
import org.owasp.encoder.Encode;
import java.io.PrintWriter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EchoController13 {

  @PostMapping("/echo13")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    try {
      response.setContentType("text/html");
      String htmlButton = String.format("<button>%s</button>", Encode.forHtml(request.getParameter("name").toUpperCase()));
      PrintWriter out = response.getWriter();
      out.write("<br><br>Echo Server<br>");
      out.write(htmlButton);
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }
    return ResponseEntity.ok("echo");
  }
}
