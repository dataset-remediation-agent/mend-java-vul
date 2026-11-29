package io.mend.remediation.mendjavavul.cwe89;

import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;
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
    String sql = "INSERT INTO banned_ip(id, ip) VALUE('" + id + "', '";
    if (DbConnection.DB_IS_LOCAL_SQLITE) {
      sql = sql + ip + "')";
    } else {
      sql = sql + "0.0.0.0')";
    }
    try {
      Statement statement = DbConnection.getJDBCConnection().createStatement();
      statement.execute(sql);
    } catch (SQLException exception) {
      return ResponseEntity.badRequest().body("Error: could not execute SQL statement.");
    }
    return ResponseEntity.ok("");
  }

}
