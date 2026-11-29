package io.mend.remediation.mendjavavul.cwe611;

import java.io.StringReader;
import javax.servlet.http.HttpServletRequest;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.events.XMLEvent;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class XMLInputFactoryTest1 {

  @PostMapping("/getNamesXMLInputFactory1")
  public String getNamesXMLInputFactory(HttpServletRequest request) {
    String xmlStr = request.getParameter("xmlStr");
    XMLInputFactory factory = XMLInputFactory.newInstance();
    factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
    factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
    StringBuilder nameElementsContent = new StringBuilder();
    
    try {
      XMLStreamReader reader = factory.createXMLStreamReader(new StringReader(xmlStr));

      while (reader.hasNext()) {
        int event = reader.next();
        if (event == XMLEvent.START_ELEMENT && "name".equals(reader.getLocalName())) {
          reader.next(); // Move to the text node
          nameElementsContent.append(reader.getText()).append(" ");
        }
      }
      reader.close();

      if (nameElementsContent.length() > 0) {
        return "Name elements found: " + nameElementsContent.toString().trim();
      } else {
        return "Element 'name' not found.";
      }
    } catch (Exception e) {
      return "Error processing XML";
    }
  }

}
