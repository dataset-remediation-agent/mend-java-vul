package io.mend.remediation.mendjavavul.cwe90;

import javax.naming.ldap.Rdn;
import javax.naming.NamingException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.NamingEnumeration;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Hashtable;

@RestController
public class LdapController02 {
  @GetMapping("/LDAPController02")
  public NamingEnumeration<SearchResult> search1(HttpServletRequest request, HttpServletResponse response)
      throws NamingException, IOException {
    DirContext ctx = new InitialDirContext(new Hashtable<>() {{
      put(javax.naming.Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
      put(javax.naming.Context.PROVIDER_URL, "ldap://localhost:389");
    }});
    return getSearchResultNamingEnumeration(request, response, ctx);
  }
  
  public static NamingEnumeration<SearchResult> getSearchResultNamingEnumeration(
      HttpServletRequest request, HttpServletResponse response, DirContext ctx)
      throws IOException, NamingException {
    String cd = request.getParameter("cd");
    String username = request.getParameter("username");

    if (username != null && !username.isEmpty()) {
      String safeCd = (cd != null) ? Rdn.escapeValue(cd).toString() : "";
      String dn = "OU=People,O=" + safeCd;
      String filter = "(username={0})";

      NamingEnumeration<SearchResult> result = ctx.search(dn, filter, new Object[]{ username }, new SearchControls());
      return result;
    } else {
      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Username parameter is missing");
      return null;
    }
  }
}
