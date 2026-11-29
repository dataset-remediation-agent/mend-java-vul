package io.mend.remediation.mendjavavul.cwe90;

import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

public class LDAPSetup {

  public static DirContext getDirContext() {
    // Set up the environment for creating the initial context
    Hashtable<String, String> env = new Hashtable<>();
    env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
    env.put(Context.PROVIDER_URL, "ldap://localhost:389/dc=example,dc=com");
    env.put(Context.SECURITY_AUTHENTICATION, "simple");
    env.put(Context.SECURITY_PRINCIPAL, "cn=admin,dc=example,dc=com");
    env.put(Context.SECURITY_CREDENTIALS, "password");
    try {
      return new InitialDirContext(env);
    } catch (NamingException e) {
      return null;
    }
  }

  public static DirContext getDirContext(Hashtable<String, String> env) {
    try {
      return new InitialDirContext(env);
    } catch (NamingException e) {
      return null;
    }
  }
}
