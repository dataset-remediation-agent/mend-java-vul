package io.mend.remediation.mendjavavul.cwe90;
import javax.naming.NamingException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import org.springframework.ldap.support.LdapEncoder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Hashtable;




@RestController
public class LdapController05 {
  private static Object ldapSearch(DirContext ctx, String dn, String filter) {
    try {
      return ctx.search(dn, filter, new SearchControls());
    } catch (NamingException e) {
      // Avoid exposing internal error details in the response
      return "Error in LDAP search";
    }
  }

  @GetMapping("/LDAPController05")
  public Object search1(HttpServletRequest request, HttpServletResponse response)
      throws NamingException {
    DirContext ctx = LDAPSetup.getDirContext(new Hashtable<>() {{
      put(javax.naming.Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
      put(javax.naming.Context.PROVIDER_URL, "ldap://localhost:389");
    }});
    if (ctx == null) {
      return null;
    }
    return getSearchResultNamingEnumeration(request, ctx);
  }

  public static Object getSearchResultNamingEnumeration(HttpServletRequest request, DirContext ctx) throws NamingException {
    String cd = request.getParameter("cd");
    String username = request.getParameter("username");

    String safeCd = LdapEncoder.nameEncode(cd);
    String safeUsername = LdapEncoder.filterEncode(username);
    String dn = "OU=People,O=" + safeCd;
    String filter = "(username=" + safeUsername + ")";
    return ldapSearch(ctx, dn, filter);
  }
}
