package io.mend.remediation.mendjavavul.cwe90;

import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.directory.DirContext;
import javax.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LDAPController13 {

  @PostMapping("/search3")
  public NamingEnumeration<SearchResult> search3(HttpServletRequest request)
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
    String newU = user + "_USER";

    String escapedUser = escapeLdapFilterValue(newU);
    String escapedPass = escapeLdapFilterValue(pass);

    String filter = "(&(uid=" + escapedUser + ")(userPassword=" + escapedPass + "))";

    NamingEnumeration<SearchResult> results = ctx
        .search("ou=system", filter, new SearchControls());
    return results;
  }


  private static String escapeLdapFilterValue(String value) {
    if (value == null) {
      return null;
    }
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < value.length(); i++) {
      char c = value.charAt(i);
      switch (c) {
        case '*':
          sb.append("\\2a");
          break;
        case '(':
          sb.append("\\28");
          break;
        case ')':
          sb.append("\\29");
          break;
        case '\\':
          sb.append("\\5c");
          break;
        case '\0':
          sb.append("\\00");
          break;
        default:
          sb.append(c);
      }
    }
    return sb.toString();
  }
}
