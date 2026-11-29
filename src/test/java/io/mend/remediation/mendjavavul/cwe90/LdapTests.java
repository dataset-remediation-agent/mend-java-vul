package io.mend.remediation.mendjavavul.cwe90;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.mend.remediation.mendjavavul.cwe90.LdapController01;
import io.mend.remediation.mendjavavul.cwe90.LdapController02;
import io.mend.remediation.mendjavavul.cwe90.LdapController03;
import io.mend.remediation.mendjavavul.cwe90.LdapController04;
import io.mend.remediation.mendjavavul.cwe90.LdapController05;
import io.mend.remediation.mendjavavul.cwe90.LdapController06;
import io.mend.remediation.mendjavavul.cwe90.LdapController07;
import io.mend.remediation.mendjavavul.cwe90.LdapController08;
import io.mend.remediation.mendjavavul.cwe90.LdapController09;
import io.mend.remediation.mendjavavul.cwe90.LdapController10;
import io.mend.remediation.mendjavavul.cwe90.LDAPController11;
import io.mend.remediation.mendjavavul.cwe90.LDAPController12;
import io.mend.remediation.mendjavavul.cwe90.LDAPController13;
import io.mend.remediation.mendjavavul.cwe90.LDAPController14;
import io.mend.remediation.mendjavavul.cwe90.LDAPController15;
import io.mend.remediation.mendjavavul.cwe90.LDAPController16;
import io.mend.remediation.mendjavavul.mocks.MockDirContext;
import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import io.mend.remediation.mendjavavul.mocks.MockHttpServletResponse;
import java.io.IOException;
import javax.naming.NamingException;
import javax.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class LdapTests {

  private static MockHttpServletRequest getMockHttpServletRequest() {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("username", "user1");
    request.addParameter("password", "password1");
    request.addParameter("cd", "cd1");
    return request;
  }

  @Test
  void testLdap01() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    LdapController01.getSearchResultNamingEnumeration(getMockHttpServletRequest(),
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap02() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    LdapController02.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockResponse,
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap03() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    LdapController03.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockResponse,
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap04() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    LdapController04.getSearchResultNamingEnumeration(getMockHttpServletRequest(),
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap05() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    LdapController05.getSearchResultNamingEnumeration(getMockHttpServletRequest(),
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap06() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    LdapController06.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockResponse,
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap07() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    LdapController07.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockResponse,
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap08() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    LdapController08.getSearchResultNamingEnumeration(getMockHttpServletRequest(),
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap09() throws Exception {
    MockDirContext mockDirContext = new MockDirContext();
    LdapController09.getSearchResultNamingEnumeration(getMockHttpServletRequest(),
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap10() throws NamingException, IOException {
    MockDirContext mockDirContext = new MockDirContext();
    HttpServletResponse mockResponse = Mockito.mock(HttpServletResponse.class);
    LdapController10.getSearchResultNamingEnumeration(getMockHttpServletRequest(), new MockHttpServletResponse(mockResponse),
        mockDirContext);
    assertEquals("OU=People,O=cd1", mockDirContext.getStringName());
  }
  @Test
  void testLdap11() throws NamingException {
    MockDirContext mockDirContext = new MockDirContext();
    LDAPController11.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockDirContext);
    assertEquals("ou=system", mockDirContext.getStringName());
  }

  @Test
  void testLdap12() throws NamingException {
    MockDirContext mockDirContext = new MockDirContext();
    LDAPController12.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockDirContext);
    assertEquals("ou=system", mockDirContext.getStringName());
  }

  @Test
  void testLdap13() throws NamingException {
    MockDirContext mockDirContext = new MockDirContext();
    LDAPController13.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockDirContext);
    assertEquals("ou=system", mockDirContext.getStringName());
  }

  @Test
  void testLdap14() throws NamingException {
    MockDirContext mockDirContext = new MockDirContext();
    LDAPController14.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockDirContext);
    assertEquals("ou=system", mockDirContext.getStringName());
  }

  @Test
  void testLdap15() throws NamingException {
    MockDirContext mockDirContext = new MockDirContext();
    LDAPController15.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockDirContext);
    assertEquals("ou=system", mockDirContext.getStringName());
  }

  @Test
  void testLdap16() throws NamingException {
    MockDirContext mockDirContext = new MockDirContext();
    LDAPController16.getSearchResultNamingEnumeration(getMockHttpServletRequest(), mockDirContext);
    assertEquals("ou=system", mockDirContext.getStringName());
  }
}
