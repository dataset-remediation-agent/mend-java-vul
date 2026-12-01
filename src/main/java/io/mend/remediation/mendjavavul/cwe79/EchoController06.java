package io.mend.remediation.mendjavavul.cwe79;

import org.owasp.encoder.Encode;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EchoController06 {

  @PostMapping("/echo06")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    String name = request.getParameter("name");
    String id = request.getParameter("id");
    String encodedId = Encode.forHtml(id);
    String nameAndId = Encode.forHtml(name) + "-" + encodedId;
    try {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();
      out.write("<br><br>Echo Server<br>");
      out.write("<button value=\"" + nameAndId + "\">My Button</button>");
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }
    return ResponseEntity.ok("echo");
  }
}
