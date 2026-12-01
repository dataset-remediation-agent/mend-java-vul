package io.mend.remediation.mendjavavul.cwe90;

import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.Rdn;
import javax.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LDAPController15 {

  @PostMapping("/search5")
  public NamingEnumeration<SearchResult> search5(HttpServletRequest request) throws NamingException {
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

    String safeUser = user == null ? "" : Rdn.escapeValue(user).toString();
    String safePass = pass == null ? "" : Rdn.escapeValue(pass).toString();

    NamingEnumeration<SearchResult> results =
        ctx.search("ou=system", "(&(uid=" + safeUser + ")(userPassword=" + safePass + "))",
            new SearchControls());
    return results;
  }
}
