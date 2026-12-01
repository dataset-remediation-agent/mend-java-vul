package io.mend.remediation.mendjavavul.cwe89;

import java.sql.Connection;
import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController16 {

  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController16")
  public ResponseEntity<String> selectUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String ip = request.getParameter("ip");
    if (ip == null) {
      return ResponseEntity.badRequest().body("Error: missing ip parameter.");
    }
    boolean isLocal = ip.startsWith("127");
    String sql = "SELECT FROM users WHERE name='Guy' and ip LIKE ? and id=1";
    try (PreparedStatement statement = jdbcConnection.prepareStatement(sql)) {
      if (isLocal) {
        statement.setString(1, ip + ".%");
      } else {
        statement.setString(1, ip);
      }
      statement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("selected");
  }

}
