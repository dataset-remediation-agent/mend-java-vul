package io.mend.remediation.mendjavavul.cwe89;

import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SqlController13 {

  private JdbcTemplate template = null;

  public void setJdbcTemplate(JdbcTemplate template) {
    this.template = template;
  }

  @PostMapping("/SqlController13")
  public ResponseEntity<String> insertUser(HttpServletRequest request) throws SQLException {
    if (template == null) {
      template = DbConnection.getJdbcTemplate();
    }
    String ip = request.getParameter("ip");
    String id = request.getParameter("id");
    String sql = "INSERT INTO banned_ip(id, ip) VALUE('" + id + "', '" + ip + "')";
    template.execute(sql);
    return ResponseEntity.ok("inserted");
  }

}
