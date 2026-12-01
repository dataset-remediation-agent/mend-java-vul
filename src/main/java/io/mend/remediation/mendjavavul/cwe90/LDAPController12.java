package io.mend.remediation.mendjavavul.cwe90;

import org.springframework.ldap.support.LdapEncoder;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.directory.DirContext;
import javax.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LDAPController12 {

  @PostMapping("/search2")
  public NamingEnumeration<SearchResult> search2(HttpServletRequest request)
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
    String user = "guest";

    String safePass = LdapEncoder.filterEncode(pass);
    String filter = "(&(uid=" + user + ")(userPassword=" + safePass + "))";

    NamingEnumeration<SearchResult> results = ctx
        .search("ou=system", filter, new SearchControls());
    return results;
  }

}
