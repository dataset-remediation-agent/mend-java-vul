package io.mend.remediation.mendjavavul.cwe90;
import javax.naming.Context;
import javax.naming.NamingException;
import org.springframework.ldap.support.LdapEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.NamingEnumeration;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Hashtable;


@Controller
public class LdapController10 {
  @GetMapping("/LDAPController10")
  public NamingEnumeration<SearchResult> search1(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    Hashtable<String, String> env = new Hashtable<>();
    env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
    env.put(Context.PROVIDER_URL, "ldap://localhost:389");
    DirContext ctx = LDAPSetup.getDirContext(env);
    if (ctx == null) {
      return null;
    }
    return (NamingEnumeration<SearchResult>) getSearchResultNamingEnumeration(request, response, ctx);
  }

  public static Object getSearchResultNamingEnumeration(HttpServletRequest request, HttpServletResponse response,
      DirContext ctx) throws IOException {
    try {
      String username = request.getParameter("username");
      String cd = request.getParameter("cd");
      // Encode user inputs to prevent LDAP injection
      String safeCd = LdapEncoder.nameEncode(cd);
      String safeUsername = LdapEncoder.filterEncode(username);
      String dn = "OU=People,O=" + safeCd;
      String filter = "(username=" + safeUsername + ")";

      NamingEnumeration<SearchResult> result = ctx.search(dn, filter, new SearchControls());
      return result;

    } catch (NamingException e) {
      response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error connecting or querying LDAP.");
      return null;
    }
  }
}
