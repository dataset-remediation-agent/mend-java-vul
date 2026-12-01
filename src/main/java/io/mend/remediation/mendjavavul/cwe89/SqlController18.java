package io.mend.remediation.mendjavavul.cwe89;

import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController18 {

  @PostMapping("/sqlTest18")
  public ResponseEntity<String> sqlTest18(HttpServletRequest request) {
    String id = request.getParameter("id");
    String ip = request.getParameter("ip");
    String sql;
    if (DbConnection.DB_IS_LOCAL_SQLITE) {
      sql = "INSERT INTO banned_ip(id, ip) VALUE(?, ?)";
    } else {
      sql = "INSERT INTO banned_ip(id, ip) VALUE(?, '0.0.0.0')";
    }
    try {
      PreparedStatement statement = DbConnection.getJDBCConnection().prepareStatement(sql);
      statement.setString(1, id);
      if (DbConnection.DB_IS_LOCAL_SQLITE) {
        statement.setString(2, ip);
      }
      statement.execute();
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("");
  }

}
