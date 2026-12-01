package io.mend.remediation.mendjavavul.cwe89;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController08 {
  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController08")
  public ResponseEntity<String> selectUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String identifier = request.getParameter("identifier");
    identifier = identifier + ", City";
    try {
      PreparedStatement statement = jdbcConnection.prepareStatement("SELECT ? FROM Customers");
      statement.setString(1, identifier);
      statement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("selected");
  }

}
