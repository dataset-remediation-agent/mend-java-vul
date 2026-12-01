package io.mend.remediation.mendjavavul.cwe89;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController02 {
  public static final String ID = "id";

  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController02")
  public ResponseEntity<String> insertUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String ip = request.getParameter("ip");
    try {
      String sql = "INSERT INTO banned_ip(id, ip) VALUE('" + ID + "', ?)";
      PreparedStatement preparedStatement = jdbcConnection.prepareStatement(sql);
      preparedStatement.setString(1, ip);
      preparedStatement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("inserted");
  }

}
