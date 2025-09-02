package com.atomiq.testkit.core.dq;

import java.util.*;

public final class Violations {
  private final List<String> messages = new ArrayList<>();
  public void add(String table, String column, String msg) { messages.add(table+"."+column+": "+msg); }
  public boolean isEmpty() { return messages.isEmpty(); }
  public String toString() { return String.join("\n", messages); }
}
