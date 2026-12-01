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
public class EchoController04 {

  @PostMapping("/echo04")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    String name = request.getParameter("name");

    try {
      response.setContentType("text/html");
      String escapedName = StringEscapeUtils.escapeHtml4(name);
      StringBuilder sb = new StringBuilder("<br><br>Echo Server<br>")
          .append("<button value=")
          .append(escapedName)
          .append(">My Button</button>");
      PrintWriter out = response.getWriter();
      out.write(sb.toString());
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }

    return ResponseEntity.ok("echo");
  }
}
