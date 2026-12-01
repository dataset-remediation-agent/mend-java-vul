package io.mend.remediation.mendjavavul.cwe90;

import org.springframework.ldap.support.LdapEncoder;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.servlet.http.HttpServletRequest;
import javax.naming.directory.DirContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LDAPController16 {

  @PostMapping("/search6")
  public NamingEnumeration<SearchResult> search6(HttpServletRequest request)
      throws NamingException {
    DirContext ctx = LDAPSetup.getDirContext();
    if (ctx == null) {
      return null;
    }
    return getSearchResultNamingEnumeration(request, ctx);
  }

  public static NamingEnumeration<SearchResult> getSearchResultNamingEnumeration(
      HttpServletRequest request, DirContext ctx) throws NamingException {
    String user;
    String pass = request.getParameter("pass");
    user = request.getParameter("user");
    String safeUser = LdapEncoder.filterEncode(user);
    String safePass = LdapEncoder.filterEncode(pass);
    String filter = "(&(uid=" + safeUser + ")(userPassword=" + safePass + "))";

    NamingEnumeration<SearchResult> results = ctx
        .search("ou=system", filter, new SearchControls());
    return results;
  }

}
