package com.atomiq.testkit.sql;

import com.atomiq.testkit.core.dq.Rules;
import java.sql.*;
import java.util.regex.Pattern;

public final class JdbcDQEngine implements Rules.Engine {
  private final H2DatabaseManager h2;
  public JdbcDQEngine(H2DatabaseManager h2) { this.h2 = h2; }

  @Override public boolean isNullPresent(String table, String column) {
    String q = "SELECT COUNT(*) FROM " + table + " WHERE " + column + " IS NULL";
    try (Connection c = h2.getConnection(); PreparedStatement ps = c.prepareStatement(q); ResultSet rs = ps.executeQuery()) {
      rs.next(); return rs.getInt(1) > 0;
    } catch (SQLException e) { throw new IllegalStateException(e); }
  }

  @Override public boolean isUnique(String table, String column) {
    String q = "SELECT COUNT(*) FROM (SELECT " + column + ", COUNT(*) c FROM " + table + " GROUP BY " + column + " HAVING COUNT(*)>1) t";
    try (Connection c = h2.getConnection(); PreparedStatement ps = c.prepareStatement(q); ResultSet rs = ps.executeQuery()) {
      rs.next(); return rs.getInt(1) == 0;
    } catch (SQLException e) { throw new IllegalStateException(e); }
  }

  @Override public boolean matchesRegex(String table, String column, String regex) {
    Pattern p = Pattern.compile(regex);
    String q = "SELECT " + column + " FROM " + table;
    try (Connection c = h2.getConnection(); PreparedStatement ps = c.prepareStatement(q); ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        String v = rs.getString(1);
        if (v == null || !p.matcher(v).matches()) return false;
      }
      return true;
    } catch (SQLException e) { throw new IllegalStateException(e); }
  }
}
