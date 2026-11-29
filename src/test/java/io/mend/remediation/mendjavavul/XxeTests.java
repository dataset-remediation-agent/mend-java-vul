package io.mend.remediation.mendjavavul;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.mend.remediation.mendjavavul.cwe611.DocumentBuilderFactoryController1;
import io.mend.remediation.mendjavavul.cwe611.DocumentBuilderFactoryController2;
import io.mend.remediation.mendjavavul.cwe611.DocumentBuilderFactoryController3;
import io.mend.remediation.mendjavavul.cwe611.SAXBuilderTest1;
import io.mend.remediation.mendjavavul.cwe611.SAXBuilderTest2;
import io.mend.remediation.mendjavavul.cwe611.SAXReaderTest1;
import io.mend.remediation.mendjavavul.cwe611.SAXReaderTest2;
import io.mend.remediation.mendjavavul.cwe611.XMLInputFactoryTest1;
import io.mend.remediation.mendjavavul.cwe611.XMLInputFactoryTest2;

import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import java.io.IOException;
import javax.xml.parsers.ParserConfigurationException;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;

class XxeTests {

  @Test
  void testDocumentBuilderFactory1()
      throws ParserConfigurationException, IOException, SAXException {
    var controller = new DocumentBuilderFactoryController1();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNameDocumentBuilderFactory(request);
    assertEquals("John Doe", result);
  }

  @Test
  void testDocumentBuilderFactory2() {
    var controller = new DocumentBuilderFactoryController2();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNameDocumentBuilderFactory(request);
    assertEquals("John Doe", result);
  }

  @Test
  void testDocumentBuilderFactory3() {
    var controller = new DocumentBuilderFactoryController3();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNameDocumentBuilderFactory(request);
    assertEquals("John Doe", result);
  }

  @Test
  void testSAXBuilder1() {
    var controller = new SAXBuilderTest1();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNameSAXBuilder(request);
    assertEquals("Name found: John Doe", result);
  }

  @Test
  void testSAXBuilder2() {
    var controller = new SAXBuilderTest2();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNameSAXBuilder(request);
    assertEquals("Name found: John Doe", result);
  }

  @Test
  void testSAXReader1() {
    var controller = new SAXReaderTest1();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNameSAXReader(request);
    assertEquals("Name found: John Doe", result);
  }

  @Test
  void testSAXReader2() {
    var controller = new SAXReaderTest2();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNameSAXReader(request);
    assertEquals("Name found: John Doe", result);
  }

  @Test
  void testXMLInputFactory1() {
    var controller = new XMLInputFactoryTest1();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNamesXMLInputFactory(request);
    assertEquals("Name elements found: John Doe", result);
  }

  @Test
  void testXMLInputFactory2() {
    var controller = new XMLInputFactoryTest2();
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("xmlStr", "<person><name>John Doe</name></person>");
    var result = controller.getNamesXMLInputFactory(request);
    assertEquals("Name elements found: John Doe", result);
  }
}
