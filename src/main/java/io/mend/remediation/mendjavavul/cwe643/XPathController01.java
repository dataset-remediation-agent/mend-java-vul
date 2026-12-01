package io.mend.remediation.mendjavavul.cwe643;

import java.util.HashMap;
import java.util.Map;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPathExpressionException;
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
public class XPathController01 {
  @GetMapping("/XPathController01")
  public ResponseEntity<String> evaluate(HttpServletRequest request) throws Exception {
    String pass = request.getParameter("pass");

    String xmlData = "<users><user pass='pass1'></user><user pass='pass2'></user></users>";
    Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(xmlData.getBytes()));

    XPath xPath = XPathFactory.newInstance().newXPath();
    Map<QName, String> variables = new HashMap<>();
    variables.put(new QName("pass"), pass);
    xPath.setXPathVariableResolver(variableName -> variables.get(variableName));
    String expression = "/users/user[@pass=$pass]";
    try {
      return ResponseEntity.ok(xPath.evaluate(expression, doc));
    } catch (XPathExpressionException e) {
      return ResponseEntity.badRequest().body("Error: could not execute XPath statement.");
    }
  }
}
