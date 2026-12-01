package io.mend.remediation.mendjavavul.cwe117;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController15 {
  private Logger logger = LoggerFactory.getLogger(LogController15.class);
  private Set<User> users = new HashSet<>();
  private Map<Integer, String> errorCodes = Map.of(1, "Name not found");

  public LogController15() {
    users.add(new User("Alice", 25));
    users.add(new User("Bob", 30));
    users.add(new User("Charlie", 35));
  }

  public void overrideLogger(Logger logger) {
    this.logger = logger;
  }

  @GetMapping(value = "/LogController15")
  public boolean addUser(HttpServletRequest request) {
    String name = request.getParameter("name");
    int age;
    String ageString = request.getParameter("age");
    try {
      age = Integer.parseInt(ageString);
    } catch (NumberFormatException e) {
      logger.error("Invalid age");
      return false;
    }
    User user = new User(name, age);
    users.add(user);
    if (logger.isInfoEnabled()) {
      logger.info("User added: " + user.toString().replaceAll("[\r\n]", ""));
    }
    return true;
  }

  private record User(String name, int age) {

    @Override
    public String toString() {
      return name + " - " + age;
    }
  }
}
