package io.mend.remediation.mendjavavul.cwe90;
import javax.naming.Context;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ldap.support.LdapEncoder;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.NamingEnumeration;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Hashtable;


@RestController
public class LdapController09 {
  private static String getDc(HttpServletRequest request) {
    return request.getParameter("cd");
  }

  @GetMapping("/LDAPController09")
  public NamingEnumeration<SearchResult> search1(HttpServletRequest request, HttpServletResponse response)
      throws Exception {
    Hashtable<String, String> env = new Hashtable<>();
    env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
    env.put(Context.PROVIDER_URL, "ldap://localhost:389");
    DirContext ctx = LDAPSetup.getDirContext(env);
    if (ctx == null) {
      return null;
    }
    return getSearchResultNamingEnumeration(request, ctx);
  }
  public static NamingEnumeration<SearchResult> getSearchResultNamingEnumeration(HttpServletRequest request,
      DirContext ctx) throws Exception {
    String username = request.getParameter("username");
    String cd = getDc(request);
    // Encode user inputs to prevent LDAP injection
    String safeCd = LdapEncoder.nameEncode(cd);
    String safeUsername = LdapEncoder.filterEncode(username);
    String dn = "OU=People,O=" + safeCd;
    String filter = "(username=" + safeUsername + ")";
    return ctx.search(dn, filter, new SearchControls());
  }
}
