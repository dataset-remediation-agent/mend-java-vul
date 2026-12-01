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
public class XPathController06 {
  public Boolean executeXPath(String password) throws Exception {
    String xmlData = "<users><user pass='pass1'></user><user pass='pass2'></user></users>";
    Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(xmlData.getBytes()));

    XPath xPath = XPathFactory.newInstance().newXPath();
    Map<QName, String> variables = new HashMap<>();
    variables.put(new QName("pass"), password);
    xPath.setXPathVariableResolver(variableName -> variables.get(variableName));
    String expression = "/users/user[@pass=$pass]";

    return (boolean) xPath.evaluate(expression, doc, XPathConstants.BOOLEAN);
  }
  @GetMapping("/XPathController06")
  public ResponseEntity<String> evaluate(HttpServletRequest request) throws Exception {
    String password = request.getParameter("password");
    Boolean result = executeXPath(password);
    return ResponseEntity.ok("{ \"data\": " + result + " }");
  }
}
