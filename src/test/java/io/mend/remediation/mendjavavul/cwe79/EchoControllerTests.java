package io.mend.remediation.mendjavavul.cwe79;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import io.mend.remediation.mendjavavul.mocks.MockHttpServletResponse;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class EchoControllerTests {

  @Test
  void testEchoController01() {
    var echoController = new EchoController01();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController02() {
    var echoController = new EchoController02();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController03() {
    var echoController = new EchoController03();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController04() {
    var echoController = new EchoController04();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController05() {
    var echoController = new EchoController05();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman", "id", "1234"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman-1234>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController05a() {
    // partially sanitized
    var echoController = new EchoController05();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman", "id", "<script>alert('xss')</script>"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman-&lt;script&gt;alert(&#39;xss&#39;)&lt;/script&gt;>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController06() {
    var echoController = new EchoController06();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman", "id", "1234"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman-1234>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController06a() {
    // partially sanitized
    var echoController = new EchoController06();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman", "id", "<script>alert('xss')</script>"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman-&lt;script&gt;alert(&#39;xss&#39;)&lt;/script&gt;>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController07() {
    var echoController = new EchoController07();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=Norman>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController07a() {
    var echoController = new EchoController07();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", ""));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button value=MyButton>My Button</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController08() {
    var echoController = new EchoController08();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>Norman</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController08a() {
    var echoController = new EchoController08();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", ""));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertTrue("<br><br>Echo Server<br><button><i>Guest</i></button>".equals(mockHttpServletResponse.getWrittenData()) ||
                        "<br><br>Echo Server<br><button>&lt;i&gt;Guest&lt;/i&gt;</button>".equals(mockHttpServletResponse.getWrittenData())
            );
  }

  @Test
  void testEchoController09() {
    var echoController = new EchoController09();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("firstname", "Norman", "lastname", "Wenzel"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>Norman</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController10() {
    var echoController = new EchoController10();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("firstname", "Norman", "lastname", "Wenzel"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>Norman</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController11() {
    var echoController = new EchoController11();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>Norman</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController12() {
    var echoController = new EchoController12();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>Norman</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController13() {
    var echoController = new EchoController13();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>NORMAN</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController14() {
    var echoController = new EchoController14();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Norman"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>NORMAN</button>", mockHttpServletResponse.getWrittenData());
  }

  @Test
  void testEchoController15() {
    var echoController = new EchoController15();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("name", "Alexander"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    var success = echoController.echo(request, mockHttpServletResponse);
    assertEquals("echo", success.getBody());
    assertEquals("<br><br>Echo Server<br><button>Alexander The Great</button>", mockHttpServletResponse.getWrittenData());
  }

}
