package io.mend.remediation.mendjavavul.cwe643;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import org.junit.jupiter.api.Test;

class XPathTests {

  @Test
  void testXpath01() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    XPathController01 xPathController01 = new XPathController01();
    var result = xPathController01.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath02() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController02 = new XPathController02();
    var result = xPathController02.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath03() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController03 = new XPathController03();
    var result = xPathController03.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath04() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController04 = new XPathController03();
    var result = xPathController04.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath05() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController05 = new XPathController03();
    var result = xPathController05.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath06() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController06 = new XPathController03();
    var result = xPathController06.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath07() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController07 = new XPathController03();
    var result = xPathController07.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath08() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController08 = new XPathController03();
    var result = xPathController08.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath09() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController09 = new XPathController03();
    var result = xPathController09.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

  @Test
  void testXpath10() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("pass", "qwerty");
    var xPathController10 = new XPathController03();
    var result = xPathController10.evaluate(request);
    assertEquals(200, result.getStatusCode().value());
  }

}
