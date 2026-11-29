package io.mend.remediation.mendjavavul.cwe89;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.mend.remediation.mendjavavul.mocks.MockConnection;
import io.mend.remediation.mendjavavul.mocks.MockHttpServletRequest;
import io.mend.remediation.mendjavavul.mocks.MockTemplate;
import java.sql.SQLException;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;

class SqlControllerTests {

  @Test
  void testSqlController01() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController01();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('id', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController02() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController02();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('id', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController03() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController03();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('id', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController04() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController04();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1004"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('1004', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController05() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController05();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1005"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('1005', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController06() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController06();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_table(id, ip) VALUE('id', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController07() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController07();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1007"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_table(id, ip) VALUE('1007', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController08() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController08();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("identifier", "Dog"));
    var success = sqlController.selectUser(request);
    assertEquals("selected", success.getBody());
    assertEquals("SELECT 'Dog, City' FROM Customers",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController09() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController09();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('1', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController10() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController10();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1010"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("1010", jdbcConnection.getPreparedStatement().getStringParameter(1));
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('1010', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController11() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController11();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(
        Map.of("ip", "1.2.3.4", "id", "1011", "country", "USA"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("1011", jdbcConnection.getPreparedStatement().getStringParameter(1));
    assertEquals("INSERT INTO banned_ip(id, ip, country) VALUE('1011', '1.2.3.4', 'USA')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController12() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController12();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1012"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('1012', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController13() throws SQLException {
    MockTemplate jdbcTemplate = new MockTemplate();
    var sqlController = new SqlController13();
    sqlController.setJdbcTemplate(jdbcTemplate);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1013"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('1013', '1.2.3.4')",
        jdbcTemplate.getSqlStatement());
  }

  @Test
  void testSqlController14() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController14();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1014"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_table(id, ip) VALUE('1014', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController15() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController15();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4"));
    var success = sqlController.selectUser(request);
    assertEquals("selected", success.getBody());
    assertEquals("SELECT FROM users WHERE name='Guy' and ip LIKE '1.2.3.4.%'",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController16() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController16();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4"));
    var success = sqlController.selectUser(request);
    assertEquals("selected", success.getBody());
    assertEquals("SELECT FROM users WHERE name='Guy' and ip LIKE '1.2.3.4' and id=1",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController16a() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController16();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "127.2.3.4"));
    var success = sqlController.selectUser(request);
    assertEquals("selected", success.getBody());
    assertEquals("SELECT FROM users WHERE name='Guy' and ip LIKE '127.2.3.4.%' and id=1",
        jdbcConnection.getCompiledSqlStatement());
  }

  @Test
  void testSqlController17() throws SQLException {
    MockConnection jdbcConnection = new MockConnection();
    var sqlController = new SqlController17();
    sqlController.setJdbcConnection(jdbcConnection);
    HttpServletRequest request = new MockHttpServletRequest(Map.of("ip", "1.2.3.4", "id", "1017"));
    var success = sqlController.insertUser(request);
    assertEquals("inserted", success.getBody());
    assertEquals("INSERT INTO banned_ip(id, ip) VALUE('1017', '1.2.3.4')",
        jdbcConnection.getCompiledSqlStatement());
  }
}
