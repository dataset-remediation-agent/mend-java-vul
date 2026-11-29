package io.mend.remediation.mendjavavul.cwe601;

import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import io.mend.remediation.mendjavavul.mocks.MockHttpServletResponse;
import java.io.IOException;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class RedirectControllerTests {

  @Test
  void testRedirectController01() throws IOException {
    var controller = new RedirectController01();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/1"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/1");
  }

  @Test
  void testRedirectController02() throws IOException {
    var controller = new RedirectController02();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/2"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/2");
  }

  @Test
  void testRedirectController03() throws IOException {
    var controller = new RedirectController03();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/3"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/3");
  }

  @Test
  void testRedirectController04() throws IOException {
    var controller = new RedirectController04();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/4"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/4?inabox=1&mraid=1");
  }

  @Test
  void testRedirectController05() throws IOException {
    var controller = new RedirectController04();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/5"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/5?inabox=1&mraid=1");
  }

  @Test
  void testRedirectController06() throws IOException {
    var controller = new RedirectController06();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/6?inabox=1&mraid=1"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/6");
  }

  @Test
  void testRedirectController07() throws IOException {
    var controller = new RedirectController07();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/7"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/7?id=1&mraid=8");
  }

  @Test
  void testRedirectController08() throws IOException {
    var controller = new RedirectController08();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/8"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/8?id=1&mraid=8");
  }

  @Test
  void testRedirectController09() throws IOException {
    var controller = new RedirectController09();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/9"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/9");
  }

  @Test
  void testRedirectController10() throws IOException {
    var controller = new RedirectController10();
    HttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/10"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/10");
  }

  @Test
  void testRedirectController11() throws IOException {
    var controller = new RedirectController11();
    MockHttpServletRequest request = new MockHttpServletRequest(Map.of("url", "/users/11"));
    request.setQueryString("url=users/11");
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/11");
  }

  @Test
  void testRedirectController12() throws IOException {
    var controller = new RedirectController12();
    MockHttpServletRequest request = new MockHttpServletRequest(Map.of("fwd", "/users/12"));
    request.setQueryString("fwd=users/12");
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.sendRedirect(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/12");
  }

  @Test
  void testRedirectController13() throws IOException {
    var controller = new RedirectController13();
    MockHttpServletRequest request = new MockHttpServletRequest(Map.of("username", "admin", "password", "password", "redirectUrl", "/users/13"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.login(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/13");
  }

  @Test
  void testRedirectController14() throws IOException {
    var controller = new RedirectController14();
    MockHttpServletRequest request = new MockHttpServletRequest(Map.of("itemId", "ball14", "quantity", "2", "redirectUrl", "/users/14"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.addToCart(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/14");
  }

  @Test
  void testRedirectController15() throws IOException {
    var controller = new RedirectController15();
    MockHttpServletRequest request = new MockHttpServletRequest(Map.of("itemId", "ball15", "quantity", "2", "redirectUrl", "/users/15"));
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    MockHttpServletResponse mockHttpServletResponse = new MockHttpServletResponse(mockResponse);
    controller.addToCart(request, mockHttpServletResponse);
    Mockito.verify(mockResponse).sendRedirect("/users/15");
  }
}
