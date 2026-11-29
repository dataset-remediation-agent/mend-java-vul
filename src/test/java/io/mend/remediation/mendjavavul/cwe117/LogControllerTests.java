package io.mend.remediation.mendjavavul.cwe117;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import io.mend.remediation.mendjavavul.mocks.MockLogger;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;

class LogControllerTests {

  @Test
  void testLogController01() {
    var controller = new LogController01();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "John"));
    controller.greeting(request);
    assertEquals("John", mockLogger.getLogMessage());
  }

  @Test
  void testLogController02() {
    var controller = new LogController02();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "John"));
    controller.greeting(request);
    assertEquals("Greeting John", mockLogger.getLogMessage());
  }

  @Test
  void testLogController03() {
    var controller = new LogController03();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "John"));
    controller.greeting(request);
    assertEquals("Greeting John!", mockLogger.getLogMessage());
  }

  @Test
  void testLogController04() {
    var controller = new LogController04();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "John"));
    controller.greeting(request);
    assertEquals("Greeting John!", mockLogger.getLogMessage());
  }

  @Test
  void testLogController05() {
    var controller = new LogController05();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "John"));
    controller.greeting(request);
    assertEquals("Greeting John!", mockLogger.getLogMessage());
  }

  @Test
  void testLogController06() {
    var controller = new LogController06();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "John"));
    controller.greeting(request);
    assertEquals("Greeting John!", mockLogger.getLogMessage());
  }

  @Test
  void testLogController07() {
    var controller = new LogController07();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Bob"));
    int age = controller.getAge(request);
    assertEquals(30, age);
  }

  @Test
  void testLogController07a() {
    var controller = new LogController07();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "George"));
    int age = controller.getAge(request);
    assertEquals("Name not found: {}", mockLogger.getLogMessage());
  }

  @Test
  void testLogController08() {
    var controller = new LogController08();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Bob"));
    int age = controller.getAge(request);
    assertEquals(30, age);
  }

  @Test
  void testLogController08a() {
    var controller = new LogController08();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "George"));
    int age = controller.getAge(request);
    assertEquals("Name not found: {}", mockLogger.getLogMessage());
  }

  @Test
  void testLogController09() {
    var controller = new LogController09();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "George"));
    int age = controller.getAge(request);
    assertEquals("Name not found George", mockLogger.getLogMessage());
  }

  @Test
  void testLogController10() {
    var controller = new LogController10();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "George"));
    int age = controller.getAge(request);
    assertEquals("Name not found George", mockLogger.getLogMessage());
  }

  @Test
  void testLogController11() {
    var controller = new LogController11();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Bob"));
    int age = controller.getAge(request);
    assertEquals("getAge: Bob", mockLogger.getLogMessage());
  }

  @Test
  void testLogController12() {
    var controller = new LogController12();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Alex", "age", "13"));
    boolean success = controller.addUser(request);
    assertTrue(success);
  }

  @Test
  void testLogController12a() {
    var controller = new LogController12();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Guy", "age", "very old"));
    boolean success = controller.addUser(request);
    assertEquals("Invalid age: very old", mockLogger.getLogMessage());
  }

  @Test
  void testLogController13() {
    var controller = new LogController13();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Alex", "age", "13"));
    boolean success = controller.addUser(request);
    assertTrue(success);
    assertEquals("User added: Alex-13", mockLogger.getLogMessage());
  }

  @Test
  void testLogController14() {
    var controller = new LogController14();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Alex", "age", "13"));
    boolean success = controller.addUser(request);
    assertTrue(success);
    assertEquals("User added: Name={}, Age={}", mockLogger.getLogMessage());
  }

  @Test
  void testLogController15() {
    var controller = new LogController15();
    MockLogger mockLogger = new MockLogger();
    controller.overrideLogger(mockLogger);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Alex", "age", "13"));
    boolean success = controller.addUser(request);
    assertTrue(success);
    assertEquals("User added: Alex - 13", mockLogger.getLogMessage());
  }
}
