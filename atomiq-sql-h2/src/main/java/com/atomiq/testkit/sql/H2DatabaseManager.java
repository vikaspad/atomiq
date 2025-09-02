package com.atomiq.testkit.sql;

import java.sql.*;
import java.util.List;

public final class H2DatabaseManager implements AutoCloseable {
  private final String url;
  private final String user = "sa";
  private final String pass = "";

  private H2DatabaseManager(String dbName) {
    this.url = "jdbc:h2:mem:" + dbName + ";MODE=MSSQLServer;DATABASE_TO_LOWER=TRUE;CASE_INSENSITIVE_IDENTIFIERS=TRUE;DB_CLOSE_DELAY=-1";
  }

  public static H2DatabaseManager create(String dbName) { return new H2DatabaseManager(dbName); }
  public Connection getConnection() { try { return DriverManager.getConnection(url, user, pass); } catch (Exception e) { throw new IllegalStateException(e); } }
  public void runSql(List<String> statements) {
    try (Connection c = getConnection(); Statement s = c.createStatement()) {
      for (String st : statements) s.execute(st);
    } catch (Exception e) { throw new IllegalStateException(e); }
  }
  @Override public void close() { /* mem DB closes with JVM */ }
}
