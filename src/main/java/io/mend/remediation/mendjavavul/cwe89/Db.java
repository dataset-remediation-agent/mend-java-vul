package io.mend.remediation.mendjavavul.cwe89;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;

public class Db {
  // DDL
  public static final String DB_DROP_TABLE_STMT = "DROP TABLE Json IF EXISTS";
  public static final String DB_CREATE_TABLE_STMT =
      "CREATE TABLE Json (fqn VARCHAR(1024), json BLOB)";
  public static final String DB_CREATE_INDEX_STMT = "CREATE INDEX JsonFqn ON Json(fqn)";

  // DML
  public static final String DB_INSERT_STMT = "INSERT INTO Json VALUES(?, ?)";
  public static final String DB_SELECT_DATA_FOR_FQN_STMT = "SELECT json FROM Json WHERE fqn = ?";
  public static final String DB_SELECT_ALL_FQNS_STMT = "SELECT fqn FROM Json";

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
}
