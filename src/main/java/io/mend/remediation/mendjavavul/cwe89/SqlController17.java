package io.mend.remediation.mendjavavul.cwe89;

import java.sql.Connection;
import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;
import java.sql.Statement;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController17 {

  private Connection jdbcConnection = null;

  public void setJdbcConnection(Connection jdbcConnection) {
    this.jdbcConnection = jdbcConnection;
  }

  @PostMapping("/SqlController17")
  public ResponseEntity<String> insertUser(HttpServletRequest request) throws SQLException {
    if (jdbcConnection == null) {
      jdbcConnection = DbConnection.getJDBCConnection();
    }
    String id = request.getParameter("id");
    String ip = request.getParameter("ip");
    String sql;
    try {
      if (DbConnection.DB_IS_LOCAL_SQLITE) {
        sql = "INSERT INTO banned_ip(id, ip) VALUE(?, ?)";
      } else {
        sql = "INSERT INTO banned_ip(id, ip) VALUE(?, '0.0.0.0')";
      }
      java.sql.PreparedStatement preparedStatement = jdbcConnection.prepareStatement(sql);
      preparedStatement.setString(1, id);
      if (DbConnection.DB_IS_LOCAL_SQLITE) {
        preparedStatement.setString(2, ip);
      }
      preparedStatement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("inserted");
  }

}
