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
public class EchoController09 {

  @PostMapping("/echo09")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    Person person = new Person(request.getParameter("firstname"), request.getParameter("lastname"));
    try {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();
      out.write("<br><br>Echo Server<br>");
      out.write("<button>" + StringEscapeUtils.escapeHtml4(person.firstname) + "</button>");
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }
    return ResponseEntity.ok("echo");
  }

  record Person(String firstname, String lastname) {}
}
