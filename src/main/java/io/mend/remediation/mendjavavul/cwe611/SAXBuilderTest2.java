package io.mend.remediation.mendjavavul.cwe611;

import java.io.StringReader;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.input.SAXBuilder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.xml.sax.InputSource;

@Controller
public class SAXBuilderTest2 {

  @PostMapping("/getNameSAXBuilder2")
  public String getNameSAXBuilder(HttpServletRequest request) {
    String xmlStr = request.getParameter("xmlStr");
    String result = unsafe(xmlStr);
    if (result != null) {
      return result;
    }
    return "XML parse error";
  }

  private String unsafe(String xmlString) {
    try {
      SAXBuilder saxBuilder = new SAXBuilder();
      saxBuilder.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
      Document document = saxBuilder.build(new InputSource(new StringReader(xmlString)));
      Element rootElement = document.getRootElement();
      List<Element> nameElements = rootElement.getChildren("name");
      if (!nameElements.isEmpty()) {
        // Assuming we want the first occurrence
        return "Name found: " + nameElements.get(0).getText();
      } else {
        return "Element 'name' not found.";
      }

    } catch (Exception e) {
      return null;
    }
  }
}
