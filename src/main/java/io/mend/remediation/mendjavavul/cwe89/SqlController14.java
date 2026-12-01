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
public class SqlController14 {
  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController14")
  public ResponseEntity<String> insertUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String ip = request.getParameter("ip");
    String id = request.getParameter("id");
    try {
      String sql = "INSERT INTO banned_table(id, ip) VALUE(?, ?)";
      PreparedStatement statement = jdbcConnection.prepareStatement(sql);
      statement.setString(1, id);
      statement.setString(2, ip);
      statement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("inserted");
  }

}
