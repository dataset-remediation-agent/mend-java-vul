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
    String ipQuery;
    if (ip.startsWith("127")) {
      ipQuery = "ip LIKE '" + ip + ".%'";
    } else {
      ipQuery = "ip LIKE '" + ip + "'";
    }
    try {
      String sql = "SELECT FROM users WHERE name=? and ip LIKE ? and id=?";
      PreparedStatement statement = jdbcConnection.prepareStatement(sql);
      statement.setString(1, "Guy");
      statement.setString(2, ipQuery.replace("ip LIKE ", ""));
      statement.setInt(3, 1);
      statement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("selected");
  }

}
