package io.mend.remediation.mendjavavul.cwe643;

import java.util.HashMap;
import java.util.Map;
import javax.xml.namespace.QName;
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
public class XPathController09 {
  @GetMapping("/XPathController09")
  public ResponseEntity<String> evaluate(HttpServletRequest request) throws Exception {
    try {
      String password = request.getParameter("password");

      if (password != null && !password.isEmpty()) {
        String xmlData = "<users><user pass='pass1'></user><user pass='pass2'></user></users>";
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(xmlData.getBytes()));

        XPath xPath = XPathFactory.newInstance().newXPath();
        Map<QName, String> variables = new HashMap<>();
        variables.put(new QName("pass"), password);
        xPath.setXPathVariableResolver(variableName -> variables.get(variableName));
        String expression = "/users/user[@pass=$pass]";
        boolean isExist = (boolean) xPath.evaluate(expression, doc, XPathConstants.BOOLEAN);

        return ResponseEntity.ok("{ \"data\": " + isExist + " }");
      } else {
        return ResponseEntity.badRequest().body("{ \"error\": \"Password not provided\" }");
      }
    } catch (Exception e) {
      return ResponseEntity.badRequest().body("{ \"error\": \"An error occurred\", \"details\": \"An unexpected error occurred\" }");
    }
  }
}
