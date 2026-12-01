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
public class EchoController07 {

  @PostMapping("/echo07")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    String name = request.getParameter("name");
    try {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();
      out.write("<br><br>Echo Server<br>");
      if (name != null && !name.isEmpty()) {
        String encodedName = Encode.forHtml(name);
        out.write("<button value=\"" + encodedName + "\">My Button</button>");
      } else {
        out.write("<button value=MyButton>My Button</button>");
      }
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }
    return ResponseEntity.ok("echo");
  }
}
