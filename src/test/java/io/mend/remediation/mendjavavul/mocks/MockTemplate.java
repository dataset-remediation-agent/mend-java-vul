package io.mend.remediation.mendjavavul.mocks;

import lombok.Getter;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

public class MockTemplate extends JdbcTemplate {
  @Getter
  private String sqlStatement = "";

  @Override
  public void execute(String sql) {
    this.sqlStatement = sql;
  }

  @Override
  public int update(String sql, Object[] args, int[] argTypes) throws DataAccessException {
    String compiledSqlQuery = sql;
    for (Object arg : args) {
      compiledSqlQuery = compiledSqlQuery.replaceFirst("\\?", arg.toString());
    }
    this.sqlStatement = compiledSqlQuery;
    return 0;
  }
}
