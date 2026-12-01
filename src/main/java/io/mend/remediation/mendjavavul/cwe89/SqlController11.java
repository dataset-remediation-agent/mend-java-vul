package io.mend.remediation.mendjavavul.cwe89;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController11 {
  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController11")
  public ResponseEntity<String> insertUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String id = request.getParameter("id");
    String ip = request.getParameter("ip");
    String country = request.getParameter("country");
    try {
      String sql = "INSERT INTO banned_ip(id, ip, country) VALUE(?, ?, ?)";
      PreparedStatement wssPreparedStatement = jdbcConnection.prepareStatement(sql);
      wssPreparedStatement.setString(1, id);
      wssPreparedStatement.setString(2, ip);
      wssPreparedStatement.setString(3, country);
      wssPreparedStatement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("inserted");
  }

}
