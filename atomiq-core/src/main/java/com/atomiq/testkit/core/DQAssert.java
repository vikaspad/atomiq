package com.atomiq.testkit.core;

import com.atomiq.testkit.core.dq.*;

public final class DQAssert {
  private DQAssert() {}
  public static TableCheck table(String name) { return new TableCheck(name); }
}
