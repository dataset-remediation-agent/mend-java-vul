package io.mend.remediation.mendjavavul.cwe90;

import org.springframework.ldap.support.LdapEncoder;
import javax.naming.NamingException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.NamingEnumeration;
import javax.servlet.http.HttpServletRequest;
import java.util.Hashtable;

@RestController
public class LdapController01 {

  @GetMapping("/LDAPontroller01")
  public NamingEnumeration<SearchResult> search1(HttpServletRequest request)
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

  public static NamingEnumeration<SearchResult> getSearchResultNamingEnumeration(
      HttpServletRequest request, DirContext ctx)
      throws NamingException {
    String cd = request.getParameter("cd");
    String username = request.getParameter("username");
    String safeCd = LdapEncoder.nameEncode(cd);
    String safeUsername = LdapEncoder.filterEncode(username);
    String dn = "OU=People,O=" + safeCd;
    String filter = "(username=" + safeUsername + ")";
    NamingEnumeration<SearchResult> result = null;
    result = ctx.search(dn, filter, new SearchControls());

    return result;
  }
}

