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
public class EchoController02 {

  @PostMapping("/echo02")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    String name = request.getParameter("name");
    try {
      response.setContentType("text/html");
      setContent(response, name);
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }
    return ResponseEntity.ok("echo");
  }

  private static void setContent(HttpServletResponse response, String name) throws IOException {
    PrintWriter out = response.getWriter();
    out.write("<br><br>Echo Server<br>");
    String encodedName = Encode.forHtmlAttribute(name);
    out.write("<button value=" + encodedName + ">My Button</button>");
  }
}
