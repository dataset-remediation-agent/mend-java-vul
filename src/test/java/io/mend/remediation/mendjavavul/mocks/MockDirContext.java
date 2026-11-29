package io.mend.remediation.mendjavavul.mocks;

import javax.naming.Name;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import lombok.Getter;

@Getter
public class MockDirContext extends InitialDirContext {

  private String stringName;
  private Name name;
  private Attributes matchingAttributes;
  private String[] attributesToReturn;
  private String filter;
  private SearchControls cons;
  private String filterExpr;
  private Object[] filterArgs;


  public MockDirContext() throws NamingException {

  }

  @Override
  public NamingEnumeration<SearchResult> search(String name, Attributes matchingAttributes) {
    this.stringName = name;
    this.matchingAttributes = matchingAttributes;
    return null;
  }

  @Override
  public NamingEnumeration<SearchResult> search(Name name, Attributes matchingAttributes) {
    this.name = name;
    this.matchingAttributes = matchingAttributes;
    return null;
  }

  @Override
  public NamingEnumeration<SearchResult> search(String name, Attributes matchingAttributes,
      String[] attributesToReturn) {
    this.stringName = name;
    this.matchingAttributes = matchingAttributes;
    this.attributesToReturn = attributesToReturn;
    return null;
  }

  @Override
  public NamingEnumeration<SearchResult> search(Name name, Attributes matchingAttributes,
      String[] attributesToReturn) {
    this.name = name;
    this.matchingAttributes = matchingAttributes;
    this.attributesToReturn = attributesToReturn;
    return null;
  }

  @Override
  public NamingEnumeration<SearchResult> search(String name, String filter, SearchControls cons) {
    this.stringName = name;
    this.filter = filter;
    this.cons = cons;
    return null;
  }

  @Override
  public NamingEnumeration<SearchResult> search(Name name, String filter, SearchControls cons) {
    this.name = name;
    this.filter = filter;
    this.cons = cons;
    return null;
  }

  @Override
  public NamingEnumeration<SearchResult> search(String name, String filterExpr, Object[] filterArgs,
      SearchControls cons) {
    this.stringName = name;
    this.filterExpr = filterExpr;
    this.filterArgs = filterArgs;
    this.cons = cons;
    return null;
  }

  @Override
  public NamingEnumeration<SearchResult> search(Name name, String filterExpr, Object[] filterArgs,
      SearchControls cons) {
    this.name = name;
    this.filterExpr = filterExpr;
    this.filterArgs = filterArgs;
    this.cons = cons;
    return null;
  }
}
