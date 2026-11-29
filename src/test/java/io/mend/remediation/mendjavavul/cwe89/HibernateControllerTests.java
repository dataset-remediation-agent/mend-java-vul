package io.mend.remediation.mendjavavul.cwe89;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import io.mend.remediation.mendjavavul.mocks.MockSession;
import io.mend.remediation.mendjavavul.mocks.MockSessionFactory;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;

class HibernateControllerTests {

  @Test
  void testHibernateController01() {
    var controller = new HibernateController01();
    MockSessionFactory mockSessionFactory = new MockSessionFactory();
    controller.setSessionFactory(mockSessionFactory);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("id", "1"));
    controller.updateUser(request);
    assertEquals("UPDATE Employee set salary = 100 WHERE id = '1'",
        ((MockSession) mockSessionFactory.getSession()).getQuery().getCompiledQuery());
  }

  @Test
  void testHibernateController02() {
    var controller = new HibernateController02();
    MockSessionFactory mockSessionFactory = new MockSessionFactory();
    controller.setSessionFactory(mockSessionFactory);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("id", "2"));
    controller.updateUser(request);
    assertEquals("UPDATE Employee set salary = 100 WHERE id = '2'",
        ((MockSession) mockSessionFactory.getSession()).getQuery().getCompiledQuery());
  }

  @Test
  void testHibernateController03() {
    var controller = new HibernateController03();
    MockSessionFactory mockSessionFactory = new MockSessionFactory();
    controller.setSessionFactory(mockSessionFactory);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("id", "3", "name", "John"));
    controller.updateUser(request);
    assertEquals("UPDATE Employee set salary = 100 WHERE id = '3' AND name = 'John'",
        ((MockSession) mockSessionFactory.getSession()).getQuery().getCompiledQuery());
  }

  @Test
  void testHibernateController04() {
    var controller = new HibernateController04();
    MockSessionFactory mockSessionFactory = new MockSessionFactory();
    controller.setSessionFactory(mockSessionFactory);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("id", "4", "name", "Alice"));
    controller.updateUser(request);
    assertEquals("UPDATE Employee set salary = 100 WHERE id = '4' AND name = 'Alice'",
        ((MockSession) mockSessionFactory.getSession()).getQuery().getCompiledQuery());
  }

  @Test
  void testHibernateController05() {
    var controller = new HibernateController05();
    MockSessionFactory mockSessionFactory = new MockSessionFactory();
    controller.setSessionFactory(mockSessionFactory);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("id", "5"));
    controller.updateUser(request);
    assertEquals("UPDATE Employee set salary = 100 WHERE id = '5'",
        ((MockSession) mockSessionFactory.getSession()).getQuery().getCompiledQuery());
  }

  @Test
  void testHibernateController06() {
    var controller = new HibernateController06();
    MockSessionFactory mockSessionFactory = new MockSessionFactory();
    controller.setSessionFactory(mockSessionFactory);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("id", "6"));
    controller.updateUser(request);
    assertEquals("UPDATE Employee set salary = 100 WHERE id = '6'",
        ((MockSession) mockSessionFactory.getSession()).getQuery().getCompiledQuery());
  }

  @Test
  void testHibernateController07() {
    var controller = new HibernateController07();
    MockSessionFactory mockSessionFactory = new MockSessionFactory();
    controller.setSessionFactory(mockSessionFactory);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("id", "7"));
    controller.updateUser(request);
    assertEquals("UPDATE Employee set salary = 100 WHERE id = '70000'",
        ((MockSession) mockSessionFactory.getSession()).getNativeQuery().getCompiledQuery());
  }
}
