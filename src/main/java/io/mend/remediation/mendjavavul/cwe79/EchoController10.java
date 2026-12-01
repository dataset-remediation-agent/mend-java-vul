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
public class EchoController10 {

  @PostMapping("/echo10")
  public ResponseEntity<String> echo(HttpServletRequest request, HttpServletResponse response) {
    Person person = getPerson(request);
    try {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();
      out.write("<br><br>Echo Server<br>");
      out.write("<button>" + Encode.forHtml(person.firstname) + "</button>");
    } catch (IOException e) {
      return ResponseEntity.badRequest().body("Error: error getting writer.");
    }
    return ResponseEntity.ok("echo");
  }

  private static Person getPerson(HttpServletRequest request) {
    return new Person(request.getParameter("firstname"), request.getParameter("lastname"));
  }

  record Person(String firstname, String lastname) {}
}
