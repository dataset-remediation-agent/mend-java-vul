package io.mend.remediation.mendjavavul.cwe502;

import java.io.Serializable;

public class User implements Serializable {

  private static final long serialVersionUID = 1L;
  private final String username;
  private final String email;

  public User(String username, String email) {
    this.username = username;
    this.email = email;
  }

  public String getUsername() {
    return username;
  }

  public String getEmail() {
    return email;
  }

  @Override
  public String toString() {
    return "User{" +
        "username='" + username + '\'' +
        ", email='" + email + '\'' +
        '}';
  }
}
