package io.mend.remediation.mendjavavul.cwe89;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController09 {

  private static final String DEFAULT_ID = "1";
  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController09")
  public ResponseEntity<String> insertUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String ip = request.getParameter("ip");
    try {
      String sql = "INSERT INTO banned_ip(id, ip) VALUE(?, ?)";
      PreparedStatement statement = jdbcConnection.prepareStatement(sql);
      statement.setString(1, DEFAULT_ID);
      statement.setString(2, ip);
      statement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    } finally {
      if (jdbcConnection != null) {
        jdbcConnection.close();
      }
    }
    return ResponseEntity.ok("inserted");
  }

}
