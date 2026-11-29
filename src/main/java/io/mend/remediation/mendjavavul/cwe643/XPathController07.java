package io.mend.remediation.mendjavavul.cwe643;

import javax.xml.xpath.XPathConstants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;
import java.io.ByteArrayInputStream;

@RestController
public class XPathController07 {
  @GetMapping("/XPathController07")
  public ResponseEntity<String> evaluate(HttpServletRequest request) throws Exception {
    String password = request.getParameter("password");

    if (password == null) {
      return ResponseEntity.badRequest().body("{ \"error\": \"Password is missing\" }");
    } else if (password.isEmpty()) {
      return ResponseEntity.badRequest().body("{ \"error\": \"Password cannot be empty\" }");
    } else {
      String xmlData = "<users><user pass='pass1'></user><user pass='pass2'></user></users>";
      Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(xmlData.getBytes()));

      String expression = "/users/user[@pass='" + password + "']";
      XPath xPath = XPathFactory.newInstance().newXPath();

      boolean isExist = (boolean) xPath.evaluate(expression, doc, XPathConstants.BOOLEAN);

      return ResponseEntity.ok("{ \"data\": " + isExist + " }");
    }
  }
}
