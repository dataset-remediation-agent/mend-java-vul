package io.mend.remediation.mendjavavul.cwe90;
import javax.naming.Context;
import javax.naming.NamingException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.NamingEnumeration;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Hashtable;
import org.springframework.ldap.support.LdapEncoder;


@RestController
public class LdapController07 {
  @GetMapping("/LDAPController07")
  public NamingEnumeration<SearchResult> search1(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    Hashtable<String, String> env = new Hashtable<>();
      env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
      env.put(Context.PROVIDER_URL, "ldap://localhost:389");
    DirContext ctx = LDAPSetup.getDirContext(env);
    if (ctx == null) {
      return null;
    }
    return getSearchResultNamingEnumeration(request, response, ctx);
  }
  public static NamingEnumeration<SearchResult> getSearchResultNamingEnumeration(
      HttpServletRequest request, HttpServletResponse response, DirContext ctx)
      throws IOException {
    String cd = request.getParameter("cd");
    String username = request.getParameter("username");

    if (username != null && !username.isEmpty() && cd != null && !cd.isEmpty()) {
      String safeCd = LdapEncoder.nameEncode(cd);
      String safeUsername = LdapEncoder.filterEncode(username);
      String dn = "OU=People,O=" + safeCd;
      String filter = "(username=" + safeUsername + ")";

      try {

        NamingEnumeration<SearchResult> result = ctx.search(dn, filter, new SearchControls());
        return result;

      } catch (NamingException e) {
        response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An internal LDAP error occurred");
        return null;
      }
    } else {
      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing username or cd parameter");
      return null;
    }
  }
}
