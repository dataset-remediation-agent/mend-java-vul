package io.mend.remediation.mendjavavul.cwe611;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.xml.sax.InputSource;

import java.io.StringReader;

@Controller
public class SAXReaderTest1 {

  @PostMapping("/getNameSAXReader1")
  public String getNameSAXReader(HttpServletRequest request) {
    String xmlStr = request.getParameter("xmlStr");
    String result = unsafe(xmlStr);
    if (result != null) {
      return result;
    }
    return "XML error";
  }

  private String unsafe(String xmlString) {
    try {
      SAXReader xmlReader = new SAXReader();
      xmlReader.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
      xmlReader.setFeature("http://xml.org/sax/features/external-general-entities", false);
      xmlReader.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
      Document document = xmlReader.read(new InputSource(new StringReader(xmlString)));
      Element rootElement = document.getRootElement();
      // Search for the 'name' element
      List<Element> nameElements = rootElement.elements("name");
      if (!nameElements.isEmpty()) {
        // Assuming you want the first 'name' element
        return "Name found: " + nameElements.get(0).getText();
      } else {
        return "Element 'name' not found.";
      }
    } catch (Exception e) {
      return null;
    }
  }
}
