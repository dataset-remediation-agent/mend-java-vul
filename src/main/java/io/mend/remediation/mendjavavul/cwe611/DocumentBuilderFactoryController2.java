package io.mend.remediation.mendjavavul.cwe611;

import java.io.StringReader;
import javax.servlet.http.HttpServletRequest;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

@Controller
public class DocumentBuilderFactoryController2 {

  @PostMapping("/getNameDocumentBuilderFactory2")
  public String getNameDocumentBuilderFactory(HttpServletRequest request) {
    String xmlStr = request.getParameter("xmlStr");
    Document doc = unsafe(xmlStr);
    if (doc != null) {
      NodeList nodeList = doc.getElementsByTagName("name");
      if (nodeList.getLength() > 0) {
        return nodeList.item(0).getTextContent();
      }
      return "No name found";
    } else {
      return "XML error";
    }
  }

  private Document unsafe(String xmlString) {
    DocumentBuilder builder;
    try {
      DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
      factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
      factory.setXIncludeAware(false);
      factory.setExpandEntityReferences(false);
      builder = factory.newDocumentBuilder();
      return builder.parse(new InputSource(new StringReader(xmlString)));
    } catch (Exception e) {
      return null;
    }
  }
}
