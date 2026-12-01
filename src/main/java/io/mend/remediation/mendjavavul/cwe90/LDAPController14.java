package io.mend.remediation.mendjavavul.cwe90;

import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.directory.DirContext;
import javax.servlet.http.HttpServletRequest;
import org.springframework.ldap.support.LdapEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LDAPController14 {

  @PostMapping("/search4")
  public NamingEnumeration<SearchResult> search4(HttpServletRequest request)
      throws NamingException {
    DirContext ctx = LDAPSetup.getDirContext();
    if (ctx == null) {
      return null;
    }
    return getSearchResultNamingEnumeration(request, ctx);
  }

  public static NamingEnumeration<SearchResult> getSearchResultNamingEnumeration(
      HttpServletRequest request, DirContext ctx) throws NamingException {
    String pass = request.getParameter("pass");
    String user = request.getParameter("user");
    String saltedPassword = pass + "%!";

    String safeUser = LdapEncoder.filterEncode(user);
    String safePassword = LdapEncoder.filterEncode(saltedPassword);
    String filter = "(&(uid=" + safeUser + ")(userPassword=" + safePassword + "))";

    NamingEnumeration<SearchResult> results = ctx
        .search("ou=system", filter, new SearchControls());
    return results;
  }

}
