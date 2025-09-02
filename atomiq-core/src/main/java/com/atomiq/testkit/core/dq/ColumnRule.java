package com.atomiq.testkit.core.dq;

import java.util.Objects;

public class ColumnRule {
  private final String table; private final String column;
  private boolean nonNull, unique; private String regex;

  public ColumnRule(String table, String column) { this.table = table; this.column = column; }
  public ColumnRule nonNull() { this.nonNull = true; return this; }
  public ColumnRule unique() { this.unique = true; return this; }
  public ColumnRule matches(String regex) { this.regex = Objects.requireNonNull(regex); return this; }

  void evaluate(Rules.Engine engine, Violations v) {
    if (nonNull && engine.isNullPresent(table, column)) v.add(table, column, "NULL values present");
    if (unique && !engine.isUnique(table, column)) v.add(table, column, "Duplicates present");
    if (regex != null && !engine.matchesRegex(table, column, regex)) v.add(table, column, "Regex mismatch");
  }
}
