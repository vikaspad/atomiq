package com.atomiq.testkit.core;

import java.time.*;

public final class TestClock extends Clock {
  private Instant now;
  private final ZoneId zone;

  private TestClock(Instant now, ZoneId zone) { this.now = now; this.zone = zone; }

  public static TestClock frozen(Instant now) { return new TestClock(now, ZoneId.systemDefault()); }
  public static TestClock at(LocalDate date) { return frozen(date.atStartOfDay(ZoneId.systemDefault()).toInstant()); }
  public void advance(Duration d) { this.now = this.now.plus(d); }

  @Override public ZoneId getZone() { return zone; }
  @Override public Clock withZone(ZoneId zone) { return new TestClock(now, zone); }
  @Override public Instant instant() { return now; }
}
