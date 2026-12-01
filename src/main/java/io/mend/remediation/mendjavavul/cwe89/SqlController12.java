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
public class SqlController12 {

  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController12")
  public ResponseEntity<String> insertUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String ip = request.getParameter("ip");
    String id = request.getParameter("id");
    try {
      String sql = "INSERT INTO banned_ip(id, ip) VALUE(?, ?)";
      PreparedStatement preparedStatement = jdbcConnection.prepareStatement(sql);
      preparedStatement.setString(1, id);
      preparedStatement.setString(2, ip);
      sink(preparedStatement);
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("inserted");
  }


  public void sink(PreparedStatement preparedStatement) {
    try {
      preparedStatement.execute();
    } catch (SQLException ignored) {
    }
  }

}
