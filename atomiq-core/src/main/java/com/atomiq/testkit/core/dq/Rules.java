package com.atomiq.testkit.core.dq;

public final class Rules {
  public interface Engine {
    boolean isNullPresent(String table, String column);
    boolean isUnique(String table, String column);
    boolean matchesRegex(String table, String column, String regex);
  }
}
