package io.mend.remediation.mendjavavul.cwe79;

import java.io.IOException;
import org.apache.commons.text.StringEscapeUtils;
import java.io.PrintWriter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EchoController12 {

  @PostMapping("/echo12")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    try {
      response.setContentType("text/html");
      String name = request.getParameter("name");
      if (name != null) {
        name = StringEscapeUtils.escapeHtml4(name);
      }
      String htmlButton = String.format("<button>%s</button>", name == null ? "" : name);
      PrintWriter out = response.getWriter();
      out.write("<br><br>Echo Server<br>");
      out.write(htmlButton);
      out.flush();
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }
    return ResponseEntity.ok("echo");
  }
}
