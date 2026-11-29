package io.mend.remediation.mendjavavul.cwe89;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.springframework.jdbc.core.JdbcTemplate;

public class DbConnection {
  public static final boolean DB_IS_LOCAL_SQLITE = true;

  public static boolean createDb(final Path h2DbDir) {
    try {
      Class.forName("org.h2.Driver");
      final var absPath = h2DbDir.toFile().getAbsolutePath();
      DriverManager.getConnection("jdbc:h2:" + absPath + "/h2").close();
      return true;
    } catch (final Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  public static Connection mkReadOnlyConnection(final Path h2DbDir) throws Exception {
    Class.forName("org.h2.Driver");
    final var absPath = h2DbDir.toFile().getAbsolutePath();
    /*
     * Access read-only, so we can use the same database file in embedded mode for several
     * processes.
     */
    return DriverManager.getConnection("jdbc:h2:" + absPath + "/h2;ACCESS_MODE_DATA=r");
  }

  public static Connection mkReadWriteConnection(final Path h2DbDir) throws Exception {
    Class.forName("org.h2.Driver");
    final var absPath = h2DbDir.toFile().getAbsolutePath();
    return DriverManager.getConnection("jdbc:h2:" + absPath + "/h2");
  }

  public static Connection getJDBCConnection() throws SQLException {
    return DriverManager.getConnection("jdbc:sqlite:sample.db");
  }

  public static JdbcTemplate getJdbcTemplate() {
    return new JdbcTemplate();
  }
}
