package com.atomiq.testkit.core.dq;

import java.util.*;

public class TableCheck {
  private final String table;
  private final List<ColumnRule> rules = new ArrayList<>();

  public TableCheck(String table) { this.table = table; }
  public ColumnRule column(String name) { var r = new ColumnRule(table, name); rules.add(r); return r; }

  public void verify(Rules.Engine engine) {
    var violations = new Violations();
    for (var r : rules) r.evaluate(engine, violations);
    if (!violations.isEmpty()) throw new AssertionError(violations.toString());
  }
}
