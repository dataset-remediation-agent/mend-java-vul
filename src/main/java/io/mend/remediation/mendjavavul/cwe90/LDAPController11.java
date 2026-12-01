package io.mend.remediation.mendjavavul.cwe90;

import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.servlet.http.HttpServletRequest;
import javax.naming.directory.DirContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LDAPController11 {

  @PostMapping("/search1")
  public NamingEnumeration<SearchResult> search1(HttpServletRequest request)
      throws NamingException {
    DirContext ctx = LDAPSetup.getDirContext();
    if (ctx == null) {
      return null;
    }
    return getSearchResultNamingEnumeration(request, ctx);
  }

  public static NamingEnumeration<SearchResult> getSearchResultNamingEnumeration(
      HttpServletRequest request, DirContext ctx) throws NamingException {
    // Create the search controls
    SearchControls searchControls = new SearchControls();
    searchControls.setSearchScope(SearchControls.SUBTREE_SCOPE);

    String pass = request.getParameter("pass");
    String user = request.getParameter("user");

    String filter = "(&(uid={0})(userPassword={1}))";

    Object[] filterArgs = new Object[] {user, pass};

    NamingEnumeration<SearchResult> results = ctx.search("ou=system", filter, filterArgs, searchControls);
    return results;
  }

}
