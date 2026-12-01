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
public class EchoController03 {

  @PostMapping("/echo03")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    String name = request.getParameter("name");

    try {
      response.setContentType("text/html");
      StringBuilder sb = new StringBuilder();
      sb.append("<br><br>Echo Server<br>");
      sb.append("<button value=\"");
      sb.append(StringEscapeUtils.escapeHtml4(name));
      sb.append("\">My Button</button>");
      PrintWriter out = response.getWriter();
      out.write(sb.toString());
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }

    return ResponseEntity.ok("echo");
  }
}
